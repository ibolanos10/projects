// generate a class using -- ng generate class models/artist

// this is not a component but rather a data model
// for things coming back from/going to our database

export class Artist {
  // TypeScript supports explicit type declarations
  // and automatic type inference.
  // Class properties are public by default.
  // Keeping properties public allows direct access
  // when working with components and forms.
  artistId: number;
  name: string;
  type: string;
  founded: number;

  // Default parameter values allow us to create
  // either an empty or populated Artist object
  constructor(artistId: number = 0,
              name: string = '',
              type: string = '',
              founded: number = 0) {
    this.artistId = artistId;
    this.name = name;
    this.type = type;
    this.founded = founded;
  }

  // TypeScript can infer return types
  // some exceptions to this arise here and there
  // good to get in the habit

  // Explicit return type
  // get artistId(): number {
  //   return this.#artistId;
  // }

  // Inferred return type
  // get artistId() {
  //   return this.#artistId;
  // }

}
