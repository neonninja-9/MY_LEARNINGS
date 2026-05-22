import { useState } from "react";
export default function Counter(){
    const [count , setCount] = useState(0); // always return two values in array
    console.log("components is rerendered");
    console.log({count});

    function incCount(){

        setCount(count+1);

    }
    return(
        <>
        <h2>Count ={count}</h2>
        <button onClick={incCount}>Inc Count</button>
        </>
    )
}
