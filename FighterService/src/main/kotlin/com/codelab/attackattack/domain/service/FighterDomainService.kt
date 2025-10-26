package com.codelab.attackattack.domain.service

import com.codelab.attackattack.domain.model.Fighter

class FighterDomainService {
    fun checkFighter(fighter: Fighter) {
        require(fighter.name.isNotBlank()) { "Name is required" }
        require(fighter.fightType.isNotEmpty()) { "Fight type is required"}
        require(fighter.life > 0) { "Life needs to be greater than 0" }
        require(fighter.attack > 0 && fighter.defense > 0) { "Attack and Defense needs to be greater than 0" }
    }
}