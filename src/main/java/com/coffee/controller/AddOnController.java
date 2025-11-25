package com.coffee.controller;

import com.coffee.Dto.AddOnReq;
import com.coffee.Dto.AddOnRes;
import com.coffee.service.AddOnService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/addon")
public class AddOnController {

    @Autowired
    private AddOnService addOnService;

    @PostMapping
    private AddOnRes addAddOn(@RequestBody AddOnReq addOnReq) {
        return addOnService.addAddOns(addOnReq);
    }
}
