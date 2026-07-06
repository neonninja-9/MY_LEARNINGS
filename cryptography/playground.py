import hashlib

msg = "hi, this is gourav!"

print(f"{hashlib.sha256(msg.encode()).hexdigest()}")
