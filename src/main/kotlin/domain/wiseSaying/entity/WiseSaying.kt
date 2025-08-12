package com.domain.wiseSaying.entity

data class WiseSaying (
    val id: Int,
    var author: String,
    var content: String
) {
    fun update(author: String, content: String) {
        this.author = author
        this.content = content
    }
}