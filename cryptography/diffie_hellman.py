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


class SimplePRNG:
    """Small teaching PRNG. This is not cryptographically secure."""

    def __init__(self, seed):
        if seed <= 0:
            seed = 1
        self.state = seed

    def next(self):
        self.state = (1103515245 * self.state + 12345) % (2**31)
        return self.state

    def randint(self, low, high):
        if low > high:
            raise ValueError("low must be <= high")
        return low + self.next() % (high - low + 1)


class DiffieHellman:
    def __init__(self, prime=7919, generator=2, seed=123456789):
        if prime <= 2:
            raise ValueError("prime must be greater than 2")
        if not 1 < generator < prime:
            raise ValueError("generator must satisfy 1 < generator < prime")

        self.prime = prime
        self.generator = generator
        self.prng = SimplePRNG(seed)
        self.private_key = None
        self.public_key = None

    def generate_private_key(self):
        self.private_key = self.prng.randint(2, self.prime - 2)
        return self.private_key

    def generate_public_key(self):
        if self.private_key is None:
            self.generate_private_key()

        self.public_key = mod_pow(self.generator, self.private_key, self.prime)
        return self.public_key

    def generate_shared_secret(self, other_public_key):
        if self.private_key is None:
            raise ValueError("generate_private_key() must be called first")
        if not 1 < other_public_key < self.prime:
            raise ValueError("invalid public key")

        return mod_pow(other_public_key, self.private_key, self.prime)


if __name__ == "__main__":
    alice = DiffieHellman(seed=111)
    bob = DiffieHellman(seed=222)

    alice_public = alice.generate_public_key()
    bob_public = bob.generate_public_key()

    alice_secret = alice.generate_shared_secret(bob_public)
    bob_secret = bob.generate_shared_secret(alice_public)

    print("prime:", alice.prime)
    print("generator:", alice.generator)
    print("alice public:", alice_public)
    print("bob public:", bob_public)
    print("alice shared secret:", alice_secret)
    print("bob shared secret:", bob_secret)
    print("secrets match:", alice_secret == bob_secret)
