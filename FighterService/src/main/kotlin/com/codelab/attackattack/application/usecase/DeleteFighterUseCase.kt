package com.codelab.attackattack.application.usecase

import com.codelab.attackattack.domain.model.Fighter
import com.codelab.attackattack.domain.repository.FighterRepository

class DeleteFighterUseCase(
    private val repository: FighterRepository
) {
    fun execute(fighter: Fighter) {
        repository.delete(fighter.id)
    }
}