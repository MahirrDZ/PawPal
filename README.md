# PawPal

## O projektu

PawPal je desktop aplikacija koja omogućava jednostavno upravljanje evidencijom pasa u skloništu. 

Aplikacija je razvijena u Javi koristeći Java Swing za grafički interfejs i MongoDB za trajno čuvanje podataka.

## Instalacija i pokretanje

Za pokretanje aplikacije potrebno je:

1. Klonirati ili preuzeti GitHub repozitorij.
2. Otvoriti projekat u IntelliJ IDEA.
3. Provjeriti da li su  MongoDB Driveri uključeni u projekat.
4. U Run Configuration, pod Environment variables, postaviti `MONGO_CONNECTION` sa adresom MongoDB konekcije.
5. Pokrenuti `Main.java`.

Podaci se čuvaju u bazi `PawPal`, unutar kolekcije `Psi`.

## Struktura projekta

- **Main.java** – pokretanje aplikacije i otvaranje glavnog prozora.
- **MongoDBConnection.java** – uspostavljanje konekcije sa MongoDB bazom podataka.
- **Dog.java** – klasa koja predstavlja psa, njegove atribute i pretvaranje objekta u MongoDB dokument.
- **DogCRUD.java** – CRUD operacije nad bazom i zapisivanje aktivnosti u log datoteku.
- **PawPal.java** – glavni grafički interfejs, prikaz pasa, pretraga, udomljavanje, statistika i generisanje izvještaja.
- **AddDog.java** – dodavanje i uređivanje pasa uz validaciju unesenih podataka.
- **PawPal.form i AddDog.form** – izgled i raspored elemenata grafičkog interfejsa.
- **Slike/** – direktorij koji sadrži slike različitih pasmina pasa.

## Mogućnosti aplikacije

- Dodavanje novih pasa uz validaciju unesenih podataka.
- Pregled i pretraživanje evidentiranih pasa po imenu.
- Uređivanje postojećih podataka.
- Brisanje pasa uz potvrdu korisnika.
- Evidentiranje udomljavanja pasa.
- Prikaz dodatnih informacija i slike pasmine odabranog psa.
- Prikaz ukupnog broja evidentiranih i dostupnih pasa.
- Generisanje statističkog izvještaja.
- Bilježenje aktivnosti korisnika.

## Način korištenja

Prilikom pokretanja aplikacije podaci iz baze automatski se učitavaju u tabelu. Klikom na određeni red prikazuju se detaljne informacije o odabranom psu.

Dodavanje i uređivanje vrši se kroz zaseban prozor za unos podataka. Svaki pas može imati jedan od tri statusa: Dostupan, Na liječenju ili Udomljen. Prilikom udomljavanja pas ostaje evidentiran u bazi, ali mu se mijenja status.

## Izvještaji i evidencija aktivnosti

Aplikacija koristi dvije tekstualne datoteke:

- **dogs.txt** – sadrži statistički pregled pasa prema statusu i veličini. Generiše se klikom na dugme za export, pri čemu se prethodni izvještaj zamjenjuje novim.
- **log.txt** – sadrži historiju dodavanja, uređivanja, brisanja i udomljavanja pasa, zajedno sa datumom i vremenom izvršene aktivnosti.

Obje datoteke generišu se automatski u radnom direktoriju aplikacije.

