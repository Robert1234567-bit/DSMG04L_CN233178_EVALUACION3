AprendeApp - Instrucciones rápidas
----------------------------------
Este ZIP contiene el módulo `app` listo para pegar en un proyecto Android Studio.
Para usarlo **rápido**:
1. Crea un nuevo proyecto Android Studio (Empty Activity, Kotlin, minimum SDK 24).
2. Cierra Android Studio.
3. Reemplaza la carpeta `app` del proyecto nuevo con la carpeta `app` de este ZIP.
4. Abre Android Studio y sincroniza Gradle.
5. En `RetrofitClient.kt` cambie la constante BASE_URL por la de su MockAPI (p. ej. https://<tu>.mockapi.io/api/v1/).
6. Habilite `kapt` si utiliza Glide con anotaciones o elimine la línea kapt si no lo usa.

Nota: Este paquete está pensado para acelerar el montaje; puede faltar configuración de Gradle a nivel proyecto.
