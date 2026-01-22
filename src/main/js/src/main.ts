/// <reference types="@angular/localize" />

import { bootstrapApplication } from '@angular/platform-browser';
import { registerLocaleData } from '@angular/common';
import localeDE from '@angular/common/locales/de';

import { AppComponent } from './app/app.component';
import { appConfig } from './app/app.config';

// Register the German locale for date formatting (dd.mm.yyyy)
registerLocaleData(localeDE);

bootstrapApplication(AppComponent, appConfig)
  .catch(err => console.error(err));

