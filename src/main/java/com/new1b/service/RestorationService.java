package com.new1b.service;


import com.new1b.entity.Restoration;
import com.new1b.repository.RestorationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestorationService {

    private RestorationRepository restorationRepository;

    public RestorationService(RestorationRepository restorationRepository) {
        this.restorationRepository = restorationRepository;
    }

    public List<Restoration> getAllRestoration() {
        List<Restoration> allRestoration = restorationRepository.findAll();
        return allRestoration;
    }

    public Restoration createRestoration(Restoration restoration) {
        Restoration savedRestore = restorationRepository.save(restoration);
        return savedRestore;

    }

    public void deleteRestoration(long id) {
        restorationRepository.deleteById(id);
    }

    public Restoration updateRestoration(Restoration restoration, long id) {
        Restoration r = restorationRepository.findById(id).get();
        r.setName(restoration.getName());
        r.setEmail(restoration.getEmail());
        r.setMobile(restoration.getMobile());
        Restoration updatedRestoration = restorationRepository.save(r);
        return updatedRestoration;


    }
}
