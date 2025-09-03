package com.trainibit.labs.spring_boot_mysql.service;

import java.util.List;

public interface DataBaseService {
    List<String> listDatabases();
    List<String> listTables(String databaseName);
}