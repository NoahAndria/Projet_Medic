

package com.example.controller;

import java.io.IOException;
import java.util.Map;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.service.QrSyncService;
import com.google.zxing.WriterException;

@RestController
@RequestMapping("/api/qr")
public class QrController {

    private final QrSyncService service;

    public QrController(QrSyncService service) {
        this.service = service;
    }

    @PostMapping("/sync")
    public Map<String, Integer> sync() throws IOException, WriterException {

        return service.sync();
    }
    @PostMapping("/sync/{id}")
    public String sync(@PathVariable Long id) throws IOException, WriterException {
        return service.sync(id);
    }
}
