"use client"

import { useState, useEffect } from "react";
import { useParams, useRouter } from "next/navigation";
import axios from "axios";
import type { Post } from "@/types/board";
import "@/styles/globals.css";


export default function UpdatePage() {

    const { id } = useParams<{id: string}>();
    const router = useRouter();
    const [title, setTitle] = useState("");
    const [name, setName] = useState("");
    const [content, setContent] = useState("");

    useEffect( ()=> {
        axios.get<Post>(`http://localhost:8080/board/search/${id}`)
        .then( (res)=>  {
            setTitle(res.data.title);
            setName(res.data.name);
            setContent(res.data.content);
        })
    }, [id]);

    const handlerUpdate = async() => {
        await axios.patch(`http://localhost:8080/board/patch/${id}`, {id: parseInt(id), title, name, content})
        //  // localhost:8080/board/patch/1
        alert("수정완료");
        router.push(`/board/${id}`);
    }

    return (
        <div className="container">
          <h1>글 수정</h1>
            <br></br>
            <input placeholder="제목" value={title} onChange={(e) => setTitle(e.target.value)}></input>
            <br></br>
            <input placeholder="작성자" value={name} onChange={(e) => setName(e.target.value)}></input>
            <br></br>
            <textarea placeholder="내용" rows={5} value={content} onChange={(e) => setContent(e.target.value)}></textarea>
            <br></br>
            <button onClick={handlerUpdate}>수정</button>
        </div>
    )
}