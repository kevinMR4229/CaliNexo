## Dudas

-Me dice que no valido si le mando un id que no existe a la pantalla de detalle, pero si lo valido
en el Seeder que manda una excepcion si no encuentra el ejercicio con el id

-Me dice que tengo codigo de ejemplo en el proyecto

-Me dices que estoy utilizando el modelo en los componentes:

- En Filter category implemento el enumerado de los niveles, pero mi componen no los usa, solo los
  implemento para la preview.
- En InstructionStepZone si utilizo un modelo en mi componente (Instruction). Ya que el objetivo de
  este componente era pintar todas la cantidad de instrucciones segun el tamaño de la lista de
  instrucciones que tuviera el ejercicio. Ya elimine ese componente y su funcion la hago desde la
  pagina de detalle.
- El mismo problema tenia con MuscleGroupSection, que cree ese componente solo para que pintara la
  lista, pero ya lo borre y su funcion la hago desde la pantalla

-Me dices esto "El when de dificultad → color está duplicado en dos páginas", pero en la pantalla de
detalle yo asigno el color segun el nivel de esfuerzo de cada musculo, y en la pantalla de listado
asigno el color segun la dificultad del ejercicio. Lo que si uso los mismos colores para ambos casos

## Errores revisados

1-Un id inexistente en el detalle lanza una excepción.

2-MyButton ignora su parámetro onClick.

9-Código de ejemplo ajeno (paraExamen) dentro del proyecto.

10-Cinco componentes importan el paquete model.

11-El when de dificultad → color está duplicado en dos páginas.

12-Textos y contentDescription literales fuera de strings.xml.

14-Previews ausentes.

15-Nombres incorrectos, imports sin usar y archivos vacíos.

