package com.gretchen.goldappleparser.controller;

import com.gretchen.goldappleparser.service.GoldAppleParserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/requests")
public class GoldAppleController {

    private final GoldAppleParserService parserService;

    @GetMapping(path = "/item")
    public void getItem() throws IOException {
        parserService.parseItems();
    }

}
