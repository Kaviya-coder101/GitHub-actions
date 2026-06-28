package springbootkafkaexample.workers;

import io.camunda.client.api.response.ActivatedJob;
import io.camunda.client.annotation.JobWorker;
import org.springframework.stereotype.Component;
import springbootkafkaexample.service.KafkaProducerService;

@Component
public class PublishToKafkaWorker {

    private final KafkaProducerService kafkaProducerService;

    public PublishToKafkaWorker(KafkaProducerService kafkaProducerService) {
        this.kafkaProducerService = kafkaProducerService;
    }

    @JobWorker(type = "publish-service-order")
    public void handleJob(ActivatedJob job) {

        String serviceOrderId = (String) job.getVariablesAsMap().get("serviceOrderId");
        String message = job.getVariables();

        kafkaProducerService.sendMessage(serviceOrderId, message);
    }
}