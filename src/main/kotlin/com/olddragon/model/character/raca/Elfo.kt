package main.kotlin.com.olddragon.model.character.raca

class Elfo : Raca {
    override val nome = "Elfo"
    override val movimento = 9
    override val infravisao = 18
    override val alinhamento = "Qualquer não caótico"

    override fun aplicarBonusAtributos(atributos: MutableMap<String, Int>) {
        atributos["Destreza"] = atributos["Destreza"]!! + 2
        atributos["Constituição"] = atributos["Constituição"]!! - 1
    }

    override fun habilidadesEspeciais() = listOf("Visão aguçada", "Resistência a encantamentos")
}