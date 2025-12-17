export interface AirportOption {
  code: string;
  name: string;
}

export interface FlightTypeOption {
  code: string;
  name: string;
}

export interface CaptainOption {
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
  id: string;
  name: string;
}

export interface AtlOptionsResponse {
  lastAtlNumber: number;
  airports: AirportOption[];
  flightTypes: FlightTypeOption[];
  captains: CaptainOption[];
  engines: EngineOption[];
  ataChapters: AtaChapterOption[];
  components: ComponentOption[];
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
      componentId: string;
      oldSerial: string;
      newSerial: string;
    };
  };
  mel?: {
    enabled: boolean;
    category: string;
    catACy?: number;
    catATime?: string;
    catADays?: number;
    catBDueDate?: string;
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
  };
  amm?: {
    enabled: boolean;
    note: string;
  };
}
