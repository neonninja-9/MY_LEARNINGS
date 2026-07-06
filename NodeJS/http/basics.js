const http = require('node:http');

// 1. Define the server logic
const server = http.createServer((req, res) => {
    // Set the response HTTP header with HTTP status and Content-Type
    res.writeHead(200, { 'Content-Type': 'application/json' });
    // Send the response body
    res.end(JSON.stringify({ message: "Hello from the native HTTP module!" }));

});

// 2. Tell the server to listen on a specific port
const PORT = 3000;
server.listen(PORT, '0.0.0.0', () => {
    console.log(`Server is listening closely on port ${PORT}`);
});


// 3. Core Routing (The "Plain" Way)
// In a real application, you don't want to serve the exact same data for every URL. To serve different content based on what the user asks for, you have to parse req.url manually using conditional logic:


// const server = http.createServer((req, res) => {
//     if (req.url === '/' && req.method === 'GET') {
//         res.writeHead(200, { 'Content-Type': 'text/plain' });
//         res.end('Welcome to the Home Page');
//     } else if (req.url === '/api/data' && req.method === 'GET') {
//         res.writeHead(200, { 'Content-Type': 'application/json' });
//         res.end(JSON.stringify({ status: "success", data: [1, 2, 3] }));
//     } else {
//         res.writeHead(404, { 'Content-Type': 'text/plain' });
//         res.end('404 Page Not Found');
//     }
// });

