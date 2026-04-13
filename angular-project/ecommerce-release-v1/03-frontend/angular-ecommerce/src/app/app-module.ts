import { NgModule, provideBrowserGlobalErrorListeners } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppRoutingModule } from './app-routing-module';
import { App } from './app'; 
import { HttpClientModule } from '@angular/common/http';
import { ProductService } from './services/product.service';
import { ProductList } from './components/product-list/product-list'; 


@NgModule({
  declarations: [
    App,
    ProductList, 
  ],
  imports: [
    BrowserModule,
    AppRoutingModule,
    HttpClientModule
  ],
  providers: [
    provideBrowserGlobalErrorListeners(),ProductService
  ],
  bootstrap: [App]
})
export class AppModule { }
