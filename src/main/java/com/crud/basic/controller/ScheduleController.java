package com.crud.basic.controller;

import java.util.List;
import com.crud.basic.dto.ScheduleCreateRequestDto;
import com.crud.basic.dto.ScheduleCreateResponseDto;
import com.crud.basic.dto.ScheduleGetResponseDto;
import com.crud.basic.dto.ScheduleUpdateResponseDto;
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
    public List<ScheduleGetResponseDto> getAllScheduleAPI() {
        System.out.println("ScheduleController.getAllScheduleAPI()");

       List<ScheduleGetResponseDto> responseDto = scheduleService.findAll();
        return responseDto;

    }

    // 단건 조회
    @GetMapping("/{id}")
    public ScheduleGetResponseDto getScheduleAPI(@PathVariable Long id) {
        System.out.println("ScheduleController.getScheduleAPI()");

        ScheduleGetResponseDto responseDto = scheduleService.findById(id);

        return responseDto;

    }

    @PatchMapping("/{id}")
    public ScheduleUpdateResponseDto updateScheduleAPI(@PathVariable Long id,
                                                       @RequestBody ScheduleUpdateResponseDto requestDto) {
        System.out.println("ScheduleController.updateScheduleAPI()");

        ScheduleUpdateResponseDto responseDto = scheduleService.updateSchedule(id, requestDto);

        return responseDto;
    }

    @DeleteMapping("/{id}")
    public void deleteScheduleAPI(@PathVariable Long id) {
        System.out.println("ScheduleController.deleteScheduleAPI()");

        scheduleService.deleteSchedule(id);

    }
}
