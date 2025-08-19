# Test de Desarrollo

## WS-Registro-Operación

Objetivo: Busca operación en el archivo binario definido en la ruta,
largo 9 bytes, los primeros 7 bytes corresponden a número de registro
y los últimos 2 bytes corresponden a la operación.

## 🛠️ Instalación y Ejecución

1. **Clona el repositorio**

git clone https://github.com/sebandresve/ws-registro-operacion

2. **Versión Java**

Asegúrate de tener instalado Java 8 (JDK 1.8)

3. **Revisa ruta de archivo binario**

La ruta por defecto es: C:/OperacionesBinarias.bin
puedes cambiar esta ruta en los properties

4. **Compila el proyecto**

Desde la carpeta raíz del proyecto: mvn clean install
Esto descarga dependencias, compila y empaqueta el .jar

5. **Ejecuta el proyecto**

Puedes utilizar cualquier opción:
a) mvn spring-boot:run
b) java -jar tu-proyecto-0.0.1-SNAPSHOT.jar

6. **Prueba el Endpoint**

http://localhost:8080/api/consulta

## 📎 Pruebas Unitarias

Puedes revisar y comparar las pruebas realizadas en el siguiente enlace de Google Drive:

🔗 [Evidencia de pruebas](https://drive.google.com/file/d/1Lzs1xRqCuAOrMygh9ikUpHtItQqChUpf/view?usp=sharing)