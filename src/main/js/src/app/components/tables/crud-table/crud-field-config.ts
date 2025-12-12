export type CrudFieldType = 'text' | 'number' | 'email' | 'date' | 'boolean' | 'select';

export interface CrudFieldOption {
  label: string;
  value: any;
}

// crud-actions-config.ts (opcionalno, ili stavi direktno u crud-table.component.ts)
export interface CrudActionsConfig {
  add?: boolean;          // prikaz Add dugmeta
  edit?: boolean;         // prikaz Edit dugmeta u redu
  delete?: boolean; // prikaz Delete dugmeta
  export?: boolean; // prikaz export dugmeta
}

export interface CrudFieldConfig {
  key: string;                          // npr. 'firstName'
  label: string;                        // label u formi
  type: CrudFieldType;                  // tip polja
  visible?: boolean;                    // da li da se prikazuje (default: true)
  required?: boolean;                   // da li je obavezno
  readOnly?: boolean;                   // da li je readonly
  placeholder?: string;                 // placeholder tekst
  options?: CrudFieldOption[];          // za select
  validationMessage?: string;           // custom poruka za tooltip + ispod polja
    // jednostavna validacija
  min?: number | string;        // number: min value, string: date (ISO ili 'YYYY-MM-DD')
  max?: number | string;
  pattern?: string;             // regex string za email itd.
  // poruke za validaciju
  requiredMessage?: string;
  minMessage?: string;
  maxMessage?: string;
  patternMessage?: string;
  // custom error tooltip default
  generalErrorMessage?: string;
}
