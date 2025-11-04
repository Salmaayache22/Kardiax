package org.example.demo.Service.impl;

import org.example.demo.Service.PredictService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.http.MediaType;
import reactor.core.publisher.Mono;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

@Service
@RequiredArgsConstructor
public class PredictServiceImpl implements PredictService {

    private final WebClient webClient = WebClient.builder()
            .baseUrl("http://127.0.0.1:8000") // ton FastAPI
            .build();

    @Override
    public String sendToFastApi(int age, int sex, int height, int weight,
                                int inf1, int inf2, int pacemaker,
                                MultipartFile fileDat, MultipartFile fileHea) {

        try {
            String clinicalData = String.format(
                    "{\"age\":%d,\"sex\":%d,\"height\":%d,\"weight\":%d,\"infarction_stadium1\":%d,\"infarction_stadium2\":%d,\"pacemaker\":%d}",
                    age, sex, height, weight, inf1, inf2, pacemaker
            );

            MultiValueMap<String, Object> formData = new LinkedMultiValueMap<>();
            formData.add("clinical_data", clinicalData);
            formData.add("file_dat", fileDat.getResource());
            formData.add("file_hea", fileHea.getResource());

            return webClient.post()
                    .uri("/api/predict")
                    .contentType(MediaType.MULTIPART_FORM_DATA)
                    .body(Mono.just(formData), MultiValueMap.class)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

        } catch (Exception e) {
            return "Erreur FastAPI: " + e.getMessage();
        }
    }
}
