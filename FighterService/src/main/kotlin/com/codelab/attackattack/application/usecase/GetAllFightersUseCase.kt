package com.codelab.attackattack.application.usecase

import com.codelab.attackattack.domain.model.Fighter
import com.codelab.attackattack.domain.repository.FighterRepository

class GetAllFightersUseCase (
    private val repository: FighterRepository
){
    fun execute() : List<Fighter>{
        return repository.findAll()
    }
}