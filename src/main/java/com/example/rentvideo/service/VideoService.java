
package com.example.rentvideo.service;
import com.example.rentvideo.entity.Video;
import com.example.rentvideo.repository.VideoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class VideoService {

private final VideoRepository repo;

public List<Video> getAll(){
return repo.findAll();
}

public Video create(Video v){
return repo.save(v);
}

public void delete(Long id){
repo.deleteById(id);
}

}
