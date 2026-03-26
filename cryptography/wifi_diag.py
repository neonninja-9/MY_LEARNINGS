#!/usr/bin/env python3
"""
wifi_diag.py - Benign Wi-Fi diagnostics for networks you own.

Features:
- Detect wireless interfaces with `iw dev`
- Validate local dependencies
- Scan visible SSIDs with `nmcli`
- Filter by SSID substring
- Print concise text or JSON output

Example:
    python3 wifi_diag.py
    python3 wifi_diag.py --iface wlan0 --scan-timeout 20
    python3 wifi_diag.py --ssid Airtel --json
"""

import argparse
import json
import os
import shutil
import subprocess
import sys
from dataclasses import asdict, dataclass
from typing import List, Optional


class C:
    GREEN = "\033[92m"
    RED = "\033[91m"
    YELLOW = "\033[93m"
    BLUE = "\033[94m"
    RESET = "\033[0m"
    BOLD = "\033[1m"


def info(message: str) -> None:
    print(f"{C.BLUE}[*]{C.RESET} {message}")


def success(message: str) -> None:
    print(f"{C.GREEN}[+]{C.RESET} {message}")


def warn(message: str) -> None:
    print(f"{C.YELLOW}[!]{C.RESET} {message}")


def fail(message: str) -> None:
    print(f"{C.RED}[-]{C.RESET} {message}")


class CommandError(RuntimeError):
    def __init__(self, message: str, command: List[str], returncode: Optional[int] = None):
        super().__init__(message)
        self.command = command
        self.returncode = returncode


@dataclass
class WirelessInterface:
    name: str
    ifindex: Optional[int] = None
    wdev: Optional[str] = None
    addr: Optional[str] = None
    ssid: Optional[str] = None
    type: Optional[str] = None
    channel: Optional[str] = None


@dataclass
class AccessPoint:
    ssid: str
    bssid: str
    mode: str
    channel: str
    rate: str
    signal: str
    security: str
    bars: str
    device: str
    active: bool = False


def run_command(
    command: List[str],
    *,
    timeout: int = 15,
    check: bool = True,
) -> subprocess.CompletedProcess:
    try:
        result = subprocess.run(
            command,
            capture_output=True,
            text=True,
            timeout=timeout,
            check=False,
        )
    except FileNotFoundError as exc:
        raise CommandError(f"Command not found: {command[0]}", command) from exc
    except subprocess.TimeoutExpired as exc:
        raise CommandError(f"Command timed out after {timeout}s", command) from exc

    if check and result.returncode != 0:
        stderr = result.stderr.strip() or result.stdout.strip() or "no output"
        raise CommandError(
            f"Command failed with exit code {result.returncode}: {stderr}",
            command,
            result.returncode,
        )

    return result


def check_dependencies() -> None:
    required = ["iw", "nmcli"]
    missing = [tool for tool in required if shutil.which(tool) is None]
    if missing:
        raise SystemExit(
            f"Missing required tools: {', '.join(missing)}. Install them before running diagnostics."
        )


def parse_iw_dev(output: str) -> List[WirelessInterface]:
    interfaces: List[WirelessInterface] = []
    current: Optional[WirelessInterface] = None

    for raw_line in output.splitlines():
        line = raw_line.strip()
        if not line:
            continue

        if line.startswith("Interface "):
            if current is not None:
                interfaces.append(current)
            current = WirelessInterface(name=line.split(maxsplit=1)[1])
            continue

        if current is None:
            continue

        if line.startswith("ifindex "):
            try:
                current.ifindex = int(line.split()[1])
            except (IndexError, ValueError):
                current.ifindex = None
        elif line.startswith("wdev "):
            current.wdev = line.split(maxsplit=1)[1]
        elif line.startswith("addr "):
            current.addr = line.split(maxsplit=1)[1]
        elif line.startswith("ssid "):
            current.ssid = line.split(maxsplit=1)[1]
        elif line.startswith("type "):
            current.type = line.split(maxsplit=1)[1]
        elif line.startswith("channel "):
            current.channel = line.split(maxsplit=1)[1]

    if current is not None:
        interfaces.append(current)

    return interfaces


def get_wireless_interfaces() -> List[WirelessInterface]:
    result = run_command(["iw", "dev"], timeout=10)
    interfaces = parse_iw_dev(result.stdout)
    return [iface for iface in interfaces if iface.type != "monitor"]


def choose_interface(
    interfaces: List[WirelessInterface], requested: Optional[str]
) -> Optional[WirelessInterface]:
    if requested:
        for iface in interfaces:
            if iface.name == requested:
                return iface
        raise SystemExit(f"Requested interface '{requested}' was not found.")

    if not interfaces:
        return None

    for iface in interfaces:
        if iface.type == "managed":
            return iface
    return interfaces[0]


def parse_nmcli_table(output: str) -> List[AccessPoint]:
    networks: List[AccessPoint] = []
    for line in output.splitlines():
        if not line.strip():
            continue

        parts = line.split(":", 8)
        if len(parts) != 9:
            continue

        active, ssid, bssid, mode, channel, rate, signal, bars, security = parts
        device = ""
        if security.endswith(":"):
            security = security[:-1]

        networks.append(
            AccessPoint(
                ssid=ssid or "<hidden>",
                bssid=bssid,
                mode=mode,
                channel=channel,
                rate=rate,
                signal=signal,
                security=security or "OPEN",
                bars=bars,
                device=device,
                active=active == "yes",
            )
        )
    return networks


def scan_networks(interface: str, timeout: int) -> List[AccessPoint]:
    command = [
        "nmcli",
        "--terse",
        "--escape",
        "no",
        "--fields",
        "IN-USE,SSID,BSSID,MODE,CHAN,RATE,SIGNAL,BARS,SECURITY",
        "device",
        "wifi",
        "list",
        "ifname",
        interface,
        "--rescan",
        "yes",
    ]
    result = run_command(command, timeout=timeout)
    networks = parse_nmcli_table(result.stdout)
    for ap in networks:
        ap.device = interface
    return networks


def filter_networks(networks: List[AccessPoint], ssid_filter: Optional[str]) -> List[AccessPoint]:
    if not ssid_filter:
        return networks
    needle = ssid_filter.casefold()
    return [ap for ap in networks if needle in ap.ssid.casefold()]


def print_banner() -> None:
    print(
        f"{C.BOLD}{C.GREEN}"
        "========================================\n"
        " Wi-Fi Diagnostics\n"
        " Safe visibility and environment checks\n"
        "========================================"
        f"{C.RESET}"
    )


def print_interfaces(interfaces: List[WirelessInterface], selected: Optional[str]) -> None:
    if not interfaces:
        warn("No wireless interfaces detected.")
        return

    success(f"Detected {len(interfaces)} wireless interface(s).")
    for iface in interfaces:
        marker = " (selected)" if iface.name == selected else ""
        details = [
            f"name={iface.name}",
            f"type={iface.type or 'unknown'}",
        ]
        if iface.addr:
            details.append(f"mac={iface.addr}")
        if iface.ssid:
            details.append(f"ssid={iface.ssid}")
        if iface.channel:
            details.append(f"channel={iface.channel}")
        print(f"    - {' '.join(details)}{marker}")


def print_networks(networks: List[AccessPoint]) -> None:
    if not networks:
        warn("No visible networks matched the filter.")
        return

    success(f"Visible networks: {len(networks)}")
    for ap in networks:
        active = " active" if ap.active else ""
        print(
            f"    - ssid={ap.ssid} bssid={ap.bssid} channel={ap.channel} "
            f"signal={ap.signal} security={ap.security}{active}"
        )


def build_parser() -> argparse.ArgumentParser:
    parser = argparse.ArgumentParser(
        description="Benign Wi-Fi diagnostics for local troubleshooting",
    )
    parser.add_argument(
        "--iface",
        help="Wireless interface to inspect and scan",
    )
    parser.add_argument(
        "--ssid",
        help="Case-insensitive SSID substring filter",
    )
    parser.add_argument(
        "--scan-timeout",
        type=int,
        default=25,
        help="Timeout in seconds for nmcli scan requests",
    )
    parser.add_argument(
        "--json",
        action="store_true",
        help="Print machine-readable JSON",
    )
    parser.add_argument(
        "--no-scan",
        action="store_true",
        help="Only inspect local interfaces, do not scan visible networks",
    )
    return parser


def main() -> int:
    parser = build_parser()
    args = parser.parse_args()

    if args.scan_timeout <= 0:
        parser.error("--scan-timeout must be greater than 0")

    check_dependencies()

    interfaces = get_wireless_interfaces()
    selected_iface = choose_interface(interfaces, args.iface)

    networks: List[AccessPoint] = []
    if selected_iface and not args.no_scan:
        networks = filter_networks(
            scan_networks(selected_iface.name, args.scan_timeout),
            args.ssid,
        )

    if args.json:
        payload = {
            "selected_interface": selected_iface.name if selected_iface else None,
            "interfaces": [asdict(iface) for iface in interfaces],
            "networks": [asdict(ap) for ap in networks],
        }
        print(json.dumps(payload, indent=2))
        return 0

    print_banner()
    print_interfaces(interfaces, selected_iface.name if selected_iface else None)

    if selected_iface is None:
        fail("No usable wireless interface is available.")
        return 1

    if args.no_scan:
        info("Skipping visible-network scan by request.")
        return 0

    info(f"Scanning visible networks on {selected_iface.name}...")
    print_networks(networks)
    return 0


if __name__ == "__main__":
    try:
        raise SystemExit(main())
    except CommandError as exc:
        fail(str(exc))
        info(f"Command: {' '.join(exc.command)}")
        raise SystemExit(1)
