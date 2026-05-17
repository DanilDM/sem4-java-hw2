package org.example;

import org.example.service.DatabaseQueryService;

public class Main {
    public static void main(String[] args) {

        DatabaseQueryService service = new DatabaseQueryService();

        System.out.println(service.findMaxProjectsClient());
        System.out.println(service.findMaxSalaryWorker());
        System.out.println(service.findProjectPriceById(1));
    }
}