export type CrudFieldType = 'text' | 'number' | 'email' | 'date' | 'time' | 'boolean' | 'select' | 'multiselect';

export interface CrudFieldOption {
  label: string;
  value: any;
}

export interface CrudActionsConfig {
  add?: boolean;          // add button shown
  edit?: boolean;         // edit button shown
  delete?: boolean; // delete button shown
  export?: boolean; // export button shown
  navigate?: boolean; // custom navigate button (e.g. "Stavke")
  navigateLabel?: string; // tooltip label for navigate button
}

export interface CrudFieldConfig {
  key: string;                          // column key / form control name
  label: string;                        // label on form and table header
  type: CrudFieldType;                  // type of field
  visible?: boolean;
  required?: boolean;
  readOnly?: boolean;
  defaultValue?: any;
  placeholder?: string;
  options?: CrudFieldOption[];
  validationMessage?: string;           // custom message for tooltip
  min?: number | string;        // number: min value, string: date ('YYYY-MM-DD')
  max?: number | string;
  pattern?: string;             // regex string za email, custom pattern
  requiredMessage?: string;
  minMessage?: string;
  maxMessage?: string;
  patternMessage?: string;
  generalErrorMessage?: string;
}
