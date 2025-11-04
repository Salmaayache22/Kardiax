import { Component } from '@angular/core';
import { PredictService } from '../../services/predict.service';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-form',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './form.component.html',
  styleUrls: ['./form.component.scss']
})
export class FormComponent {
  age!: number;
  sex!: number;
  height!: number;
  weight!: number;
  infarction_stadium1!: number;
  infarction_stadium2!: number;
  pacemaker!: number;

  fileDat!: File;
  fileHea!: File;

  result: string | null = null;

  constructor(private predictService: PredictService) {}

  onFileDatSelected(event: any) {
    this.fileDat = event.target.files[0];
  }

  onFileHeaSelected(event: any) {
    this.fileHea = event.target.files[0];
  }

  onSubmit() {
  console.log("✅ onSubmit déclenché !");

  const data = {
    age: this.age,
    sex: this.sex,
    height: this.height,
    weight: this.weight,
    infarction_stadium1: this.infarction_stadium1,
    infarction_stadium2: this.infarction_stadium2,
    pacemaker: this.pacemaker,
  };

 this.predictService.sendPrediction(data, this.fileDat, this.fileHea)
  .subscribe({
    next: (res: any) => {
      console.log("Réponse brute backend :", res);

      // ⚡ Corrige : parser si c'est une string
      if (typeof res === 'string') {
        try {
          res = JSON.parse(res);
        } catch (e) {
          console.error("Erreur de parsing JSON :", e);
        }
      }

      const diagnostics: string[] = res?.diagnostic_probable || [];
      console.log("Diagnostics extraits :", diagnostics);

      if (diagnostics.includes("Normal")) {
        Swal.fire({
          icon: 'success',
          title: 'Diagnostic',
          text: 'Normal'
        });
      } else if (diagnostics.length > 0) {
        Swal.fire({
          icon: 'warning',
          title: 'Diagnostic',
          text: diagnostics.join(', ')
        });
      } else {
        Swal.fire({
          icon: 'warning',
          title: 'Diagnostic',
          text: 'Aucun diagnostic clair reçu'
        });
      }
    },
    error: (err: any) => {
      console.error("Erreur Angular :", err);
      Swal.fire({
        icon: 'error',
        title: 'Erreur',
        text: err.message || 'Un problème est survenu'
      });
    }
  });


}

}
