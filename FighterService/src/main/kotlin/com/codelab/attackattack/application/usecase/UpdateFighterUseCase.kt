package com.codelab.attackattack.application.usecase

import com.codelab.attackattack.domain.model.Fighter
import com.codelab.attackattack.domain.repository.FighterRepository
import com.codelab.attackattack.domain.service.FighterDomainService

class UpdateFighterUseCase (
    private val repository: FighterRepository,
    private val domainService: FighterDomainService
){
    fun execute(id: String, fighter: Fighter): Fighter? {
        domainService.checkFighter(fighter)
        return repository.update(id, fighter)
    }
}