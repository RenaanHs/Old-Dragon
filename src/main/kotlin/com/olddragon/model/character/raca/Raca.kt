package main.kotlin.com.olddragon.model.character.raca

interface Raca {
    val nome: String
    val movimento: Int
    val infravisao: Int
    val alinhamento: String
    fun aplicarBonusAtributos(atributos: MutableMap<String, Int>)
    fun habilidadesEspeciais(): List<String>
}
