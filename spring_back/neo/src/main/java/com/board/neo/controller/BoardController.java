package com.board.neo.controller;

import com.board.neo.dto.BoardDto;
import com.board.neo.entity.BoardEntity;
import com.board.neo.service.BoardService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/board")
public class BoardController {

    private final BoardService boardService;

    BoardController(BoardService boardService) {
        this.boardService = boardService;
    }


    // localhost:8080/board/created
    @PostMapping("/created")
    public void create(@RequestBody BoardDto boardDto) {
        System.out.println("Created 시도중입니다.");
        boardService.created(boardDto);
    }

    // localhost:8080/board/search/1
    @GetMapping("/search/{id}")
    public BoardDto findOne(@PathVariable(value = "id") Long id) {
        System.out.println("search 시동중입니다.");
        BoardDto boardDto = boardService.find(id);
        return boardDto;
    }

    // localhost:8080/board/search-All
    @GetMapping("/search-All")
    public List<BoardDto> getAll() {
        System.out.println("search-All 시동중입니다.");
        List<BoardDto> boardDto = boardService.findAll();
        return boardDto;
    }

    // localhost:8080/board/patch/1
    @PatchMapping("/patch/{id}")
    public void patch(@RequestBody BoardDto boardDto, @PathVariable(value = "id") Long id) {
        System.out.println("patch 시동중입니다.");
        boardService.update(boardDto, id);
    }

    // localhost:8080/board/delete/1
    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable(value = "id") Long id) {
        System.out.println("DELETE 시동중입니다.");
        boardService.delete(id);
    }





}
