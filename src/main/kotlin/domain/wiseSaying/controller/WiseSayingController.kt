package com.domain.wiseSaying.controller

import com.Rq
import com.domain.wiseSaying.entity.WiseSaying

class WiseSayingController {
    var id = 0
    val wiseList = mutableListOf<WiseSaying>()

    // 등록 명령어처리
    fun actionWrite(rqInput: Rq){
        // 명언 입력 받기
        print("명언 : ")
        val wiseSaying = readlnOrNull()?.trim() ?: ""
        // 작가 입력 받기
        print("작가 : ")
        val author = readlnOrNull()?.trim() ?: ""
        id++
        println("${id}번 명언이 등록되었습니다.")
        wiseList.add(WiseSaying(id, author, wiseSaying))
    }

    fun actionList(rqInput: Rq){
        println("번호 / 작가 / 명언")
        println("---------------")

        // 등록된 명언 목록 비었을 때
        if (wiseList.isEmpty()) {
            println("등록된 명언이 없습니다.")
            return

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
    }

    // 삭제 명령어 처리
    fun actionDelete(rqInput: Rq) {

        val id = rqInput.getParamValueAsInt("id", 0)

        // default
        if(id == 0){
            println("id를 정확히 입력해 주세요")
            return
        }

        //wiseList에서 id에 해당하는 명언을 찾아서 삭제
        val wiseSaying = wiseList.firstOrNull() { it.id == id }
        if (wiseSaying == null){
            // 여기는 wiseSaying 변수가 null인 경우 (nullable 타입)
            println("${id}번 명언은 존재하지 않습니다.")
            return
        } else {
            // 여기서부터는 wiseSaying 변수가 nullable이 아님, 스마트 캐스팅
            wiseList.remove(wiseSaying)
            println("${id}번 명언이 삭제되었습니다.")
        }
    }

}