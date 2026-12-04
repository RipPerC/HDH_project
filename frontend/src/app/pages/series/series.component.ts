import { Component, OnInit, ChangeDetectionStrategy } from '@angular/core';

// declare function data(): void;

@Component({
    selector: 'app-series',
    templateUrl: './series.component.html',
    styleUrls: [],
    changeDetection: ChangeDetectionStrategy.Eager,
    standalone: false
})
export class SeriesComponent implements OnInit {
  // private myScriptElement: HTMLScriptElement;

  constructor() {
    // this.myScriptElement = document.createElement('script');
    // this.myScriptElement.src = './series.script.js';
    // this.myScriptElement.type = 'text/html';
    // document.body.appendChild(this.myScriptElement);
    // data();
  }

  ngOnInit(): void {}
}
