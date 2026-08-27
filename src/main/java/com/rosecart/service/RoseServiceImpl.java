package com.rosecart.service;

import com.rosecart.dto.RoseDTO;
import com.rosecart.entity.Rose;
import com.rosecart.exception.RoseNotFoundException;
import com.rosecart.repository.RoseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class RoseServiceImpl implements RoseServiceI {

    @Autowired
    private RoseRepository roseRepository;

    private RoseDTO toDTO(Rose rose) {
        RoseDTO dto = new RoseDTO();
        dto.setId(rose.getId());
        dto.setName(rose.getName());
        dto.setPrice(rose.getPrice());
        dto.setDescription(rose.getDescription());
        dto.setPhotoUrl(rose.getPhotoUrl());
        dto.setVariety(rose.getVariety());
        dto.setStock(rose.getStock());
        return dto;
    }

    private Rose toEntity(RoseDTO dto) {
        Rose rose = new Rose();
        rose.setName(dto.getName());
        rose.setPrice(dto.getPrice());
        rose.setDescription(dto.getDescription());
        rose.setPhotoUrl(dto.getPhotoUrl());
        rose.setVariety(dto.getVariety());
        rose.setStock(dto.getStock());
        return rose;
    }

    @Override
    public RoseDTO addRose(RoseDTO roseDTO) {
        Rose rose = toEntity(roseDTO);
        return toDTO(roseRepository.save(rose));
    }

    @Override
    public RoseDTO updateRose(Long id, RoseDTO roseDTO) {
        Rose existing = roseRepository.findById(id)
            .orElseThrow(() -> new RoseNotFoundException(id));
        existing.setName(roseDTO.getName());
        existing.setPrice(roseDTO.getPrice());
        existing.setDescription(roseDTO.getDescription());
        existing.setPhotoUrl(roseDTO.getPhotoUrl());
        existing.setVariety(roseDTO.getVariety());
        existing.setStock(roseDTO.getStock());
        return toDTO(roseRepository.save(existing));
    }

    @Override
    public void deleteRose(Long id) {
        if (!roseRepository.existsById(id))
            throw new RoseNotFoundException(id);
        roseRepository.deleteById(id);
    }

    @Override
    public RoseDTO viewRose(Long id) {
        return toDTO(roseRepository.findById(id)
            .orElseThrow(() -> new RoseNotFoundException(id)));
    }

    @Override
    public List<RoseDTO> viewAllRoses() {
        return roseRepository.findAll()
            .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<RoseDTO> searchRoses(String name) {
        return roseRepository.findByNameContainingIgnoreCase(name)
            .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<RoseDTO> getRosesByVariety(String variety) {
        return roseRepository.findByVariety(variety)
            .stream().map(this::toDTO).collect(Collectors.toList());
    }
}