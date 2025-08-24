package main.kotlin.com.olddragon.model.character

import main.kotlin.com.olddragon.model.character.atributos.Atributos
import main.kotlin.com.olddragon.model.character.classes.ClassePersonagem
import main.kotlin.com.olddragon.model.character.raca.Raca

data class Personagem(
    val nome: String,
    val raca: Raca,
    val classe: ClassePersonagem,
    val atributos: Atributos
)
