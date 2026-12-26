import { Component, ChangeDetectorRef } from '@angular/core';
import { BackendService } from '../../services/backend.service';
// this imports the elements we need for reactive forms
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { Album } from '../../models/album';
import { Artist } from '../../models/artist';
import { AlbumComponent } from '../album/album.component';

@Component({
  imports: [
    ReactiveFormsModule,
    AlbumComponent
  ],
  selector: 'app-albums',
  styleUrl: './albums.component.css',
  templateUrl: './albums.component.html',
})
export class AlbumsComponent {

  // creating a place to hold our downloaded album and artist data
  localAlbums: any = [];
  localArtists: any = [];

  addForm: FormGroup;

  // injecting our backend service
  // also injecting the FormBuilder for our reactive form group
  constructor(
    private backendService: BackendService,
    private formBuilder: FormBuilder,
    private changeDetector: ChangeDetectorRef
  ) {
    // creating a form group for our reactive form
    this.addForm = this.formBuilder.group(
      {
        title: ['', Validators.compose(
          [Validators.required, Validators.maxLength(60)]
        )],
        artist: ['', Validators.required],
        genre: ['', Validators.compose(
          [Validators.required, Validators.maxLength(45)]
        )],
        label: ['', Validators.compose(
          [Validators.required, Validators.maxLength(45)]
        )],
        trackCount: ['', Validators.compose(
          [Validators.required, Validators.pattern(/^[0-9]+$/),
            Validators.min(1), Validators.max(50)]
        )],
        imageUrl: ['', Validators.compose(
          [Validators.required, Validators.maxLength(500)]
        )],
      }
    );

    this.getAllAlbums();
    this.getAllArtists();
  }

  get title() {
    return this.addForm.get('title');
  }

  get artist() {
    return this.addForm.get('artist');
  }

  get genre() {
    return this.addForm.get('genre');
  }

  get label() {
    return this.addForm.get('label');
  }

  get trackCount() {
    return this.addForm.get('trackCount');
  }

  get imageUrl() {
    return this.addForm.get('imageUrl');
  }

  getAllAlbums(): void {
    this.localAlbums = [];
    this.backendService.getAllAlbums().subscribe(data => {

      // to see what we're getting back
      // data.body contains the array of items we're looking for
      console.log(data.body);

      // enhanced for loop to access each item
      // for each iteration, we create a new Album with those groups
      // we also need to create artist objects
      for (let album of data.body) {
        this.localAlbums.push(new Album(album.albumId,
                                        album.title,
                                        new Artist(album.artist.artistId,
                                                   album.artist.name,
                                                   album.artist.type,
                                                   album.artist.founded),
                                        album.genre,
                                        album.label,
                                        album.trackCount,
                                        album.imageUrl));
      }

      // to see what we're actually storing in our local array
      console.log(this.localAlbums);

      // notify Angular that the album collection has changed
      this.changeDetector.markForCheck();
    });
  }

  getAllArtists(): void {
    this.localArtists = [];
    this.backendService.getAllArtists().subscribe(data => {
      for (let artist of data.body) {
        this.localArtists.push(new Artist(artist.artistId,
          artist.name,
          artist.type,
          artist.founded
          ));
      };
      // sorting our array alphabetically prior to display
      // must be inside subscribe or it runs before the items come back
      this.localArtists.sort((a: Artist, b: Artist) => a.name.localeCompare(b.name));

      this.changeDetector.markForCheck();
    });
  }

  // to delete an individual album
  // retrieves the updated list after successful deletion
  // supposed to refresh the page with the updated list
  // TODO: debug the refresh
  deleteAlbum(album: Album): void {
    this.backendService.deleteAlbumInBody(album).subscribe(() => this.getAllAlbums());
  }

  chosenAlbumId: number = 0;

  chooseAlbum(album: Album): void {
    this.chosenAlbumId = album.albumId;

    this.addForm.setValue({
      title: album.title,
      artist: String(album.artist.artistId),
      genre: album.genre,
      label: album.label,
      trackCount: String(album.trackCount),
      imageUrl: album.imageUrl,
    });
  }

  cancelUpdate(): void {
    this.addForm.reset();
    this.chosenAlbumId = 0;
  }

  updateAlbum(): void {

    if (this.addForm.invalid || this.chosenAlbumId === 0) {
      return;
    }

    this.backendService.updateAlbumWithParams(new Album(this.chosenAlbumId,
                                                        this.title?.value!,
                                                        new Artist(
                                                          (Number(this.artist?.value!))),
                                                        this.genre?.value!,
                                                        this.label?.value!,
                                                        Number(this.trackCount?.value!),
                                                        this.imageUrl?.value!))
                                                        .subscribe(() => {
                                                          this.getAllAlbums();
                                                          this.cancelUpdate();
      });
  }

  // to post a new album
  addAlbum(): void {

    if (this.addForm.invalid) {
      return;
    }

    this.backendService.addAlbumInBody(new Album(0,
      this.title?.value!,
      new Artist(
        (Number(this.artist?.value!))),
      this.genre?.value!,
      this.label?.value!,
      Number(this.trackCount?.value!),
      this.imageUrl?.value!))
      .subscribe(() => {
        this.getAllAlbums();
        this.addForm.reset();
      });
  }

}
