package com.gildedrose;

import java.util.ArrayList;
import java.util.List;

class FakeAlertSender implements AlertSender {
    final List<String> sent = new ArrayList<>();

    @Override
    public void send(Item item) {
        sent.add(item.name);
    }
}
