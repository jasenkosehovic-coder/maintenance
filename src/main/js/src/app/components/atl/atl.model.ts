export interface AirportOption {
  code: string;
  name: string;
}

export interface FlightTypeOption {
  code: string;
  name: string;
}

export interface EngineOption {
  id: string;
  name: string;
}

export interface AtaChapterOption {
  code: string;
  name: string;
}

export interface ComponentOption {
  code: string;
  serialNumber: string;
  name: string;
  partNumber: string;
}

export interface MelReferenceOption {
  id: string;
  reference: string;
  category: 'A' | 'B' | 'C' | 'D';
  catCy?: number;
  catTime?: string;
  catDays?: number;
}

export interface AtlOptionsResponse {
  lastAtlNumber: string;
  airports: AirportOption[];
  flightTypes: FlightTypeOption[];
  engines: EngineOption[];
  ataChapters: AtaChapterOption[];
  components: ComponentOption[];
  melReferences: MelReferenceOption[];
}

export interface AtlCrew {
  captain?: string;
  pilot?: string;
  observer?: string;
  other?: string;
}

export interface AtlPayload {
  atlNumber: string;
  flightNumber: string;
  flightDate: string;
  departure: string;
  arrival: string;
  startEngine: string;
  stopEngine: string;
  blockTime: string;
  takeOff: string;
  land: string;
  flightTime: string;
  loadCargoKg: number;
  loadPassengers: number;
  addFuelKg: number;
  fuelTakeOff: number;
  fuelLand: number;
  flightType: string;
  note?: string;
  crew: AtlCrew;
  deIcing?: {
    enabled: boolean;
    fluidType: string;
    startTime: string;
    endTime: string;
  };
  oilService?: {
    enabled: boolean;
    hydraulicOilAddedQt: number;
    engineOil: { engineId: string; quantity: number }[];
  };
  defect?: {
    enabled: boolean;
    ataChapter: string;
    defectNotes: string;
    correctiveAction?: {
      notes: string;
      reference: string;
      componentOn: string;
      componentOff: string;
    };
  };
  mel?: {
    enabled: boolean;
    referenceId: string;
    category: string;
    catCy?: number;
    catTime?: string;
    catDays?: number;
    dueDate?: string;
  };
  cdl?: {
    enabled: boolean;
    note: string;
    cy?: number;
    time?: string;
    days?: number;
  };
  srm?: {
    enabled: boolean;
    note: string;
    cy?: number;
    time?: string;
    days?: number;
  };
  amm?: {
    enabled: boolean;
    note: string;
    cy?: number;
    time?: string;
    days?: number;
  };
}
