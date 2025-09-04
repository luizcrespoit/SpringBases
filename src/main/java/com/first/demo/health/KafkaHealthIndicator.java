package com.first.demo.health;

import com.first.demo.config.KafkaConsumerConfig;
import com.first.demo.config.KafkaProducerConfig;
import com.first.demo.exception.KafkaCallException;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.admin.AdminClient;
import org.apache.kafka.clients.admin.AdminClientConfig;
import org.apache.kafka.clients.admin.ListTopicsOptions;
import org.apache.kafka.clients.admin.ListTopicsResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.actuate.autoconfigure.health.ConditionalOnEnabledHealthIndicator;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

import java.util.Properties;
import java.util.Set;
import java.util.concurrent.ExecutionException;

@Slf4j
@Component("KafkaClient")
@ConditionalOnEnabledHealthIndicator("kafka")
public class KafkaHealthIndicator implements HealthIndicator {


    @Autowired
    KafkaConsumerConfig consumerConfig;

    @Autowired
    KafkaProducerConfig producerConfig;

    @Override
    public Health health() {
        try {
            return checkDownstreamServiceHealth();
        } catch (ExecutionException | InterruptedException e) {
            log.error(e.getMessage(), e);
            Thread.currentThread().interrupt();
            return new Health.Builder().down(e).build();
        }
    }

    private Health checkDownstreamServiceHealth() throws ExecutionException, InterruptedException {
        log.info("Start kafka health check!");
        Properties props = new Properties();
        props.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, consumerConfig.bootstrapServers);
        try (AdminClient client = AdminClient.create(props)) {
            ListTopicsOptions options = new ListTopicsOptions();
            options.timeoutMs(10000);
            options.listInternal(true); // includes internal topics such as __consumer_offsets
            ListTopicsResult topics = client.listTopics(options);
            Set<String> currentTopicList = topics.names().get();
            if (!currentTopicList.contains(consumerConfig.inputTopic)) {
                return new Health.Builder().down(new KafkaCallException("Input Topic not found: " +
                        consumerConfig.inputTopic
                )).build();
            }
            if (!currentTopicList.contains(producerConfig.outputTopic)) {
                return new Health.Builder().down(new KafkaCallException("Output Topic not found: " +
                        producerConfig.outputTopic
                )).build();
            }

        } catch (ExecutionException | InterruptedException e) {
            log.error("Health Kafka", e);
            throw e;
        } catch (Exception e) {
            log.error("Health Kafka", e);
            return new Health.Builder().down(e).build();
        }

        return new Health.Builder().up().build();
    }
}



