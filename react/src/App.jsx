
import './App.css'
import Header from './components/header/header'
import Greeter from './components/greeter/greeter'
import Counter from "./components/counter/counter"
import LikeButton from "./components/likeButton/likeButton"
import LudoBoard from './components/LudoBoard/LudoBoard'
import TodoList from './components/TodoList/TodoList'

function App() {

  return (
    <div className="App">
      <Header />
      {/* <Greeter userName={"Gourav"} textColor={"yellow"}/>
      <Greeter userName={"bro"} textColor={"yellow"}/>
      <LikeButton />
      <Counter />
      <LudoBoard /> */}
      <TodoList/>
    </div>
  )
}

export default App
