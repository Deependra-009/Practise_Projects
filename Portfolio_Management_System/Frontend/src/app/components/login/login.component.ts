import { Component, OnInit } from '@angular/core';
import { LoginService } from 'src/app/services/login.service';
import { Router } from '@angular/router';
import { AuthResponse } from 'src/app/model/authResponse';

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css'],
})
export class LoginComponent implements OnInit {
  msg: string = '';
  credentials = {
    username: '',
    password: '',
  };
  constructor(private loginService: LoginService, private router: Router) {}

  ngOnInit(): void {}
  onSubmit() {
    if (
      this.credentials.username != '' &&
      this.credentials.password != '' &&
      this.credentials.username != null &&
      this.credentials.password != null
    ) {
      console.log('Have to Submit Form the server');
      //token generated
      this.loginService.generateToken(this.credentials).subscribe({
        next: (response: AuthResponse) => {
          console.log(response);
          this.loginService.loginUser(response['jwtToken']);
          localStorage.setItem('username', this.credentials.username);
          console.log(this.loginService.getToken());
          console.log('you recieved something');
          window.location.href = '/dashboard';
        },
        error: (error: any) => {
          console.log(error);
          this.msg = 'Invalid Credentials';
        },
      });
    } else {
      this.msg = 'User name or Password missing';
    }
  }
}
