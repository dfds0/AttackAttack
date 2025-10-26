package com.codelab.attackattack.infrastructure.repository

import com.codelab.attackattack.domain.model.Fighter
import com.codelab.attackattack.domain.repository.FighterRepository
import com.fasterxml.jackson.core.type.TypeReference
import com.fasterxml.jackson.databind.ObjectMapper
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import java.io.File

class FighterJsonRepository(
    private val objectMapper: ObjectMapper,
) : FighterRepository {

    private val filePath = "src/main/resources/data/fighters.json"

    override fun findAll(): List<Fighter> {
        val file = File(filePath)
        if (!file.exists()) {
            return emptyList()
        }
        return objectMapper.readValue(file, object : TypeReference<List<Fighter>>() {})
    }

    override fun findById(id: String): Fighter? {
        return findAll().find { it.id == id }
    }

    override fun save(fighter: Fighter): Fighter {
        val fighters = findAll().toMutableList()
        fighters.add(fighter)
        objectMapper.writeValue(File(filePath), fighters)
        return fighter
    }

    override fun update(
        id: String,
        fighter: Fighter
    ): Fighter? {
        val fighters = findAll().toMutableList()
        val index = fighters.indexOfFirst { it.id == id }
        if (index == -1) {
            return null
        }
        fighters[index] = fighter.copy(id = id)
        objectMapper.writeValue(File(filePath), fighters)
        return fighter
    }

    override fun delete(id: String): Boolean {
        val fighters = findAll().toMutableList()
        val removed = fighters.removeIf { it.id == id }
        if (removed) {
            objectMapper.writeValue(File(filePath), fighters)
        }

        return removed
    }

}