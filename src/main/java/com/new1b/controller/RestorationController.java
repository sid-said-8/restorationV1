package com.new1b.controller;

import com.new1b.entity.Restoration;
import com.new1b.service.RestorationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@RestController
@RequestMapping("/api/v1/restoration")

public class RestorationController {

    private RestorationService restorationService;

    public RestorationController(RestorationService restorationService) {
        this.restorationService = restorationService;
    }

    @GetMapping
    public ResponseEntity<List<Restoration>> getRestoration(){
        List<Restoration> allRestoration = restorationService.getAllRestoration();
        return new ResponseEntity<>(allRestoration, HttpStatus.OK) ;
    }

    @PostMapping
    public ResponseEntity<Restoration>creataRestoration(@RequestBody Restoration restoration){
        Restoration savedRestore = restorationService.createRestoration(restoration);
        return new ResponseEntity<>(savedRestore,HttpStatus.CREATED);
    }

    @DeleteMapping
    public ResponseEntity<String>deleteRestoration(@RequestParam long id){
        restorationService.deleteRestoration(id);
        return new ResponseEntity<>("DELETED",HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Restoration>updateRestoration(@RequestBody Restoration restoration, @PathVariable long id){
        Restoration updatedRes = restorationService.updateRestoration(restoration, id);
        return new ResponseEntity<>(updatedRes,HttpStatus.OK);
    }
}
