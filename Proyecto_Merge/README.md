# Proyecto Merge: Fusión de LogoIDE + Core Robusto

Este proyecto combina la interfaz moderna de "Proyecto_Logo" con el motor de ejecución estable de "Proyecto".

## 🚀 Instrucciones para WSL / Ubuntu

### 1. Prerrequisitos
Asegúrate de tener Java y Make instalados:
```bash
sudo apt update
sudo apt install default-jdk make
```

### 2. Compilar
Sitúate en la carpeta `Proyecto_Merge` y ejecuta:
```bash
make
```
Esto creará una carpeta `bin/` con los compilados y copiará los recursos (`Media/`).

### 3. Ejecutar
Para iniciar la interfaz gráfica:
```bash
make run
```
*Nota: Debes tener un servidor X (como VcXsrv o WSLg) configurado para ver ventanas gráficas desde WSL.*

### 4. Limpiar
Para borrar archivos generados:
```bash
make clean
```

## 🛠 Detalles de la Fusión

### Componentes
- **UI (Interfaz)**: Basada en `LogoIDE.java` de "Proyecto_Logo", adaptada para usar SwingWorker (hilos) y no congelarse durante dibujos complejos.
- **Core (Lógica)**: Toma `Code.java`, `Parser.java` y compañía de "Proyecto". Se modificó `Code.java` para incluir una bandera de `forcedStop` que permite detener bucles infinitos.

### Novedades
- **Botón "Limpiar / Detener"**: Ahora realmente detiene la ejecución del intérprete, incluso en bucles `while(true)` o espirografos largos.
- **Renderizado**: Usa `Graphics2D` con Anti-aliasing para trazos suaves.

## 🧪 Pruebas Sugeridas

### Prueba 1: Cuadrado Simple
```java
procedure cuadrado(){
    for(i=0; i<4; i=i+1){
        AVANZAR[100];
        GIRAR[90];
    }
}
BAJAR[10];
cuadrado();
```

### Prueba 2: Espirografo (Stress Test)
```java
procedure espirografo(){
    for(i=0; i<300; i=i+1){
        COLOR[i*2, i*5, 255];
        AVANZAR[i*2];
        GIRAR[91];
    }
}
BAJAR[10];
espirografo();
```

### Prueba 3: Cancelación
1. Ejecuta el código del Espirografo.
2. Pulsa el botón rojo **LIMPIAR / DETENER** a mitad del dibujo.
3. El dibujo debe detenerse inmediatamente.
