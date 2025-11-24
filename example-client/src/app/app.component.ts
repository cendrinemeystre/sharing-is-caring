import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterOutlet } from '@angular/router';
import { HelloWorldDto, HelloWorldService } from './core/core-api';
import { FormControl, FormGroup, ReactiveFormsModule } from '@angular/forms';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [CommonModule, RouterOutlet, ReactiveFormsModule],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent implements OnInit {
  title = 'example-client';
  helloWorldDtos: HelloWorldDto[] = [];
  helloWorldForm: FormGroup;

  constructor(private helloWorldService: HelloWorldService) {
    this.helloWorldForm = new FormGroup({
      message: new FormControl<string>('')
    });
  }

  ngOnInit(): void {
    this.helloWorldService.getHelloWorld().subscribe((helloWorldArray) => {
      helloWorldArray.forEach((helloWorld) => {
        if (!this.helloWorldDtos.some((e) => e.id === helloWorld.id)) {
          this.helloWorldDtos.push(helloWorld);
        }
      });
    });
  }

  handleSubmit() {
    const dto: HelloWorldDto = { message: this.helloWorldForm.get('message')?.value };
    console.log(dto)
    this.helloWorldService.create(dto).subscribe(dto => console.log(dto));
  }
}
