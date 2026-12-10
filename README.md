# Segundo-lote-easy

# Ejercicio 11: Climbing Stairs (LeetCode 70)

## Idea del algoritmo

El problema pide contar de cuantas formas distintas se puede subir una
escalera de n escalones, subiendo 1 o 2 escalones en cada movimiento.

Mi solucion usa la tecnica de backtracking: pruebo todas las formas
posibles de subir y regreso un paso cuando un camino ya termino o ya
no sirve. Uso un metodo que se llama a si mismo (recursion) con la
posicion actual, que empieza en 0 (el suelo):

1. Si la posicion es igual a n, llegue exacto al final y cuenta como 1
   forma.
2. Si la posicion es mayor que n, me pase y ese camino no sirve, asi
   que cuenta como 0 formas.
3. Si no, pruebo las dos opciones: subir 1 escalon y subir 2 escalones.
   Las formas desde la posicion actual son la suma de las formas de
   cada opcion.

Backtracking puro revisa cada camino por separado y repite muchos
calculos, por eso con n = 45 seria demasiado lento. Para evitarlo uso
un arreglo llamado memoria, donde guardo las formas que ya calcule
desde cada escalon. Si un camino llega de nuevo a un escalon que ya
calcule, uso el valor guardado en lugar de volver a calcularlo.

Con n = 3 las formas son 1+1+1, 1+2 y 2+1, por eso el resultado es 3.

## Investigacion: tecnica de backtracking

### Que es

Backtracking (vuelta atras) es una tecnica para resolver problemas en
los que hay que tomar una serie de decisiones. La solucion se va
construyendo paso a paso: en cada paso se elige una opcion y se sigue
avanzando. Si ese camino ya no puede funcionar, o si ya se llego a una
solucion completa, se regresa un paso, se deshace la ultima decision y
se prueba la siguiente opcion.

Es como recorrer un laberinto: en cada cruce eliges un camino, y si
llegas a un callejon sin salida, regresas al ultimo cruce y pruebas
otro. Asi se exploran todas las posibilidades, pero sin seguir
avanzando por las que ya no sirven.

### Como funciona

1. Elegir una de las opciones disponibles.
2. Avanzar con esa opcion.
3. Si ya es una solucion completa, contarla o guardarla. Si ya no
   puede servir, dejar de avanzar por ese camino.
4. Deshacer la decision (regresar un paso).
5. Probar la siguiente opcion y repetir.

Se suele escribir con recursion, porque cada decision lleva al mismo
problema pero un poco mas pequeno. Algunos problemas clasicos que se
resuelven con backtracking son los laberintos, el sudoku, el problema
de las N reinas y generar todas las permutaciones de una lista.

### Como lo aplique en Climbing Stairs

En cada escalon hay dos opciones: subir 1 o subir 2. Si llego
exactamente al escalon n, cuento una forma nueva. Si me paso, regreso.
En mi codigo, regresar un paso ocurre solo: la posicion es un
parametro del metodo, asi que cuando una llamada termina, la anterior
sigue con su propia posicion, como si no hubiera avanzado.

Con n = 3 se prueban estos caminos:

- 1 + 1 + 1 llega a 3, cuenta.
- 1 + 1 + 2 llega a 4, se pasa, regreso.
- 1 + 2 llega a 3, cuenta.
- 2 + 1 llega a 3, cuenta.
- 2 + 2 llega a 4, se pasa, regreso.

### Backtracking con memoria

El problema del backtracking puro es que el numero de caminos crece
muy rapido y se repiten los mismos calculos. Guardar los resultados
ya calculados (memoria) hace que cada escalon se calcule una sola vez.
Esta mejora se conoce como memorizacion y es la base de la
programacion dinamica.

## Evidencia

![Evidencia Climbing Stairs](img/capturas/ejercicio-11.png)


# Ejercicio 12: Remove Duplicates from Sorted List

## Idea del algoritmo

El problema pide quitar los valores repetidos de una lista enlazada
que ya esta ordenada, de forma que cada valor aparezca una sola vez.

Como la lista esta ordenada, los valores repetidos siempre quedan uno
junto al otro. Mi solucion recorre la lista comparando cada nodo con
el que le sigue:

1. Uso una variable actual que empieza en el primer nodo.
2. Mientras actual y el nodo que le sigue existan, comparo sus
   valores.
3. Si son iguales, hago que actual apunte al nodo que esta despues del
   repetido, y asi el repetido se sale de la lista. En este caso no
   avanzo, porque el nuevo nodo que quedo junto a actual tambien puede
   ser una copia.
4. Si son distintos, avanzo actual al siguiente nodo.
5. Al terminar, devuelvo el primer nodo de la lista, que nunca se
   borra porque siempre es la primera aparicion de su valor.

Con `[1,1,2]`, el segundo 1 se salta y la lista queda `[1,2]`.

## Evidencia

![Evidencia Remove Duplicates](img/capturas/ejercicio-12.png)


# Ejercicio 13: Merge Sorted Array

## Idea del algoritmo

El problema pide juntar dos arreglos ordenados en el primero de ellos,
de forma que el resultado quede ordenado. El primer arreglo tiene al
final espacios libres (ceros) para que quepan los elementos del
segundo.

Mi solucion copia el segundo arreglo en esos espacios libres y luego
ordena todo el primer arreglo:

1. Con un ciclo recorro los n elementos del segundo arreglo.
2. Cada elemento lo copio en el primer arreglo, empezando en la
   posicion m, que es el primer espacio libre.
3. Despues de copiar, el primer arreglo tiene exactamente los m + n
   numeros que hay que juntar, pero desordenados. Los ordeno de menor
   a mayor.

El metodo no devuelve nada porque el resultado debe quedar dentro del
primer arreglo.

Con `[1,2,3,0,0,0]` y `[2,5,6]`, despues de copiar queda
`[1,2,3,2,5,6]` y despues de ordenar queda `[1,2,2,3,5,6]`.

## Clases utilizadas

- Arrays (java.util): es una clase de Java con herramientas para
  trabajar con arreglos. La use porque ordenar el arreglo yo mismo
  implicaba escribir un algoritmo de ordenamiento completo, y esta
  clase ya lo trae hecho. Use su metodo sort(), que ordena un arreglo
  de numeros de menor a mayor.

## Evidencia

![Evidencia Merge Sorted Array](img/capturas/ejercicio-13.png)


# Ejercicio 14: Same Tree

## Idea del algoritmo

El problema pide saber si dos arboles binarios son iguales, es decir,
que tengan la misma forma y los mismos valores en cada nodo.

Mi solucion compara los arboles nodo por nodo, usando el mismo metodo
para cada rama (recursion). Para cada par de nodos reviso estos casos
en orden:

1. Si los dos nodos estan vacios (null), son iguales y devuelvo true.
2. Si solo uno esta vacio, los arboles tienen distinta forma y
   devuelvo false.
3. Si los dos existen pero sus valores son distintos, devuelvo false.
4. Si los dos existen y tienen el mismo valor, los arboles son iguales
   solo si las ramas izquierdas son iguales y las ramas derechas
   tambien. Para saberlo, me llamo a mi mismo con los hijos izquierdos
   y luego con los hijos derechos.

Primero reviso si hay nodos vacios y despues comparo los valores, para
no intentar leer el valor de un nodo que no existe.

Con `[1,2]` y `[1,null,2]`, en la rama izquierda uno de los arboles
tiene el 2 y el otro esta vacio, por eso el resultado es false.

## Evidencia

![Evidencia Same Tree](img/capturas/ejercicio-14.png)




# Ejercicio 15: Path Sum (LeetCode 112)

## Idea del algoritmo

El problema pide saber si en un arbol binario existe un camino desde
la raiz hasta una hoja cuyos valores sumen exactamente un numero dado
(targetSum). Una hoja es un nodo sin hijos.

Mi solucion prueba todos los caminos de la raiz a las hojas, usando el
mismo metodo para cada rama (recursion). En lugar de sumar los valores
del camino, le voy restando cada valor al numero que se busca, y
pregunto si en la rama de abajo se puede lograr lo que falta. Para
cada nodo reviso estos casos en orden:

1. Si el nodo esta vacio (null), no hay camino y devuelvo false.
2. Si el nodo es una hoja, el camino termina ahi. Devuelvo true solo
   si el valor de la hoja es igual a lo que falta por sumar.
3. Si el nodo tiene hijos, calculo lo que falta (resto) restando el
   valor del nodo, y devuelvo true si el camino existe por la rama
   izquierda o por la rama derecha.

No dejo de buscar cuando lo que falta llega a 0 o se vuelve negativo,
porque los valores del arbol pueden ser negativos y todavia podrian
cambiar mas abajo.

Con `[1,2,3]` y targetSum 3, en la raiz queda un resto de 2, la hoja 2
vale justo 2, y se devuelve true.

## Investigacion: estructura Heap

### Que es

Un heap (monticulo) es un arbol binario con dos reglas:

1. Es un arbol completo: todos los niveles estan llenos, menos quiza
   el ultimo, que se va llenando de izquierda a derecha sin dejar
   huecos.
2. Cumple la propiedad de heap, que relaciona a cada nodo con sus
   hijos:
   - En un min-heap, cada nodo es menor o igual que sus hijos, asi que
     el valor mas pequeno siempre esta en la raiz.
   - En un max-heap, cada nodo es mayor o igual que sus hijos, asi que
     el valor mas grande siempre esta en la raiz.


Cada nodo es menor o igual que sus hijos (1 <= 3 y 2, 3 <= 7 y 4),
pero no hay un orden entre hermanos: el 3 esta a la izquierda del 2
aunque es mayor.

### Como se guarda

Como es un arbol completo, no necesita nodos con enlaces: se guarda en
un arreglo, de arriba hacia abajo y de izquierda a derecha. El ejemplo
anterior queda como [1, 3, 2, 7, 4]. Para el elemento en la posicion i
(empezando en 0):

- Su hijo izquierdo esta en la posicion 2 * i + 1.
- Su hijo derecho esta en la posicion 2 * i + 2.
- Su padre esta en la posicion (i - 1) / 2, dividiendo sin decimales.

### Operaciones principales

- Ver el minimo (o el maximo): es el elemento de la raiz, tarda un
  solo paso.
- Insertar: se agrega al final del arreglo y se sube intercambiandolo
  con su padre mientras sea menor que el (en un min-heap).
- Sacar el minimo (o el maximo): se quita la raiz, se pone en su lugar
  el ultimo elemento y se baja intercambiandolo con su hijo menor
  mientras sea mayor que el.

Insertar y sacar tardan tiempo proporcional a la altura del arbol,
que es de orden logaritmico (O(log n)), mucho menos que recorrer todos
los elementos.

### Para que sirve

- Colas de prioridad: atender primero al elemento mas importante.
- Ordenar con el algoritmo heapsort.
- Encontrar los k elementos mas grandes o mas pequenos de una lista.
- Algoritmos de caminos en grafos, como Dijkstra.

En Java, la clase PriorityQueue (del paquete java.util) esta hecha con
un heap. Por defecto es un min-heap: con add() se inserta, con peek()
se consulta el minimo y con poll() se saca el minimo.

### Heap contra arbol binario de busqueda

Los dos son arboles binarios, pero el heap solo ordena a cada nodo
respecto a sus hijos. No sirve para buscar un valor cualquiera, porque
habria que revisar todos los elementos. Solo es rapido para obtener el
minimo o el maximo.

### Relacion con este ejercicio

El arbol de este problema tambien es un arbol binario, pero es un
arbol cualquiera: no tiene que ser completo ni cumplir la propiedad de
heap. Ademas, el problema pide revisar los caminos de la raiz a cada
hoja, y un heap solo ayuda a obtener rapido el menor o el mayor
elemento. Por eso no use un heap en la solucion y recorri el arbol con
recursion.

## Evidencia

![Evidencia Path Sum](img/capturas/ejercicio-15.png)



# Ejercicio 16: Pascal's Triangle

## Idea del algoritmo

El problema pide generar las primeras numRows filas del triangulo de
Pascal. En este triangulo, el primer y el ultimo numero de cada fila
son 1, y cada numero del medio es la suma de los dos numeros que
tiene justo arriba.

Mi solucion construye el triangulo fila por fila:

1. Con un ciclo recorro las filas, de la 0 a la numRows - 1. La fila i
   tiene i + 1 numeros.
2. Para cada fila creo una lista vacia y con otro ciclo recorro sus
   posiciones j, de 0 a i.
3. Si j es la primera posicion (0) o la ultima (i), agrego un 1.
4. Si no, tomo la fila anterior y agrego la suma de los numeros que
   estan en las posiciones j - 1 y j de esa fila.
5. Cuando termino una fila, la agrego a la lista del triangulo.
6. Al final devuelvo la lista con todas las filas.

La fila 0 y la fila 1 solo tienen bordes, asi que nunca necesitan
buscar una fila anterior que no existe.

Con numRows = 4, la fila 3 sale de la fila 2 ([1,2,1]): 1 + 2 = 3 y
2 + 1 = 3, y con los dos 1 de los bordes queda [1,3,3,1].

## Clases utilizadas

- List (java.util): es una interfaz de Java que describe una lista
  ordenada de elementos. La use porque el problema pide devolver una
  lista de listas (List<List<Integer>>), donde cada lista interna es
  una fila del triangulo. Use sus metodos add() para agregar un
  elemento al final y get(i) para leer el elemento de la posicion i.
- ArrayList (java.util): es la clase que implementa List usando un
  arreglo que crece solo. La use para crear las listas, tanto la del
  triangulo como cada fila, porque no sabia de antemano cuantos
  elementos iba a tener cada una, y un arreglo normal tiene tamano
  fijo.

## Evidencia

![Evidencia Pascal's Triangle](img/capturas/ejercicio-16.png)




# Ejercicio 17: Pascal's Triangle II

## Idea del algoritmo

El problema pide devolver una sola fila del triangulo de Pascal: la
fila numero rowIndex, contando desde 0. En este triangulo, el primer y
el ultimo numero de cada fila son 1, y cada numero del medio es la
suma de los dos numeros que tiene justo arriba.

Como cada fila depende de la anterior, mi solucion construye el
triangulo fila por fila hasta llegar a la que se pide, y al final
devuelve solo esa fila:

1. Con un ciclo recorro las filas, de la 0 a la rowIndex, incluyendo
   la rowIndex. La fila i tiene i + 1 numeros.
2. Para cada fila creo una lista vacia y con otro ciclo recorro sus
   posiciones j, de 0 a i.
3. Si j es la primera posicion (0) o la ultima (i), agrego un 1.
4. Si no, tomo la fila anterior y agrego la suma de los numeros que
   estan en las posiciones j - 1 y j de esa fila.
5. Cuando termino una fila, la agrego a la lista del triangulo.
6. Al final devuelvo la fila que esta en la posicion rowIndex.

El ciclo de las filas llega hasta rowIndex incluido porque la
numeracion empieza en 0, asi que la fila que se pide tambien hay que
construirla.

Con rowIndex = 3 se construyen [1], [1,1], [1,2,1] y [1,3,3,1], y se
devuelve la ultima.

## Clases utilizadas

- List (java.util): es una interfaz de Java que describe una lista
  ordenada de elementos. La use porque el problema pide devolver una
  lista de numeros, y para guardar las filas del triangulo use una
  lista de listas. Use sus metodos add() para agregar un elemento al
  final y get(i) para leer el elemento de la posicion i.
- ArrayList (java.util): es la clase que implementa List usando un
  arreglo que crece solo. La use para crear las listas porque no sabia
  de antemano cuantos elementos iba a tener cada una, y un arreglo
  normal tiene tamano fijo.

## Evidencia

![Evidencia Pascal's Triangle II](img/capturas/ejercicio-17.png)




# Ejercicio 18: Valid Palindrome

## Idea del algoritmo

El problema pide saber si una frase es un palindromo, es decir, que se
lea igual de izquierda a derecha que de derecha a izquierda, despues de
pasar las letras a minuscula e ignorar todo lo que no sea una letra o
un numero.

Mi solucion tiene dos etapas:

1. Limpiar la frase: recorro cada caracter de la frase original. Si es
   una letra o un numero, lo paso a minuscula y lo agrego a un texto
   nuevo llamado limpio. Los demas caracteres (espacios, comas, signos)
   no se agregan.
2. Comparar: pongo un indice i al principio del texto limpio y otro
   indice j al final. Si los caracteres en i y en j son distintos,
   devuelvo false. Si son iguales, acerco los indices hacia el centro
   y repito. Si los indices se encuentran sin haber encontrado
   diferencias, devuelvo true.

Si la frase no tiene ninguna letra ni numero, el texto limpio queda
vacio y el resultado es true, porque un texto vacio se lee igual en
los dos sentidos.

Con `"race a car"`, el texto limpio es `raceacar`. Al comparar, la e y
la a de la mitad son distintas, y por eso el resultado es false.

## Clases utilizadas

- StringBuilder (java.lang): es una clase que sirve para construir un
  texto agregandole caracteres sin crear una copia nueva cada vez. La
  use porque la frase puede tener hasta 200,000 caracteres y si fuera
  sumando caracteres a un String normal el programa seria muy lento,
  ya que cada suma crea un texto nuevo completo. Use su metodo
  append() para agregar un caracter al final, charAt(i) para leer el
  caracter de la posicion i y length() para saber cuantos caracteres
  tiene.
- Character (java.lang): es una clase con herramientas para trabajar
  con caracteres individuales. Use isLetterOrDigit() para saber si un
  caracter es una letra o un numero y toLowerCase() para pasar una
  letra a minuscula.

## Evidencia

![Evidencia Valid Palindrome](img/capturas/ejercicio-18.png)




# Ejercicio 19: Linked List Cycle

## Idea del algoritmo

El problema da el primer nodo (head) de una lista enlazada, que es una fila de nodos donde cada uno guarda un valor y un puntero next hacia el siguiente. Hay que decir si la lista tiene un ciclo, es decir, si algun nodo del final apunta de regreso a un nodo anterior, de modo que siguiendo los punteros next nunca se llega al final. Se regresa true si hay ciclo y false si no lo hay. Por ejemplo, en la lista [3,2,0,-4] con pos = 1, el ultimo nodo regresa al nodo 2, por lo tanto hay ciclo y la respuesta es true.

La clave es que el problema dice que la lista tiene como maximo 10000 nodos. Una lista sin ciclo siempre termina en null, y como tiene a lo mas 10000 nodos, se llega a null en 10000 pasos o menos. Si se dan mas de 10000 pasos sin llegar a null, es porque algun nodo se esta repitiendo, o sea, hay ciclo.

Mi solucion recorre la lista contando los nodos que visito:

1. Creo la variable actual que empieza en head (el nodo donde estoy parado), y la variable pasos que empieza en 0 (cuantos nodos he visitado).
2. Mientras actual no sea null, le sumo 1 a pasos, porque acabo de llegar a un nodo.
3. Si pasos es mayor que 10000, regreso true. Ya visite mas nodos de los que pueden existir, entonces algun nodo se repitio y hay ciclo.
4. Si no, muevo actual al siguiente nodo con actual = actual.next y repito desde el paso 2.
5. Si actual llega a null, la lista termino y no hay ciclo, entonces regreso false. Esto tambien cubre el caso de una lista vacia (head es null), donde el ciclo ni siquiera se ejecuta.

## Evidencia

![Evidencia Linked List Cycle](img/capturas/ejercicio-19.png)



# Ejercicio 20: Excel Sheet Column Title

## Idea del algoritmo

El problema da un numero de columna (columnNumber) y pide regresar el nombre que tiene esa columna en Excel, donde las columnas se llaman A, B, ..., Z, AA, AB, y asi sucesivamente. Por ejemplo, con columnNumber = 28 la respuesta es "AB".

El problema es parecido a convertir un numero a otra base, pero con base 26 porque hay 26 letras. La diferencia es que en Excel las letras van de 1 a 26 (A es 1 y Z es 26) y no existe el cero, por eso en cada vuelta primero se resta 1 a columnNumber, para que la A valga 0 y la Z valga 25.

Mi solucion funciona asi:

1. Creo la variable resultado como un texto vacio.
2. Mientras columnNumber sea mayor que 0, repito los pasos 3 a 6.
3. Le resto 1 a columnNumber.
4. Calculo resto = columnNumber % 26, que es lo que sobra al dividir entre 26. Ese numero (de 0 a 25) indica la letra.
5. Calculo la variable letra sumando resto a la letra 'A' (si resto es 0 sale A, si es 1 sale B, etc.) y la pego al principio de resultado, porque el resto siempre da la letra de mas a la derecha.
6. Divido columnNumber entre 26 (division entera) para quedarme con lo que falta por convertir.
7. Cuando columnNumber llega a 0, regreso resultado.

## Evidencia

![Evidencia Excel Sheet Column Title](img/capturas/ejercicio-20.png)
