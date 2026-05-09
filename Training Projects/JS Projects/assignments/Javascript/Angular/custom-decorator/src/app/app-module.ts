import { NgModule, provideBrowserGlobalErrorListeners, provideZonelessChangeDetection } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing-module';
import { App } from './app';
import { Setbackground } from './decorator/setbackground';
import { Highlight } from './decorator/highlight';
import { Hostlistenerbinding } from './decorator/hostlistenerbinding';
@NgModule({
  declarations: [
    App,
    Setbackground,
    Highlight,
    Hostlistenerbinding
  ],
  imports: [
    BrowserModule,
    AppRoutingModule
  ],
  providers: [
    provideBrowserGlobalErrorListeners(),
    provideZonelessChangeDetection()
  ],
  bootstrap: [App]
})
export class AppModule { }
