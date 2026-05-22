def left_rotate(value, amount):
    value &= 0xFFFFFFFF
    return ((value << amount) | (value >> (32 - amount))) & 0xFFFFFFFF


def bytes_to_hex(data):
    digits = "0123456789abcdef"
    result = ""

    for byte in data:
        result += digits[byte >> 4]
        result += digits[byte & 0x0F]

    return result


def int_to_4_bytes(value):
    return bytes(
        (
            (value >> 24) & 0xFF,
            (value >> 16) & 0xFF,
            (value >> 8) & 0xFF,
            value & 0xFF,
        )
    )


def sha1(data):
    if isinstance(data, str):
        data = data.encode("utf-8")
    if not isinstance(data, bytes):
        raise TypeError("sha1() expects bytes or string")

    message = bytearray(data)
    original_bit_length = len(message) * 8

    message.append(0x80)
    while (len(message) % 64) != 56:
        message.append(0)

    for shift in range(56, -1, -8):
        message.append((original_bit_length >> shift) & 0xFF)

    h0 = 0x67452301
    h1 = 0xEFCDAB89
    h2 = 0x98BADCFE
    h3 = 0x10325476
    h4 = 0xC3D2E1F0

    for chunk_start in range(0, len(message), 64):
        chunk = message[chunk_start : chunk_start + 64]
        words = []

        for i in range(16):
            j = i * 4
            word = (
                (chunk[j] << 24)
                | (chunk[j + 1] << 16)
                | (chunk[j + 2] << 8)
                | chunk[j + 3]
            )
            words.append(word)

        for i in range(16, 80):
            word = words[i - 3] ^ words[i - 8] ^ words[i - 14] ^ words[i - 16]
            words.append(left_rotate(word, 1))

        a = h0
        b = h1
        c = h2
        d = h3
        e = h4

        for i in range(80):
            if i < 20:
                f = (b & c) | ((~b) & d)
                k = 0x5A827999
            elif i < 40:
                f = b ^ c ^ d
                k = 0x6ED9EBA1
            elif i < 60:
                f = (b & c) | (b & d) | (c & d)
                k = 0x8F1BBCDC
            else:
                f = b ^ c ^ d
                k = 0xCA62C1D6

            temp = (left_rotate(a, 5) + f + e + k + words[i]) & 0xFFFFFFFF
            e = d
            d = c
            c = left_rotate(b, 30)
            b = a
            a = temp

        h0 = (h0 + a) & 0xFFFFFFFF
        h1 = (h1 + b) & 0xFFFFFFFF
        h2 = (h2 + c) & 0xFFFFFFFF
        h3 = (h3 + d) & 0xFFFFFFFF
        h4 = (h4 + e) & 0xFFFFFFFF

    return (
        int_to_4_bytes(h0)
        + int_to_4_bytes(h1)
        + int_to_4_bytes(h2)
        + int_to_4_bytes(h3)
        + int_to_4_bytes(h4)
    )


def sha1_hex(data):
    return bytes_to_hex(sha1(data))


def sha1_int(data):
    number = 0
    for byte in sha1(data):
        number = number * 256 + byte
    return number


if __name__ == "__main__":
    message = "abc"
    print("message:", message)
    print("sha1:", sha1_hex(message))
