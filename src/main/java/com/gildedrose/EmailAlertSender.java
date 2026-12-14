package com.gildedrose;

class EmailAlertSender implements AlertSender {
    private final EmailSender emailSender = new EmailSender();

    @Override
    public void send(Item item) {
        emailSender.send("allison@gildedrose.inn", "Take it off the shelf", item.name);
    }
}
