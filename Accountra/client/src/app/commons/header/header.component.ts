import {Component, Input, OnInit} from '@angular/core';
import { CommonModule } from '@angular/common';
import {RouterLinkWithHref} from "@angular/router";

@Component({
  selector: 'app-header',
  standalone: true,
    imports: [CommonModule, RouterLinkWithHref],
  templateUrl: './header.component.html',
  styleUrls: ['./header.component.scss']
})
export class HeaderComponent  {

  @Input() title: string = 'Page';
  @Input() breadCrumbs: { name:string, link?:string }[] = []

}
