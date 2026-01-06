import { NgStyle } from '@angular/common';
import { Component, DestroyRef, DOCUMENT, effect, inject, OnInit, Renderer2, signal, WritableSignal } from '@angular/core';
import { FormControl, FormGroup, ReactiveFormsModule } from '@angular/forms';
import { HttpClient } from '@angular/common/http';
import { takeUntilDestroyed } from '@angular/core/rxjs-interop';
import { ChartOptions } from 'chart.js';
import {
  ButtonDirective,
  ButtonGroupComponent,
  CardBodyComponent,
  CardComponent,
  ColComponent,
  FormCheckLabelDirective,
  FormSelectDirective,
  RowComponent
} from '@coreui/angular';
import { ChartjsComponent } from '@coreui/angular-chartjs';
import { IconDirective } from '@coreui/icons-angular';

import { AuthService } from '../../auth/shared/auth.service';
import { environment } from '../../../environments/environment';
import { DashboardChartsData, IChartProps } from './dashboard-charts-data';

interface DashboardAircraft {
  id: number;
  modelRegistration: string;
  defaultAircraft: boolean;
}

@Component({
  templateUrl: 'dashboard.component.html',
  styleUrls: ['dashboard.component.scss'],
  imports: [CardComponent, CardBodyComponent, RowComponent, ColComponent, ButtonDirective, IconDirective, ReactiveFormsModule, ButtonGroupComponent, FormCheckLabelDirective, ChartjsComponent, NgStyle, FormSelectDirective]
})
export class DashboardComponent implements OnInit {

  readonly #destroyRef: DestroyRef = inject(DestroyRef);
  readonly #document: Document = inject(DOCUMENT);
  readonly #renderer: Renderer2 = inject(Renderer2);
  readonly #chartsData: DashboardChartsData = inject(DashboardChartsData);
  readonly #http: HttpClient = inject(HttpClient);
  readonly #authService: AuthService = inject(AuthService);

  public aircrafts: DashboardAircraft[] = [];
  public aircraftControl = new FormControl<number | null>(null);

  public mainChart: IChartProps = { type: 'line' };
  public mainChartRef: WritableSignal<any> = signal(undefined);
  #mainChartRefEffect = effect(() => {
    if (this.mainChartRef()) {
      this.setChartStyles();
    }
  });
  public trafficRadioGroup = new FormGroup({
    trafficRadio: new FormControl('Month')
  });

  ngOnInit(): void {
    this.aircraftControl.valueChanges
      .pipe(takeUntilDestroyed(this.#destroyRef))
      .subscribe(value => this.updateSelectedAircraftSelection(value));
    this.loadAircrafts();
    this.initCharts();
    this.updateChartOnColorModeChange();
  }

  initCharts(): void {
    this.mainChartRef()?.stop();
    this.mainChart = this.#chartsData.mainChart;
  }

  setTrafficPeriod(value: string): void {
    this.trafficRadioGroup.setValue({ trafficRadio: value });
    this.#chartsData.initMainChart(value);
    this.initCharts();
  }

  handleChartRef($chartRef: any) {
    if ($chartRef) {
      this.mainChartRef.set($chartRef);
    }
  }

  loadAircrafts(): void {
    const userId = this.#authService.getUserId();
    if (!userId) {
      this.aircrafts = [];
      this.aircraftControl.setValue(null);
      this.#authService.setSelectedAircraftLabel(null);
      return;
    }

    this.#http
      .get<DashboardAircraft[]>(`${environment.apiUrl}/user-aircrafts/${userId}`)
      .subscribe({
        next: aircrafts => {
          this.aircrafts = aircrafts ?? [];
          this.setDefaultAircraft();
        },
        error: () => {
          this.aircrafts = [];
          this.aircraftControl.setValue(null);
          this.#authService.setSelectedAircraftLabel(null);
        }
      });
  }

  private setDefaultAircraft(): void {
    if (this.aircrafts.length === 0) {
      this.aircraftControl.setValue(null);
      this.#authService.setSelectedAircraftId(null);
      return;
    }

    const savedId = this.#authService.getSelectedAircraftId();
    const savedAircraft = savedId ? this.aircrafts.find(aircraft => aircraft.id === savedId) : undefined;
    const defaultAircraft = this.aircrafts.find(aircraft => aircraft.defaultAircraft);
    const selected = savedAircraft ?? defaultAircraft ?? this.aircrafts[0];
    this.aircraftControl.setValue(selected.id);
  }

  private updateSelectedAircraftSelection(selectedId: number | null): void {
    const normalizedId = selectedId == null ? null : Number(selectedId);
    if (normalizedId != null && Number.isNaN(normalizedId)) {
      this.#authService.setSelectedAircraftId(null);
      this.#authService.setSelectedAircraftLabel(null);
      return;
    }

    this.#authService.setSelectedAircraftId(normalizedId);
    const selectedAircraft = normalizedId
      ? this.aircrafts.find(aircraft => aircraft.id === normalizedId)
      : undefined;
    this.#authService.setSelectedAircraftLabel(selectedAircraft?.modelRegistration ?? null);
  }

  updateChartOnColorModeChange() {
    const unListen = this.#renderer.listen(this.#document.documentElement, 'ColorSchemeChange', () => {
      this.setChartStyles();
    });

    this.#destroyRef.onDestroy(() => {
      unListen();
    });
  }

  setChartStyles() {
    if (this.mainChartRef()) {
      setTimeout(() => {
        const options: ChartOptions = { ...this.mainChart.options };
        const scales = this.#chartsData.getScales();
        this.mainChartRef().options.scales = { ...options.scales, ...scales };
        this.mainChartRef().update();
      });
    }
  }
}
