package main.kotlin.com.olddragon

import main.kotlin.com.olddragon.model.character.Personagem
import main.kotlin.com.olddragon.service.CriacaoPersonagemService

fun main() {
    val criacaoService = CriacaoPersonagemService()
    val personagem = criacaoService.criarPersonagem()

    println("\n=== Personagem Criado ===")
    exibirFicha(personagem)
}

fun exibirFicha(personagem: Personagem) {
    val atributos = personagem.atributos
    val nome = personagem.nome
    val raca = personagem.raca
    val classe = personagem.classe

    val habilidadesRaca = raca.habilidadesEspeciais()
    val habilidadesClasse = classe.habilidadesDeClasse()

    val ficha = """
        ╔════════════════════════════════╗
        ║     🧝 Ficha de Personagem     ║
        ╠════════════════════════════════╣
        ║ Nome    : $nome
        ║ Raça    : ${raca.nome}
        ║ Classe  : ${classe.nome}
        ╠════════════════════════════════╣
        ║ 🧬 Atributos
        ║ Força        : ${atributos.forca}
        ║ Destreza     : ${atributos.destreza}
        ║ Constituição : ${atributos.constituicao}
        ║ Inteligência : ${atributos.inteligencia}
        ║ Sabedoria    : ${atributos.sabedoria}
        ║ Carisma      : ${atributos.carisma}
        ╠════════════════════════════════╣
        ║ ✨ Habilidades de Raça:
${habilidadesRaca.joinToString("\n") { "        ║ - $it" }}
        ║
        ║ ⚔️ Habilidades de Classe:
${habilidadesClasse.joinToString("\n") { "        ║ - $it" }}
        ╚════════════════════════════════╝
    """.trimIndent()

    println(ficha)
}
