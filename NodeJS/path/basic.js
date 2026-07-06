const path = require('node:path');
const fullPath = path.join(__dirname);
console.log(fullPath);
// On Linux/macOS: /Users/gourav/project/subfolder/example.txt
// On Windows: C:\Users\gourav\project\subfolder\example.txt

// Resolves to an absolute path relative to where you ran the node command
const absolutePath = path.resolve('outputs', 'file.json');
console.log(absolutePath); 
// Output: /home/gourav/my-learnings/NodeJS/fs/outputs/file.json


// Extracting Information: basename & extname
// Sometimes you receive a long path string and only need to extract the specific file name or its file extension.

const samplePath = '/users/downloads/report.pdf';

console.log(path.basename(samplePath)); // Output: 'report.pdf'
console.log(path.extname(samplePath));  // Output: '.pdf'

