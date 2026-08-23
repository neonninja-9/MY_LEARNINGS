import express from "express";
import fs from "node:fs/promises";
import path from "node:path";
import { fileURLToPath } from "node:url";
import mysql from "mysql2/promise";
import jwt from "jsonwebtoken";
import { v4 as uuidv4 } from 'uuid';
import { Connection } from "mysql2";

const __filename = fileURLToPath(import.meta.url);
const __dirname = path.dirname(__filename);

const app = express();
app.use(express.json());

const PORT = 8080;

// create the connection to database
const pool = await mysql.createConnection({
  host: "localhost",
  user: "gourav",
  database: "UMS",
  password: process.env.MYSQL_PASS || "world123",
});
console.log("connection successful!");

const SECRET_KEY =
  process.env.MY_SECRET_KEY || "gourav_super_secure_backend_key_123";

const genJwt = (userData) => {
  return jwt.sign(userData, SECRET_KEY, { expiresIn: "1h" });
};

const verifyToken = (token) => {
  try {
    return jwt.verify(token, SECRET_KEY);
  } catch (error) {
    return null;
  }
};

// function asyncWrap(fn){
//   return ()=>{
//     fn();
//   }

// }

// app.use(asyncWrap){
//   asyncWrap();

// }
//-----/users
app.get("/", (req, res) => {
  res.json("Hi , this is an user Managment server");
});

app.post("/users", async (req, res) => {
  const { username, email, pass } = req.body;
  try {
    pool.query(
      "INSERT INTO users (id , username , email , password) VALUES (?,?,?,?)",
      [uuidv4(), username, email, pass],
    );
  } catch (e) {
    console.log(e.log());
  }
});

app.get("/users", async (req, res) => {
  let data = await pool.query("SELECT * FROM users");
  res.send(data);
});
app.post("/login", async (req, res) => {
  const { username, pass } = req.body;
  if (!username || !pass) {
    return res.status(400).json({ error: "username and pass are required" });
  }

  if (await matchPass(username, pass)) {
    const token = genJwt({ username });
    return res.json({ token });
  }

  return res.status(401).json({ error: "Invalid credentials" });
});

app.post("/verify-token", (req, res) => {
  const authHeader = req.headers.authorization || "";
  const token = authHeader.startsWith("Bearer ")
    ? authHeader.slice(7)
    : req.body.token;

  if (!token) {
    return res.status(400).json({ error: "Token is required" });
  }

  const decoded = verifyToken(token);
  if (!decoded) {
    return res.status(401).json({ error: "Invalid or expired token" });
  }

  return res.json({ valid: true, payload: decoded });
});

app.get("/users/:username", async (req, res) => {
  const queryData = req.query;

  if (!queryData.username) {
    return res
      .status(400)
      .json({ error: "Missing 'username' query parameter" });
  }

  try {
    // Fixed: Added await to intercept the true return value from the Promise
    const user = await searchUser(queryData.username);

    if (user) {
      console.log("User found in records:", user.username);
      return res.status(200).json({
        success: "true",
        message: "User found",
        data: { username: user.username, pass: user.pass },
      });
    } else {
      return res
        .status(404)
        .json({ success: "true", message: "User not found" });
    }
  } catch (e) {
    res.status(500).json({ error: "Search execution failed" });
  }
});

app.listen(PORT, () => {
  console.log(`app is listening on port ${PORT}`);
});
