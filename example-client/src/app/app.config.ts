import { ApplicationConfig, importProvidersFrom } from '@angular/core';
import { provideRouter } from '@angular/router';

import { routes } from './app.routes';
import { provideHttpClient, withFetch } from '@angular/common/http';
import { ApiModule, Configuration } from './core/core-api';

export const exampleConfig: ApplicationConfig = {
  providers: [
    provideRouter(routes), //
    provideHttpClient(withFetch()), //
    importProvidersFrom(ApiModule.forRoot(() => new Configuration({ basePath: '' }))) //
  ],
};
