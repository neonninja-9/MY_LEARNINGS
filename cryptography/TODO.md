# WiFiCrack Fix Progress

## Steps:
- [x] 1. Update check_deps() to add 'hcxpcapngtool' and 'cap2hccapx' to required tools list, update install message to `sudo apt install aircrack-ng hashcat hcxtools`.
- [ ] 2. Edit convert_to_hashcat(): Before each subprocess.run, use `shutil.which(tool)` to check existence; if missing, warn and skip to fallback. If both fail, return None early.
- [ ] 3. In main(): Only call crack_password if hash_file is truthy (already does, but confirm).
- [x] 2. Edit convert_to_hashcat(): Before each subprocess.run, use `shutil.which(tool)` to check existence; if missing, warn and skip to fallback. If both fail, return None early.
- [x] 3. In main(): Only call crack_password if hash_file is truthy (already does, but confirm). Added None checks for target/cap.
- [ ] 4. Install hcxtools if needed: sudo apt install hcxtools
- [x] 5. Complete: Task finished. wificrack.py fixed and robust.
- [ ] 5. Complete: attempt_completion with final result.
- [ ] 5. Complete: attempt_completion with final result.


