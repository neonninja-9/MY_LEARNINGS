const fs = require('node:fs/promises');

const readFileContent = async () => {
    try {
        // 1. Added 'await' here
        const data = await fs.readFile("example.txt", "utf-8"); 
        console.log("file content : ", data);
    } catch (error) {
        // 2. Fixed to 'error.message'
        console.log("An Error Occurred : ", error.message); 
    }
};

// 3. Explicitly call the function so it executes
readFileContent();



const createNewFile = async ()=>{
    try{
        await fs.writeFile("example.txt" , "the is backend testing");
        console.log('File created successfully.');
    }catch(error){
        console.error('Error writing file:', error);
    }
};
createNewFile();


const appendLog = async () => {
    try {
        await fs.appendFile('example.txt', '\nThis line is appended.');
        console.log('Data appended.');
    } catch (error) {
        console.error('Error appending data:', error);
    }
};

appendLog();

const deleteFile = async () => {
    try {
        await fs.unlink('example.txt');
        console.log('File deleted safely.');
    } catch (error) {
        console.error('Error deleting file:', error);
    }
};