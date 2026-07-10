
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
    const foundUser = users.find((user) => user.username === username);

    return foundUser || null; // Returns user object or null if not found
  } catch (e) {
    console.log("Database read error during search:", e.message);
    return null;
  }
};
const matchPass = async (username, pass) => {
  const DBuser = await searchUser(username);
  return DBuser && DBuser.pass === pass;
};
