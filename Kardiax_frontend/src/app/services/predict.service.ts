import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class PredictService {
  private apiUrl = 'http://localhost:8080/api/predict';

  constructor(private http: HttpClient) {}

  sendPrediction(data: any, fileDat: File, fileHea: File): Observable<any> {
    const formData: FormData = new FormData();

    Object.keys(data).forEach(key => {
      formData.append(key, data[key]);
    });

    formData.append('fileDat', fileDat);
    formData.append('fileHea', fileHea);

    return this.http.post(this.apiUrl, formData, { responseType: 'text' });
  }
}
