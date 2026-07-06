def _validate_operand(value, bits, name):
    min_value = -(1 << (bits - 1))
    max_value = (1 << (bits - 1)) - 1
    if not min_value <= value <= max_value:
        raise ValueError(f"{name} must fit in {bits} signed bits")


def _to_signed(value, bits):
    mask = (1 << bits) - 1
    sign_bit = 1 << (bits - 1)
    value &= mask
    return value - (1 << bits) if value & sign_bit else value


def signed_mul(multiplier, multiplicand, bits=8, return_registers=False):
    if bits < 2:
        raise ValueError("bits must be at least 2")

    _validate_operand(multiplier, bits, "multiplier")
    _validate_operand(multiplicand, bits, "multiplicand")

    q_mask = (1 << bits) - 1
    a_bits = bits + 1
    a_mask = (1 << a_bits) - 1
    state_width = a_bits + bits + 1
    state_mask = (1 << state_width) - 1
    state_sign_bit = 1 << (state_width - 1)

    a = 0
    q = multiplier & q_mask
    m = multiplicand & a_mask
    q_prev = 0

    for _ in range(bits):
        q0 = q & 1
        if q0 == 1 and q_prev == 0:
            a = (a - m) & a_mask
        elif q0 == 0 and q_prev == 1:
            a = (a + m) & a_mask

        # Arithmetic right shift on the full A|Q|Q-1 state.
        combined = ((a << (bits + 1)) | (q << 1) | q_prev) & state_mask
        combined >>= 1
        if a & (1 << (a_bits - 1)):
            combined |= state_sign_bit

        a = (combined >> (bits + 1)) & a_mask
        q = (combined >> 1) & q_mask
        q_prev = combined & 1

    product_bits = (a << bits) | q
    product = _to_signed(product_bits, a_bits + bits)

    if return_registers:
        return product, _to_signed(a, a_bits), q

    return product


if __name__ == "__main__":
    product, a, q = signed_mul(-2, 3, return_registers=True)
    print(f"product={product}, A={a}, Q={q:08b} ({q})")
