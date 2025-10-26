package com.codelab.attackattack.application.usecase

import com.codelab.attackattack.domain.model.Fighter
import com.codelab.attackattack.domain.repository.FighterRepository

class GetFighterByIdUseCase (
    private val repository: FighterRepository
){
    fun execute(id: String): Fighter? {
        return repository.findById(id)
    }
}