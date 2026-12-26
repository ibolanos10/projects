// need to add import here to accept data from a parent component
import { Component, EventEmitter, Input, Output } from '@angular/core';
import { Router } from '@angular/router';
import { Album } from '../../models/album';

@Component({
  imports: [],
  selector: 'app-album',
  styleUrl: './album.component.css',
  templateUrl: './album.component.html',
})
export class AlbumComponent {

  // injecting a Router so we can navigate using custom routes
  constructor(private router: Router) {}

  // this creates an EventEmitter
  // it can be called whatever you want
  // the type is whatever data you want to pass to the parent
  // the @Output() decorator indicates we're sending this upward
  @Output() deleteAlbumEvent = new EventEmitter<Album>();
  @Output() updateAlbumEvent = new EventEmitter<Album>();

  // use the @Input() decorator to set up the input type
  // syntax = @Input() variableName: variableType = initialValue
  @Input() album: Album = new Album();

  deleteAlbum(): void {
    this.deleteAlbumEvent.emit(this.album);
  }

  updateAlbum(): void {
    this.updateAlbumEvent.emit(this.album);
  }

  // this uses the router to take us to the proper URL
  // loading in the album ID to get its details
  getAlbumDetails(): void {
    this.router.navigate(['/album', 'details', this.album.albumId]);
  }
}
