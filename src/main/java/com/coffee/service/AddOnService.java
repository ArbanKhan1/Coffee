package com.coffee.service;

import com.coffee.Dto.AddOnReq;
import com.coffee.Dto.AddOnRes;
import com.coffee.entity.AddOn;
import com.coffee.repository.AddOnRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AddOnService {

    @Autowired
    private AddOnRepository addOnRepository;


    public AddOnRes addAddOns(AddOnReq addOnReq) {
        AddOn addOn = new AddOn();
        AddOnRes res = new AddOnRes();
        BeanUtils.copyProperties(addOnReq,addOn);
        BeanUtils.copyProperties(addOnRepository.save(addOn),res);
        return res;
    }
}
