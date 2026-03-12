package com.klef.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.service.TransportService;

@RestController
@RequestMapping("/transport")
public class TransportController {

    @Autowired
    private TransportService transportService;

    @PostMapping("/add")
    public Transport addTransport(@RequestBody Transport transport) {
        return transportService.addTransport(transport);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteTransport(@PathVariable int id) {
        transportService.deleteTransport(id);
        return "Transport Deleted Successfully";
    }
}