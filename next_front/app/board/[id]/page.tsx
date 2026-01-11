"use client";

import { useEffect, useState } from "react";
import { useParams, useRouter } from "next/navigation";
import axios from "axios";
import Link from "next/link";
import type { Post } from "@/types/board";
import "@/styles/globals.css";

export default function DetailPage() {
    const { id } = useParams<{ id: string }>();
    const router = useRouter();
    const [post, setPost] = useState<Post | null>(null);

    useEffect(() => {
        axios.get<Post>(`http://localhost:8080/board/search/${id}`)
            .then((res) => setPost(res.data))
            .catch((err) => console.error(err));
    }, [id]);

    const handleDelete = async () => {
        if (!confirm("정말 삭제하시겠습니까?"))
            return;
        await axios.delete(`http://localhost:8080/board/delete/${id}`);
        alert("삭제 완료");
        router.push("/");
    };

    if (!post) return 
    <div className="container">로딩중...</div>;

    return (
        <div className="container">

            <h2>{post.title}</h2>
            <br/>
            <p>작성자: {post.name}</p>
            <br/>
            <p>{post.content}</p>
            <br/>
            <div style={{display: "flex", gap: "10px"}}>
                <Link href={`/board/update/${id}`}>
                    <button>✏ 수정</button>
                </Link>
                <button onClick={handleDelete}>🗑 삭제</button>
                <button className="back-btn" onClick={() => router.push("/")}>🏠 메인으로</button>
            </div>
        </div>
    );
}