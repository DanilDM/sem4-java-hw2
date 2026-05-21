package org.example;

import org.example.service.ClientService;

public class Main {
    public static void main(String[] args) {
        ClientService service = new ClientService();

        long id = service.create("John");

        System.out.println(service.getById(id));

        service.setName(id, "Mike");

        System.out.println(service.listAll());

        service.deleteById(id);
    }
}