# Colección de Figuras para Proyecto_Merge

## 1. POLÍGONOS REGULARES

### Triángulo
```java
COLOR[0, 150, 0];
for(i=0; i<3; i=i+1) {
    AVANZAR[150];
    GIRAR[120];
}
```

### Cuadrado
```java
COLOR[220, 0, 0];
for(i=0; i<4; i=i+1) {
    AVANZAR[100];
    GIRAR[90];
}
```

### Pentágono
```java
COLOR[0, 90, 220];
for(i=0; i<5; i=i+1) {
    AVANZAR[100];
    GIRAR[72];
}
```

### Hexágono
```java
COLOR[150, 0, 180];
for(i=0; i<6; i=i+1) {
    AVANZAR[100];
    GIRAR[60];
}
```

### Heptágono
```java
COLOR[100, 200, 50];
for(i=0; i<7; i=i+1) {
    AVANZAR[100];
    GIRAR[51.4285714286];
}
```

### Octágono
```java
COLOR[255, 120, 0];
for(i=0; i<8; i=i+1) {
    AVANZAR[100];
    GIRAR[45];
}
```

### Eneágono (Nonágono)
```java
COLOR[0, 180, 170];
for(i=0; i<9; i=i+1) {
    AVANZAR[100];
    GIRAR[40];
}
```

### Decágono
```java
COLOR[255, 255, 255]; // Invisible para mover
GIRAR[-90];
AVANZAR[160];
GIRAR[90];

COLOR[255, 10, 120];
for(i=0; i<10; i=i+1) {
    AVANZAR[100];
    GIRAR[36];
}
```

---

## 2. ESTRELLAS CÓNICAS

### Estrella de 5 Picos
```java
COLOR[255, 200, 0];
for(i=0; i<5; i=i+1) {
    AVANZAR[200];
    GIRAR[144];
}
```

### Estrella de David (6 Picos) - ESTILO PROYECTO
```java
procedure estrella()
{
    // Primera parte (Un triángulo/bucle)
    for(i=0;i<6;i=i+1){
        COLOR[255,0,0];
        AVANZAR[150];
        GIRAR[60];
    }
    // Segunda parte (Intersecciones)
    for(i=0;i<6;i=i+1){
        AVANZAR[-150];
        GIRAR[60];
        AVANZAR[150];
        GIRAR[-120];
    }
}

// Ejecución
AVANZAR[-70]; // Ajuste de posición
BAJAR[10];    // Bajar pincel
estrella();
```

---

## 3. ESPIRALES Y REGLAS

### Espiral Cuadrada
```java
dist = 10;
iter = 0;
COLOR[128, 0, 128]; 
while(iter < 25) {
    AVANZAR[dist];
    GIRAR[90];
    dist = dist + 10;
    iter = iter + 1;
}
```

### Regla Graduada
```java
// AJUSTE GLOBAL DE ORIENTACIÓN: Asumir Norte en vez de Este
GIRAR[90];

// --- POSICIONAMIENTO ---
COLOR[255, 255, 255]; // Invisible
GIRAR[90];    
AVANZAR[200]; 
GIRAR[180];   

COLOR[0, 0, 0]; // Negro

largoTotal = 400;
paso = 10;
pos = 0;
step = 0; // Contador de ciclo para evitar usar %

// Línea Base
AVANZAR[largoTotal];
AVANZAR[-largoTotal]; 

// Marcas
while(pos <= largoTotal) {
    GIRAR[90]; 
    
    // Lógica sin módulo (0-7)
    if (step == 0) {
        // Marca GRANDE (Cada 80px)
        AVANZAR[40]; AVANZAR[-40];
    } else {
        if (step == 4) {
             // Marca MEDIANA (Cada 40px)
             AVANZAR[30]; AVANZAR[-30];
        } else {
            if ((step == 2) || (step == 6)) {
                 // Marca CHICA (Cada 20px)
                 AVANZAR[20]; AVANZAR[-20];
            } else {
                 // Marca MINI (Cada 10px)
                 AVANZAR[10]; AVANZAR[-10];
            }
        }
    }

    GIRAR[-90];
    
    // Avanzar
    if (pos < largoTotal) {
        AVANZAR[paso];
    }
    pos = pos + paso;
    
    // Actualizar ciclo
    step = step + 1;
    if (step == 8) {
        step = 0;
    }
}
```

---

## 4. FRACTALES

### Árbol Binario
```java
procedure arbol(){
 if($1 > 4){
     AVANZAR[$1];
     GIRAR[20];
     // Rama Derecha
     COLOR[34, 139, 34]; // Verde Bosque
     arbol($1-10); // Reducir tamaño
     
     GIRAR[-40]; // Girar al otro lado (20 izq + 20 der)
     // Rama Izquierda
     COLOR[50, 205, 50]; // Verde Lima
     arbol($1-10);
     
     // Regresar
     GIRAR[20];
     COLOR[139, 69, 19]; // Café Tronco
     AVANZAR[(-1)*($1)];
 }
}

GIRAR[90]; // Plantar árbol
AVANZAR[-200]; // Mover base abajo
BAJAR[10];
COLOR[139, 69, 19];
arbol(80); // Iniciar Árbol tamaño 80
```

### Curva de Koch (Copo de Nieve)
```java
procedure segmento(){
    if($1==0){
        AVANZAR[$2];
    }
    if($1>=1){
        segmento($1-1, $2*0.33333333);
        GIRAR[60];
        segmento($1-1, $2*0.33333333);
        GIRAR[-120];
        segmento($1-1, $2*0.33333333);
        GIRAR[60];
        segmento($1-1, $2*0.33333333);
    }
}

procedure koch(){
    // Triangulo base para el copo
    segmento($1, $2);
    GIRAR[-120];
    segmento($1, $2);
    GIRAR[-120];
    segmento($1, $2);
}

// Posicionar
AVANZAR[-150];
GIRAR[90]; AVANZAR[100]; GIRAR[180]; // Subir un poco
BAJAR[10];
COLOR[0, 100, 255];
koch(3, 300); // Nivel 3, Tamaño 300
```

### Curva de Hilbert
```java
procedure hilbert(){
    // $1 = nivel, $2 = angulo, $3 = longitud
    if ($1 > 0) {
        GIRAR[$2];
        hilbert($1-1, (-1)*$2, $3);
        AVANZAR[$3];
        GIRAR[(-1)*$2];
        hilbert($1-1, $2, $3);
        AVANZAR[$3];
        hilbert($1-1, $2, $3);
        GIRAR[(-1)*$2];
        AVANZAR[$3];
        hilbert($1-1, (-1)*$2, $3);
        GIRAR[$2];
    }
}

COLOR[255, 255, 255]; // Invisible para posicionar
AVANZAR[-150]; // Centrar X (Ancho total 300)
GIRAR[90]; AVANZAR[-150]; GIRAR[-90]; // Centrar Y

COLOR[255, 0, 255]; // Color Magenta
BAJAR[10];

// Nivel 4 (Más densidad), Angulo 90, Longitud 20
// Ancho total = (2^4 - 1) * 20 = 15 * 20 = 300 px
hilbert(4, 90, 20);
```

### Estrella Fractal (Recursiva en Esquinas)
```java
procedure cuadradoRe(){
    // $1 = tamaño
    // IMPORTANTE: Variable global 'i' en for loop causa colisión en recursión.
    // SOLUCIÓN: Desenrollar el bucle (escribir 4 veces lo mismo explícitamente).
    
    // --- LADO 1 ---
    AVANZAR[$1];
    GIRAR[90];
    if ($1 > 10) {
        AVANZAR[ (-1) * ($1 * 0.166666) ]; 
        GIRAR[-90];
        AVANZAR[ $1 * 0.166666 ];
        GIRAR[90];
        cuadradoRe($1 * 0.333333);
        AVANZAR[ $1 * 0.166666 ];
        GIRAR[90];
        AVANZAR[ $1 * 0.166666 ];
        GIRAR[-90];
    }

    // --- LADO 2 ---
    AVANZAR[$1];
    GIRAR[90];
    if ($1 > 10) {
        AVANZAR[ (-1) * ($1 * 0.166666) ]; 
        GIRAR[-90];
        AVANZAR[ $1 * 0.166666 ];
        GIRAR[90];
        cuadradoRe($1 * 0.333333);
        AVANZAR[ $1 * 0.166666 ];
        GIRAR[90];
        AVANZAR[ $1 * 0.166666 ];
        GIRAR[-90];
    }

    // --- LADO 3 ---
    AVANZAR[$1];
    GIRAR[90];
    if ($1 > 10) {
        AVANZAR[ (-1) * ($1 * 0.166666) ]; 
        GIRAR[-90];
        AVANZAR[ $1 * 0.166666 ];
        GIRAR[90];
        cuadradoRe($1 * 0.333333);
        AVANZAR[ $1 * 0.166666 ];
        GIRAR[90];
        AVANZAR[ $1 * 0.166666 ];
        GIRAR[-90];
    }

    // --- LADO 4 ---
    AVANZAR[$1];
    GIRAR[90];
    if ($1 > 10) {
        AVANZAR[ (-1) * ($1 * 0.166666) ]; 
        GIRAR[-90];
        AVANZAR[ $1 * 0.166666 ];
        GIRAR[90];
        cuadradoRe($1 * 0.333333);
        AVANZAR[ $1 * 0.166666 ];
        GIRAR[90];
        AVANZAR[ $1 * 0.166666 ];
        GIRAR[-90];
    }
}

COLOR[255, 255, 255]; // Invisible para posicionar
// Posicionar un poco más centrado
AVANZAR[-100];
GIRAR[90]; AVANZAR[-100]; GIRAR[-90];

COLOR[255, 140, 0]; // Naranja Visible
BAJAR[10];
cuadradoRe(250);
```

---

## 5. DIBUJOS CONCRETOS

### La Casa
```java
// AJUSTE GLOBAL DE ORIENTACIÓN
GIRAR[90];

// Ajuste Posición
COLOR[255, 255, 255]; 
AVANZAR[-200];
COLOR[0, 0, 255]; 
GIRAR[-90];

// Construcción
AVANZAR[70]; // Suelo Izq

// Puerta
COLOR[139, 69, 19]; 
GIRAR[90]; AVANZAR[100]; 
GIRAR[-90]; AVANZAR[60]; 
GIRAR[-90]; AVANZAR[100]; 
GIRAR[90];

// Suelo Der
COLOR[0, 0, 255]; 
AVANZAR[70];

// Paredes y Techo Plano
GIRAR[90]; AVANZAR[200]; // Derecha
GIRAR[90]; AVANZAR[200]; // Techo plano
GIRAR[90]; AVANZAR[200]; // Izquierda

// Techo Triangular
GIRAR[180]; AVANZAR[200]; 
COLOR[255, 0, 0];
GIRAR[-45]; AVANZAR[142]; 
GIRAR[-90]; AVANZAR[142];
```

### Auto Elon Musk (Cybertruck)
```java
// AJUSTE GLOBAL DE ORIENTACIÓN
GIRAR[90];

// Posicionamiento
COLOR[255, 255, 255];
GIRAR[90]; AVANZAR[50]; 
GIRAR[90]; AVANZAR[50]; 
GIRAR[180]; GIRAR[-90]; 

// Llantas
COLOR[0, 0, 0];
COLOR[255, 255, 255]; AVANZAR[30]; COLOR[0, 0, 0];
for(i=0; i<4; i=i+1){ AVANZAR[40]; GIRAR[-90]; } // Trasera

COLOR[255, 255, 255]; AVANZAR[120]; COLOR[0, 0, 0]; 
for(i=0; i<4; i=i+1){ AVANZAR[40]; GIRAR[-90]; } // Delantera

// Carrocería
COLOR[255, 255, 255]; AVANZAR[-150]; 
COLOR[0, 128, 0]; 

GIRAR[90]; AVANZAR[50]; 
GIRAR[-90]; AVANZAR[60]; 
GIRAR[90]; AVANZAR[40]; 
GIRAR[-90]; AVANZAR[100]; 
GIRAR[-90]; AVANZAR[40]; 
GIRAR[90]; AVANZAR[60]; 
GIRAR[-90]; AVANZAR[50]; 
GIRAR[-90]; AVANZAR[220]; 
```

---

## 6. GRÁFICOS MATEMÁTICOS

### Plano Cartesiano
```java
procedure marca(){
    AVANZAR[10]; AVANZAR[-20]; AVANZAR[10]; // Pequeña marca
}

COLOR[0, 0, 0];
// Eje Y
AVANZAR[300]; AVANZAR[-600]; AVANZAR[300]; 

// Eje X
GIRAR[90];
AVANZAR[300]; AVANZAR[-600]; AVANZAR[300];

// Marcas Eje X
for(i=0; i<10; i=i+1){ AVANZAR[30]; GIRAR[90]; marca(); GIRAR[-90]; }
AVANZAR[-300];
for(i=0; i<10; i=i+1){ AVANZAR[-30]; GIRAR[90]; marca(); GIRAR[-90]; }
AVANZAR[300];

// Marcas Eje Y
GIRAR[-90];
for(i=0; i<10; i=i+1){ AVANZAR[30]; GIRAR[90]; marca(); GIRAR[-90]; }
AVANZAR[-300];
for(i=0; i<10; i=i+1){ AVANZAR[-30]; GIRAR[90]; marca(); GIRAR[-90]; }
```

### Espirógrafo 1 (Circular)
```java
procedure poli(){
    for(j=0; j<36; j=j+1){
        AVANZAR[20];
        GIRAR[10];
    }
}

BAJAR[10];
for(k=0; k<100; k=k+1){
    COLOR[k*2, k*5, 255];
    poli();
    GIRAR[15];
}
```

### Espirógrafo 2 (Cuadrados Rotantes)
```java
procedure cuadro(){
    for(x=0; x<4; x=x+1){
        AVANZAR[80];
        GIRAR[90];
    }
}

// Centrar
COLOR[255,255,255];
AVANZAR[-50]; GIRAR[90]; AVANZAR[-50]; GIRAR[-90];

COLOR[255, 0, 100];
BAJAR[10];

// Girar 36 veces para completar 360 grados (36 * 10 = 360)
for(y=0; y<36; y=y+1){
    // Cambio de color gradual
    COLOR[255, y*7, 0];
    cuadro();
    GIRAR[10];
}
```
