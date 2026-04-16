import hashlib as h
import cryptography as cr
import cyberchef as cf

m = "hello, gourav this side"

hashed_message = h.sha256(m.encode()).hexdigest()

checksum = cf,rsa(hashed_message)
print(hashed_message)