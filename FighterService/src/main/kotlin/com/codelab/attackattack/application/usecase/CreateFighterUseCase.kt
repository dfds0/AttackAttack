package com.codelab.attackattack.application.usecase

import com.codelab.attackattack.domain.model.Fighter
import com.codelab.attackattack.domain.repository.FighterRepository
import com.codelab.attackattack.domain.service.FighterDomainService
import java.util.UUID

class CreateFighterUseCase (
    private val repository: FighterRepository,
    private val domainService: FighterDomainService
){
    fun execute(fighter: Fighter): Fighter {
        domainService.checkFighter(fighter)
        val fighterWithId = fighter.copy(id = UUID.randomUUID().toString())
        return repository.save(fighterWithId)
    }
}