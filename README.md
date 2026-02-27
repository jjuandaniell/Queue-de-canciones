# Spotifake 🎧🎧🎧

Este proyecto es una simulación de un reproductor de música basado en consola, desarrollado en Java utilizando una arquitectura modular con **Maven**. 
El núcleo del proyecto es la implementación practicamente desde cero de una estructura de datos tipo **Cola (FIFO)**. 
Cumpliendo con restricciones de rendimiento O(1) para sus operaciones principales y sin utilizar estructuras predefinidas del JDK (como `Queue`, `LinkedList` o `ArrayDeque`).


## 1. Instrucciones de Compilación y Ejecución

El proyecto consta de dos módulos Maven independientes. Es estrictamente necesario instalar la librería de la estructura de datos antes de compilar y ejecutar el simulador (handler).

### Cómo compilar e instalar la librería en local
Debemos abrir una terminal, navegar a la carpeta de la librería y ejecutar el comando de instalación de Maven para guardarla en tu repositorio local (`.m2`):

    cd umg.edu.gt.data-structure.queue
    mvn clean install

### Cómo compilar el handler
Una vez que la librería está instalada, navegamos a la carpeta del proyecto consumidor (el Spotifake) y lo empaquetamos:

    cd ../queueHandler
    mvn clean package

### Cómo ejecutar desde consola
Para ejecutar la simulación completamente desde la terminal, debemos de estar dentro del directorio `queueHandler` y ejecutar la clase principal usando el plugin de ejecución de Maven:

    mvn exec:java -Dexec.mainClass="queuehandler.Main"

---

## 2. Explicación del Diseño y Decisiones Técnicas

### Arquitectura Modular
El proyecto sigue una arquitectura modularizada:
1. **Librería (`umg.edu.gt.data-structure.queue`):** Contiene la lógica de la estructura de datos genérica (`CustomQueue<T>` y `Node<T>`).
   
2. **Handler (`queueHandler`):** Importa la librería construida mediante su archivo `pom.xml`.
   Aquí esta la clase `Spotifake`, que maneja la lógica de reproducción, las canciones (`Song`) y el historial.

### Decisiones Técnicas y Rendimiento O(1)
* **Implementación Manual:** La cola fue construida desde cero utilizando nodos enlazados.
  
* **Encapsulamiento estricto:** La clase `Node<T>` y las referencias internas no se exponen al exterior.
  
* **Complejidad O(1):** Se mantuvieron referencias tanto al `head` (frente) como al `tail` (final) de la cola.
  Esto permite que el método `enqueue` inserte al final de la lista de forma directa, y el `dequeue` extraiga del frente instantáneamente,
  sin necesidad de recorrer la estructura con ciclos.
  
* **Cero librerías externas para logs:** Para cumplir con los requisitos de la tarea, se descartó el uso de frameworks de logging (como Log4j).
  Toda la simulación se maneja nativamente con `System.out.printf()`, garantizando el formato exacto requerido (`[LOG] ...`).

---

## 3. Lógica de Simulación y Prioridad

### Cómo se implementó la prioridad
Para implementar el sistema de prioridades (Prioridad 1 = Alta, Prioridad 2 = Normal) **sin romper la regla FIFO** y se optó por la estrategia de **Dos Colas Internas**. 

Dentro de la clase `Spotifake`, se instancian dos objetos `CustomQueue<Song>`:
* `highPriorityQueue` (Almacena canciones con prioridad 1)
  
* `normalPriorityQueue` (Almacena canciones con prioridad 2)

Al invocar el método para obtener la siguiente canción, el sistema evalúa secuencialmente las colas: primero verifica si la cola de alta prioridad tiene elementos y los extrae. 
Únicamente cuando la cola de alta prioridad está completamente vacía, el sistema comienza a extraer (hacer `dequeue`) de la cola normal. 
Esto garantiza que la prioridad 1 siempre suene antes, pero respetando el orden de llegada (FIFO) dentro de cada categoría.

### Cómo se manejó la simulación de duración
La simulación del paso del tiempo y la reproducción "segundo a segundo" se logró utilizando un hilo de suspensión nativo de Java. 

Al extraer una canción, se captura su duración total y se inicia un ciclo `for` que itera desde 1 hasta la duración máxima. Dentro del ciclo se invoca:

    Thread.sleep(1000); 

Esto pausa la ejecución del programa durante exactamente un segundo real en cada iteración. Tras despertar del hilo, se imprime el progreso en la consola.

---

## 4. Extensiones de Complejidad Implementadas

Se seleccionaron e implementaron las siguientes mejoras adicionales:

1. **Barra de progreso visual:** Durante la simulación segundo a segundo, se genera matemáticamente.
   Se imprime una barra de progreso que se va llenando dinámicamente en proporción al tiempo transcurrido (Ej: `[#####-----]`).
   
3. **Historial de canciones reproducidas:** Se agregó una tercera cola interna (`historyQueue`).
   Cada vez que una canción finaliza su reproducción con éxito, se inserta en esta cola.
   Al finalizar la playlist completa, el sistema vacía el historial imprimiendo el listado de canciones, calculando el total de pistas y el tiempo total de sesión acumulado.

---
