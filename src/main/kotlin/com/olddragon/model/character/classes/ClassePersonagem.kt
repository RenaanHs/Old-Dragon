package main.kotlin.com.olddragon.model.character.classes

interface ClassePersonagem {
    val nome: String
    fun aplicarBonusClasse(atributos: MutableMap<String, Int>)
    fun habilidadesDeClasse(): List<String>
}