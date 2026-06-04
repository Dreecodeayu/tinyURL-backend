package com.tinyURL.tinyURL.service;

import com.tinyURL.tinyURL.dto.RequestDto;
import com.tinyURL.tinyURL.dto.ResponseDto;
import com.tinyURL.tinyURL.entity.tinyURLEntity;
import com.tinyURL.tinyURL.repository.tinyURLrepository;
import com.tinyURL.tinyURL.util.Base62Encode;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class tinyURLservice {

    private final tinyURLrepository urLrepository;

    public tinyURLservice(tinyURLrepository urLrepository) {
        this.urLrepository = urLrepository;
    }

    public ResponseDto getShortCode(RequestDto requestDto){
        tinyURLEntity urLEntity =  new tinyURLEntity();
        urLEntity.setLongURL(requestDto.getOrigURL());
        urLEntity.setCreated_at(LocalDateTime.now());

        tinyURLEntity savedEntity = urLrepository.save(urLEntity);
        Long database_Id = savedEntity.getId();
        String shortCode = Base62Encode.encode(database_Id);
        savedEntity.setShortCode(shortCode);
        urLrepository.save(savedEntity);

        String finalShortUrl = "https://tinyurl.com/" + shortCode;
        return new ResponseDto(finalShortUrl);
    }
    public tinyURLEntity getOriginalUrl(String shortCode){
        return urLrepository.findByShortCode(shortCode).orElse(null);
    }

    public List<tinyURLEntity>getAll(){
        return urLrepository.findAll();
    }

    public Optional<tinyURLEntity>getById(Long id){
        return urLrepository.findById(id);
    }

    public void deleteById(Long id){
        urLrepository.deleteById(id);
    }

}
