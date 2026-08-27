package com.rosecart.service;

import com.rosecart.dto.RoseDTO;
import java.util.List;

public interface RoseServiceI {

    RoseDTO addRose(RoseDTO roseDTO);
    RoseDTO updateRose(Long id, RoseDTO roseDTO);
    void deleteRose(Long id);
    RoseDTO viewRose(Long id);
    List<RoseDTO> viewAllRoses();
    List<RoseDTO> searchRoses(String name);
    List<RoseDTO> getRosesByVariety(String variety);
}