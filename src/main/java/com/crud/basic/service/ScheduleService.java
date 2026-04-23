package com.crud.basic.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.crud.basic.dto.ScheduleGetResponseDto;
import com.crud.basic.dto.ScheduleUpdateResponseDto;
import com.crud.basic.entity.Schedule;
import com.crud.basic.dto.ScheduleCreateResponseDto;
import com.crud.basic.dto.ScheduleCreateRequestDto;
import com.crud.basic.repository.ScheduleRepository;
import org.hibernate.sql.Update;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;

    public ScheduleService(ScheduleRepository scheduleRepository){
        this.scheduleRepository = scheduleRepository;
    }


    // 생성
    @Transactional
    public ScheduleCreateResponseDto saveSchedule(ScheduleCreateRequestDto requestDto) {

        // 요청 데이터 값 꺼내기
        String newTitle = requestDto.getTitle();
        String newContent = requestDto.getContent();
        String newauthor = requestDto.getAuthor();
        String newpassword = requestDto.getPassword();
        LocalDateTime newcreatedAt = requestDto.getCreatedAt();
        LocalDateTime neweupdatedAt = requestDto.getUpdatedAt();

        // Entity 객체 생성
        Schedule newSchedule = new Schedule(newTitle, newContent, newauthor, newpassword, newcreatedAt, neweupdatedAt);

        // DB에 저장
        Schedule savedSchedule = scheduleRepository.save(newSchedule);

        // 저장된 데이터 값 꺼내기
        String saveTitle = savedSchedule.getTitle();
        String savedContent = savedSchedule.getContent();
        String savedAuthor = savedSchedule.getAuthor();
        String savedPassword = savedSchedule.getPassword();
        LocalDateTime savecreatedAt = savedSchedule.getCreatedAt();
        LocalDateTime saveupdatedAt = savedSchedule.getUpdatedAt();

        // 응답 DTO 생성
        ScheduleCreateResponseDto responseDto = new ScheduleCreateResponseDto(saveTitle, savedContent, savedAuthor, savedPassword, savecreatedAt, saveupdatedAt);

        return responseDto;
    }


    // 전체 조회
    @Transactional(readOnly = true)
    public List<ScheduleGetResponseDto> findAll(){

        // DB에서 전체 데이터 조회
        List<Schedule> schedules = scheduleRepository.findAll();

        // Entity → DTO 변환 (stream 사용)
        List<ScheduleGetResponseDto> responseDtos = schedules.stream()
                .map(schedule -> {
                    String title = schedule.getTitle();
                    String content = schedule.getContent();
                    String author = schedule.getAuthor();
                    String password = schedule.getPassword();
                    LocalDateTime createdAt = schedule.getCreatedAt();
                    LocalDateTime updatedAt = schedule.getUpdatedAt();

                    return new ScheduleGetResponseDto(
                            title, content, author, password, createdAt, updatedAt);
                }).toList();

        return responseDtos;
    }


    // 단건 조회
    @Transactional(readOnly = true)
    public ScheduleGetResponseDto findById(Long id) {

        // id로 데이터 조회
        Schedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 일정입니다."));

        // 데이터 값 꺼내기
        String title = schedule.getTitle();
        String content = schedule.getContent();
        String author = schedule.getAuthor();
        String password = schedule.getPassword();
        LocalDateTime createdAt = schedule.getCreatedAt();
        LocalDateTime updatedAt = schedule.getUpdatedAt();

        // 응답 DTO 생성
        ScheduleGetResponseDto responseDto = new ScheduleGetResponseDto(title, content, author, password, createdAt, updatedAt);

        return responseDto;
    }


    // 수정
    @Transactional
    public ScheduleUpdateResponseDto updateSchedule(Long id, ScheduleUpdateResponseDto requestDto) {

        // 받아온 아이디로 스케쥴 검색하기
        Schedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 일정입니다."));

        // 기존 데이터 값 꺼내기
        String title = schedule.getTitle();
        String content = schedule.getContent();
        String author = schedule.getAuthor();
        String password = schedule.getPassword();
        LocalDateTime createdAt = schedule.getCreatedAt();
        LocalDateTime updatedAt = schedule.getUpdatedAt();

        // 응답 DTO 생성
        ScheduleUpdateResponseDto responseDto = new ScheduleUpdateResponseDto(title, content, author, password, createdAt, updatedAt);

        return responseDto;
    }


    // 삭제
    @Transactional
    public void deleteSchedule(Long id) {

        // id로 삭제할 데이터 조회
        Schedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 일정입니다"));

        // DB에서 데이터 삭제
        scheduleRepository.delete(schedule);
    }
}
