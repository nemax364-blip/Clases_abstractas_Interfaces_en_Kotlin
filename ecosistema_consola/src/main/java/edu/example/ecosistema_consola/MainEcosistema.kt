package edu.example.ecosistema_consola

interface Comestible {
    fun formaDeComer(): String
    fun caloriasAportadas(): Double
}

enum class TipoSabor {
    DULCE, ACIDO, CITRICO, AMARGO
}


data class Habitat(val tipo: String, val temperaturaPromedio: Double, val region: String)
data class Cuidador(val nombre: String, val aniosExperiencia: Int, val especialidad: String)
data class Origen(val pais: String, val region: String, val productor: String)
data class InformacionNutricional(val calorias: Double, val azucar: Double, val fibra: Double, val proteinas: Double)

// clase animal
abstract class Animal(
    val nombre: String,
    val edad: Int,
    val peso: Double,
    val habitat: Habitat,
    val cuidador: Cuidador
) {
    abstract fun hacerSonido(): String

    fun mostrarInfo() {
        println("Animal: $nombre")
        println("Edad: $edad")
        println("Peso: $peso kg")
        println("Hábitat: ${habitat.tipo}")
        println("Sonido: ${hacerSonido()}")

        if (this is Comestible) {
            println("Comestible: Sí")
            println("Forma de comer: ${this.formaDeComer()}")
        } else {
            println("Comestible: No")
        }
        println()
    }
}

// clase fruta
abstract class Fruta(
    val nombre: String,
    val color: String,
    val peso: Double,
    val nivelDulzura: Int,
    val origen: Origen,
    val infoNutricional: InformacionNutricional
) : Comestible {
    abstract fun tipoSabor(): TipoSabor
}

// animales
class Leon(nombre: String, edad: Int, peso: Double, habitat: Habitat, cuidador: Cuidador) :
    Animal(nombre, edad, peso, habitat, cuidador) {
    override fun hacerSonido(): String {
        return "Rugido"
    }
}

class Gallina(nombre: String, edad: Int, peso: Double, habitat: Habitat, cuidador: Cuidador) :
    Animal(nombre, edad, peso, habitat, cuidador), Comestible {
    override fun hacerSonido() = "Cacareo"
    override fun formaDeComer() = "Cocida"
    override fun caloriasAportadas() = 239.0
}

class Vaca(nombre: String, edad: Int, peso: Double, habitat: Habitat, cuidador: Cuidador) :
    Animal(nombre, edad, peso, habitat, cuidador), Comestible {
    override fun hacerSonido() = "Mugido"
    override fun formaDeComer() = "Carne"
    override fun caloriasAportadas() = 250.0
}

// frutas
class Manzana(nombre: String, color: String, peso: Double, nivelDulzura: Int, origen: Origen, infoNutricional: InformacionNutricional) :
    Fruta(nombre, color, peso, nivelDulzura, origen, infoNutricional) {
    override fun tipoSabor() = TipoSabor.DULCE
    override fun formaDeComer() = "Cruda o en postres"
    override fun caloriasAportadas() = infoNutricional.calorias
}

class Platano(nombre: String, color: String, peso: Double, nivelDulzura: Int, origen: Origen, infoNutricional: InformacionNutricional) :
    Fruta(nombre, color, peso, nivelDulzura, origen, infoNutricional) {
    override fun tipoSabor() = TipoSabor.DULCE
    override fun formaDeComer() = "Crudo o en licuados"
    override fun caloriasAportadas() = infoNutricional.calorias
}

class Naranja(nombre: String, color: String, peso: Double, nivelDulzura: Int, origen: Origen, infoNutricional: InformacionNutricional) :
    Fruta(nombre, color, peso, nivelDulzura, origen, infoNutricional) {
    override fun tipoSabor() = TipoSabor.CITRICO
    override fun formaDeComer() = "En jugo o gajos"
    override fun caloriasAportadas() = infoNutricional.calorias
}


fun main() {
    val habSabana = Habitat("Sabana", 30.0, "África")
    val habGranja = Habitat("Granja", 20.0, "Norteamérica")

    val cuidaZoo = Cuidador("Carlos", 10, "Zoológico")
    val granjero = Cuidador("Don Pepe", 25, "Ganadería")

    val origMex = Origen("México", "Chihuahua", "Huertos del Norte")
    val origEcuador = Origen("Ecuador", "Costa", "Bananera")
    val origEspana = Origen("España", "Valencia", "Cítricos SL")

    val infoManz = InformacionNutricional(52.0, 10.4, 2.4, 0.3)
    val infoPlat = InformacionNutricional(89.0, 12.2, 2.6, 1.1)
    val infoNar = InformacionNutricional(47.0, 9.0, 2.4, 0.9)

    val leon1 = Leon("León", 5, 190.0, habSabana, cuidaZoo)
    val gallina1 = Gallina("Gallina", 2, 3.0, habGranja, granjero)
    val vaca1 = Vaca("Vaca", 4, 600.0, habGranja, granjero)

    val manzana1 = Manzana("Manzana", "Roja", 0.15, 8, origMex, infoManz)
    val platano1 = Platano("Plátano", "Amarillo", 0.12, 9, origEcuador, infoPlat)
    val naranja1 = Naranja("Naranja", "Naranja", 0.20, 6, origEspana, infoNar)

    val listaEcosistema = listOf(leon1, gallina1, vaca1, manzana1, platano1, naranja1)

    for (item in listaEcosistema) {
        if (item is Animal) {
            item.mostrarInfo()
        } else if (item is Fruta) {
            println("Fruta: ${item.nombre}")
            println("Color: ${item.color}")
            println("Sabor: ${item.tipoSabor()}")
            println("Origen: ${item.origen.pais}")
            println("Forma de comer: ${item.formaDeComer()}")
            println("Calorías: ${item.caloriasAportadas()}")
            println()
        }
    }
}