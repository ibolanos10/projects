import {ChangeDetectorRef, Component} from '@angular/core';
import { FormsModule } from '@angular/forms';
import { BackendService } from '../../services/backend.service';
import { Artist } from '../../models/artist';
import { NgClass } from '@angular/common';

@Component({
  imports: [
    FormsModule,
    NgClass
  ],
  selector: 'app-artists',
  styleUrl: './artists.component.css',
  templateUrl: './artists.component.html',
})
export class ArtistsComponent {
  // to store a local copy of the DB information
  localArtists: any = [];

  chosenArtistId: number = 0;
  formName: string = '';
  formType: string = '';
  formFounded: string = '';

  canDelete: boolean = false;
  currentYear: number = new Date().getFullYear();

  constructor(private backendService: BackendService,
              private changeDetector: ChangeDetectorRef) {
    this.getAllArtists();
  }

  getAllArtists(): void {
    this.localArtists = [];
    this.backendService.getAllArtists().subscribe(
      // these are observer arguments
      // they dictate different responses based on success/failure

      // success MUST use next
      // value is lambda for what to do with the data
      {
        // next executes when the observable emits a response
        next: data => {
          for (let artist of data.body) {
            this.localArtists.push(new Artist(
              artist.artistId,
              artist.name,
              artist.type,
              artist.founded
            ));
          }
          this.changeDetector.markForCheck();
        },
        // failure must use error
        // value is lambda for what to do with the error data
        // error executes when the request fails
        error: errData => {
          console.info(errData);
        },
        // complete executes when the observable finishes successfully
        // complete does not execute after an error
        complete: () => console.log('Complete! All artists returned')
      }
    );
  }

  // this calls to the service to add a new artist to the database
  addNewArtist(): void {
    this.backendService
      .addNewArtist(new Artist(
        0,
        this.formName,
        this.formType,
        Number(this.formFounded)
      ))
      .subscribe(() => {
        this.getAllArtists();
        this.clearForm();
      });
  }

  updateArtist(): void {
    this.backendService
      .updateArtistWithParams(new Artist(
        this.chosenArtistId,
        this.formName,
        this.formType,
        Number(this.formFounded)
      ))
      .subscribe(() => {
        this.getAllArtists();
        this.clearForm();
      });
  }

  // deletes an individual artist when we click the delete button
  deleteArtist(): void {
    // set a temp artist value
    // by filtering our local array for the one whose ID matches
    const artistToDelete: Artist =
      this.localArtists.filter((artist: Artist) => {
        return artist.artistId === this.chosenArtistId
      })[0];

    // call the service to delete the one we selected
    this.backendService.deleteArtistById(artistToDelete)
      .subscribe(() => {
        this.getAllArtists();
        this.clearForm();
      });
  }

  // function when we click on a row to select an artist
  // this also disables the delete button
  // for any artist who has an associated album
  chooseArtist(artist: Artist): void {

    // disable deletion until we finish checking
    this.canDelete = false;

    this.backendService.getAllAlbums().subscribe(data => {

      // ignore an outdated response if another artist was selected
      if (this.chosenArtistId !== artist.artistId) {
        return;
      }

      // assume the artist can be deleted
      this.canDelete = true;

      for (let album of data.body) {
        if (album.artist.artistId === artist.artistId) {
          this.canDelete = false;
          break;
        }
      }

      this.changeDetector.markForCheck();
    });

    this.chosenArtistId = artist.artistId;
    this.formName = artist.name;
    this.formType = artist.type;
    this.formFounded = String(artist.founded);
  }

  clearForm(): void {
    this.chosenArtistId = 0;
    this.formName = '';
    this.formType = '';
    this.formFounded = '';
    this.canDelete = false;
  }
}
