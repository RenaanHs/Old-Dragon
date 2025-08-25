package main.kotlin.com.olddragon.model.character.atributos

data class Atributos(
    var forca: Int,
    var destreza: Int,
    var constituicao: Int,
    var inteligencia: Int,
    var sabedoria: Int,
    var carisma: Int
) {
    fun toMutableMap(): MutableMap<String, Int> {
        return mutableMapOf(
            "Força" to forca,
            "Destreza" to destreza,
            "Constituição" to constituicao,
            "Inteligência" to inteligencia,
            "Sabedoria" to sabedoria,
            "Carisma" to carisma
        )
    }

    companion object {
        fun fromMap(map: Map<String, Int>): Atributos {
            return Atributos(
                forca = map["Força"] ?: 0,
                destreza = map["Destreza"] ?: 0,
                constituicao = map["Constituição"] ?: 0,
                inteligencia = map["Inteligência"] ?: 0,
                sabedoria = map["Sabedoria"] ?: 0,
                carisma = map["Carisma"] ?: 0
            )
        }
    }
}