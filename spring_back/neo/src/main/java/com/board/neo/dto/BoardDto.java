package com.board.neo.dto;

import com.board.neo.entity.BoardEntity;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public  class BoardDto {
    Long id;
    String title;
    String content;
    String name;
    LocalDateTime createdAt;

    public BoardDto(Long id, String title, String content, String name, LocalDateTime createdAt) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.name = name;
        this.createdAt = createdAt;
    }

    // BoardEntity의 값을 BoardDto에 넣는 함수
    // Service 에서 가져온 데이터를 DTO에 담아서 Controller에 준다.
    public static BoardDto from(BoardEntity e) {
        return new BoardDto(
                e.getId(),
                e.getTitle(),
                e.getContent(),
                e.getName(),
                e.getCreatedAt()
        );
    }

}
