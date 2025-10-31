# Proyecto FileSystem (Patrón Composite)

Este es un proyecto simple, hecho en Java, para practicar y aplicar el **Patrón de Diseño Composite**.

## El Problema

La idea era simular un sistema de archivos básico (como las carpetas de tu compu).
* Podemos tener `Archivos` (con un nombre y un peso) y `Carpetas`.
* Las `Carpetas` pueden tener adentro más `Archivos` u otras `Carpetas` (una estructura de árbol).
* El peso total de una `Carpeta` es la suma de todo lo que contiene.

## La Solución (Composite)

Usé el patrón Composite porque es perfecto para esto. Te deja tratar a un objeto simple (`Archivo`) y a un grupo de objetos (`Folder`) de la misma manera.

La `Folder` simplemente tiene una lista de `FileSystemComponent`. Cuando le pedís su tamaño (`.size()`), recorre esa lista y le pide el tamaño a cada "hijo", sin importarle si es un `Archivo` o es otra `Folder`.

### Clases Principales

* **`FileSystemComponent`:** Es la clase abstracta base. Define los métodos comunes (`size()`, `add()`, `remove()`).
* **`Archivo`:** Es la "hoja". Representa un objeto simple que solo sabe devolver su propio peso.
* **`Folder`:** Es el "compuesto". Guarda una lista de hijos y calcula su tamaño sumando el de ellos.
