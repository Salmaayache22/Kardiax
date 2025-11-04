package org.example.demo.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.example.demo.Service.PredictService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/predict")
@RequiredArgsConstructor
public class PredictController {

    private final PredictService predictService;
    @CrossOrigin(origins = "http://localhost:4200")
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Operation(summary = "Envoyer métadonnées + fichiers ECG pour prédiction")
    public ResponseEntity<String> predict(
            @RequestParam("age") int age,
            @RequestParam("sex") int sex,
            @RequestParam("height") int height,
            @RequestParam("weight") int weight,
            @RequestParam("infarction_stadium1") int inf1,
            @RequestParam("infarction_stadium2") int inf2,
            @RequestParam("pacemaker") int pacemaker,

            @Parameter(description = "Fichier ECG .dat", schema = @Schema(type = "string", format = "binary"))
            @RequestParam("fileDat") MultipartFile fileDat,

            @Parameter(description = "Fichier ECG .hea", schema = @Schema(type = "string", format = "binary"))
            @RequestParam("fileHea") MultipartFile fileHea
    ) {
        log.info("✅ Requête reçue sur /api/predict avec age={}, sex={}, height={}, weight={}, pacemaker={}, fileDat={}, fileHea={}",
                age, sex, height, weight, pacemaker, fileDat, fileHea);
        String result=predictService.sendToFastApi(age, sex, height, weight, inf1, inf2, pacemaker, fileDat, fileHea);
        log.info("Résultat envoyé par Fastapi: {}", result );
        return ResponseEntity.ok(result);
    }
}
