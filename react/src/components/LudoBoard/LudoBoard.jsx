import {useState} from "react";

export default function LudoBoard(){
	const [moves , setMoves] = useState({blue : 0 , yellow : 0 , red : 0 , green : 0});
	function updateBlue(){
		 setMoves((prevMoves)=>{
			return {...prevMoves , blue : prevMoves.blue + 1}
		})
	}
	function updateYellow(){
		 setMoves((prevMoves)=>{
			return {...prevMoves , yellow : prevMoves.yellow + 1}
		})
	}
	function updateRed(){
		 setMoves((prevMoves)=>{
			return {...prevMoves , red : prevMoves.red + 1}
		})
	}
	function updateGreen(){
		 setMoves((prevMoves)=>{
			return {...prevMoves , green : prevMoves.green + 1}
		})
	}

	return (
		<div>
			<h2>Ludo Board</h2>
			<p>Blue = {moves.blue}</p>
			<button onClick={updateBlue} style={{backgroundColor : "blue"}}>+1</button>

			<p>yellow = {moves.yellow}</p>
			<button onClick={updateYellow} style={{backgroundColor : "yellow" , color:"black"}}>+1</button>

			<p>red = {moves.red}</p>
			<button onClick={updateRed} style={{backgroundColor : "red"}}>+1</button>

			<p>green = {moves.green}</p>
			<button onClick={updateGreen} style={{backgroundColor : "green"}}>+1</button>
		</div>
	)
}
