package com.example.demo.controller;

import com.example.demo.dao.ProfileRepository;
import com.example.demo.dto.ProfileDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = "/api/profiles")
public class SearchProfilesController {

    private final ProfileRepository profileRepository;

    @Autowired
    private SearchProfilesController(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    @RequestMapping(value = "/", method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<ProfileDTO>> getMainPage() {
        List<ProfileDTO> profileList = profileRepository.findAll().stream()
                .map(ProfileDTO::from)
                .collect(Collectors.toList());
        return ResponseEntity.ok(profileList);
    }

}
