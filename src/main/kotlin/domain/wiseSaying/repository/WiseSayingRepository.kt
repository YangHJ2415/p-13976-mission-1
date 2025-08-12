package com.domain.wiseSaying.repository

import com.domain.wiseSaying.entity.WiseSaying

class WiseSayingRepository {
    private var id = 0
    private val wiseList = mutableListOf<WiseSaying>()

    fun save(wiseSaying: WiseSaying): WiseSaying {

        if (wiseSaying.isNew()){
            wiseSaying.id = ++id
            wiseList.add(wiseSaying)
        }

        return wiseSaying
    }

    fun isEmpty(): Boolean {
        return wiseList.isEmpty()
    }

    fun findAll(): List<WiseSaying> {
        return wiseList
    }

    fun findById(id: Int): WiseSaying? {
        return wiseList.firstOrNull { it.id == id }
    }

    fun delete(wiseSaying: WiseSaying) {
        wiseList.remove(wiseSaying)
    }

}