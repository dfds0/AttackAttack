package com.codelab.attackattack.domain.model

data class Fighter(
    val id: String,
    val name: String,
    val fightType: List<String>,
    val life: Int,
    val energy: Int,
    val attack: Int,
    val defense: Int,
    val techniques: List<String>,
    val specialTechnique: String,
    val energyRecovery: Int,
    val status: List<String>
)