import mysql from "mysql2/promise";
import { createRandomUser } from "./faker.js";

// create the connection to database
const connection = await mysql.createConnection({
  host: "localhost",
  user: "gourav",
  database: "UMS",
  password: process.env.MYSQL_PASS || "world123",
});
console.log("connection successful!");

// bulk data input
const userCount = 1000;
const users = Array.from({ length: userCount }, () => createRandomUser());
const placeholders = users.map(() => "(?, ?, ?, ?)").join(", ");
const q = `INSERT INTO users (id, username, email, password) VALUES ${placeholders}`;
const values = users.flat();

try {
  const [results, fields] = await connection.query(q, values);
  console.log(`Inserted ${userCount} users.`);
  console.log(results); // results contains rows returned by server
  console.log(fields); // fields contains extra meta data about results, if available
} catch (err) {
  console.log(err);
}
await connection.end();
