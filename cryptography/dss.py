from sha1 import sha1_int


def gcd(a, b):
    while b != 0:
        a, b = b, a % b
    return a


def extended_gcd(a, b):
    old_r, r = a, b
    old_s, s = 1, 0
    old_t, t = 0, 1

    while r != 0:
        quotient = old_r // r
        old_r, r = r, old_r - quotient * r
        old_s, s = s, old_s - quotient * s
        old_t, t = t, old_t - quotient * t

    return old_r, old_s, old_t


def mod_inverse(a, modulus):
    divisor, x, _ = extended_gcd(a, modulus)
    if divisor != 1:
        raise ValueError("modular inverse does not exist")
    return x % modulus


def mod_pow(base, exponent, modulus):
    if modulus == 1:
        return 0

    result = 1
    base %= modulus

    while exponent > 0:
        if exponent % 2 == 1:
            result = (result * base) % modulus
        base = (base * base) % modulus
        exponent //= 2

    return result


def is_probable_prime(n):
    if n < 2:
        return False

    small_primes = (2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37)
    for prime in small_primes:
        if n == prime:
            return True
        if n % prime == 0:
            return False

    d = n - 1
    s = 0
    while d % 2 == 0:
        s += 1
        d //= 2

    test_bases = (2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37)
    for base in test_bases:
        if base >= n:
            continue

        x = mod_pow(base, d, n)
        if x == 1 or x == n - 1:
            continue

        passed = False
        for _ in range(s - 1):
            x = mod_pow(x, 2, n)
            if x == n - 1:
                passed = True
                break

        if not passed:
            return False

    return True


class SimplePRNG:
    """Small teaching PRNG. This is not cryptographically secure."""

    def __init__(self, seed):
        if seed <= 0:
            seed = 1
        self.state = seed

    def next(self):
        self.state = (1103515245 * self.state + 12345) % (2**31)
        return self.state

    def randbits(self, bits):
        number = 0
        produced = 0

        while produced < bits:
            number = (number << 31) | self.next()
            produced += 31

        extra_bits = produced - bits
        if extra_bits > 0:
            number >>= extra_bits

        return number

    def randint(self, low, high):
        if low > high:
            raise ValueError("low must be <= high")
        return low + self.randbits(64) % (high - low + 1)


class DSS:
    def __init__(self, seed=123456789):
        self.prng = SimplePRNG(seed)
        self.p = None
        self.q = None
        self.g = None
        self.x = None
        self.y = None

    def generate_parameters(self, p_bits=256, q_bits=64):
        if p_bits <= q_bits:
            raise ValueError("p_bits must be greater than q_bits")
        if q_bits < 16:
            raise ValueError("q_bits must be at least 16")

        self.q = self.generate_prime(q_bits)
        self.p = self.generate_p_from_q(self.q, p_bits)
        self.g = self.generate_generator(self.p, self.q)

    def generate_keys(self, p_bits=256, q_bits=64):
        self.generate_parameters(p_bits, q_bits)
        self.x = self.prng.randint(1, self.q - 1)
        self.y = mod_pow(self.g, self.x, self.p)

    def generate_prime(self, bits):
        while True:
            candidate = self.prng.randbits(bits)
            candidate |= 1
            candidate |= 1 << (bits - 1)

            if is_probable_prime(candidate):
                return candidate

    def generate_p_from_q(self, q, p_bits):
        min_k = (1 << (p_bits - 1)) // q
        max_k = ((1 << p_bits) - 1) // q

        while True:
            k = self.prng.randint(min_k, max_k)
            if k % 2 == 1:
                k += 1

            p = k * q + 1
            if p.bit_length() == p_bits and is_probable_prime(p):
                return p

    def generate_generator(self, p, q):
        exponent = (p - 1) // q
        h = 2

        while h < p - 1:
            g = mod_pow(h, exponent, p)
            if g > 1:
                return g
            h += 1

        raise ValueError("could not find generator")

    def sign(self, message):
        self.require_keys()
        z = sha1_int(message) % self.q

        while True:
            k = self.prng.randint(1, self.q - 1)
            if gcd(k, self.q) != 1:
                continue

            r = mod_pow(self.g, k, self.p) % self.q
            if r == 0:
                continue

            s = (mod_inverse(k, self.q) * (z + self.x * r)) % self.q
            if s != 0:
                return r, s

    def verify(self, message, signature):
        self.require_public_parameters()
        r, s = signature

        if not 0 < r < self.q or not 0 < s < self.q:
            return False

        z = sha1_int(message) % self.q
        w = mod_inverse(s, self.q)
        u1 = (z * w) % self.q
        u2 = (r * w) % self.q
        v = ((mod_pow(self.g, u1, self.p) * mod_pow(self.y, u2, self.p)) % self.p) % self.q

        return v == r

    def public_key(self):
        self.require_public_parameters()
        return self.p, self.q, self.g, self.y

    def private_key(self):
        self.require_keys()
        return self.x

    def require_public_parameters(self):
        if self.p is None or self.q is None or self.g is None or self.y is None:
            raise ValueError("generate_keys() must be called first")

    def require_keys(self):
        self.require_public_parameters()
        if self.x is None:
            raise ValueError("generate_keys() must be called first")


if __name__ == "__main__":
    dss = DSS(seed=987654321)
    dss.generate_keys()

    message = "hello gourav"
    signature = dss.sign(message)

    print("public key:", dss.public_key())
    print("private key:", dss.private_key())
    print("message:", message)
    print("signature:", signature)
    print("valid:", dss.verify(message, signature))
    print("tampered valid:", dss.verify("hello attacker", signature))
