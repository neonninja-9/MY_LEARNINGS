use("test");
db.dropDatabase();

db.users.insertMany([
    {
        "name" : "gourav",
        "age" : 20,
    }
]);
