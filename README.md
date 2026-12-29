# Taller 01 - Android Nativo y Realidad Aumentada

- Daniel Díaz


## Video demostrativo
- VIDEO PRIMERA APP
https://github.com/user-attachments/assets/39e04862-b206-47b3-981a-4806124ed628

- VIDEO SEGUNDA APP (arcore)

- permite tocar la pantalla y colocar un modelo 3D al instante sin esperar primero a que ARCore termine de escanear toda la superficie. Al principio lo ubica a una distancia aproximada y, al mover el celular, corrige solo su posición exacta en el espacio real.

https://github.com/user-attachments/assets/d8375657-385f-462e-85e1-98d8ffda0d8b


- hace que los objetos reales (por ejemplo, mi mano o un mueble) tapen al modelo 3D cuando pasan por delante
  
https://github.com/user-attachments/assets/f6e86c59-fa24-4f16-8952-36d26181efb5


## Contenido del repositorio

En este repositorio están las dos aplicaciones del taller junto con los APKs generados:

- `app_nativa_kotlin/`: primera app nativa en Kotlin con Jetpack Compose. Muestra mi nombre, una foto del Edificio 21 de la EPN, un cuadro para escribir un mensaje, un botón para guardarlo y otro para pasar a una segunda pantalla.
- `hello_ar_kotlin/`: ejemplo Hello AR de Google en Kotlin personalizado con un panel arriba con mi nombre, contador de objetos colocados, botón para cambiar el tamaño del modelo 3D, botón para limpiar la escena y textos en español.
- `apks/`: los dos APKs generados (`app-nativa-debug.apk` y `hello-ar-debug.apk`).

## Herramientas utilizadas

- Android Studio con JDK 21 y Android SDK (ADB configurado)
- Kotlin y Jetpack Compose para la primera aplicación
- ARCore SDK para la aplicación de realidad aumentada
- Pruebas hechas en mi celular Xiaomi 17T (con Google Play Services for AR) y en el emulador Pixel 9a

## Cómo ejecutar las aplicaciones

### 1. App nativa (`app_nativa_kotlin`)
1. Abrir la carpeta `app_nativa_kotlin` en Android Studio y esperar a que cargue Gradle.
2. Conectar el celular por USB con la depuración activada (o abrir el emulador).
3. Presionar el botón **Run** para instalar y abrir la app.

### 2. App de Realidad Aumentada (`hello_ar_kotlin`)
1. Abrir la carpeta `hello_ar_kotlin` en Android Studio y esperar a que sincronice el proyecto.
2. Conectar un celular compatible con ARCore.
3. Darle a **Run**, aceptar el permiso de cámara, mover el teléfono despacio apuntando a una mesa o al piso hasta que salgan los puntos, y tocar la pantalla para poner el modelo 3D.


#### Opciones del botón de configuración (ícono de engranaje)
En la esquina superior derecha de la app de ARCore aparece un botón de engranaje con dos opciones adicionales:
- **Depth API (Profundidad):** sirve para que la app entienda qué objetos reales están más cerca y cuáles están más lejos de la cámara. Dentro tiene dos casillas:
  - **Activar profundidad:** hace que los objetos reales (por ejemplo, mi mano o un mueble) tapen al modelo 3D cuando pasan por delante, para que se vea más realista en vez de quedar siempre dibujado encima.
  - **Mostrar mapa de profundidad:** pinta la cámara con colores (parecido a una cámara térmica) para mostrar qué zonas detecta más cerca y cuáles más lejos.
- **Instant Placement (Ubicación instantánea):**
  - **Activar ubicación instantánea:** permite tocar la pantalla y colocar un modelo 3D al instante sin esperar primero a que ARCore termine de escanear toda la superficie. Al principio lo ubica a una distancia aproximada y, al mover el celular, corrige solo su posición exacta en el espacio real.


## Problemas que tuve y cómo los resolví

- **Bloqueo al instalar por USB en Xiaomi:** al principio Android Studio no me dejaba instalar la app en el celular por cable. Lo solucioné entrando a las opciones de desarrollador del teléfono y activando la opción "Instalar vía USB".
- **Diferentes versiones de Gradle:** como cada proyecto traía una versión distinta de Gradle, configuré ambos para que usen JDK 21 en Android Studio y con eso compilaron a la primera.
- **Detección del plano en ARCore:** cuando apuntaba a partes lisas o con poca luz tardaba en reconocer la superficie, así que probé en un lugar mejor iluminado moviendo el celular despacio y ahí ya detectó rápido.

## Capturas de evidencia

- .Fase 1 — Configuración del entorno
   <img width="800" height="600" alt="01_sdk_platforms" src="https://github.com/user-attachments/assets/332044b8-d1bd-4d7d-8bcb-8544f77c1ce4" />
   <img width="800" height="600" alt="02_sdk_tools" src="https://github.com/user-attachments/assets/207dfcae-cf4f-4d0d-acff-03d64f8df17c" />
   <img width="800" height="600" alt="03_gradle_jdk" src="https://github.com/user-attachments/assets/b66d85fa-41b3-4686-9b6a-378ef451e4a4" />
   <img width="800" height="600" alt="05_emulador_pixel9a" src="https://github.com/user-attachments/assets/da4cca3c-97bb-40f9-b7a6-4db7e68efca3" />
  
-  Fase 2 — Primera aplicación nativa 
  <img width="300" height="600" alt="07_app_nativa_accion_xiaomi" src="https://github.com/user-attachments/assets/989f4124-f600-4a61-a2eb-9ef4b0635fd5" />
  <img width="300" height="600" alt="08_app_nativa_segunda_pantalla_xiaomi" src="https://github.com/user-attachments/assets/f2af0124-c6ca-4018-9f2a-dc661b60f6f8" />
  <img width="300" height="600" alt="09_app_nativa_xiaomi17t" src="https://github.com/user-attachments/assets/6fba9901-a50b-4924-8f83-ddbe7b5bfd3a" />

-  Fase 3 — Realidad aumentada
<img width="300" height="600" alt="WhatsApp Image 2026-12-27 at 10 25 45 PM (1)" src="https://github.com/user-attachments/assets/3c8002c0-738c-4a2c-a797-ef00dfca0cdd" />
<img width="300" height="600" alt="WhatsApp Image 2026-12-27 at 10 25 45 PM (2)" src="https://github.com/user-attachments/assets/3b52defd-f098-4ed3-9872-f3129f288cab" />
<img width="300" height="600" alt="WhatsApp Image 2026-12-27 at 10 25 45 PM" src="https://github.com/user-attachments/assets/c8d340f6-9d4e-4886-bcb2-788609daa46b" />


## Preguntas de reflexión

1. **¿Qué diferencias encontró entre el desarrollo nativo y Flutter e Ionic?**  
   En Android nativo con Kotlin se trabaja directo con las herramientas oficiales de Android, por lo que la app va muy fluida y es más fácil usar cosas del teléfono como la cámara y ARCore, aunque solo sirve para Android. En cambio, Flutter e Ionic permiten hacer una sola app para Android e iOS; Flutter tiene buen rendimiento pero necesita plugins para cosas nativas, mientras que Ionic usa tecnologías web y es más sencillo para pantallas normales, pero no rinde igual para 3D o realidad aumentada.

2. **¿Qué función cumplen Gradle y Android SDK?**  
   Gradle es el que se encarga de descargar las librerías que pide el proyecto, compilar todo el código y armar el archivo APK. El Android SDK trae las herramientas necesarias de cada versión de Android, el emulador y el ADB para poder conectar y probar las apps en el celular.

3. **¿Qué sensores utiliza una aplicación de realidad aumentada?**  
   Utiliza sobre todo la cámara para ver el lugar donde estamos y sensores de movimiento como el acelerómetro y el giroscopio para saber hacia dónde movemos o giramos el celular en todo momento.

4. **¿Qué función cumple ARCore?**  
   ARCore junta lo que ve la cámara con el movimiento del teléfono para reconocer superficies planas como pisos o mesas, calcular la luz del lugar y hacer que los objetos 3D que ponemos se queden quietos en esa posición como si estuvieran ahí de verdad.

5. **¿Qué aplicación empresarial podría desarrollar utilizando realidad aumentada?**  
   Una app para un negocio de muebles donde el cliente pueda enfocar la sala o el cuarto de su casa con la cámara y probar cómo quedaría un sofá o un escritorio con su tamaño real antes de comprarlo.
