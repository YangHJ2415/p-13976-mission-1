package com.domain.wiseSaying.entity

data class WiseSaying (

    var author: String,
    var content: String
) {
    // var id: Int = 0
    var id: Int = 0

    fun update(author: String, content: String) {
        this.author = author
        this.content = content
    }

    fun isNew(): Boolean {
        return id == 0
    }
}