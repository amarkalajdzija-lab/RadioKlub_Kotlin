# Radio Klub Travnik — Android aplikacija (Kotlin)

Potpuno statička Android aplikacija za pregled informacija o klubu. Nema baze,
nema prijave/naloga, nema dodavanja/brisanja - sav sadržaj se uređuje direktno
u kodu (Kotlin fajlovi), a aplikacija ga samo prikazuje.

## Ekrani

- **Početna** — logo, ime kluba i prečice ka ostalim ekranima
- **Članovi** — pregled članova kluba (ime, uloga, pozivni znak/klasa)
- **Galerija** — fotografije ubačene u projekat
- **Raspored** — sastanci i događaji
- **Linkovi** — korisne stranice radioamaterskih udruženja (otvaraju se u pretraživaču)

## Kako otvoriti projekat

1. Otvori **Android Studio**
2. **File → Open** → odaberi folder `DeltaAirsoft`
3. Sačekaj Gradle Sync
4. Pokreni na emulatoru ili telefonu (Shift+F10)

## Struktura projekta

```
app/src/main/java/ba/deltatravnik/airsoft/
├── DeltaApp.kt              # Application klasa
├── MainActivity.kt          # Glavni ekran sa bottom navigacijom
└── ui/
    ├── home/                  # HomeFragment (početna stranica)
    ├── members/                # MembersFragment + Member (statična lista)
    ├── gallery/                  # GalleryFragment + GalleryPhoto (statične slike)
    ├── events/                    # EventsFragment + EventItem (statična lista)
    └── links/                      # LinksFragment + LinkItem (statična lista)
```

## Kako uređivati sadržaj

Svaki ekran ima svoju listu direktno u kodu — nema baze, nema dijaloga za unos.
Samo otvoriš fajl, izmijeniš listu, sačuvaš i pokreneš aplikaciju ponovo.

### Članovi
`ui/members/MembersFragment.kt` → lista `members` u `onViewCreated`:
```kotlin
val members = listOf(
    Member(name = "Ime Prezime", role = "Operater", rank = "E7ABC"),
    // dodaj još ovdje...
)
```

### Galerija
`ui/gallery/GalleryFragment.kt` → lista `photos`. Prvo ubaci svoje slike u
`res/drawable` (imena: samo mala slova, brojevi, donja crta — npr. `slika_1.jpg`),
zatim ih referenciraj:
```kotlin
val photos = listOf(
    GalleryPhoto(R.drawable.slika_1),
    GalleryPhoto(R.drawable.slika_2),
)
```

### Raspored
`ui/events/EventsFragment.kt` → lista `events`:
```kotlin
val events = listOf(
    EventItem(title = "Naziv", location = "Lokacija", date = "15.07.2026."),
)
```

### Linkovi
`ui/links/LinksFragment.kt` → lista `links`:
```kotlin
val links = listOf(
    LinkItem(title = "Naziv", subtitle = "Opis", url = "https://..."),
)
```

## Zahtjevi

- Android Studio (Hedgehog 2023.1.1 ili noviji)
- JDK 17
- Minimalna Android verzija uređaja: Android 7.0 (API 24)
