# RVC-Droid — DAW Android per RVC Portable

Editor vocale Android con interfaccia in stile AudioLab (graphite, accento rosso, griglia di
strumenti): registra, monta e rifinisce spot vocali e dialoga con **RVC Portable** su PC tramite
una cartella **Dropbox** condivisa (`/TestRVC`). Il telefono registra e monta, il PC applica
RVC/mastering pesanti e restituisce le tracce; i parametri e lo stato del PC sono controllabili
dall'app anche da lontano.

## Repository

- Sorgenti: <https://github.com/Nicotina4ever/rvc-droid>
- APK firmato: `RVC-Droid-4.1.apk` nella [release v4.1](https://github.com/Nicotina4ever/rvc-droid/releases/tag/v4.1), non versionato nel repository.
- **Posizione locale**: in questa postazione il progetto è in `K:\AI\rvc-portable\android` (repository Git separato `rvc-droid`, accanto al repo PC). Su GitHub restano due repository distinti: `rvc-portable` e `rvc-droid`.
- **Non versionati**: build, cache Gradle, APK e keystore. I modelli `.pth` restano sul PC: l'app non richiede modelli ONNX e non include pesi.
- Istruzioni pratiche: [ISTRUZIONI.md](ISTRUZIONI.md)
- Firma release: in locale usa `app/release.jks` + eventuale `keystore.properties` (entrambi
  gitignored); su un clone pulito `assembleRelease` produce un APK non firmato e `assembleDebug`
  funziona normalmente.

## Funzionalità

| Area | Cosa include |
|---|---|
| **Home** | griglia strumenti in stile AudioLab (Registra, Tracce, Voce RVC, Studio, Mixer, Cloud, Video, Gobbo), stato Dropbox/PC e file recenti |
| **Studio (unico)** | trasporto, **tracce creabili e armabili**, timeline con clip, registrazione nella traccia armata, mixer strip, video di riferimento opzionale, gobbo, plugin rack |
| **Timeline** | editor WAV, trim/silence/cut/copy/paste/undo, player, esportazione regioni (integrato nello Studio) |
| **Mixer** | fino a 32 tracce, volume/pan/mute/solo/ducking, render mono/stereo, LUFS (integrato nello Studio) |
| **Video** | player Media3/ExoPlayer sincronizzato con la timeline, riferimento per doppiaggio (pannello opzionale nello Studio) |
| **Gobbo** | teleprompter full-screen con scroll automatico, specchio, libreria script locale (nello Studio) |
| **Plugin rack** | catena master inseribile: gate → EQ voce/musica → compressore → limiter → riverbero → master, bypass per modulo, preset di fabbrica e preset utente salvabili |
| **Cloud** | RVC remoto via Dropbox, bundle progetto `.rvcdaw.zip`, controllo remoto PC (`status.json` + `config.json`), sincronizzazione parametri |
| **RVC remoto** | conversione sul PC con i `.pth` originali: upload in `AudioIn`, `config.json` aggiornato dal telefono, attesa in `AudioOut`, rientro automatico in timeline; pulsante **RECUPERA DA AUDIOOUT** se l'app era chiusa o il polling è scaduto |

> Dalla 4.1 la schermata iniziale è **Home**, con la griglia degli strumenti e i take recenti.
> La barra inferiore ha Home, Registra, Tracce, Voce e Cloud; Studio, Timeline, Mixer, Video e
> Gobbo sono raggiungibili dalla Home o dal menu **Altro**. Le tracce si creano con **+ TRACCIA**
> e si armano col pulsante **ARMA**; la registrazione finisce nella traccia armata.

## Build

Requisiti: JDK 17 (`JAVA_HOME`), Android SDK/NDK in `local.properties` (es. `sdk.dir=F:\\Android\\SDK`).

```bat
gradlew.bat assembleDebug
gradlew.bat assembleRelease
gradlew.bat :app:copyRelease      :: copia l'APK firmato in app-release.snapshot.apk
gradlew.bat testDebugUnitTest
```

Output: `app/build/outputs/apk/debug/app-debug.apk` e
`app/build/outputs/apk/release/app-release.apk` (firmato con `app/release.jks`).

## Flusso con il PC

1. PC: RVC Portable → **Cloud → Rileva Dropbox → Attiva preset** (crea `AudioIn`, `AudioOut`,
   `config.json`, `modelli.txt`, `status.json`).
2. Telefono: **Cloud → RVC remoto**, inserisci App Key/token Dropbox, sincronizza `modelli.txt`.
3. Telefono: **Home → Voce RVC** (o **Registra → Voce**): scegli la clip, eventualmente
   **SCARICA PARAMETRI DAL PC**, poi **CONVERTI CON RVC**. La scheda mostra le 4 fasi
   (clip/parametri → invio Dropbox → conversione PC → rientro in timeline); il risultato rientra
   da `AudioOut/<stesso nome>.wav` e viene aggiunto in automatico alla timeline, mutando
   l'originale se l'opzione è attiva.
4. Se la conversione finisce mentre l'app è chiusa, o il polling di 3 minuti scade:
   **RECUPERA DA AUDIOOUT** scarica l'ultimo WAV e lo rimette in timeline.
5. Telefono: **Cloud → Controllo PC** per vedere ONLINE/OFFLINE, coda, modello e per inviare nuovi
   parametri al PC (pitch, metodo F0, index rate, protezione, formattazione).
6. Telefono: **Cloud → Progetti** per caricare/scaricare il bundle completo del progetto su
   `/TestRVC/Projects` (continui il montaggio su un altro dispositivo o archivi sul PC).

Nessuna porta del PC è esposta: il dialogo passa solo dal client Dropbox desktop.

## Struttura

```text
app/src/main/java/com/rvc/droid/
├─ ui/                 # schermate DAW (studio, editor, mixer, video, prompter, cloud)
├─ ui/components/      # design system condiviso (RvcUI, meter, waveform, pannelli FX)
├─ ui/theme/           # palette Graphite Studio (charcoal + rosso AudioLab + blu cloud)
├─ ui/simple/          # Home, Registra, Tracce, Voce RVC
├─ ui/plugins/         # plugin rack + preset di fabbrica/utente
├─ ui/project/         # ProjectManager, ProjectBundle (.rvcdaw.zip)
├─ cloud/              # DropboxClient, stato PC (status.json)
├─ audio/              # WavEditor, WavPlayer, NativeAudioBridge
├─ services/           # foreground service audio
└─ cpp/                # motore RVC ONNX + TrackMixer nativo
```

I modelli (`*.pth`) **non sono versionati**: restano sul PC e vengono usati direttamente da RVC Portable. L'app non richiede `.onnx`: la vecchia pipeline ONNX locale è disattivata e `Necessari/`/`Dataset_spot/` sono stati rimossi; in `tools/` restano solo gli script legacy di conversione. Vedi `AGENTS.md` per i vincoli operativi.

## Pulizia locale

La cartella di lavoro contiene solo sorgenti, Gradle wrapper, `app/release.jks` e l'APK finale `RVC-Droid-4.1.apk`. Build, `.cxx`, `.gradle`, IDE e archivio ONNX sono stati rimossi: si rigenerano con `gradlew.bat`.
