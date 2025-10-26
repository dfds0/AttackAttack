package com.codelab.attackattack.interfaceadapter.controller

import com.codelab.attackattack.application.usecase.CreateFighterUseCase
import com.codelab.attackattack.application.usecase.DeleteFighterUseCase
import com.codelab.attackattack.application.usecase.GetAllFightersUseCase
import com.codelab.attackattack.application.usecase.GetFighterByIdUseCase
import com.codelab.attackattack.application.usecase.UpdateFighterUseCase
import com.codelab.attackattack.domain.model.Fighter
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.PutMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/fighters")
class FighterController (
    private val createFighterUseCase: CreateFighterUseCase,
    private val getAllFightersUseCase: GetAllFightersUseCase,
    private val updateFightersUseCase: UpdateFighterUseCase,
    private val deleteFighterUseCase: DeleteFighterUseCase,
    private val getFighterByIdUseCase: GetFighterByIdUseCase
){

    @PostMapping
    fun create(@RequestBody fighter: Fighter): Fighter {
        return createFighterUseCase.execute(fighter)
    }

    @GetMapping
    fun getAll(): List<Fighter> {
        return getAllFightersUseCase.execute()
    }

    @PutMapping("/{id}")
    fun update(@PathVariable id:String, @RequestBody fighter: Fighter) : Fighter? {
        return updateFightersUseCase.execute(id, fighter)
    }

    @DeleteMapping("/{id}")
    fun delete(@PathVariable id: String) {
        val fighter = getFighterByIdUseCase.execute(id)
        if (fighter != null) {
            deleteFighterUseCase.execute(fighter)
        }
    }

    @GetMapping("/{id}")
    fun getById(@PathVariable id:String): Fighter? {
        return getFighterByIdUseCase.execute(id)
    }

}