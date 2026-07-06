const express = require('express');
const app = express();
const PORT = 3000;

// Middleware to automatically parse incoming JSON payloads
app.use(express.json());

// 1. A basic GET route
app.get('/', (req, res) => {
    res.send('Welcome to the Express Backend!');
});

// 2. A GET route returning JSON data
app.get('/api/user', (req, res) => {
    res.json({ id: 1, name: 'Gourav', role: 'Developer' });
});

// 3. A POST route to accept new data
app.post('/api/user', (req, res) => {
    const newUser = req.body; // Accessible thanks to express.json() middleware
    console.log('Received data:', newUser);
    
    res.status(201).json({
        message: 'User created successfully',
        data: newUser
    });
});

// Start the server
app.listen(PORT, () => {
    console.log(`Express server running on http://localhost:${PORT}`);
});