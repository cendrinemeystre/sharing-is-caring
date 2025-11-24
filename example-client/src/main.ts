import { bootstrapApplication } from '@angular/platform-browser';
import { exampleConfig } from './app/app.config';
import { AppComponent } from './app/app.component';
import { HttpClientModule } from '@angular/common/http';
import { importProvidersFrom } from '@angular/core';

bootstrapApplication(AppComponent, exampleConfig).catch((err) =>
  console.error(err)
);

importProvidersFrom([HttpClientModule]);
