import { Component, ChangeDetectorRef} from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { BackendService } from '../../services/backend.service';
import { Album } from '../../models/album';
import { Artist } from '../../models/artist';

@Component({
  imports: [],
  selector: 'app-album-details',
  styleUrl: './album-details.component.css',
  templateUrl: './album-details.component.html',
})
export class AlbumDetailsComponent {
  // this will hold the album we get via ID so we can display it
  localAlbum: Album = new Album();

  // injection our backend service
  constructor(private backendService: BackendService,
              private activeRoute: ActivatedRoute,
              private changeDetector: ChangeDetectorRef) {
    // retrieve the album ID from the URL
    const albumId: number = Number(this.activeRoute.snapshot.params['id']);

    // getting a single album via ID and storing it in localAlbum
    this.backendService.getAlbumById(albumId).subscribe(data => {
      this.localAlbum = new Album(
        data.body.albumId,
        data.body.title,
        new Artist(data.body.artist.artistId,
          data.body.artist.name,
          data.body.artist.type,
          data.body.artist.founded
        ),
        data.body.genre,
        data.body.label,
        data.body.trackCount,
        data.body.imageUrl
      );

      // notify Angular that the album data has changed
      this.changeDetector.markForCheck();
    });
  }
}
