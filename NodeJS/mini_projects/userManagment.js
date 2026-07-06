const express = require("express");
const fs = require("node:fs/promises");
const path = require("node:path");
const app = express();
app.use(express.json());

const PORT = 8080;
const DB = path.join(__dirname, "username.json");


const readDatabase = async () => {
    try {
        const fileData = await fs.readFile(DB, "utf-8");
        return JSON.parse(fileData);
    } catch (error) {
        return []; // Fallback if file is empty or missing
    }
};

const appendUser = async (username, pass) => {
    try {
        const users = await readDatabase(); // Read existing array

        // Push new user object
        users.push({ username, pass });

        // Overwrite file with updated array structure
        await fs.writeFile(DB, JSON.stringify(users, null, 2), "utf-8");
        console.log("User added to JSON database");
    } catch (error) {
        console.log("Error Caught in appendUser: ", error.message);
    }
};
const searchUser = async (username) => {
    try {
        const users = await readDatabase();

        // Use array.find() to search for matching username
        const foundUser = users.find(user => user.username === username);

        return foundUser || null; // Returns user object or null if not found
    } catch (e) {
        console.log("Database read error during search:", e.message);
        return null;
    }
};

app.get("/", (req, res) => {
    res.json("Hi , this is an user Managment server");

});

app.post("/users/:username/:pass", async (req, res) => {
    const username = req.params.username;
    const pass = req.params.pass;
    try {
        await appendUser(username, pass);
        res.status(201).json({ message: "User registration initiated successfully!" });
    } catch (e) {
        res.status(500).json({ message: "Internal Server Error" });

    }


});

app.get("/users/:username", async (req, res) => {
    const queryData = req.query;

    if (!queryData.username) {
        return res.status(400).json({ error: "Missing 'username' query parameter" });
    }

    try {
        // Fixed: Added await to intercept the true return value from the Promise
        const user = await searchUser(queryData.username);

        if (user) {
            console.log("User found in records:", user.username);
            return res.status(200).json({
                success: "true",
                message: "User found",
                data: { username: user.username, pass: user.pass }
            });
        } else {
            return res.status(404).json({ success: "true", message: "User not found" });
        }
    } catch (e) {
        res.status(500).json({ error: "Search execution failed" });
    }
});

app.listen(PORT, () => {
    console.log(`app is listening on port ${PORT}`);
});

