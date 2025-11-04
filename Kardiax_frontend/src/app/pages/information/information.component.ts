import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-information',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './information.component.html',
  styleUrls: ['./information.component.scss']
})
export class InformationComponent {
  appName = 'Kardiax';

  steps = [
    'Remplir vos informations cliniques (âge, sexe, taille, poids, etc.)',
    'Importer vos fichiers ECG (.dat et .hea)',
    'Cliquer sur Predict pour lancer l’analyse',
  ];

  diagnostics = [
    {
      code: 'MI',
      name: 'Infarctus du myocarde',
      description: 'Crise cardiaque due à une obstruction d’une artère, provoquant une lésion du muscle cardiaque.',
      icon: '⚠️'
    },
    {
      code: 'STTC',
      name: 'Trouble de la repolarisation',
      description: 'Perturbation électrique du cœur visible sur l’ECG, liée à un problème de récupération après chaque battement.',
      icon: '⚠️'
    },
    {
      code: 'CD',
      name: 'Dilatation des cavités cardiaques',
      description: 'Augmentation anormale de la taille des oreillettes ou ventricules, signe d’un cœur fatigué ou malade.',
      icon: '⚠️'
    },
    {
      code: 'HYP',
      name: 'Hypertrophie',
      description: 'Épaississement du muscle cardiaque, souvent dû à l’hypertension ou à une surcharge de travail du cœur.',
      icon: '⚠️'
    }
  ];
}
