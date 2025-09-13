package com.emulator.zaglushka;

import com.emulator.zaglushka.delayOfEmulator.Delay;
import com.google.gson.Gson;
import jakarta.annotation.PreDestroy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;


import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


@Component
public class KafkaConsumer {

    //private ExecutorService asyncProcessor = Executors.newFixedThreadPool(10);
    private MessageRepository messageRepository;
    private DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");
    private Logger logger = LoggerFactory.getLogger(KafkaConsumer.class);
    private Delay delay;

    public KafkaConsumer(MessageRepository messageRepository, Delay delay) {
        this.messageRepository = messageRepository;
        this.delay = delay;
    }

    @KafkaListener(topics = "number1", id = "my-consumer")
    public void listen(String jsonString) {
        LocalDateTime timeMessageToKafka = LocalDateTime.now();

        ZoneId zoneId = ZoneId.of("Europe/Samara");
        ZonedDateTime zonedDateTime = timeMessageToKafka.atZone(zoneId);
        Instant instantTimetoKafkaFromZone = zonedDateTime.toInstant();


        String timeMessageToKafkaString = timeMessageToKafka.format(formatter);
        logger.info("{} - [Read from Kafka] {}", timeMessageToKafkaString, jsonString);

        Gson gson = new Gson();
        Message message = gson.fromJson(jsonString, Message.class);

        message.setTimeRq(instantTimetoKafkaFromZone.getEpochSecond());

        //delay
        long currentDelay = delay.getDelay();
        logger.info("Сейчас delay = " + currentDelay);

        if (currentDelay >=0) {
            try {
                Thread.sleep(currentDelay);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
            messageRepository.save(message);
            String timeToSavetoDB = LocalDateTime.now().format(formatter);
            logger.info("{} - [Write to DB] {}", timeToSavetoDB, message);


        //asyncProcessor.submit(() -> processMessageAsync(message, currentDelay));
    }

    private void processMessageAsync(Message message, long currentDelay) {
        try {
            if (currentDelay >= 0) {
                Thread.sleep(currentDelay);
            }
            messageRepository.save(message);
            String timeToSavetoDB = LocalDateTime.now().format(formatter);
            logger.info("{} - [Write to DB] {}", timeToSavetoDB, message);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logger.error("Задержка преравана", e);
        } catch (Exception e) {
            logger.error("Ошибка сохранения сообщения", e);
        }
    }
//    @PreDestroy
//    public void shutdown() {
//        asyncProcessor.shutdown();
//    }
}


//        if (currentDelay >=0) {
//            try {
//                Thread.sleep(currentDelay);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//        }
//            messageRepository.save(message);
//            String timeToSavetoDB = LocalDateTime.now().format(formatter);
//            logger.info("{} - [Write to DB] {}", timeToSavetoDB, message);