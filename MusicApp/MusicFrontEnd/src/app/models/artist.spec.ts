import { Artist } from './artist';

describe('Artist', () => {
  it('should create an instance', () => {
    expect(new Artist()).toBeTruthy();
  });

  it('should initialize default values', () => {
    const artist = new Artist();

    expect(artist.artistId).toBe(0);
    expect(artist.name).toBe('');
    expect(artist.type).toBe('');
    expect(artist.founded).toBe(0);
  });

  it('should initialize with provided values', () => {
    const artist = new Artist(
      1, 'Linkin Park', 'Rock', 1996
      );

    expect(artist.artistId).toBe(1);
    expect(artist.name).toBe('Linkin Park');
    expect(artist.type).toBe('Rock');
    expect(artist.founded).toBe(1996);
  });

});
