package com.emulator.zaglushka;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "messages")
public class Message {
    @Id
    @Column(name = "msg_uuid")
    private String msg_uuid;

    @Column(name = "head")
    private boolean head;

    @Column(name = "timeRq")
    private long timeRq;


    public String getMsg_uuid() {
        return msg_uuid;
    }

    public void setMsg_uuid(String msg_uuid) {
        this.msg_uuid = msg_uuid;
    }

    public boolean isHead() {
        return head;
    }

    public void setHead(boolean head) {
        this.head = head;
    }

    public long getTimeRq() {
        return timeRq;
    }

    public void setTimeRq(long timeRq) {
        this.timeRq = timeRq;
    }

    @Override
    public String toString() {
        return "{" +
                "\"msg_uuid\": " + '"' + msg_uuid + '"' +
                ", \"head\": " + head +
                ", \"timeRq\": " + '"' + timeRq + '"' +
                '}';
    }
}
