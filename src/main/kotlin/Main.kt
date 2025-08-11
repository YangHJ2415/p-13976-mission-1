package com

fun main() {
    var cnt = 0
    val wiseList = mutableListOf<WiseSaying>()

    println("== 명언 앱 ==")
    while(true) {
        print("명령) ")

        val input = readlnOrNull()?.trim() ?: ""
        if (input == "종료") {
            break // 프로그램 종료
        } else if (input == "등록"){
            // 명언 입력 받기
            print("명언 : ")
            val wiseSaying = readlnOrNull()?.trim() ?: ""
            // 작가 입력 받기
            print("작가 : ")
            val author = readlnOrNull()?.trim() ?: ""
            cnt++
            println("${cnt}번 명언이 등록되었습니다.")
            wiseList.add(WiseSaying(cnt, author, wiseSaying))
        } else if (input == "목록") {
            println("번호 / 작가 / 명언")
            println("---------------")
            // 등록된 명언 목록 비었을 때
            if (wiseList.isEmpty()) {
                println("등록된 명언이 없습니다.")
            } else {
//                1. in 연산자를 사용
//                for (wiseSaying in wiseList) {
//                    println("${wiseSaying.id} / ${wiseSaying.author} / ${wiseSaying.content}")
//                }
                // 2. forEach를 사용
                wiseList.forEach {
                    println("${it.id} / ${it.author} / ${it.content}")
                }
            }
        }
    }
}