import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { AbstractControl, FormArray, FormBuilder, FormGroup, ReactiveFormsModule, ValidationErrors, Validators } from '@angular/forms';
import {
  AlertComponent,
  ButtonDirective,
  CardBodyComponent,
  CardComponent,
  CardHeaderComponent,
  FormCheckComponent,
  FormCheckInputDirective,
  FormCheckLabelDirective,
  FormControlDirective,
  FormDirective,
  FormSelectDirective
} from '@coreui/angular';
import { NgSelectModule } from '@ng-select/ng-select';
import { AtlService } from './atl.service';
import { AtlPrefillData, AtlPrefillService } from './atl-prefill.service';
import {
  AtlOptionsResponse,
  AtlPayload,
  AirportOption,
  FlightTypeOption,
  EngineOption,
  AtaChapterOption,
  ComponentOption,
  MelReferenceOption
} from './atl.model';

@Component({
  selector: 'app-atl-form',
  standalone: true,
  templateUrl: './atl-form.component.html',
  styleUrls: ['./atl-form.component.scss'],
  imports: [
    CommonModule,
    ReactiveFormsModule,
    CardComponent,
    CardHeaderComponent,
    CardBodyComponent,
    FormDirective,
    FormControlDirective,
    FormCheckComponent,
    FormCheckInputDirective,
    FormCheckLabelDirective,
    ButtonDirective,
    AlertComponent,
    FormSelectDirective,
    NgSelectModule
  ]
})
export class AtlFormComponent implements OnInit {
  private fb = inject(FormBuilder);
  private atlService = inject(AtlService);
  private atlPrefillService = inject(AtlPrefillService);
  private prefillData: AtlPrefillData | null = null;

  atlForm!: FormGroup;
  airports: AirportOption[] = [];
  flightTypes: FlightTypeOption[] = [];
  engines: EngineOption[] = [];
  ataChapters: AtaChapterOption[] = [];
  components: ComponentOption[] = [];
  melReferences: MelReferenceOption[] = [];
  nextAtlNumber = "";
  dateLabel = 'Flight date';
  airportSearch = (term: string, item: AirportOption): boolean => {
    if (!term) {
      return true;
    }
    const value = term.toLowerCase();
    return `${item.code} ${item.name}`.toLowerCase().includes(value);
  };
  componentSearch = (term: string, item: ComponentOption): boolean => {
    if (!term) {
      return true;
    }
    const value = term.toLowerCase();
    return `${item.code} ${item.serialNumber} ${item.name} ${item.partNumber}`.toLowerCase().includes(value);
  };
  melReferenceSearch = (term: string, item: MelReferenceOption): boolean => {
    if (!term) {
      return true;
    }
    const value = term.toLowerCase();
    return `${item.reference} ${item.category}`.toLowerCase().includes(value);
  };

  saving = false;
  loadError = '';
  statusMessage = '';
  statusType: 'success' | 'danger' | '' = '';
  atlDocumentName = '';

  ngOnInit(): void {
    this.buildForm();
    this.applyPrefill();
    this.loadOptions();
    this.registerCalculations();
  }

  buildForm(): void {
    this.atlForm = this.fb.group({
      maintenanceEntry: [false],
      atlNumber: ['000001', Validators.required],
      flightNumber: ['', Validators.required],
      flightDate: ['', Validators.required],
      atlDocument: [null],
      departure: ['', Validators.required],
      arrival: ['', Validators.required],
      startEngine: ['', Validators.required],
      stopEngine: ['', Validators.required],
      blockTime: ['', Validators.required],
      takeOff: ['', Validators.required],
      land: ['', Validators.required],
      flightTime: ['', Validators.required],
      loadCargoKg: [0],
      loadPassengers: [0],
      addFuelKg: [0],
      fuelTakeOff: [null, Validators.required],
      fuelLand: [null, Validators.required],
      flightType: ['', Validators.required],
      note: [''],
      includeCrew: [false],
      crew: this.fb.group({
        captain: [''],
        pilot: [''],
        observer: [''],
        other: ['']
      }),
      includeDeIcing: [false],
      deIcing: this.fb.group({
        fluidType: [{ value: '', disabled: true }, Validators.required],
        startTime: [{ value: '', disabled: true }, Validators.required],
        endTime: [{ value: '', disabled: true }, Validators.required]
      }),
      includeOilService: [false],
      oilService: this.fb.group({
        hydraulicOilAddedQt: [{ value: 0, disabled: true }, [Validators.min(0)]],
        engineOilSelection: this.fb.group({
          engineId: [''],
          quantity: [{ value: 0, disabled: true }]
        }),
        engineOil: this.fb.array([])
      }),
      includeDefect: [false],
      defect: this.fb.group({
        ataChapter: [''],
        defectNotes: ['', Validators.required],
        discrepancyNotes: [''],
        correctiveAction: this.fb.group({
          notes: [''],
          reference: [''],
          componentOn: [''],
          componentOff: ['']
        })
      }),
      includeMel: [false],
      mel: this.fb.group({
        referenceId: [{ value: '', disabled: true }, Validators.required],
        reference: [{ value: '', disabled: true }, Validators.required],
        category: [{ value: '', disabled: true }],
        catCy: [{ value: null, disabled: true }, [Validators.min(0)]],
        catTime: [{ value: '', disabled: true }, [Validators.pattern(/^\d{1,3}:[0-5]\d$/)]],
        catDays: [{ value: null, disabled: true }, [Validators.min(0)]],
        dueDate: [''],
      }, { validators: this.requireMelCategoryAEntry }),
      includeCdl: [false],
      cdl: this.fb.group({
        note: [{ value: '', disabled: true }],
        cy: [{ value: null, disabled: true }, [Validators.min(0)]],
        time: [{ value: '', disabled: true }, [Validators.pattern(/^\d{1,3}:[0-5]\d$/)]],
        days: [{ value: null, disabled: true }, [Validators.min(0)]]
      }, { validators: this.requireDurationEntry }),
      includeSrm: [false],
      srm: this.fb.group({
        note: [{ value: '', disabled: true }],
        cy: [{ value: null, disabled: true }, [Validators.min(0)]],
        time: [{ value: '', disabled: true }, [Validators.pattern(/^\d{1,3}:[0-5]\d$/)]],
        days: [{ value: null, disabled: true }, [Validators.min(0)]]
      }, { validators: this.requireDurationEntry }),
      includeAmm: [false],
      amm: this.fb.group({
        note: [{ value: '', disabled: true }],
        cy: [{ value: null, disabled: true }, [Validators.min(0)]],
        time: [{ value: '', disabled: true }, [Validators.pattern(/^\d{1,3}:[0-5]\d$/)]],
        days: [{ value: null, disabled: true }, [Validators.min(0)]]
      }, { validators: this.requireDurationEntry })
    });

    this.atlForm.get('maintenanceEntry')?.valueChanges.subscribe(isMaintenance => {
      this.setMaintenanceEntryState(!!isMaintenance);
    });

    this.atlForm.get('includeDeIcing')?.valueChanges.subscribe(enabled => {
      const deIcingGroup = this.atlForm.get('deIcing') as FormGroup;
      if (enabled) {
        deIcingGroup.enable({ emitEvent: false });
      } else {
        this.resetDeIcing();
      }
    });

    this.atlForm.get('includeOilService')?.valueChanges.subscribe(enabled => {
      const oilGroup = this.atlForm.get('oilService') as FormGroup;
      if (enabled) {
        oilGroup.enable({ emitEvent: false });
      } else {
        this.resetOilService();
      }
    });

    this.atlForm.get('includeDefect')?.valueChanges.subscribe(enabled => {
      const defectGroup = this.atlForm.get('defect') as FormGroup;
      const correctiveGroup = defectGroup.get('correctiveAction') as FormGroup;
      if (enabled) {
        defectGroup.enable({ emitEvent: false });
        correctiveGroup.enable({ emitEvent: false });
      } else {
        this.resetDefect();
        defectGroup.disable({ emitEvent: false });
      }
    });

    this.atlForm.get('includeMel')?.valueChanges.subscribe(enabled => {
      const melGroup = this.atlForm.get('mel') as FormGroup;
      if (enabled) {
        melGroup.enable({ emitEvent: false });
        this.syncMelReference(melGroup.get('referenceId')?.value);
      } else {
        this.resetMel();
      }
    });

    this.atlForm.get('includeCdl')?.valueChanges.subscribe(enabled => {
      const cdlGroup = this.atlForm.get('cdl') as FormGroup;
      if (enabled) {
        cdlGroup.enable({ emitEvent: false });
      } else {
        this.resetCdl();
      }
    });

    this.atlForm.get('includeSrm')?.valueChanges.subscribe(enabled => {
      const srmGroup = this.atlForm.get('srm') as FormGroup;
      if (enabled) {
        srmGroup.enable({ emitEvent: false });
      } else {
        this.resetSrm();
      }
    });

    this.atlForm.get('includeAmm')?.valueChanges.subscribe(enabled => {
      const ammGroup = this.atlForm.get('amm') as FormGroup;
      if (enabled) {
        ammGroup.enable({ emitEvent: false });
      } else {
        this.resetAmm();
      }
    });

    const correctiveGroup = this.atlForm.get('defect.correctiveAction') as FormGroup;
    correctiveGroup.disable({ emitEvent: false });
    const defectGroup = this.atlForm.get('defect') as FormGroup;
    if (this.atlForm.get('includeDefect')?.value) {
      defectGroup.enable({ emitEvent: false });
      correctiveGroup.enable({ emitEvent: false });
    } else {
      defectGroup.disable({ emitEvent: false });
    }

    this.atlForm.get('mel.referenceId')?.valueChanges.subscribe(referenceId => {
      this.syncMelReference(referenceId);
    });

    this.atlForm.get('flightDate')?.valueChanges.subscribe(() => {
      this.updateMelDueDate();
    });

    this.setMaintenanceEntryState(!!this.atlForm.get('maintenanceEntry')?.value);
  }

  private applyPrefill(): void {
    this.prefillData = this.atlPrefillService.consumePrefill();
    if (!this.prefillData) {
      return;
    }

    if (this.prefillData.payload) {
      this.applyPayloadPrefill(this.prefillData.payload);
      this.atlForm.get('maintenanceEntry')?.setValue(!!this.prefillData.maintenanceEntry, { emitEvent: false });
      this.setMaintenanceEntryState(!!this.prefillData.maintenanceEntry);
    } else {
      this.atlForm.patchValue({
        atlNumber: this.prefillData.atlNumber ?? '',
        flightDate: this.prefillData.flightDate ?? '',
        note: this.prefillData.note ?? '',
        maintenanceEntry: !!this.prefillData.maintenanceEntry
      });
      this.setMaintenanceEntryState(!!this.prefillData.maintenanceEntry);
    }

    if (this.prefillData.lockFields) {
      this.atlForm.get('atlNumber')?.disable({ emitEvent: false });
      this.atlForm.get('flightDate')?.disable({ emitEvent: false });
      this.atlForm.get('maintenanceEntry')?.disable({ emitEvent: false });
    } else {
      this.atlForm.get('atlNumber')?.enable({ emitEvent: false });
      this.atlForm.get('flightDate')?.enable({ emitEvent: false });
      this.atlForm.get('maintenanceEntry')?.enable({ emitEvent: false });
    }
  }

  private applyPayloadPrefill(payload: Record<string, any>): void {
    this.atlForm.patchValue({
      atlNumber: payload['atlNumber'] ?? '',
      flightNumber: payload['flightNumber'] ?? '',
      flightDate: payload['flightDate'] ?? '',
      departure: payload['departure'] ?? '',
      arrival: payload['arrival'] ?? '',
      startEngine: payload['startEngine'] ?? '',
      stopEngine: payload['stopEngine'] ?? '',
      blockTime: payload['blockTime'] ?? '',
      takeOff: payload['takeOff'] ?? '',
      land: payload['land'] ?? '',
      flightTime: payload['flightTime'] ?? '',
      loadCargoKg: payload['loadCargoKg'] ?? 0,
      loadPassengers: payload['loadPassengers'] ?? 0,
      addFuelKg: payload['addFuelKg'] ?? 0,
      fuelTakeOff: payload['fuelTakeOff'] ?? null,
      fuelLand: payload['fuelLand'] ?? null,
      flightType: payload['flightType'] ?? '',
      note: payload['note'] ?? ''
    });

    const crew = payload['crew'] || {};
    const hasCrew = ['captain', 'pilot', 'observer', 'other'].some(key => !!crew[key]);
    this.atlForm.get('includeCrew')?.setValue(hasCrew, { emitEvent: false });
    this.atlForm.get('crew')?.patchValue({
      captain: crew.captain ?? '',
      pilot: crew.pilot ?? '',
      observer: crew.observer ?? '',
      other: crew.other ?? ''
    });

    const deIcingEnabled = !!payload['deIcing']?.enabled;
    this.atlForm.get('includeDeIcing')?.setValue(deIcingEnabled, { emitEvent: false });
    const deIcingGroup = this.atlForm.get('deIcing') as FormGroup;
    if (deIcingEnabled) {
      deIcingGroup.enable({ emitEvent: false });
      deIcingGroup.patchValue({
        fluidType: payload['deIcing']?.fluidType ?? '',
        startTime: payload['deIcing']?.startTime ?? '',
        endTime: payload['deIcing']?.endTime ?? ''
      });
    } else {
      this.resetDeIcing();
    }

    const oilEnabled = !!payload['oilService']?.enabled;
    this.atlForm.get('includeOilService')?.setValue(oilEnabled, { emitEvent: false });
    this.resetOilService();
    if (oilEnabled) {
      const oilServiceGroup = this.atlForm.get('oilService') as FormGroup;
      oilServiceGroup.patchValue({
        hydraulicOilAddedQt: payload['oilService']?.hydraulicOilAddedQt ?? 0
      });
      const oilEntries = Array.isArray(payload['oilService']?.engineOil) ? payload['oilService'].engineOil : [];
      const engineOilArray = this.engineOilArray;
      oilEntries.forEach((item: { engineId: string; quantity: number }) => {
        engineOilArray.push(this.fb.group({
          engineId: [item.engineId ?? ''],
          quantity: [item.quantity ?? 0]
        }));
      });
    }

    const defectEnabled = !!payload['defect']?.enabled;
    this.atlForm.get('includeDefect')?.setValue(defectEnabled, { emitEvent: false });
    const defectGroup = this.atlForm.get('defect') as FormGroup;
    const correctiveGroup = this.atlForm.get('defect.correctiveAction') as FormGroup;
    if (defectEnabled) {
      defectGroup.enable({ emitEvent: false });
      correctiveGroup.enable({ emitEvent: false });
      defectGroup.patchValue({
        ataChapter: payload['defect']?.ataChapter ?? '',
        defectNotes: payload['defect']?.defectNotes ?? ''
      });
      correctiveGroup.patchValue({
        notes: payload['defect']?.correctiveAction?.notes ?? '',
        reference: payload['defect']?.correctiveAction?.reference ?? '',
        componentOn: payload['defect']?.correctiveAction?.componentOn ?? '',
        componentOff: payload['defect']?.correctiveAction?.componentOff ?? ''
      });
    } else {
      this.resetDefect();
      defectGroup.disable({ emitEvent: false });
    }

    const melEnabled = !!payload['mel']?.enabled;
    this.atlForm.get('includeMel')?.setValue(melEnabled, { emitEvent: false });
    const melGroup = this.atlForm.get('mel') as FormGroup;
    if (melEnabled) {
      melGroup.enable({ emitEvent: false });
      melGroup.patchValue({
        referenceId: payload['mel']?.referenceId ?? '',
        category: payload['mel']?.category ?? '',
        catCy: payload['mel']?.catCy ?? null,
        catTime: payload['mel']?.catTime ?? '',
        catDays: payload['mel']?.catDays ?? null,
        dueDate: payload['mel']?.dueDate ?? ''
      });
    } else {
      this.resetMel();
    }

    const cdlEnabled = !!payload['cdl']?.enabled;
    this.atlForm.get('includeCdl')?.setValue(cdlEnabled, { emitEvent: false });
    const cdlGroup = this.atlForm.get('cdl') as FormGroup;
    if (cdlEnabled) {
      cdlGroup.enable({ emitEvent: false });
      cdlGroup.patchValue({
        note: payload['cdl']?.note ?? '',
        cy: payload['cdl']?.cy ?? null,
        time: payload['cdl']?.time ?? '',
        days: payload['cdl']?.days ?? null
      });
    } else {
      this.resetCdl();
    }

    const srmEnabled = !!payload['srm']?.enabled;
    this.atlForm.get('includeSrm')?.setValue(srmEnabled, { emitEvent: false });
    const srmGroup = this.atlForm.get('srm') as FormGroup;
    if (srmEnabled) {
      srmGroup.enable({ emitEvent: false });
      srmGroup.patchValue({
        note: payload['srm']?.note ?? '',
        cy: payload['srm']?.cy ?? null,
        time: payload['srm']?.time ?? '',
        days: payload['srm']?.days ?? null
      });
    } else {
      this.resetSrm();
    }

    const ammEnabled = !!payload['amm']?.enabled;
    this.atlForm.get('includeAmm')?.setValue(ammEnabled, { emitEvent: false });
    const ammGroup = this.atlForm.get('amm') as FormGroup;
    if (ammEnabled) {
      ammGroup.enable({ emitEvent: false });
      ammGroup.patchValue({
        note: payload['amm']?.note ?? '',
        cy: payload['amm']?.cy ?? null,
        time: payload['amm']?.time ?? '',
        days: payload['amm']?.days ?? null
      });
    } else {
      this.resetAmm();
    }
  }

  loadOptions(): void {
    this.atlService.loadOptions().subscribe({
      next: (data: AtlOptionsResponse) => {
        this.airports = data.airports;
        this.flightTypes = data.flightTypes;
        this.engines = data.engines || [];
        this.ataChapters = data.ataChapters || [];
        this.components = data.components || [];
        this.melReferences = data.melReferences || [];
        this.nextAtlNumber = data.lastAtlNumber;
        this.patchAtlNumber();
      },
      error: () => {
        this.loadError = 'Unable to load ATL reference data.';
      }
    });
  }

  registerCalculations(): void {
    this.atlForm.get('startEngine')?.valueChanges.subscribe(() => this.updateBlockTime());
    this.atlForm.get('stopEngine')?.valueChanges.subscribe(() => this.updateBlockTime());
    this.atlForm.get('takeOff')?.valueChanges.subscribe(() => this.updateFlightTime());
    this.atlForm.get('land')?.valueChanges.subscribe(() => this.updateFlightTime());
  }

  handleSubmit(): void {
    this.statusType = '';
    this.statusMessage = '';
    if (this.atlForm.invalid) {
      this.atlForm.markAllAsTouched();
      return;
    }

    const payload = this.buildPayload();
    this.saving = true;
    this.resetForm(true);//TODO: remove it after implementing API call
    this.atlService.saveAtl(payload).subscribe({
      next: () => {
        this.statusType = 'success';
        this.statusMessage = 'ATL entry saved.';
        this.resetForm(true);
      },
      error: () => {
        this.statusType = 'danger';
        this.statusMessage = 'Saving ATL entry failed.';
      },
      complete: () => {
        this.saving = false;
      }
    });
  }

  handleClear(): void {
    this.statusType = '';
    this.statusMessage = '';
    this.resetForm(false);
  }

  isInvalid(controlName: string): boolean {
    const control = this.atlForm?.get(controlName);
    return !!control && control.invalid && (control.dirty || control.touched);
  }

  isDurationInvalid(groupName: string): boolean {
    const group = this.atlForm?.get(groupName) as FormGroup | null;
    if (!group || group.disabled) {
      return false;
    }
    return group.hasError('durationRequired') && (group.dirty || group.touched);
  }

  private patchAtlNumber(): void {
    const value = this.prefillData?.payload?.['atlNumber'] ?? this.prefillData?.atlNumber ?? '';
    this.atlForm.get('atlNumber')?.setValue(value);
  }

  private resetForm(saveAtl: boolean): void {
    this.resetOilService();
    this.atlForm.reset({
      atlNumber: saveAtl ? this.atlForm?.get('atlNumber')?.value : '',
      flightNumber: '',
      flightDate: saveAtl ? this.atlForm?.get('flightDate')?.value : '',
      atlDocument: null,
      departure: '',
      arrival: '',
      startEngine: '',
      stopEngine: '',
      blockTime: '',
      takeOff: '',
      land: '',
      flightTime: '',
      loadCargoKg: 0,
      loadPassengers: 0,
      addFuelKg: 0,
      fuelTakeOff: null,
      fuelLand: null,
      flightType: '',
      note: '',
      maintenanceEntry: false,
      includeCrew: false,
      crew: {
        captain: '',
        pilot: '',
        observer: '',
        other: ''
      },
      includeDeIcing: false,
      deIcing: {
        fluidType: '',
        startTime: '',
        endTime: ''
      },
      includeOilService: false,
      oilService: {
        hydraulicOilAddedQt: 0,
        engineOilSelection: {
          engineId: '',
          quantity: 0
        },
        engineOil: []
      },
      includeDefect: false,
      defect: {
        ataChapter: '',
        defectNotes: '',
        discrepancyNotes: '',
        correctiveAction: {
          notes: '',
          reference: '',
          componentOn: '',
          componentOff: ''
        }
      },
      includeMel: false,
      mel: {
        referenceId: '',
        category: '',
        catCy: null,
        catTime: '',
        catDays: null,
        dueDate: ''
      },
      includeCdl: false,
      cdl: {
        note: '',
        cy: null,
        time: '',
        days: null
      },
      includeSrm: false,
      srm: {
        note: '',
        cy: null,
        time: '',
        days: null
      },
      includeAmm: false,
      amm: {
        note: '',
        cy: null,
        time: '',
        days: null
      }
    });
    if (!saveAtl) {
      this.prefillData = null;
      this.atlForm.get('atlNumber')?.enable({ emitEvent: false });
      this.atlForm.get('flightDate')?.enable({ emitEvent: false });
      this.atlForm.get('maintenanceEntry')?.enable({ emitEvent: false });
    }
    this.atlDocumentName = '';
    this.setMaintenanceEntryState(false);
    this.resetDeIcing();
    this.resetDefect();
    this.resetMel();
    this.resetCdl();
    this.resetSrm();
    this.resetAmm();
  }

  private buildPayload(): AtlPayload {
    const raw = this.atlForm.getRawValue();
    return {
      atlNumber: raw.atlNumber,
      flightNumber: raw.flightNumber,
      flightDate: raw.flightDate,
      departure: raw.departure,
      arrival: raw.arrival,
      startEngine: raw.startEngine,
      stopEngine: raw.stopEngine,
      blockTime: raw.blockTime,
      takeOff: raw.takeOff,
      land: raw.land,
      flightTime: raw.flightTime,
      loadCargoKg: Number(raw.loadCargoKg) || 0,
      loadPassengers: Number(raw.loadPassengers) || 0,
      addFuelKg: Number(raw.addFuelKg) || 0,
      fuelTakeOff: Number(raw.fuelTakeOff) || 0,
      fuelLand: Number(raw.fuelLand) || 0,
      flightType: raw.flightType,
      note: raw.note,
      crew: raw.includeCrew ? raw.crew : { captain: '', pilot: '', observer: '', other: '' },
      deIcing: raw.includeDeIcing
        ? {
          enabled: true,
          fluidType: raw.deIcing.fluidType,
          startTime: raw.deIcing.startTime,
          endTime: raw.deIcing.endTime
        }
        : {
          enabled: false,
          fluidType: '',
          startTime: '',
          endTime: ''
        },
      oilService: raw.includeOilService
        ? {
          enabled: true,
          hydraulicOilAddedQt: Number(raw.oilService.hydraulicOilAddedQt) || 0,
          engineOil: raw.oilService.engineOil.map((item: { engineId: string; quantity: number }) => ({
            engineId: item.engineId,
            quantity: Number(item.quantity) || 0
          }))
        }
        : {
          enabled: false,
          hydraulicOilAddedQt: 0,
          engineOil: []
        },
      defect: raw.includeDefect
        ? {
          enabled: true,
          ataChapter: raw.defect.ataChapter,
          defectNotes: raw.defect.defectNotes,
          correctiveAction: raw.defect.ataChapter
            ? {
              notes: raw.defect.correctiveAction.notes,
              reference: raw.defect.correctiveAction.reference,
              componentOn: raw.defect.correctiveAction.componentOn,
              componentOff: raw.defect.correctiveAction.componentOff
            }
            : undefined
        }
        : {
          enabled: false,
          ataChapter: '',
          defectNotes: ''
        },
      mel: raw.includeMel
        ? {
          enabled: true,
          referenceId: raw.mel.referenceId,
          category: raw.mel.category,
          catCy: raw.mel.category === 'A' ? this.toOptionalNumber(raw.mel.catCy) : undefined,
          catTime: raw.mel.category === 'A' ? raw.mel.catTime : undefined,
          catDays: this.toOptionalNumber(raw.mel.catDays),
          dueDate: raw.mel.category === 'A' ? this.resolveMelDueDate(raw.flightDate) : raw.mel.dueDate,
        }
        : {
          enabled: false,
          referenceId: '',
          category: ''
        },
      cdl: raw.includeCdl
        ? {
          enabled: true,
          note: raw.cdl.note,
          cy: this.toOptionalNumber(raw.cdl.cy),
          time: raw.cdl.time,
          days: this.toOptionalNumber(raw.cdl.days)
        }
        : {
          enabled: false,
          note: '',
          cy: undefined,
          time: '',
          days: undefined
        },
      srm: raw.includeSrm
        ? {
          enabled: true,
          note: raw.srm.note,
          cy: this.toOptionalNumber(raw.srm.cy),
          time: raw.srm.time,
          days: this.toOptionalNumber(raw.srm.days)
        }
        : {
          enabled: false,
          note: '',
          cy: undefined,
          time: '',
          days: undefined
        },
      amm: raw.includeAmm
        ? {
          enabled: true,
          note: raw.amm.note,
          cy: this.toOptionalNumber(raw.amm.cy),
          time: raw.amm.time,
          days: this.toOptionalNumber(raw.amm.days)
        }
        : {
          enabled: false,
          note: '',
          cy: undefined,
          time: '',
          days: undefined
        }
    };
  }

  private updateBlockTime(): void {
    const start = this.atlForm.get('startEngine')?.value;
    const stop = this.atlForm.get('stopEngine')?.value;
    const duration = this.calculateDuration(start, stop);
    this.atlForm.get('blockTime')?.setValue(duration ?? '', { emitEvent: false });
  }

  private updateFlightTime(): void {
    const takeOff = this.atlForm.get('takeOff')?.value;
    const land = this.atlForm.get('land')?.value;
    const duration = this.calculateDuration(takeOff, land);
    this.atlForm.get('flightTime')?.setValue(duration ?? '', { emitEvent: false });
  }

  private calculateDuration(start: string, end: string): string | null {
    if (!start || !end) {
      return null;
    }
    const startMinutes = this.toMinutes(start);
    const endMinutes = this.toMinutes(end);
    if (startMinutes === null || endMinutes === null) {
      return null;
    }
    let diff = endMinutes - startMinutes;
    if (diff < 0) {
      diff += 24 * 60;
    }
    const hours = Math.floor(diff / 60);
    const minutes = diff % 60;
    return `${this.pad(hours)}:${this.pad(minutes)}`;
  }

  private toMinutes(value: string): number | null {
    const [hours, minutes] = value.split(':').map(v => Number(v));
    if (Number.isNaN(hours) || Number.isNaN(minutes)) {
      return null;
    }
    return hours * 60 + minutes;
  }

  private pad(value: number): string {
    return value.toString().padStart(2, '0');
  }

  get melDueLabel(): string {
    const catDays = this.getSelectedMelCatDays();
    if (!catDays) {
      return '';
    }
    const dueDateValue = this.atlForm?.get('mel.dueDate')?.value;
    const dueDate = this.parseFlightDate(dueDateValue);
    if (!dueDate) {
      return '';
    }
    const endDate = this.addDays(dueDate, catDays);
    return `${catDays} days left, ends on ${this.formatDateDashes(endDate)}`;
  }

  getEngineName(engineId: string): string {
    return this.engines.find(engine => engine.id === engineId)?.name || engineId;
  }

  get engineOilArray(): FormArray<FormGroup> {
    return this.atlForm.get('oilService.engineOil') as FormArray<FormGroup>;
  }

  get engineOilControls(): FormGroup[] {
    return this.engineOilArray.controls as FormGroup[];
  }

  getOilSelectionControl(controlName: string): AbstractControl | null {
    return this.atlForm.get(`oilService.engineOilSelection.${controlName}`);
  }

  isEngineQuantityInvalid(): boolean {
    const quantity = this.getOilSelectionControl('quantity')?.value;
    return Number(quantity) <= 0;
  }

  addEngineOilEntry(): void {
    const selectionGroup = this.atlForm.get('oilService.engineOilSelection') as FormGroup;
    const engineId = selectionGroup.get('engineId')?.value;
    const quantity = Number(selectionGroup.get('quantity')?.value);

    if (!engineId || quantity <= 0) {
      selectionGroup.markAllAsTouched();
      return;
    }

    const existingIndex = this.engineOilArray.controls.findIndex(
      control => control.get('engineId')?.value === engineId
    );

    const entryGroup = this.fb.group({
      engineId: [engineId],
      quantity: [quantity]
    });

    if (existingIndex >= 0) {
      this.engineOilArray.setControl(existingIndex, entryGroup);
    } else {
      this.engineOilArray.push(entryGroup);
    }

    selectionGroup.reset({
      engineId: '',
      quantity: 0
    });
  }

  removeEngineOilEntry(index: number): void {
    this.engineOilArray.removeAt(index);
  }

  private resetOilService(): void {
    const oilServiceGroup = this.atlForm.get('oilService') as FormGroup;
    oilServiceGroup.patchValue({
      hydraulicOilAddedQt: 0,
      engineOilSelection: {
        engineId: '',
        quantity: 0
      }
    });
    this.engineOilArray.clear();
  }

  private resetDeIcing(): void {
    const deIcingGroup = this.atlForm.get('deIcing') as FormGroup;
    deIcingGroup.reset({
      fluidType: '',
      startTime: '',
      endTime: ''
    });
    deIcingGroup.disable({ emitEvent: false });
  }

  private resetDefect(): void {
    const defectGroup = this.atlForm.get('defect') as FormGroup;
    defectGroup.reset({
      ataChapter: '',
      defectNotes: '',
      discrepancyNotes: '',
      correctiveAction: {
        notes: '',
        reference: '',
        componentOn: '',
        componentOff: ''
      }
    });
    this.resetCorrectiveAction();
  }

  private resetCorrectiveAction(): void {
    const correctiveGroup = this.atlForm.get('defect.correctiveAction') as FormGroup;
    correctiveGroup.reset({
      notes: '',
      reference: '',
      componentOn: '',
      componentOff: ''
    });
    correctiveGroup.disable({ emitEvent: false });
  }

  private resetMel(): void {
    const melGroup = this.atlForm.get('mel') as FormGroup;
    melGroup.reset(
      {
        referenceId: '',
        category: '',
        catCy: null,
        catTime: '',
        catDays: null,
        dueDate: ''
      },
      { emitEvent: false }
    );
    melGroup.disable({ emitEvent: false });
  }

  private resetCdl(): void {
    const cdlGroup = this.atlForm.get('cdl') as FormGroup;
    cdlGroup.reset(
      {
        note: '',
        cy: null,
        time: '',
        days: null
      },
      { emitEvent: false }
    );
    cdlGroup.disable({ emitEvent: false });
  }

  private resetSrm(): void {
    const srmGroup = this.atlForm.get('srm') as FormGroup;
    srmGroup.reset(
      {
        note: '',
        cy: null,
        time: '',
        days: null
      },
      { emitEvent: false }
    );
    srmGroup.disable({ emitEvent: false });
  }

  private resetAmm(): void {
    const ammGroup = this.atlForm.get('amm') as FormGroup;
    ammGroup.reset(
      {
        note: '',
        cy: null,
        time: '',
        days: null
      },
      { emitEvent: false }
    );
    ammGroup.disable({ emitEvent: false });
  }

  private setMaintenanceEntryState(isMaintenance: boolean): void {
    this.dateLabel = isMaintenance ? 'Maintenance date' : 'Flight date';

    const controlNames = [
      'flightNumber',
      'flightType',
      'departure',
      'arrival',
      'startEngine',
      'stopEngine',
      'blockTime',
      'takeOff',
      'land',
      'flightTime',
      'addFuelKg',
      'fuelTakeOff',
      'fuelLand',
      'loadCargoKg',
      'loadPassengers'
    ];

    controlNames.forEach(name => {
      const control = this.atlForm.get(name);
      if (!control) {
        return;
      }
      if (isMaintenance) {
        control.disable({ emitEvent: false });
      } else {
        control.enable({ emitEvent: false });
      }
    });

    const noteControl = this.atlForm.get('note');
    if (noteControl) {
      if (isMaintenance) {
        noteControl.clearValidators();
      } else {
        noteControl.clearValidators();
      }
      noteControl.updateValueAndValidity({ emitEvent: false });
    }
  }

  private syncMelReference(referenceId: string): void {
    const melGroup = this.atlForm.get('mel') as FormGroup;
    const catAFields = ['catCy', 'catTime', 'catDays'];
    const dueFields = ['dueDate'];
    const defaultValues: Record<string, string | number | null> = {
      catCy: null,
      catTime: '',
      catDays: null,
      dueDate: ''
    };

    [...catAFields, ...dueFields].forEach(field => {
      const control = melGroup.get(field);
      control?.reset(defaultValues[field], { emitEvent: false });
      control?.disable({ emitEvent: false });
    });

    const selectedReference = this.getMelReference(referenceId);
    const category = selectedReference?.category || '';
    melGroup.get('category')?.setValue(category, { emitEvent: false });
    melGroup.get('category')?.disable({ emitEvent: false });
    melGroup.get('catDays')?.disable({ emitEvent: false });

    if (category === 'A') {
      melGroup.get('catCy')?.setValue(this.toOptionalNumber(selectedReference?.catCy), { emitEvent: false });
      melGroup.get('catTime')?.setValue(selectedReference?.catTime || '', { emitEvent: false });
      melGroup.get('catDays')?.setValue(this.toOptionalNumber(selectedReference?.catDays), { emitEvent: false });
      catAFields.forEach(field => melGroup.get(field)?.enable({ emitEvent: false }));
    } else if (category === 'B' || category === 'C' || category === 'D') {
      melGroup.get('catDays')?.setValue(this.toOptionalNumber(selectedReference?.catDays), { emitEvent: false });
      dueFields.forEach(field => melGroup.get(field)?.enable({ emitEvent: false }));
      this.updateMelDueDate();
    }
    melGroup.updateValueAndValidity({ emitEvent: false });
  }

  private updateMelDueDate(): void {
    const category = this.atlForm.get('mel.category')?.value;
    if (category !== 'B' && category !== 'C' && category !== 'D') {
      return;
    }
    const flightDate = this.atlForm.get('flightDate')?.value;
    const baseDate = this.parseFlightDate(flightDate) ?? new Date();
    const control = this.atlForm.get('mel.dueDate');
    if (!control) {
      return;
    }
    control.setValue(this.formatDateInput(baseDate), { emitEvent: false });
  }

  private parseFlightDate(value: string): Date | null {
    if (!value) {
      return null;
    }
    const [year, month, day] = value.split('-').map(part => Number(part));
    if (!year || !month || !day) {
      return null;
    }
    return new Date(year, month - 1, day);
  }

  private addDays(date: Date, days: number): Date {
    const next = new Date(date);
    next.setDate(next.getDate() + days);
    return next;
  }

  private formatDateDots(date: Date): string {
    const year = date.getFullYear();
    const month = this.pad(date.getMonth() + 1);
    const day = this.pad(date.getDate());
    return `${year}.${month}.${day}`;
  }

  private formatDateInput(date: Date): string {
    const year = date.getFullYear();
    const month = this.pad(date.getMonth() + 1);
    const day = this.pad(date.getDate());
    return `${year}-${month}-${day}`;
  }

  private formatDateDashes(date: Date): string {
    const year = date.getFullYear();
    const month = this.pad(date.getMonth() + 1);
    const day = this.pad(date.getDate());
    return `${day}-${month}-${year}`;
  }

  private resolveMelDueDate(flightDate: string): string {
    const parsed = this.parseFlightDate(flightDate);
    return this.formatDateInput(parsed ?? new Date());
  }

  private toOptionalNumber(value: unknown): number | undefined {
    if (value === null || value === undefined || value === '') {
      return undefined;
    }
    const num = Number(value);
    return Number.isFinite(num) ? num : undefined;
  }

  handleAtlDocumentSelected(event: Event): void {
    const input = event.target as HTMLInputElement;
    const file = input.files?.[0] ?? null;
    if (!file) {
      this.atlForm.get('atlDocument')?.setValue(null);
      this.atlDocumentName = '';
      return;
    }

    const extension = file.name.split('.').pop()?.toLowerCase();
    const allowedExtensions = new Set(['pdf', 'jpg', 'jpeg']);
    if (!extension || !allowedExtensions.has(extension)) {
      this.atlForm.get('atlDocument')?.setValue(null);
      this.atlDocumentName = '';
      input.value = '';
      return;
    }

    this.atlForm.get('atlDocument')?.setValue(file);
    this.atlDocumentName = file.name;
  }

  private requireDurationEntry(group: AbstractControl): ValidationErrors | null {
    if (!group || group.disabled) {
      return null;
    }
    const cy = group.get('cy')?.value;
    const time = group.get('time')?.value;
    const days = group.get('days')?.value;
    const hasValue =
      (cy !== null && cy !== undefined && cy !== '') ||
      (days !== null && days !== undefined && days !== '') ||
      (time !== null && time !== undefined && time !== '');
    return hasValue ? null : { durationRequired: true };
  }

  private requireMelCategoryAEntry(group: AbstractControl): ValidationErrors | null {
    if (!group || group.disabled) {
      return null;
    }
    const category = group.get('category')?.value;
    if (category !== 'A') {
      return null;
    }
    const cy = group.get('catCy')?.value;
    const time = group.get('catTime')?.value;
    const days = group.get('catDays')?.value;
    const hasValue =
      (cy !== null && cy !== undefined && cy !== '') ||
      (days !== null && days !== undefined && days !== '') ||
      (time !== null && time !== undefined && time !== '');
    return hasValue ? null : { melCatARequired: true };
  }

  private getMelReference(referenceId: string): MelReferenceOption | undefined {
    if (!referenceId) {
      return undefined;
    }
    return this.melReferences.find(reference => reference.id === referenceId);
  }

  private getSelectedMelCatDays(): number | null {
    const referenceId = this.atlForm?.get('mel.referenceId')?.value;
    const catDays = this.getMelReference(referenceId)?.catDays;
    return catDays ?? null;
  }
}
