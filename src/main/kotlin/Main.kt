package com

fun main() {
    var cnt = 0

    println("== 명언 앱 ==")
    while(true) {
        print("명령) ")

        val input = readlnOrNull()?.trim() ?: ""
        if (input == "종료") {
            break // 프로그램 종료
        }else if (input == "등록"){
            // 명언 입력 받기
            print("명언 : ")
            val wiseSaying = readlnOrNull()?.trim() ?: ""
            // 작가 입력 받기
            print("작가 : ")
            val author = readlnOrNull()?.trim() ?: ""
            cnt++
            println("${cnt}번 명언이 등록되었습니다.")
        }
    }
}