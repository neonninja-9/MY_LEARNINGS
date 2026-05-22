import { useState } from "react"
import { v4 as uuidv4 } from 'uuid';

export default function TodoList(){
    const [todos, setTodos] = useState([{ task: "sample task", id: uuidv4() }]);
    const [newTodo, setNewTodo] = useState("");

    let updateTodoValue = (event) => {
        setNewTodo(event.target.value);
    }

    let addNewTask = () => {
        setTodos([...todos, { task: newTodo, id: uuidv4() }]);
        setNewTodo("");
    }

    return (
        <>
            <label htmlFor="task">Task</label>
            <div>
                <label htmlFor="Add a new Task"></label>
                <br></br>
                <input
                    id="task"
                    type="text"
                    placeholder="Enter a Task"
                    value={newTodo}
                    onChange={updateTodoValue}
                />
                <button onClick={addNewTask}>Add</button>
            </div>
            <hr />
            <h4>Tasks Todo</h4>
        <ul>
            {todos.map((todo) => (
                <li key={todo.id}>{todo.task}</li>
            ))}
        </ul>
        </>
    )
}
