import { useState } from "react";
export default function LikeButton() {
  const [ isLike, setIsLike ] = useState(false);
  let likeStyle = {color : "red"}
  let toggleLike = () => {
    setIsLike(!isLike);
  };
  return (
    <>
      <p onClick={toggleLike} style={likeStyle}>
        {isLike ? (
          <i className="fa-regular fa-heart"></i>
        ) : (
          <i className="fa-solid fa-heart"></i>
        )}
      </p>
    </>
  );
}
