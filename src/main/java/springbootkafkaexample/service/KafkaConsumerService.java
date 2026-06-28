package springbootkafkaexample.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.camunda.zeebe.client.ZeebeClient;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class KafkaConsumerService {

    private final ZeebeClient zeebeClient;
    private final ObjectMapper objectMapper;

    public KafkaConsumerService(ZeebeClient zeebeClient, ObjectMapper objectMapper) {
        this.zeebeClient = zeebeClient;
        this.objectMapper = objectMapper;
    }

    @KafkaListener(topics = "aemo.inbound.service-order-response", groupId = "group_id")
    public void consumeAemoResponse(String message) throws Exception {

        ServiceOrderResponse response =
                objectMapper.readValue(message, ServiceOrderResponse.class);

        Map<String, Object> variables = new HashMap<>();
        variables.put("aemoStatus", response.getStatus());

        if (response.getReason() != null) {
            variables.put("aemoReason", response.getReason());
        }

        zeebeClient
                .newPublishMessageCommand()
                .messageName("AEMO_Response")
                .correlationKey(response.getServiceOrderId())
                .variables(variables)
                .send();
//                .join();

        System.out.println("AEMO response correlated to Camunda for serviceOrderId: "
                + response.getServiceOrderId());
    }
}