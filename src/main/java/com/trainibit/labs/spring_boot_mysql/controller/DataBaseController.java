package com.trainibit.labs.spring_boot_mysql.controller;

import com.trainibit.labs.spring_boot_mysql.service.DataBaseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/")

public class DataBaseController {
    private static final Logger logger = LoggerFactory.getLogger(DataBaseController.class);

    @Autowired
    private DataBaseService dataBaseService;

    @GetMapping("/databases")
    public List<String> listDatabases() {
        logger.info("listDatabases()");
        return dataBaseService.listDatabases();
    }

    @GetMapping("/databases/{dbName}/tables")
    public List<String> listTables(@PathVariable String dbName) {
        logger.info("listTables({})", dbName);
        return dataBaseService.listTables(dbName);
    }
}
