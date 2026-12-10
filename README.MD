
# Titanlash Arena

Juego de combate por turnos en consola, hecho en Java puro.

## Problema
Se busca un videojuego sencillo, sin instalaciones ni librerías externas, que permita jugar partidas cortas, mejorar el equipo y retomar el avance.

## Solución propuesta
El jugador crea un héroe Quincy, elige su arma, combate por turnos, gana presión espiritual y experiencia, compra armas y guarda su partida.

## Integrantes y responsabilidades
| Integrante | Responsabilidades |
|---|---|
| Gabriela Vergel 0192829 | Estructura de carpetas, niveles y forma de combate |
| Juan Álvarez 0192829 | Personajes, armas y tienda |

## Funcionalidades principales
Nueva partida, combate por turnos, niveles y recompensas, tienda, cambio de arma, pausa, guardado y carga (3 ranuras).

## Arquitectura
Organización por paquetes: `juego` (interacción, lógica y guardado), `personajes`, `armamento` y `mundos` (modelo). 

## Tecnologías
Java 16 o superior (probado con Java 21), serialización de Java, Git y GitHub.

## Estructura
```
src/ App.java, juego/, personajes/, armamento/, mundos/
```

## Compilar y ejecutar
PowerShell:
```
javac -encoding UTF-8 -d bin (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp bin App
```
Linux o macOS:
```
javac -encoding UTF-8 -d bin $(find src -name "*.java")
java -cp bin App
```

## Ejemplo de uso
`1` (Nueva partida) → nombre `Spiderman` → `3` (Zanpakuto) → `1` (Atacar).


## Estado actual
El juego se puede completar: nivel 1, nivel 2 y batalla final, con tienda, guardado y carga. 

Repositorio: https://github.com/Gabriela-10/Parcial-final-programacion-0192829-0192846

