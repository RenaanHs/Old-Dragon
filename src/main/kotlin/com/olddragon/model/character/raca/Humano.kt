package main.kotlin.com.olddragon.model.character.raca

class Humano : Raca {
    override val nome = "Humano"
    override val movimento = 9
    override val infravisao = 0
    override val alinhamento = "Qualquer"

    override fun aplicarBonusAtributos(atributos: MutableMap<String, Int>) {
        atributos.keys.forEach { chave -> atributos[chave] = atributos[chave]!! + 1 }
    }

    override fun habilidadesEspeciais() = listOf("Versatilidade: +1 em todos os atributos")
}
