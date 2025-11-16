import { Component, OnInit } from '@angular/core';

@Component({
  selector: 'app-dashboard',
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.css'],
})
export class DashboardComponent implements OnInit {
  constructor() {}
  nameVar = localStorage.getItem('username');
  name = this.nameVar?.toUpperCase().slice(0, 1).concat(this.nameVar.slice(1));

  ngOnInit(): void {}
}
