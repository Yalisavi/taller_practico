# Taller Práctico: SOLID y Gestión con Git

## Ejercicio 1 (ISP): Ecosistema de Dispositivos Inteligentes

Se dividió la interfaz gigante `IDispositivoInteligente` en 4 interfaces pequeñas y específicas: `IConectable`, `ITermostato`, `ICamaraStream` e `IReproductorAudio`. 

Cada dispositivo (`FocoInteligente`, `CamaraSeguridad`, `ParlanteInteligente`, `CamaraConParlante`) implementa solo las interfaces que realmente necesita, sin verse obligado a depender de métodos que no utiliza.

## Ejercicio 2 (OCP): Calculadora de Tarifas de Envío

Se creó la interfaz `IEstrategiaEnvio` con el método `calcularCosto`. 
Cada tipo de envío (`EnvioEstandar`, `EnvioExpress`, `EnvioInternacional`, `EnvioPorDron`) implementa su propia fórmula. 

La clase `CalculadorEnvio` ya no depende de condicionales `if/else`, y se puede agregar un nuevo método de envío sin modificar el código existente.

## Ejercicio 3 (OCP + ISP): Procesamiento y Exportación de Documentos

Se diseñaron 3 interfaces segregadas: `IExportablePDF`, `IExportableJSON` e `IImprimible`. 

Cada documento (`ReporteFinanciero`, `LogAuditoria`, `DiplomaCertificado`) implementa solo lo que le corresponde. 

La clase `ProcesadorLoteExportacion` procesa cualquier colección de documentos exportables a PDF sin necesidad de modificarse ante nuevos tipos de documento.