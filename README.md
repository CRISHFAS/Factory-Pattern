# Java Factory Pattern Examples

## Diagramas UML

### 1. Factory Method UML

![Factory Method UML](./factorymethod/factory-method-uml.png)

**Descripción:**  
- `Shape` es la interfaz común para productos.  
- `Circle` y `Square` son implementaciones concretas de `Shape`.  
- `ShapeFactory` crea objetos `Shape` sin que el cliente conozca las clases concretas.  
- `FactoryMethodDemo` usa la fábrica para obtener instancias.

---

### 2. Abstract Factory UML

![Abstract Factory UML](./abstractfactory/abstract-factory-uml.png)

**Descripción:**  
- `GUIFactory` es la interfaz de la fábrica abstracta.  
- `WinFactory` y `MacFactory` son fábricas concretas que crean productos compatibles.  
- `Button` y `Checkbox` son interfaces de productos.  
- `WinButton`, `MacButton`, `WinCheckbox` y `MacCheckbox` son productos concretos.  
- `Application` utiliza la fábrica para crear y usar productos sin acoplarse a implementaciones.

---

## Uso

Compilar y ejecutar los ejemplos con:

```bash
javac factorymethod/*.java
java factorymethod.FactoryMethodDemo

javac abstractfactory/*.java
java abstractfactory.AbstractFactoryDemo
