package com.board.neo.service;

import com.board.neo.dto.BoardDto;
import com.board.neo.entity.BoardEntity;
import com.board.neo.repository.BoardRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class BoardService {

    private BoardRepository boardRepository;

    BoardService(BoardRepository boardRepository) {
        this.boardRepository = boardRepository;
    }

    public void created(BoardDto boardDto) {

        System.out.println("boardDto.getTitle(): " + boardDto.getTitle());
        System.out.println("boardDto.getContent(): " + boardDto.getContent());
        System.out.println("boardDto.getName(): " + boardDto.getName());

        BoardEntity entity = new BoardEntity(

                boardDto.getTitle(),
                boardDto.getContent(),
                boardDto.getName()
        );

        boardRepository.save(entity);
    }

    public BoardDto find(Long id) {
        BoardEntity boardEntity = boardRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Board not found: " + id));
        return BoardDto.from(boardEntity);
    }

    public List<BoardDto> findAll() {

        List<BoardEntity> boardEntity = boardRepository.findAll();

        return boardEntity.stream()
                .map(BoardDto::from)
                .toList();
    }

    @Transactional
    public void update(BoardDto boardDto, Long id) {

        System.out.println("boardDto.getId()" + id);
        System.out.println("boardDto.getTitle()" +boardDto.getTitle());
        System.out.println("boardDto.getContent()" +boardDto.getContent());
        System.out.println("boardDto.getName()" +boardDto.getName());

        BoardEntity boardEntity = boardRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Board not found: " + id));

        boardEntity.update(boardDto);
        boardRepository.save(boardEntity);
    }


    public void delete(Long id) {
        boardRepository.deleteById(id);
    }
}
