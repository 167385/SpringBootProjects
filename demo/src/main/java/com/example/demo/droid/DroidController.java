package com.example.demo.droid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/droid")

public class DroidController {

    List<Packages> pack = new ArrayList<>();

    DroidController()
    {
        pack.addAll(List.of(new Packages(1,"maddy",49,"ma49"),
                            new Packages(3,"madd",53,"ma53")));
    }
    @GetMapping("/")
    public String droidPackages()
    {
        return "hello";
    }


}
