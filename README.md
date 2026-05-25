<center>

# Informationshanteringsplans-verktyget (IHP-v)

</center>

<p align="center">
<img src="./bilder/Isolated_IHPv_logo_with_text_black.png" align="center"
alt="IHP-v logo" alt="Logo" width="180" height="80">
</p>

## **IHP-verktyget (IHP-v)** används för att hantera det som behövs för att digitalisera informationshanteringsplanen. Den utgör grunden för informationsstyrningen av verksamsamhetsinformationen. IT-stödet är uppdelat i fyra huvudkomponenter:


### **Modellbyggaren**
[![Modellbyggaren](./bilder/thumbnails/startsida_thumb.png)](./bilder/startsida.png)

#### Funktioner för klassificeringsstruktur, administration av strukturmodeller och koppling av informationshanteringsregler för att bygga upp informationshanteringsplanen.


### **Regelbank**
[![Regelbank](./bilder/thumbnails/gallringsregel_thumb.png)](./bilder/gallringsregel.png)
#### Informationshanteringsregler (ex: gallringsregler, arkiveringsregler)


### **Informationsredovisning**
[![Regelbank](./bilder/thumbnails/rapportvy_thumb.png)](./bilder/rapportvy.png)
#### Innehåller funktioner för rapporter utifrån information i de olika komponenterna såsom klassificeringsstruktur, informationshanteringsplan och strukturmodeller.


### **Egna element**

#### Dynamisk möjlighet att utöka IHP.
[![Regelbank](./bilder/thumbnails/egnaelement_thumb.png)](./bilder/egnaelement.png)


## Byggt med

![Static Badge](https://img.shields.io/static/v1?label=React&message=18.2.0&color=informational?style=for-the-badge&logo=react)
![Static Badge](https://img.shields.io/static/v1?label=MUI%20Core&message=6.0.0&color=informational?style=for-the-badge&logo=mui)
![Static Badge](https://img.shields.io/static/v1?label=Redux-Toolkit&message=1.9.1&color=informational?style=for-the-badge&logo=redux)
![Static Badge](https://img.shields.io/static/v1?label=Webpack&message=5.96.1&color=informational?style=for-the-badge&logo=webpack)
![Static Badge](https://img.shields.io/static/v1?label=Typescript&message=5.6.3&color=informational?style=for-the-badge&logo=typescript)
![Static Badge](https://img.shields.io/static/v1?label=Spring%20Boot&message=2.0.8&color=informational?style=for-the-badge&logo=springboot)
![Static Badge](https://img.shields.io/static/v1?label=Postgresql&message=42.7.6&color=informational?style=for-the-badge&logo=postgresql)


## Kom igång (Demomiljö)

Projektet består av Java Spring Boot, React/Typescript och Postgresql. 

> [!IMPORTANT]
> Denna `docker-compose.yml` är **endast för lokal demomiljö/utvärdering**. Den är inte säkrad för produktion (saknar TLS, använder standardlösenord).

Databasen är förkonfigurerad med exempeldata.

### Förutsättningar
* Docker / Docker Compose

### Starta lokal demo
1. `git clone https://github.com`
2. `docker compose up`
3. Web: http://localhost:8081/ | DB: http://localhost:8082/

## Produktionssättning & Bidrag

Vi välkomnar Pull Requests för att göra verktyget produktionsmoget!

För skarp produktion, anpassa Docker-miljön med reverse proxy och flytta konfigurationer till en `.env`-fil.

*Notera: Större interna uppdateringar pågår. Vänligen öppna en Issue vid förslag på större strukturella ändringar.*

### Förutsättningar

![Postgresql](https://img.shields.io/static/v1?label=Postgresql&message=42.7.6&color=informational?style=for-the-badge&logo=postgresql)

![Java](https://img.shields.io/static/v1?label=Java&message=17%2B+&color=informational?style=for-the-badge&logo=openjdk)

![React](https://img.shields.io/static/v1?label=React&message=18&color=informational?style=for-the-badge&logo=react)

![Docker Compose](https://img.shields.io/static/v1?label=Docker%20Compose&message=v2.35.1&color=informational?style=for-the-badge&logo=docker)

<details><summary><b>Installationsinstruktioner</b></summary>

1. Se till att Docker Compose är installerat (https://docs.docker.com/compose/install/)

2. Klona ner repot:

    ```sh
    git clone https://github.com/migrationsverket/ihpv.git
    ```

3. Bygg med hjälp av Docker Compose:

   ```sh
   docker compose up
   ```

4. Öppna webapplikationen:

   ```js
   http://localhost:8081/
   ```

5. Vill du titta i databasen genom pgadmin4 öppna:

   ```sh
   http://localhost:8082/
   ```

</details>

## License

Distributed under the CC0 1.0 Universal License. See <a href="LICENSE.txt">`LICENSE`</a> for more information.




