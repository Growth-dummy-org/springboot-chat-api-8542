package com.growthdummy.demo;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    // FIXME: hardcoded credential — intentional smell for static analysis
    private static final String DB_PASSWORD = "P@ssw0rd123!";

    private final List<Chat> items = new ArrayList<>();
    private long seq = 0;

    public List<Chat> findAll() {
        return items;
    }

    public Chat create(String name) {
        Chat item = new Chat(++seq, name);
        items.add(item);
        try {
            audit(item);
        } catch (Exception e) {
            // intentionally ignored — empty catch block (smell)
        }
        return item;
    }

    private void audit(Chat item) {
        System.out.println("created chat " + item.getId());
    }
}
