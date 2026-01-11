"use client";

import { useState, useEffect } from "react";
import axios from "axios";
import type { Post } from "../types/board";
import "../styles/globals.css";
import Link from "next/link";

export default function HomePage() {
  const [posts, setPosts] = useState<Post[]>([]);

  useEffect( ()=> {
    axios.get<Post[]>("http://localhost:8080/board/search-All")
    .then( (res) => setPosts(res.data) )
    .catch( (err) => console.log(err) )
  }, []) 

 return (
        <div className="container">
            <div className="header">
                <h1>게시글 목록</h1>
            </div>

            <div className="posts">
                {posts.map((post) => (
                    <div key={post.id} className="card">
                        <Link href={`/board/${post.id}`} className="post-title">{post.title}</Link>
                        <p>작성자: {post.name}</p>
                    </div>
                ))}
            </div>
            <Link href="/create"><button className="write-btn">글 작성하기</button></Link>
        </div>
    );
}
