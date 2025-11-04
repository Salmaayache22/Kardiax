package org.example.demo.Service;

import org.springframework.web.multipart.MultipartFile;

public interface PredictService {
    String sendToFastApi(int age,
                         int sex,
                         int height,
                         int weight,
                         int inf1,
                         int inf2,
                         int pacemaker,
                         MultipartFile fileDat,
                         MultipartFile fileHea);
}
