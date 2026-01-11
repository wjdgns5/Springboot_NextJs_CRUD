package com.board.neo.entity;

import com.board.neo.dto.BoardDto;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PUBLIC)
@AllArgsConstructor
public class BoardEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Long id;

    String title;
    String content;
    String name;


    @Column(nullable = false)
    private LocalDateTime createdAt;

    public BoardEntity(String title, String content, String name) {
        this.title = title;
        this.content = content;
        this.name = name;
    }

    // 업데이트 시 시간 변경
    @PrePersist //  엔티티가 영속성 컨텍스트에 저장되기 직전에 특정 로직을 수행
    public void updateTimeLine() {
        this.createdAt = LocalDateTime.now();
    }

    // BoardDTO에 담아온 데이터를 BoardEntity에 넣어준다.
    public void  update(BoardDto e) {
        if(e.getTitle() != null) {
            this.title = e.getTitle();
        }
        if(e.getContent() != null) {
            this.content = e.getContent();
        }
        if(e.getName() != null) {
            this.name = e.getName();
        }
    }

}


/**
 * id : 고유값, 자동생성 된다.
 * title : 제목
 * content : 내용
 * name : 작성자
 * 생성일?, 수정일?
 *
 */