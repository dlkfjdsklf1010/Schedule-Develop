package com.crud.basic.controller;

import java.util.List;
import com.crud.basic.dto.ScheduleCreateRequestDto;
import com.crud.basic.dto.ScheduleCreateResponseDto;
import com.crud.basic.repository.ScheduleRepository;
import com.crud.basic.service.ScheduleService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/schedules")
public class ScheduleController {
    //속성
    private final ScheduleService scheduleService;

    //생성자
    public ScheduleController(ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    //기능
    //생성
    @PostMapping
    public ScheduleCreateResponseDto createScheduleAPI(@RequestBody ScheduleCreateRequestDto requestDto) {
        System.out.println("ScheduleController.createScheduleAPI()");

        ScheduleCreateResponseDto responseDto = scheduleService.saveSchedule(requestDto);

        return responseDto;

    }

    //전체 조회
    @GetMapping
    public List<ScheduleCreateResponseDto> getAllScheduleAPI() {
        System.out.println("ScheduleController.getAllScheduleAPI()");

       List<ScheduleCreateResponseDto> responseDto = scheduleService.findAll();
        return responseDto;

    }

    // 단건 조회
    @GetMapping("/{id}")
    public ScheduleCreateResponseDto getScheduleAPI(@PathVariable Long id) {
        System.out.println("ScheduleController.getScheduleAPI()");

        ScheduleCreateResponseDto responseDto = scheduleService.findById(id);

        return responseDto;

    }
}
