import hashlib as hl

# text = "mytext"
# hash_obj = hl.sha256(text.encode())
# hash_digest = hash_obj.hexdigest()
# print("output :" ,hash_digest)

def hash(filePath):
    h = hl.new("sha256")
    with open(filePath , "rb") as file:
        while True:
            chunk = file.read(1024)
            if chunk == b"":
                    break
            h.update(chunk)
    return h.hexdigest()

def verify_intigrity(file1, file2):
    h1  = hash(file1)
    h2  = hash(file2)
    print("hash of the file 1 is :", h1 , " , and the hash of the file2 is : ", h2)
    if h1 == h2:
          print("files are same")
    else:
            print("no")
if __name__ == "__main__":
    print(hash(r"sample_files/file1.txt"))
    verify_intigrity(r"/home/neonninja09/my-learnings/sample_files/file1.txt" , r"sample_files/file2.txt")