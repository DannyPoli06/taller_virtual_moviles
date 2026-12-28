# Taller 01 - Android Nativo y Realidad Aumentada

- **Estudiante:** Daniel Díaz
- **Universidad:** Escuela Politécnica Nacional (EPN)
- **Materia:** Desarrollo de Aplicaciones Móviles

## Video demostrativo

Enlace al video (máximo 2 minutos): [Ver video demostrativo](PEGAR_AQUI_EL_ENLACE_DE_TU_VIDEO)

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

## Problemas que tuve y cómo los resolví

- **Bloqueo al instalar por USB en Xiaomi:** al principio Android Studio no me dejaba instalar la app en el celular por cable. Lo solucioné entrando a las opciones de desarrollador del teléfono y activando la opción "Instalar vía USB".
- **Diferentes versiones de Gradle:** como cada proyecto traía una versión distinta de Gradle, configuré ambos para que usen JDK 21 en Android Studio y con eso compilaron a la primera.
- **Detección del plano en ARCore:** cuando apuntaba a partes lisas o con poca luz tardaba en reconocer la superficie, así que probé en un lugar mejor iluminado moviendo el celular despacio y ahí ya detectó rápido.

## Capturas de evidencia

*(Espacio reservado para agregar las capturas del taller.)*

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