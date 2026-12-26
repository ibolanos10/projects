import { Routes } from '@angular/router';
import { AlbumsComponent} from './components/albums/albums.component';
import { ArtistsComponent} from './components/artists/artists.component';
import { AlbumDetailsComponent} from './components/album-details/album-details.component';

// to load different components into router-outlet
export const routes: Routes = [
  {
    // what URL suffix will place this component in router-outlet
    // if you use an empty string for the path,
    // this route will load by default or when the user navigates
    // to the root URL
    path: '',
    // what component to load
    component: AlbumsComponent
  },
  {
    path: 'artists',
    component: ArtistsComponent
  },
  {
    path: 'album/details/:id',
    component: AlbumDetailsComponent
  },
  {
    // this is a default route that will load our AlbumsComponent
    // if someone navigates to a bogus URL at the root level
    path: '**',
    component: AlbumsComponent
  }
];
