package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CPU {
    @Autowired
    private RAM ram;
    @Autowired
    private Storage storage;
    public void start() {
        System.out.println("Cpu started...");
        ram.load();
        storage.mount();
    }
}
