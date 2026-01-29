# Escape Call
<p><img src="doc/img/escape-call-high-resolution-logo.png" width=400 height=300/></p>



## Descripción

En esta época que nos ha tocado vivir necesitamos aprovechar al máximo el tiempo disponible. A todos nos ha pasado el encontrarnos con alguien – un amigo, un conocido...- cuando vamos caminando tranquilamente pensando en nuestras cosas, deseando llegar lo antes posible a un cierto lugar, bien sea porque hemos quedado, para poder hacer algo ya planeado, o bien porque estamos cansados y deseando llegar a casa, y ese alguien desea entablar una conversación algo más dilatada de lo que nos apetece o conviene en ese momento. También es posible que estemos en compañía de alguien que no es que nos desagrade, pero que en ese momento concreto se nos empiece a hacer larga la tarde.

Para remediar esto, sin necesidad de generar situaciones incomodas o malentendidos, surge la idea de desarrollar **Escape Call**, una aplicación Android que permite a los usuarios que su teléfono los “llame” en el momento que ellos decidan, y poder así generar una excusa para ausentarse sin que el interlocutor se moleste u ofenda.


## Instalación / Puesta en marcha

Existe distintas formas de poder probar esta aplicación:

* **Descargar** directamente e **instalar** en un dispositivo móvil el archivo **[EscapeCall.apk](apk/EscapeCall.apk)**.

* Directamente en un **emulador en Android Studio** mediante un **dispositivo virtual**. Para ello, es posible elegir distintos modelos de dispositivos, que a su vez pueden tener diferentes características (API, RAM, etc). Para ejecutar la aplicación hay que pulsar el botón de reproducción (triángulo verde), o pulsar Shift + F10.

* Y finalmente, probar la app en un **dispositivo físico** pero conectado a **Android Studio**, bien mediante wifi (a partir de Android 10, y de la versión 3.0 de Android Studio) o empleando un cable usb. Para poder hacer esto, es necesario previamente activar las opciones de desarrollador del dispositivo, y dentro de estas la opción **Depuración USB**. Al conectar el dispositivo mediante un cable usb al ordenador, es posible instalar y ejecutar la app, pero con la ventaja en este caso de poder obtener toda la información que nos proporciona emplear un emulador.


## Uso

¿Quieres tener siempre una excusa para poder interrumpir una conversación aburrida? ¿Quieres poder ausentarte en el momento que escojas? <b>Escape Call</b> es lo que necesitas. Haz que te "llamen" cuando TÚ decidas, sea ahora mismo, o a una hora que a ti te convenga. Tú escoges quién y cuándo. <b>¡Escape Call: tu coartada a tan sólo una llamada!</b>


## Sobre el autor

Licenciado en Ciencias del Mar, empresario con más de 18 años de experiencia (superviviente de crisis y pandemias), futuro desarrollador (espero), curioso, apasionado de la Historia, el cine clásico, la lectura, Sade, la Ciencia Ficción... Un bicho raro. Mi contacto:

**E-mail**: *jorgemagalv@gmail.com*


## Licencia

Se licencia esta aplicación (**Escape Call**) mediante *GNU Free Documentation License Version 1.3*. Esta [licencia](LICENSE) de software libre te autoriza a la derivación de esta obra siempre bajo esta misma licencia **GPLv3**, pudiendo darle continuidad para continuar tu proyecto en otro curso, o en cualquier otro ámbito (sin lucrárte ni patentarlo, obviamente). Esto implica que puedes usar, copiar, distribuir, estudiar, modificar y mejorar este software, pero bajo ciertas limitaciones, como las ya indicadas, y otras que puedes ver [aquí](LICENSE).

El [icono](doc/img/escape-call-high-resolution-logo.png) de esta aplicación ha sido descargado del sitio web Logo.com y posteriormente modificado por el autor de este proyecto.


## Índice

1. Anteproyecto
    * 1.1. [Idea](#11-idea)
    * 1.2. [Objetivos](#12-objetivos)
    * 1.3. [Requisitos Funcionales](#13-requisitos-funcionales)
    * 1.4. [Requisitos No Funcionaes](#14-requisitos-no-funcionales)
    * 1.5. [Tecnologías](#15-tecnologías)
2. [Planificación](#2-planificación)
3. [Diseño](#3-diseño)
4. [Implantación](#4-implantación)
5. [Referencias](#5-referencias-y-otros-enlaces)


## 1. Anteproyecto

En esta época que nos ha tocado vivir necesitamos aprovechar al máximo el tiempo disponible. A todos nos ha pasado el encontrarnos con alguien – un amigo, un conocido...- cuando vamos caminando tranquilamente pensando en nuestras cosas, deseando llegar lo antes posible a un cierto lugar, bien sea porque hemos quedado, para poder hacer algo ya planeado, o bien porque estamos cansados y deseando llegar a casa, y ese alguien desea entablar una conversación algo más dilatada de lo que nos apetece o conviene en ese momento. También es posible que estemos en compañía de alguien que no es que nos desagrade, pero que en ese momento concreto se nos empiece a hacer larga la tarde.

Para remediar esto, sin necesidad de generar situaciones incomodas o malentendidos, surge la idea de desarrollar una aplicación Android que permita a los usuarios que su teléfono los “llame” en el momento que ellos decidan, y poder así generar una excusa para ausentarse sin que el interlocutor se moleste u ofenda.

Por ello, la idea es desarrollar una aplicación Android que permita, con una mínima manipulación del móvil, generar una llamada falsa (aunque en apariencia totalmente real) que permita al usuario tener una excusa con la que poder ausentarse sin generar una situación innecesariamente incomoda o violenta para los interlocutores. Esta aplicación tendrá una pantalla de acceso mediante autenticación, que dará acceso a otras donde se podrá configurar el llamante, el tono de llamada o que la llamada se efectúe a una hora determinada. Para almacenar cada llamante, su supuesto número y su tono asociado habrá que emplear algún sistema que permita la persistencia de esos datos.

* ## 1.1 Idea 

* Este proyecto consiste en crear una aplicación instalable, es decir, un apk que será compatible con cualquier dispositivo con un Android Nougat 7.0 ó superior. 
* Esta aplicación será un generador de llamadas falsas, con la finalidad de proporcionar al usuario la oportunidad de tener una excusa creíble para poder ausentarse sin generar situaciones indeseadas.
* La aplicación está pensada para cualquier tipo de usuario, ya que su empleo va a ser sencillo y a todos nos suceden ese tipo de situaciones incómodas.
* La aplicación tendrá una pantalla de acceso mediante autenticación, que dará acceso a otras donde se podrá configurar el llamante, el tono de llamada o programar la llamada para que se realice a una hora determinada.
* La aplicación permitirá "descolgar" y simular que se está conversando. En versiones futuras podrían incluirse grabaciones simulando un interlocutor real, a fin de generar una mayor verosimilitud.
* Actualmente existen aplicaciones con una funcionalidad similar, tales como Llamada falsa, JuasApp, JokesPhone, Llamada falsa - broma, etcétera, pero en general en todas ellas subyace un uso más lúdico y jocoso que una utilidad realmente práctica.
* Por tanto, en el caso de esta aplicación sería posible subirla a la PlayStore de Google, con al menos una primera versión gratuita (dado que ya existen esas otras similares en el mercado), proporcionar a los usuarios la opción de probar su utilidad real y comprobar las mejoras respecto a otras, y en un futuro, añadiendo nuevas funcionalidades, como por ejemplo un manejo aún más discreto o generar otra versión de pago.

* ## 1.2 Objetivos:
    * Desarrollar una aplicación Android que permita generar llamadas falsas pero con una verosimilitud elevada.
    * Implementar el acceso a la aplicación mediante contraseña empleando cifrado, a fin de evitar manipulaciones indeseadas.
    * Emplear Room para la persistencia de datos.
    * Diseñar una interfaz de usuario moderna, elegante, intuitiva y fácil de usar.
  
* ## 1.3 Requisitos Funcionales
    * Gestión de acceso: los usuarios accederán a la aplicación mediante el empleo de un usuario y una contraseña, la cual se almacenará cifrada.
    * Interfaz de usuario: que sea moderna, elegante, intuitiva y fácil de usar.
    * Persistencia de datos: se garantiza con el empleo de Room para la gestión de la base de datos local.
  
* ## 1.4 Requisitos no funcionales
    * Usabilidad: la interfaz de usuario será intuitiva, simple y fácil de manejar.
    * Seguridad: garantizada mediante la implementación de técnicas seguras de autenticación para el acceso.
    * Rendimiento: esta aplicación ha de ser rápida y eficiente, tanto en el acceso como en la ejecución, para garantizar un uso óptimo tanto de la batería como de la memoria.
  
* ## 1.5 Tecnologías
    * Desarrollo de la aplicación: Android Studio.
    * Lenguaje de programación: Kotlin
    * Cifrado: Biblioteca de cifrado AES.
    * Base de datos local: Room


## 2. Planificación

## Objetivos del proyecto

Crear una aplicación para generar llamadas falsas. Esta aplicación debe ser intuitiva y muy sencilla de utilizar, a la par que verosímil. Permitirá al usuario generar llamadas falsas, en las cuales es posible configurar el llamante, el número de teléfono, el tono de llamada y la hora a la cual se efectúa la llamada.


## Guía de planificación del proyecto

### Metodología


### Fases planificadas

Este proyecto se ha desarrollado en las siguientes fases:

* [Fase 1](#fase-1-investigación): Investigación.
* [Fase 2](#fase-2-planificación): Planificación y diseño.
* [Fase 3](#fase-3-creación-de-la-ui-y-funcionalidades): Creación y desarrollo de la IU (Interfaz de Usuario), y de las funcionalidades asociadas a cada sección.
* [Fase 4](#fase-4-internacionalización): Internacionalización.
* [Fase 5](#fase-5-pruebas): Pruebas y correcciones.


#### Fase 1: Investigación  

* ##### Tarea 1: Conocer a la competencia

Descripción: Estudio de otras aplicaciones similares ya existentes en el mercado.

Duración: 2 día

* ##### Tarea 2: Investigación de tecnologías necesarias 

Descripción: Averiguar qué tecnologías son necesarias para poder crear una aplicación con las características requeridas.

Duración: 1 semana

* ##### Tarea 3: Documentación sobre las tecnologías necesarias

Descripción: Consulta de la documentación oficial de Android Studio y de las librerías necesarias (Room, Hilt...).

Duración: 1 semana


#### Fase 2: Planificación

* ##### Tarea 1: Reparto de prioridades

Descripción: Determinación del orden de creación de cada una de las partes en las que se va a dividir la aplicación .

Duración: 2 días

* ##### Tarea 2: Diseño Gráfico: elección de colores y navegación

Descripción: Determinación del aspecto de cada una de las pantallas que tendrá la aplicación, y cómo será la navegación entre ellas (cómo podrá moverse el usuario en la aplicación).

Duración: 3 días


#### Fase 3: Creación de la UI y funcionalidades

* ##### Tarea 1: Creación de la Splash screen

Descripción: Creación de una pantalla inicial (recomendada en todas las aplicaciones android) que se muestra al usuario mientras la aplicación se inicia, dando una sensación de actividad.

Duración: 1 día

* ##### Tarea 2: Creación de la pantalla de Registro/Login

Descripción: Para garantizar un acceso seguro a la aplicación, de tal forma que el usuario pueda garantizar que si lo desea únicamente él pueda acceder a la aplicación y modificar los datos, es necesario crear una pantalla para que se registre inicialmente, y en la que luego pueda autenticarse si la aplicación se ha cerrado mediante un logout.

Duración: 2 días

* ##### Tarea 3: Pantalla principal

Descripción: Creación de los distintos fragmentos para efectuar las tareas que podrá llevar a cabo el usuario dentro de la aplicación: llamada instantánea, llamada programada y visualización y creación/modificación/borrado de contactos y sus datos.

Duración: 5 días.

* ##### Tarea 4: Creación de un TimePicker

Descripción: Creación de un elemento que permita escoger la hora a la que se efectuará la llamada programada.

Duración: 2 días.

* ##### Tarea 5: Creación de un Exposed DropDown Menu/Mejora del TimePicker

Descripción: Creación de un elemento que permita ver el nombre y elegir entre los contactos existentes en la base de datos, y mejora del TimePicker. Ambos son funcionales y presentan un icono que permite reconocerlos.

Duración: 2 días.

* ##### Tarea 6: Creación de una versión inicial de la base de datos (Room)

Descripción: Creación de una versión muy básica de Room perfectamente accesible.

Duración: 5 días.

* ##### Tarea 7: Creación de una versión completa de la base de datos (Room)

Descripción: Creación de una versión completa de Room perfectamente accesible, en la cual ya se guardan unos contactos iniciales y sus datos.

Duración: 1 día.

* ##### Tarea 8: Reproducción de audio

Descripción: Verificación de que el audio es perfectamente accesible, y reproducción de uno de los tonos al logarse para cerciorarse.

Duración: 1 día.

* ##### Tarea 9: Creación de un RecyclerView

Descripción: Implementación de un RecyclerView en el ContactsFragment para poder ver los contactos ya añadidos inicialmente y todos sus datos.

Duración: 5 días.

* ##### Tarea 10: Creación de una llamada fake instantánea

Descripción: Implementación de una llamada fake instantánea desde el CallFragment con datos predefinidos asociados al contacto con id=1.

Duración: 3 días.

* ##### Tarea 11: Creación de una llamada fake programada

Descripción: Implementación de una llamada fake programada, recuperada de segundo plano desde el SettingsFragment con aquellos datos asociados al contacto cuyo nombre se seleccione en el Exposed DropDown Menu.
Implementación de los permisos necesarios.

Duración: 6 días.

* ##### Tarea 12: Ejecución de la aplicación con la pantalla bloqueada

Descripción: Implementación de los permisos necesarios para crear una llamada fake programada recuperada de segundo plano incluso con la pantalla bloqueada.

Duración: 2 días.

* ##### Tarea 13: Creación de un nuevo contacto

Descripción: Implementación de una pantalla que permite añadir un nuevo contacto con todos sus datos. El tono se escoge entre aquellos ya existentes en la base de datos.

Duración: 2 días.

* ##### Tarea 14: Creación de gestión correcta de permisos e inserción única de la base de datos

Descripción: Implementación de la gestión de los permisos necesarios en la aplicación, a fin de que se soliciten de la manera más adecuada para la correcta ejecución de esta. Modificación del código a fin de garantizar que la base de datos inicial se inserte únicamente cuando el usuario se registra, y no cada vez que accede a la aplicación.

Duración: 1 día.

* ##### Tarea 15: Modificación/eliminación de un contacto

Descripción: Implementación de dos botones, que permiten o bien dirigirse a una pantalla en la cual se pueden modificar los datos de un contacto ya existente, o bien eliminarlo. En este último caso existe la excepción de aquellos insertados inicialmente, que sí son modificables pero no eliminables. Esto garantiza que siempre haya algún contacto disponible en la base de datos.

Duración: 2 días.

* ##### Tarea 16: Creación de botón de logout y encriptación de datos de acceso

Descripción: Implementación de un botón de logout, el cual permite salir de la aplicación totalmente, forzando a acceder de nuevo a ella utilizando el email y la contraseña con las cuales el usuario se ha registrado inicialmente. Creación de las Shared Preferences, en las cuales se almacenan el email y la contraseña introducidos por el usuario al registrarse inicialmente. Este almacenamiento se efectúa encriptado, a fin de garantizar la seguridad de esos datos. La encriptación se realiza utilizando EncryptedSharedPreferences, la cual emplea los esquemas de cifrado AES256_SIV para las claves y AES256_GCM para los valores, proporcionando un elevado nivel de seguridad para los datos almacenados.

Duración: 2 días.


#### Fase 4: Internacionalización

* ##### Tarea 1: Creación de archivos strings.xml.

Descripción: Se crean diferentes archivos strings.xml para poder emplear la aplicación en distintos idiomas. Esta primera versión estará disponible en español, gallego e inglés.

Duración: 1 día.


#### Fase 5: Pruebas

* ##### Tarea 1: Pruebas en distintos dispositivos.

Descripción: Realización de pruebas de funcionamiento en diferentes dispositivos, tanto virtuales (Pixel 5 y Pixel 8), como físicos (Redmi Note 5 API). Estas pruebas se realizan constantemente, según se van añadiendo nuevas funcionalidades a la aplicación. Se prueban exhaustivamente en los dispositivos virtuales tanto la nueva funcionalidad añadida, como el conjunto de la aplicación en sí una vez añadido algo nuevo. Se modifica el código en función de los resultados obtenidos para obtener el resultado deseado. Se retocan posteriormente ciertos aspectos relacionados con la visualización del texto en función del idioma elegido.

Duración: Todo el proceso de creación de funcionalidades en la aplicación.


### Diagrama de Gantt

Aquí se puede ver el Diagrama de Gantt de este proyecto:

![Diagrama de Gantt Escape Call](doc/img/Diagrama_de_gantt.png)


## Presupuesto

Este presupuesto es meramente orientativo, y es una estimación muy grosera, pudiendo resultar exageradamente bajo o alto (que creo que es el caso), en función de si las asunciones son más o menos correctas en cada caso. Únicamente incluye el trabajo personal (es decir, tiempo), ya que no ha habido ningún gasto extra, si exceptuamos el gasto eléctrico y el desgaste del equipo empleado durante el tiempo de desarrollo de la aplicación. Todo el software empleado (Android Studio, librerías) no tienen ningún tipo de coste para el caso que nos ocupa.

La fase inicial de investigación ha sido comparativamente la más laboriosa, ya que la falta de experiencia lleva aparejado un mayor tiempo de dedicación. Posteriormente, según se ha ido desarrollando la aplicación y se han ido adquiriendo más conocimientos sobre el tema, se ha podido avanzar mucho más rápidamente. Como es lógico, la aparición de imponderables siempre supone una ralentización en la consecución de los objetivos deseados, pero aun así el avance en el proceso de desarrollo se ha ido ajustando razonablemente bien a los tempos estimados inicialmente. Se ha logrado un producto que, aunque no se encuentra muy pulido y requiere de muchas mejoras que lo harán más versatil, amigable y con una interfaz más trabajada, creo que es muy robusto en cuanto a su funcionamiento.

### Presupuesto por actividad

| ACTIVIDAD | DURACIÓN (horas) | COSTE (EUROS) | COSTE TOTAL ACTIVIDAD |
|--|:--:|:--:|:--:|
|Investigación| 128 h | 35 €/h | 4480 € |
|Planificación| 40 h| 35 €/h|1400 €|
|Creación de la IU y funcionalidades| 300 h| 35 €/h| 10500 €|
|Internacionalización|8 h| 35 €/h| 280 €|
|Pruebas y correcciones|36 h| 35 €/h| 1260 €|

| TOTAL HORAS| TOTAL PROYECTO | 
| :--: | :--: |
|**512 h**| **17920 €**|


## 3. Diseño

## Diagrama de Clases

![Diagrama de Clases Escape Call](doc/img/Diagrama_de_clases.png)

## Diagrama de Casos de uso

![Diagrama de Casos de Uso Escape Call](doc/img/Diagrama_de_casos_de_uso.png)

## Diagrama de Flujo

![Diagrama de Flujo Escape Call](doc/img/Diagrama_de_flujo.png)

## Diseño de interfaces de usuario

<p><img src="doc/img/splash.png" alt="Pantalla inicial" width=270 height=585/></p>

<p><img src="doc/img/registro.png" alt="Pantalla de registro" width=270 height=585/></p>

<p><img src="doc/img/llamadainst.png" alt="Pantalla principal/llamada instantánea" width=270 height=585/></p>

<p><img src="doc/img/llamadaprog.png" alt="Pantalla de llamada programada" width=270 height=585/></p>

<p><img src="doc/img/consultar.png" alt="Pantalla de contactos" width=270 height=585/></p>

<p><img src="doc/img/editar.png" alt="Pantalla de modificación de contactos" width=270 height=585/></p>

<p><img src="doc/img/anadir.png" alt="Pantalla para añadir contactos" width=270 height=585/></p>

<p><img src="doc/img/salir.png" alt="Pantalla de logout" width=270 height=585/></p>

## Diagrama de Secuencia

![Diagrama de Secuencia Escape Call](doc/img/Diagrama_de_secuencia.png)


## 4. Implantación

### Manual técnico:

#### Información relativa a la instalación:

* **Requerimientos de hardware**: 
  * *Dispositivo móvil*: cualquier dispositivo móvil Android versión 10 o superior.
  * *Almacenamiento*: se requieren un mínimo de 12 Mb de almacenamiento interno para la instalación de la aplicación y el almacenamiento de la base de datos local.
  
* **Software necesario**:
  * *Sistema Operativo*: Android 10 o superior.

* **Configuración inicial de seguridad**: 
  * *Cifrado de datos*:  tanto el email commo la contraseña de registro/acceso se almacenan cifrados mediante AES/GCM/ 256 en las Shared Preferences.  
  * *Permisos*: la aplicación solicita uno o ambos permisos dependiendo de la API del sistema:
    * Programar alarmas exactas: permite a la aplicación que programe alarmas y otras acciones que se lleven a cabo a una hora determinada.
    * Mostrar sobre otras aplicaciones: permite a la aplicación que se muestre sobre otras aplicaciones que se estén usando.

* **Carga inicial de datos en la base de datos**: la base de datos ya tiene una serie de datos por defecto, a fin de garantizar el buen funcionamiento de la aplicación. Dichos datos será modificables por el usuario en cualquiera de sus valores, pero no podrán ser eliminados.

* **Usuarios del sistema**: cualquier usuario es un usuario del sistema.

* **Usuarios de la aplicación**: cualquier usuario con un dispositivo Android compatible puede instalar y utilizar esta aplicación.


### Información relativa a la administración del sistema:

Escape Call está concebida como una aplicación móvil diseñada para funcionar de forma autónoma y de la forma más simple posible en el dispositivo del usuario. Por tanto, la administración del sistema se limita a aquellas acciones que el propio usuario debe realizar para personalizar los datos de uso (ficticios, a priori) y para garantizar el acceso exclusivo a la aplicación.
  
* **Gestión de usuarios**: la aplicación está diseñada para ser utilizada por un único usuario (en principio, el propietario del dispositivo).
* **Gestión de seguridad**: si se desea, para añadir una capa más de seguridad aparte del bloqueo del propio teléfono, cada vez que se acceda a la aplicación será necesario que el usuario introduzca email y contraseña.
* **Gestión de incidencias**: en principio, y tras todas las pruebas efectuadas, no debería haber incidencias dado el uso de la aplicación. De haberlas, por favor sírvase contactar con el autor en jorgemagalv@gmail.com, describiendo lo más detalladamente el problema encontrado, y a ser posible con capturas de pantalla del incidente, para de esta manera tratar de solventarlo lo antes posible.

**Nota:** tras revisar varias instalaciones en diferentes dispositivos, se ha detectado la posibilidad de que no se adquieran los permisos necesarios, a pesar de autorizarlos expresamente cuando se solicitan. Como ya se ha comentado, Escape Call es perfectamente segura, dado que no accede a ningún dato externo a la propia aplicación. Por tanto, si eso sucediese, únicamente habrá que dirigirse a **Ajustes->Aplicaciones->Permisos->Otros permisos->Escape Call** y autorizar ahí expresamente los permisos que se incluyan en esa sección. Esto resolverá los problemas de acceso a las funcionalidades requeridas por la aplicación, garantizando su buen funcionamiento.


### Información relativa al matenimiento del sistema: 

* **Corrección de errores**: de comunicarse algún tipo de incidente, se crearán los parches o actualizaciones pertinentes, a fin de solventarlos.
* **Añadir nuevas funcionalidades**: en versiones posteriores se prevé la posibilidad de añadir grabaciones de voz al recibir una llamada, de añadir nuevos tonos de llamada o del acceso a aquellos ya existentes en el teléfono, o la posibilidad de cambiar la contraseña de acceso.
* **Adaptación por actualizaciones de software y/o hardware**: de producirse cambios, al irse incrementando las versiones de Android, en los permisos requeridos, cambios en el lenguaje de programación (Kotlin) o en las bibliotecas empleadas, o bien en el hardware, se realizarán los cambios pertinentes para garantizar el buen funcionamiento de la aplicación y, de ser posible y razonable, la compatibilidad con estados anteriores de todo ello.


## Protección de datos de carácter persoal.

Dadas tanto la finalidad (generar llamadas falsas), como las propias características de la aplicación (cuyos datos internos, en principio pretenden ser ficticios), no procede en esta caso concreto el gestionar la protección de datos de carácter persoal. Los datos que se almacenan en la aplicación, bien sea en la base de datos o en las Shared Preferences, no deberían ser en ningún caso reales (a no ser que el usuario así lo desee). Es decir, los datos de los contactos a priori serán ficticios, y los datos de registro (incluido el email) tampoco deben ser un problema a ese respecto. Esto es así, porque el email únicamente se solicita como una forma cualquiera de generar un "nombre de usuario", pero en ningun caso se verifica que ese email no sea ficticio, como por ejemplo enviando un correo solicitando confirmación a dicho email (no hay conexión de la aplicación a una red). En todo caso, y a pesar de todo lo expuesto, tanto email como contraseña se almacenan encriptados en la aplicación, lo cual en principio garantiza la seguridad de esos datos, además de existir la posibilidad por parte del usuario de evitar un acceso indebido a la aplicación simplemente deslogándose al salir.


##### Derechos del Usuario

Como ya se ha dicho, Escape Call está diseñada de tal forma que no debería existir ninguna posibilidad de poner en riesgo los datos de sus usuarios. Sin embargo, es necesario recordar que la seguridad de cualquier dato depende en gran medida de las acciones del propio usuario. Por tanto, es altamente recomendable, dadas las características y el propósito de Escape Call, el no proporcionar datos reales tanto al registrarse como al configurar los datos de los contactos.


#### Puedes consultar el manual de usario haciendo click [aquí.](doc/manual_usuario.md)


## Guía de contribución

Si deseas contribuir a Escape Call por supuesto puedes hacerlo. Cualquier aporte o sugerencia, por pequeño que sea, pueden suponer una gran mejora para este humilde proyecto de código abierto. En este caso, y como posibles opciones, puedes contribuir:
 
* **Desarrollando nuevas funcionalidades**
* **Corrigiendo errores y optimizando el código**
* **Rediseñando la interfaz de usuario**
* **Traduciendo la aplicación a nuevos idiomas**

o cualquier otra cosa que se te pueda ocurrir, y a mi no.

##### Cómo empezar a contribuir

*  Clonar el repositorio:
  ```Bash

    git clone https://gitlab.iessanclemente.net/damd/a21jorgema.git
```

* Crear una nueva rama:
```Bash

git checkout -b mi-contribucion
```
* Añadir y commitear tus cambios:

```Bash

git add .
git commit -m "Cambio 1"
```

* Realizar un push a tu rama:
```Bash

git push origin mi-contribucion 

```

* Envíar una merge request: para ello consulta en GitLab cómo crear una [merge request](https://docs.gitlab.com/ee/user/project/merge_requests/creating_merge_requests.html).


¡Gracias por ayudar a crecer a Escape Call!


## 5. Referencias y otros enlaces

* [Android Clean Architecture](https://medium.com/@BerkOzyurt/android-clean-architecture-mvvm-usecase-ae1647f0aea3)
* [Practical Guide to Clean Architecture in Android](https://medium.com/@nimit.raja/practical-guide-to-clean-architecture-in-android-kotlin-compose-edition-378f2897cdaa)
* [Principios de Clean Architecture + MVVM enfocado al desarrollo android nativo](https://medium.com/@orlandroyd/principios-de-clean-architecture-mvvm-enfocado-al-desarrollo-android-nativo-parte-1-93ae09db4777)
* [Patrones de diseño en Kotlin](https://medium.com/@kevinhomorales/patrones-de-disen%CC%83o-en-kotlin-5c834ce9944c)
* [Usa MVVM en tus apps con Kotlin](https://medium.com/@kevinhomorales/usa-mvvm-en-tus-apps-con-kotlin-2d337c619431#:~:text=explicando%20este%20patr%C3%B3n.-,Model%20View%20ViewModel,y%20el%20mantenimiento%20del%20c%C3%B3digo)
* [Actividad en Android](https://developer.android.com/guide/topics/manifest/activity-element?hl=es-419)
* [Common intents](https://developer.android.com/guide/components/intents-common?hl=es-419)
* [Creación del logo](https://logo.com/)
* [Documentación Room](https://developer.android.com/training/data-storage/room?hl=es-419#kts)
* [Room en Android con Kotlin](https://youtu.be/lYBb4QedYH8?si=KuYtFsKc3mG5iDez)
* [Room Database](https://developer.android.com/reference/kotlin/androidx/room/RoomDatabase)
* [Inserción manual de dependencias](https://developer.android.com/training/dependency-injection/manual?hl=es-419)
* [Inserción de dependencias con Hilt](https://developer.android.com/training/dependency-injection/hilt-android?hl=es-419)
* [TimePicker](https://www.youtube.com/watch?v=OJrY8EU96t4)
* [Exposed Drop-Down Menu](https://youtu.be/isZ1vrOuG2o?si=UdpinmrBu6tYWiUm)
* [How to create a Simple Alarm Clock App in Android](https://learntodroid.com/how-to-create-a-simple-alarm-clock-app-in-android/)
* [Development of alarm application on Android](https://www.youtube.com/watch?v=2ykRrMU1LPM)
* [How schedule alarms on android](https://www.youtube.com/watch?v=mWb_hEBLIqA)
* [Bottom Navigation View Android Developers](https://developer.android.com/reference/com/google/android/material/bottomnavigation/BottomNavigationView)
* [Bottom Navigation View Medium.com](https://medium.com/@mohammadvahidsoudagar264/complete-bottom-navigation-view-in-android-studio-using-navigation-components-02a32fce1359)
* [Bottom Navigation View FoxAndroid](https://www.youtube.com/watch?v=YlIHxIAoHzU&pp=ygUgbmF2ZWdhY2lvbiBhbmRyb2lkIHN0dWRpbyBrb3RsaW4%3D)
* [Recycler View AristiDevs](https://www.youtube.com/watch?v=k3zoVAMuW5w&list=PL8ie04dqq7_OmayyHRawwWkX3ZkrYlsTa)
* [Recycler View DevExpert](https://www.youtube.com/watch?v=IaYDkgwzil8&pp=ygUbcmVjeWNsZXJ2aWV3IGFuZHJvaWQgc3R1ZGlv)
* [Recycler View Android Developers](https://developer.android.com/develop/ui/views/layout/recyclerview?hl=es-419)
* [Cómo agregar botones a tu app](https://developer.android.com/develop/ui/views/components/button?hl=es-419)
* [Permisos Android Developers](https://developer.android.com/guide/topics/permissions/overview?hl=es-419)
* [Cómo agregar un botón de acción flotante](https://developer.android.com/develop/ui/views/components/floating-action-button?hl=es-419)
* [Cómo usar SharedPreferences en Android](https://www.youtube.com/watch?v=HGnHNd5Y_FE)
* [Encriptación](https://developer.android.com/reference/androidx/security/crypto/EncryptedSharedPreferences)
* [Internacionalización Android Developers](https://developer.android.com/training/basics/supporting-devices/languages?hl=es-419)
* [Internacionalización DevExpert](https://www.youtube.com/watch?v=_ADu65MR1bU)