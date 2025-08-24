package main.kotlin.com.olddragon

import main.kotlin.com.olddragon.service.CriacaoPersonagemService

fun main() {
    val criacaoService = CriacaoPersonagemService()
    val personagem = criacaoService.criarPersonagem()

    println("\n=== Personagem Criado ===")
    println(personagem)
}