package com

fun main() {
    var id = 0
    val wiseList = mutableListOf<WiseSaying>()

    println("== 명언 앱 ==")
    while(true) {
        print("명령) ")

        val input = readlnOrNull()?.trim() ?: ""

        // rq 객체 생성
        // Rq 클래스는 명령어를 파싱하는 역할
        val rqInput = Rq(input)

        if (rqInput.action == "종료") break

        // 등록 명령어처리
        else if (rqInput.action == "등록"){
            // 명언 입력 받기
            print("명언 : ")
            val wiseSaying = readlnOrNull()?.trim() ?: ""
            // 작가 입력 받기
            print("작가 : ")
            val author = readlnOrNull()?.trim() ?: ""
            id++
            println("${id}번 명언이 등록되었습니다.")
            wiseList.add(WiseSaying(id, author, wiseSaying))

        // 목록 명령어처리
        } else if (rqInput.action == "목록") {
            println("번호 / 작가 / 명언")
            println("---------------")

            // 등록된 명언 목록 비었을 때
            if (wiseList.isEmpty()) {
                println("등록된 명언이 없습니다.")
                continue

            } else {
                // 1. for - in 연산자를 사용
//                for (it in wiseList) {
//                    println("${it.id} / ${it.author} / ${it.content}")
//                }
                // 2. forEach를 사용
                wiseList.forEach {
                    println("${it.id} / ${it.author} / ${it.content}")
                }
            }

        // 삭제 명령어 처리
        } else if (rqInput.action == "삭제") {
            val id = rqInput.getParamValueAsInt("id", 0)

            // default
            if(id == 0){
                println("id를 정확히 입력해 주세요")
                continue
            }

            //wiseList에서 id에 해당하는 명언을 찾아서 삭제
            val wiseSaying = wiseList.firstOrNull() { it.id == id }
            if (wiseSaying == null){
                // 여기는 wiseSaying 변수가 null인 경우 (nullable 타입)
                println("${id}번 명언은 존재하지 않습니다.")
                continue
            } else {
                // 여기서부터는 wiseSaying 변수가 nullable이 아님, 스마트 캐스팅
                wiseList.remove(wiseSaying)
                println("${id}번 명언이 삭제되었습니다.")
            }
        }
    }
}