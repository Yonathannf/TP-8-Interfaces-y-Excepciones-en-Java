
# TP 8 - Interfaces y Excepciones en Java

## Cómo compilar y ejecutar (desde consola)
```bash
cd tp8_java_project
javac -d out $(find src -name "*.java")
cp -r resources out/
java -cp out tp8.Main
```

> En Windows (PowerShell):
```powershell
cd tp8_java_project
Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName } | Set-Content files.txt
javac -d out @files.txt
xcopy resources out\resources /E /I /Y
java -cp out tp8.Main
```

## Notas
- `DivisionSegura.ejecutar()` y `ConversionEntero.ejecutar()` están comentados en `Main` porque esperan entrada por teclado. Descomenta para probar.
- El archivo `resources/sample.txt` se usa para los puntos 3 y 5.
- Estructura de paquetes: `tp8.interfaces`, `tp8.modelo`, `tp8.pagos`, `tp8.excepciones`, `tp8.ejercicios`.
