
package com.example.rentvideo.controller;

import com.example.rentvideo.entity.Video;
import com.example.rentvideo.service.VideoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/videos")
@RequiredArgsConstructor
public class VideoController {

private final VideoService videoService;

@GetMapping
public List<Video> getVideos(){
return videoService.getAll();
}

@PostMapping
public Video create(@RequestBody Video v){
return videoService.create(v);
}

}
