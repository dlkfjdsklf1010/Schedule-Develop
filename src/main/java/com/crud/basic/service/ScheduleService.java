package com.crud.basic.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import com.crud.basic.entity.Schedule;
import com.crud.basic.dto.ScheduleCreateResponseDto;
import com.crud.basic.dto.ScheduleCreateRequestDto;
import com.crud.basic.repository.ScheduleRepository;
import org.hibernate.boot.jaxb.internal.stax.LocalXmlResourceResolver;
import org.springframework.stereotype.Service;

@Service
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;

    public ScheduleService(ScheduleRepository scheduleRepository){
        this.scheduleRepository = scheduleRepository;
    }


    //전체 조회
    public ScheduleCreateResponseDto saveSchedule(ScheduleCreateRequestDto requestDto) {
        String newTitle = requestDto.getTitle();
        String newContent = requestDto.getContent();
        String newauthor = requestDto.getAuthor();
        String newpassword = requestDto.getPassword();
        LocalDateTime newcreatedAt = requestDto.getCreatedAt();
        LocalDateTime newupdateAt = requestDto.getUpdateAt();


        Schedule newSchedule = new Schedule(newTitle, newContent, newauthor, newpassword, newcreatedAt, newupdateAt);

        Schedule savedSchedule = scheduleRepository.save(newSchedule);

        String saveTitle = savedSchedule.getTitle();
        String savedContent = savedSchedule.getContent();
        String savedAuthor = savedSchedule.getAuthor();
        String savedPassword = savedSchedule.getPassword();
        LocalDateTime savecreatedAt = savedSchedule.getcreateAt();
        LocalDateTime saveupdatedAt = savedSchedule.getUpdateAt();

        ScheduleCreateResponseDto responseDto = new ScheduleCreateResponseDto(saveTitle, savedContent, savedAuthor, savedPassword, savecreatedAt, saveupdatedAt);

        return responseDto;
    }

    // 전체 조회
    public List<ScheduleCreateResponseDto> findAll(){
        List<Schedule> schedules = scheduleRepository.findAll();
        List<ScheduleCreateResponseDto> responseDtos = new ArrayList<>();

        for(Schedule schedule : schedules) {
            String title = schedule.getTitle();
            String content = schedule.getContent();
            String author = schedule.getAuthor();
            String password = schedule.getPassword();
            LocalDateTime createAt = schedule.getcreateAt();
            LocalDateTime updateAt = schedule.getUpdateAt();

            ScheduleCreateResponseDto responseDto = new ScheduleCreateResponseDto(title, content, author, password, createAt, updateAt);
        }

        return responseDtos;
    }

    // 단건 조회
    public ScheduleCreateResponseDto findById(Long id) {

        Schedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 일정입니다."));

        String title = schedule.getTitle();
        String content = schedule.getContent();
        String author = schedule.getAuthor();
        String password = schedule.getPassword();
        LocalDateTime createAt = schedule.getcreateAt();
        LocalDateTime updateAt = schedule.getUpdateAt();

        ScheduleCreateResponseDto responseDto = new ScheduleCreateResponseDto(title, content, author, password, createAt, updateAt);

        return responseDto;

    }
}
