![Java](https://img.shields.io/badge/java-%23ED8B00.svg?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring](https://img.shields.io/badge/spring-%236DB33F.svg?style=for-the-badge&logo=spring&logoColor=white)
![MySQL](https://img.shields.io/badge/mysql-4479A1.svg?style=for-the-badge&logo=mysql&logoColor=white)
![Apache Maven](https://img.shields.io/badge/Apache%20Maven-C71A36?style=for-the-badge&logo=Apache%20Maven&logoColor=white)
![Vault](https://img.shields.io/badge/Vault-ffffff?logo=vault&style=for-the-badge&color=9c9c9c&logoColor=000000)

[![java](https://img.shields.io/badge/Java-17-important)](https://adoptium.net/es/temurin/releases/?os=windows&arch=any&package=jdk&version=17)
![spring boot](https://img.shields.io/badge/Spring-3.5.0-green?logo=springboot)
[![web](https://img.shields.io/badge/Spring_Boot_WebFlux-6.2.7-green)](https://mvnrepository.com/artifact/org.springframework.boot/spring-boot-starter-web/3.2.5)

[![mysql](https://img.shields.io/badge/mysql_connector-8.3.0-blue?logo=mysql)](https://mvnrepository.com/artifact/com.mysql/mysql-connector-j/8.3.0)
[![mapstruct](https://img.shields.io/badge/mapstruct-1.6.3-yellow)](https://mvnrepository.com/artifact/org.mapstruct/mapstruct/1.5.5.Final)
![r2dbc](https://img.shields.io/badge/r2dbc-1.0.4-yellow?logo)
[![lombok](https://img.shields.io/badge/Lombok-1.18.38-yellow)](https://mvnrepository.com/artifact/org.projectlombok/lombok/1.18.32)

![maven](https://img.shields.io/badge/Maven-3.9.9-red?logo=apache-maven)
[![vault](https://img.shields.io/badge/Vault-1.19.5-lightgrey?logo=vault)](https://developer.hashicorp.com/vault/install)

# API DE EMPLEADOS
Api creado para registro de empleados en MySQL, se ha desarrollado para 2 endpoint:
* Consulta de empleados activos.
* Registro de empleados.

## Instalación
1. Clonar el repositorio:
   ```bash
   git clone https://github.com/albertonavarro01/sapSalaryEmployees.git

2. Abrir el proyecto en tu IDE favorito (IntelliJ, Eclipse, etc.).
3. Configurar la base de datos MySQL:
    - Crear una base de datos llamada `sapbusiness`.
    - Ejecutar el siguiente script SQL para crear la tabla `empleado`:
      ```sql
      CREATE TABLE empleado (
         sap_id INT AUTO_INCREMENT PRIMARY KEY,
         nombre VARCHAR(100),
         apellidos VARCHAR(150),
         fechas_entrada date not null,
         salario_bruto_anual decimal(10,2)not null,
         last_name decimal(10,2)not null,
         fechas_subida date not null,
      );
      
      INSERT INTO empleado (
        sap_id,
        nombre,
        apellidos,
        fecha_entrada,empleado
        salario_bruto_anual,
        subida_salarial,
        fecha_subida
      ) VALUES
        ('102236','Tomás','García González','2018-08-25','27348.62','4083.42','2025-01-22'),
        ('106704','Martín','López Vargas','2018-12-13','22504.66','2785.54','2025-01-21'),
        ('108787','Ricardo','Villanueva Sierra','2018-02-25','27519.96','3221.24','2025-01-16'),
        ('123248','Edgar','Fernández Jiménez','2022-12-18','25187.28','3675.42','2025-01-27'),
        ('130815','Manuel','Ortega Castro','2025-03-11','22968.47','6510.09','2025-01-29'),
        ('140336','Eva','Pino Castillo','2021-04-02','25617.37','4617.88','2025-01-08'),
        ('140521','Maria Dolores','Pérez Navarrete','2021-03-16','25496.58','2952.33','2025-01-22'),
        ('150599','Oscar','Romero Gómez Ruiz','2023-06-28','18216.99','7667.08','2025-01-10'),
        ('150663','Miriam','Benítez Romero','2022-12-21','24638.65','3076.54','2025-01-21'),

      ```
4. Instalar Vault para el almacenamiento de secretos:
    - Descargar e instalar Vault para su SO, desde [Vault](https://www.vaultproject.io/downloads).

5. Configurar Vault en windows:
    - Descomprimir el archivo descargado en `C:\vault_1.19.5`:
    - Luego configurar la variable de entorno con el siguiente comando:
      ```bash
      setx VAULT_ADDR "http://localhost:8200"
      ```
    - Para el path de la variable de entorno, se debe colocar la ruta del primer paso:
      ![img.png](imagen/img-0.png)
    - Luego abrir una terminal y ejecutar el siguiente comando para iniciar el servidor de Vault:
      ```bash
      vault server --dev --dev-root-token-id="00000000-0000-0000-0000-000000000000"
      ```
    - En la raiz del proyecto, crear un archivo llamado `msv-maven-sapSalaryEmployees.json` y agregar el siguiente contenido:
      ```json
      {
        "spring.r2dbc.url": "r2dbc:mysql://localhost:3307/tu_base_de_datos",
        "spring.r2dbc.username": "tu_username",
        "spring.r2dbc.password": "tu_password"
      }
      ```
      > Reemplazar `tu_base_de_datos`, `tu_username` y `tu_password` con los valores correspondientes a tu base de datos MySQL **antes de copiar y ejecutar en la ventana de cmd**.

    - Luego, en la terminal, ejecutar el siguiente comando para escribir los secretos en Vault:
      ```bash
       vault kv put secret/sapSalaryEmployees/prod @sapSalaryEmployees.json  
      ```
6. Ejecutar la aplicación:
    - Asegurarse de que el servidor de Vault esté en ejecución, deberias poder resolver la siguiente URL:
      ```
      http://localhost:8200
      ```
      Ingresar con Method Token y el token `00000000-0000-0000-0000-000000000000`.
      Luego, ingresar a la ruta `secret/msv-maven-student/prod` y en la pestaña **Secret**, al ingresar deberías ver los secretos que se han guardado.
      ![img-1.png](imagen/img-1.png)

    - Ejecutar la aplicación desde tu IDE o usando maven:
      ```bash
      mvn clean install
      mvn spring-boot:run
      ```
7. Ejecutar los endpoints:
    - Para ejecutar los endpoints, puedes usar Postman o cualquier cliente HTTP tiene que primero logearse es decir hacer un register auth para generar el token.
      ```
        {
            "ruc": "12345670000",
            "username": "foxalbert",
            "password": "admin12",
            "email": "foxalbert@example.com",
            "role": "USER"
        }
       ```
      - una vez ya creado el token te v a Authentificate user   
       ```
          {
            "username": "foxalbert",
            "password": "admin12"
          }
       ```
       - una vez autentificado te generara un token y ese token copiaras y lo insertas en AUTHORIZER  y de  das click Logout  te dara mas de 20 min para revisar los endpoint para que puedas revisarlo
       - o si no de lo contrario te peidera nuevamente un token y tendras que solictar un tocken atraves de AUTHENTIFICATE USER
          
        - Para consultar todos los empleados, realiza una solicitud GET a:
      ```cUrl
       curl -X 'GET' \
        'http://localhost:8082/api/v1/employees' \
        -H 'accept: application/json' \
        -H 'Authorization: Bearer eyJhbGciOiJIUzI1NiJ9.eyJyb2xlIjoiVVNFUiIsInN1YiI6ImZveGFsYmVydCIsImlhdCI6MTc1NTU1Mjc0MiwiZXhwIjoxNzU1NTUyODYyfQ.oiliRT1bXD4UEkCMCrd5NBZkWu6PqZIoaGR9LuIlHt4'
      ```
        - Para consultar los emeplados by name, realiza una solicitud GET a:
      ```cUrl
      curl -X 'GET' \
        'http://localhost:8082/api/v1/students/actives' \
      -H 'accept: application/json'
      ```
      