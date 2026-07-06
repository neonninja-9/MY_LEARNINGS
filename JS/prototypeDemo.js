//Method 1
//constructor function
// function Person(name, age) {
//     this.name = name;
//     this.age = age;
//     function talk(){
//         console.log(`hi, i'm ${name}!`);
//     };
//     this.talk = talk;
// }

//Method 2
function Person(name, age) {
    this.name = name;
    this.age = age;
}
Person.prototype.talk = function (){

    console.log(`hi, i'm ${this.name}!`);

}


let p1 = new Person("gourav", "20");
let p2 = new Person("god", "infinity");

console.log(p1.talk === p2.talk);
p1.talk();
p2.talk();
