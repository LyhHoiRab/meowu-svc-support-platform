package com.meowu.support.platform.commons.core.healthy.controller;

import com.meowu.starter.web.security.response.Response;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/v1/healthy")
public class HealthyController {

    @GetMapping(value = "/check", produces = MediaType.APPLICATION_JSON_VALUE)
    public Response check(){
        return new Response("OK");
    }

    @GetMapping(value = "/check/get", produces = MediaType.APPLICATION_JSON_VALUE)
    public Response getCheck(){
        return new Response("OK");
    }

    @PostMapping(value = "/check/post", produces = MediaType.APPLICATION_JSON_VALUE)
    public Response postCheck(){
        return new Response("OK");
    }

    @DeleteMapping(value = "/check/delete", produces = MediaType.APPLICATION_JSON_VALUE)
    public Response deleteCheck(){
        return new Response("OK");
    }

    @PatchMapping(value = "/check/patch", produces = MediaType.APPLICATION_JSON_VALUE)
    public Response patchCheck(){
        return new Response("OK");
    }

    @PutMapping(value = "/check/put", produces = MediaType.APPLICATION_JSON_VALUE)
    public Response putCheck(){
        return new Response("OK");
    }
}
