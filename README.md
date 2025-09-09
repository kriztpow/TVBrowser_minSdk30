# TV Browser (Android TV, minSdk 30)

Navegador básico para **Android TV** con:
- WebView optimizada para TV
- Cursor controlado con el mando (DPAD)
- Botón **MENU** del control remoto alterna **modo vertical/horizontal**
- Soporta almacenamiento DOM y contenido mixto

> 🔐 **Sobre "Acceder con Google":** Google bloquea el login en **WebView** por seguridad.
> Algunas páginas mostrarán "Este navegador no es seguro". En esos casos, usa navegador externo.

## Controles (mando)
- Flechas: mover cursor
- OK/Enter: click
- Back: atrás en historial
- **Menu**: alterna orientación (vertical/horizontal)

## CI
Workflow en `.github/workflows/android.yml` (Gradle 8.7 sin wrapper).
