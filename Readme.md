# 🎬 Movie Explorer App

## 👩‍💻 Student
- Nume: ALEXE ALEXANDRA FLORENTINA
- Grupă: SSA-1A

---

# 📌 Descriere proiect

Movie Explorer este o aplicație Android dezvoltată în Kotlin care permite utilizatorilor să caute filme folosind API-ul OMDb, să vizualizeze detalii despre acestea și să salveze filmele favorite local.

Aplicația este construită folosind tehnologii moderne Android:
- Jetpack Compose
- Navigation Compose
- Retrofit
- Room Database
- Coroutines

---

# 🚀 Funcționalități principale

## 🔍 Search Movies

Utilizatorul poate introduce titlul unui film, iar aplicația:
- trimite request către OMDb API
- afișează lista de rezultate
- afișează:
    - titlul filmului
    - anul
    - posterul

---

## 📄 Movie Details

Pentru fiecare film sunt afișate:
- titlul
- anul apariției
- rating IMDb
- descrierea 
- posterul

Utilizatorul poate marca filmul ca favorit.

---

## ❤️ Favorites

Filmele favorite sunt salvate local folosind Room Database.

Utilizatorul poate:
- vedea lista filmelor favorite
- elimina filme din favorite

---

# 📱 Screenshots

## 🔍 Search Screen

Exemplu căutare pentru „Batman”.

![Search Screen](screenshots/search.png)

---

## 📄 Details Screen

Detalii complete despre film.

![Details Screen](screenshots/details.png)

---

## ❤️ Favorites Screen

Lista filmelor favorite salvate local.

![Favorites Screen](screenshots/favorites.png)

---

# 🧭 Navigație

Aplicația conține 3 ecrane principale:
- Search Screen
- Details Screen
- Favorites Screen

Flux navigare:
- Search Screen → Details Screen
- Search Screen → Favorites Screen
- Favorites Screen → Details Screen

Navigarea este implementată folosind Navigation Compose.

---

# 🏗️ Arhitectură

Aplicația folosește arhitectura **MVVM + Repository Pattern**.

## Ce înseamnă MVVM?

MVVM vine de la:

```text
Model - View - ViewModel
```

În această aplicație:

- **Model** reprezintă clasele de date ale aplicației, precum `Movie`, `MovieDetails`, `MovieDto`, `MovieDetailsDto` și `FavoriteMovieEntity`.
- **View** reprezintă ecranele aplicației realizate cu Jetpack Compose: `SearchScreen`, `DetailsScreen` și `FavoritesScreen`.
- **ViewModel** este clasa `MovieViewModel`, care gestionează starea aplicației și logica dintre interfață și date.

## Fluxul aplicației

```text
UI / Screens
     ↓
MovieViewModel
     ↓
MovieRepository
     ↓
API OMDb / Room Database
```

Rezultatul se întoarce apoi înapoi către interfață:

```text
API OMDb / Room Database
     ↓
MovieRepository
     ↓
MovieViewModel
     ↓
UI / Screens
```

## Repository Pattern

Repository Pattern este folosit pentru a separa logica aplicației de sursele de date.

În proiect, `MovieRepository` este responsabil pentru:
- căutarea filmelor în OMDb API
- încărcarea detaliilor unui film
- salvarea filmelor favorite în Room Database
- citirea filmelor favorite din baza locală
- ștergerea filmelor din favorite

Astfel, ecranele aplicației nu comunică direct cu API-ul sau cu baza de date. Ele comunică doar cu `MovieViewModel`, iar `MovieViewModel` comunică mai departe cu `MovieRepository`.


Structură proiect:

```text
data/
├── remote/
├── local/
├── model/
└── repository/

ui/
├── screens/
└── theme/

viewmodel/
```

---

# 🌐 Integrare API

Aplicația utilizează OMDb API:
https://www.omdbapi.com/

Exemplu request:

```text
https://www.omdbapi.com/?apikey=XXXX&s=batman
```

Tehnologii utilizate:
- Retrofit
- Gson Converter
- Coroutines
- suspend functions

---

# 💾 Room Database

Room Database este utilizat pentru:
- salvarea filmelor favorite
- persistarea locală a datelor

Componente implementate:
- `@Entity`
- `@Dao`
- `@Database`

Operații disponibile:
- insert
- delete
- getAll
- check favorite

---

# 🧼 Input Sanitization

Pentru prevenirea problemelor de input:
- utilizarea `trim()` pentru eliminarea spațiilor inutile
- normalizarea textului introdus
- prevenirea SQLite Injection prin utilizarea Room

Exemplu query:

```kotlin
@Query("DELETE FROM favorite_movies WHERE imdbID = :id")
```

---

# 🎨 UI & Design

Interfața aplicației este realizată folosind:
- Jetpack Compose
- Material 3
- Dark Theme custom
- Card-based UI

Pentru imagini:
- Coil
- placeholder pentru imagini lipsă

---

# ⚙️ Tehnologii utilizate

- Kotlin
- Jetpack Compose
- Navigation Compose
- Retrofit
- Gson
- Room Database
- KSP
- Coroutines
- Coil

---

# 🎯 Concluzie

Aplicația îndeplinește toate cerințele proiectului:
- UI modern realizat în Compose
- multiple ecrane și navigație
- integrare API
- persistare locală folosind Room
- arhitectură MVVM
- utilizarea tehnologiilor moderne Android