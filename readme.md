<h2><center>Seguridad de Request con JWS y JWE</center></h2>
Este proyecto implementa un mecanismo de seguridad basado en los estándares JWS (JSON Web Signature) y JWE (JSON Web Encryption) para proteger la comunicación entre sistemas, garantizando integridad, autenticidad y confidencialidad del payload intercambiado.

### ¿Qué es JWS (JSON Web Signature)?
JWS es un estándar que permite firmar digitalmente un mensaje en formato JSON.

<h3>Garantías que ofrece:</h3>
✅ Integridad: el mensaje no ha sido alterado. <br>
✅ Autenticidad: el emisor es quien dice ser. <br>
✅ No repudio: el emisor no puede negar la autoría. <br>
⚠️ JWS no cifra el contenido, únicamente lo firma. <br>

<h3>Funcionamiento general:</h3>
- Se construye el payload (JSON). <br>
- El payload se firma usando una clave privada. <br>
- El receptor valida la firma usando la clave pública correspondiente. <br>

### ¿Qué es JWE (JSON Web Encryption)?
JWE es un estándar que permite cifrar un mensaje en formato JSON.

<h3>Garantías que ofrece:</h3>
🔒 Confidencialidad: solo el receptor autorizado puede leer el contenido.<br>
✅ JWE protege la información sensible cifrando el payload.<br>

<h3>Funcionamiento general:</h3>
- Se construye el payload (JSON). <br>
- El payload se cifra usando la clave pública del receptor. <br>
- El receptor descifra el mensaje usando su clave privada. <br>

## Generación de llaves RSA 
Se generan dos pares de llaves, tanto llaves publicas como privadas para ambos proyectos.

### Generar llaves servicio encryption-client:
```bash
# Clave privada
openssl genpkey -algorithm RSA -out encryption-client-private.pem -pkeyopt rsa_keygen_bits:2048

# Clave pública
openssl rsa -pubout -in encryption-client-private.pem -out encryption-client-public.pem
```
### Generar llaves servicio encryption-server:
```bash
openssl genpkey -algorithm RSA -out encryption-server-private.pem -pkeyopt rsa_keygen_bits:2048
openssl rsa -pubout -in encryption-server-private.pem -out encryption-server-public.pem
```

## Instalar la siguiente dependencia en ambos servicios
```xml
<!-- Puedes utilizar la ultima versión de la libreria o la mas estable -->
<dependency>
    <groupId>com.nimbusds</groupId>
    <artifactId>nimbus-jose-jwt</artifactId>
    <version>10.0.2</version>
</dependency>
```

## Actualizar ruta de las llaves
Actualizar la ruta donde se encuentran las llaves generadas en los archivos ```application.yml``` de ambos proyectos.

## Diagrama de flujo
```css
CLIENTE
Payload JSON
  ↓
JWS (clave privada encryption-client)
  ↓
JWE (clave pública encryption-server)
  ↓
POST

RECEPTOR
POST
  ↓
JWE (clave privada encryption-server)
  ↓
JWS (clave pública encryption-client)
  ↓
Payload válido

```
