# Android Developer Assignment 📱

## Overview
This project is an Android application built for the assignment.  
It demonstrates *MVVM architecture, **API integration with Retrofit, **Room database, **WorkManager, and **Paging 3*.

---

## Features ✨
1. *User List (Reqres API)*
    - Fetches paginated user list
    - Displays first name, last name, avatar
    - Floating button → Add User

2. *Add User*
    - Submit user info via form
    - Works offline → saves to Room
    - Background sync with WorkManager

3. *Movie List (TMDB API)*
    - Fetches trending movies
    - Displays poster, title, release date
    - Supports infinite scroll (Paging 3)

4. *Movie Detail*
    - Shows title, overview, release date, poster

---

## Tech Stack ⚙
- *Kotlin*
- *MVVM Architecture*
- *Retrofit + OkHttp*
- *Room (local DB)*
- *WorkManager*
- *Paging 3*
- *Coil (image loading)*
- *Material Components (UI)*

---

## API References 🌐
- [Reqres API](https://reqres.in/) → Users
- [TMDB API](https://developers.themoviedb.org/3) → Movies
 

---

## Setup Instructions 🛠
1. Clone repo:
   ```bash
   git clone https://github.com/SheebaKauser/Android-assignment.git