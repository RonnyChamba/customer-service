package com.serviciosrchamba.ec.customerservice.infrastructure.consumer;


import com.serviciosrchamba.ec.customerservice.infrastructure.client.dto.TransactionEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class TransactionConsumer {

    private static final Logger LOGGER = LogManager.getLogger(TransactionConsumer.class);

    @KafkaListener(topics = "transaction-events", groupId = "customer-group")
    public void consumeTransaction(TransactionEvent event) {
        LOGGER.info("********** NOTIFICATION SYSTEM **********");
        LOGGER.info("Sending SMS/Email to Customer ID: {}", event.getClientId());
        LOGGER.info("Transaction details: Account {} | Type: {} | Amount: ${}",
                event.getAccountNumber(), event.getMovementType(), event.getAmount());
        LOGGER.info("New available balance: ${}", event.getCurrentBalance());
        LOGGER.info("*****************************************");
    }
}
