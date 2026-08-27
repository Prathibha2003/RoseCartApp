package com.rosecart.controller;

import com.rosecart.dto.*;
import com.rosecart.service.RoseServiceI;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/roses")
public class RoseController {

    @Autowired private RoseServiceI roseService;

    @PostMapping("/add")
    public ApiResponseDTO addRose(@RequestBody RoseDTO roseDTO) {
        return ApiResponseDTO.success("Rose added!", roseService.addRose(roseDTO));
    }

    @PutMapping("/update/{id}")
    public ApiResponseDTO updateRose(@PathVariable Long id, @RequestBody RoseDTO roseDTO) {
        return ApiResponseDTO.success("Rose updated!", roseService.updateRose(id, roseDTO));
    }

    @DeleteMapping("/delete/{id}")
    public ApiResponseDTO deleteRose(@PathVariable Long id) {
        roseService.deleteRose(id);
        return ApiResponseDTO.success("Rose deleted!", null);
    }

    @GetMapping("/view/{id}")
    public ApiResponseDTO viewRose(@PathVariable Long id) {
        return ApiResponseDTO.success("Rose found!", roseService.viewRose(id));
    }

    @GetMapping("/all")
    public ApiResponseDTO viewAllRoses() {
        return ApiResponseDTO.success("All roses!", roseService.viewAllRoses());
    }

    @GetMapping("/search")
    public ApiResponseDTO searchRoses(@RequestParam String name) {
        return ApiResponseDTO.success("Search results!", roseService.searchRoses(name));
    }

    @GetMapping("/variety/{variety}")
    public ApiResponseDTO byVariety(@PathVariable String variety) {
        return ApiResponseDTO.success("Roses by variety!", roseService.getRosesByVariety(variety));
    }
}