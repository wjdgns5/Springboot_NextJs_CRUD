"use client"

import axios from "axios";
import { useRouter } from "next/navigation";
import { useState } from "react";
import "../../styles/globals.css";

export default function CreatePage() {

    const [title, setTitle] = useState("");
    const [name, setName] = useState("");
    const [content, setContent] = useState("");
    const router = useRouter();

    const handleSubmit = async() => {
        if(!title || !name || !content) {
            alert("모든 항목을 입력해주세요.");
            return;
        }

        await axios.post("http://localhost:8080/board/created", {title, name, content})
        alert("글 작성이 완료되었습니다.");
        router.push("/");
    }


    return (
        <div className="container">
            <h1>글 작성</h1>
            <br></br>
            <input placeholder="제목" value={title} onChange={(e) => setTitle(e.target.value)}></input>
            <br></br>
            <input placeholder="작성자" value={name} onChange={(e) => setName(e.target.value)}></input>
            <br></br>
            <textarea placeholder="내용" rows={5} value={content} onChange={(e) => setContent(e.target.value)}></textarea>
            <br></br>
            <button onClick={handleSubmit}>작성</button>
        </div>
    )
}