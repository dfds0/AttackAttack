package com.codelab.attackattack.domain.repository

import com.codelab.attackattack.domain.model.Fighter

interface FighterRepository {
    fun findAll(): List<Fighter>
    fun findById(id: String): Fighter?
    fun save(fighter: Fighter): Fighter
    fun update(id: String, fighter: Fighter): Fighter?
    fun delete(id: String): Boolean
}