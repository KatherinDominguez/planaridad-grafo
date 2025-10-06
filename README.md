# 📐 Verificador de Planaridad de Grafos

Este proyecto determina si un grafo **no dirigido y simple** es **plano** o no, utilizando el **algoritmo de Boyer-Myrvold** a través de la librería **JGraphT**.

Un grafo es plano si puede dibujarse en el plano sin que sus aristas se crucen.

---

## 🧩 ¿Cómo funciona?

El programa:

1. **Construye un grafo** a partir de una lista de vértices y sus vecinos.
2. **Aplica el algoritmo Boyer-Myrvold** (exacto y eficiente).
3. **Devuelve**:
   - ✅ **"El grafo ES PLANO"**, si se puede dibujar sin cruces.
   - ❌ **"El grafo NO ES PLANO"**, y muestra un **subgrafo de Kuratowski** como certificado.

---

## 📊 Cómo ingresar los datos del grafo

Actualmente, el grafo se define **directamente en el código fuente** (clase `VerificadorPlanaridad.java`).

Para probar con tu propio grafo, sigue estos pasos:

### 1. Edita el método `main` en `src/main/java/com/tugrafo/VerificadorPlanaridad.java`

### a) Define los vértices (pueden ser cualquier número entero)

```java
int[] vertices = {6, 4, 8, 9, 2}; // IDs de tus vértices
```

### b) Define las aristas usando `grafo.addEdge(u, v)`

```java
grafo.addEdge(6, 8);
grafo.addEdge(4, 8);
grafo.addEdge(4, 9);
grafo.addEdge(8, 9);
grafo.addEdge(9, 2);
```

#### ⚠️ **Importante:**

- El grafo es **no dirigido**: `addEdge(6,8)` es lo mismo que `addEdge(8,6)`.
- No es necesario agregar aristas duplicadas; JGraphT las ignora.
- Todos los vértices usados en `addEdge` **deben estar en el arreglo** `vertices`.

---

## 📋 Ejemplos

### 2. Ejemplo:

```java
int[] vertices = {6, 4, 8, 9, 2};
for (int v : vertices) grafo.addVertex(v);

grafo.addEdge(6, 8);
grafo.addEdge(4, 8);
grafo.addEdge(4, 9);
grafo.addEdge(8, 9);
grafo.addEdge(9, 2);
```

### 3. Ejemplo: Grafo NO plano (K₃,₃)

```java
int[] A = {1, 2, 3};
int[] B = {4, 5, 6};

for (int v : A) grafo.addVertex(v);
for (int v : B) grafo.addVertex(v);

for (int a : A) {
    for (int b : B) {
        grafo.addEdge(a, b); // 9 aristas
    }
}
```

---

## 🖥️ Cómo ejecutar el proyecto

### 1. Abre una terminal en la carpeta raíz del proyecto (donde está `pom.xml`).

### 2. Ejecuta con Maven (requiere Java 11+ y Maven instalados):

```bash
# Compilar
mvn compile

# Ejecutar (en PowerShell, usa comillas)
mvn exec:java "-Dexec.mainClass=com.tugrafo.VerificadorPlanaridad"

# En CMD (Windows) o Bash (Linux/Mac), sin comillas:
mvn exec:java -Dexec.mainClass=com.tugrafo.VerificadorPlanaridad
```

---

## 📦 Dependencias

- **JGraphT 1.5.2**: para grafos y algoritmo de planaridad.
- **Maven**: para gestión de dependencias y construcción.

⚠️ **No uses** `javac` / `java` directamente: las dependencias no se cargarán y fallará la compilación.

---

## 📁 Estructura del proyecto

```
planaridad-grafo/
├── pom.xml                    # Configuración de Maven y dependencias
├── src/
│   └── main/
│       └── java/
│           └── com/tugrafo/
│               └── VerificadorPlanaridad.java  # Código principal
```

---

## 📝 Notas importantes

- El grafo debe ser **simple** (sin lazos ni aristas múltiples).
- Los vértices pueden tener **cualquier identificador entero** (no necesitan ser 0,1,2…).
- Si el grafo no es conexo, el algoritmo sigue funcionando correctamente.
- Este proyecto **no incluye entrada por teclado**, pero se puede extender fácilmente.

---

## ✅ Requisitos previos

Asegúrate de tener instalado en tu computadora:

### 1. **Java JDK 11 o superior**
   → Verifica con: `java -version` y `javac -version` en la terminal.

### 2. **Apache Maven**
   → Verifica con: `mvn -v`

### 3. **Visual Studio Code**

### 4. **Extensiones de VS Code**:
   - **Extension Pack for Java** (de Microsoft)
   - **Maven for Java**

💡 Si no tienes Maven, puedes instalarlo desde: https://maven.apache.org/install.html

---

## 🎓 Propósito académico

Este proyecto fue diseñado para cumplir con los requisitos de un trabajo universitario sobre:

- Listas de adyacencia.
- Fórmula de Euler (como filtro previo, opcional).
- **Algoritmo de Boyer-Myrvold** como método definitivo de verificación de planaridad.

---

## 🚀 ¿Listo para probar tu grafo?

¡Edita el `main`, ejecuta con Maven, y descubre si es plano! 🔍