package com.devhjs.liargame.data.repository

import com.devhjs.liargame.domain.model.KeywordPair
import com.devhjs.liargame.domain.repository.KeywordRepository
import javax.inject.Inject
import kotlin.random.Random

class KeywordRepositoryImpl @Inject constructor() : KeywordRepository {

    private val keywordMap = mapOf(
        "음식" to listOf(
            KeywordPair("피자", "파이"), KeywordPair("햄버거", "샌드위치"), KeywordPair("치킨", "오리구이"),
            KeywordPair("라면", "우동"), KeywordPair("김밥", "초밥"), KeywordPair("떡볶이", "쫄면"),
            KeywordPair("짜장면", "짬뽕"), KeywordPair("삼겹살", "목살"), KeywordPair("비빔밥", "덮밥"),
            KeywordPair("카레", "스튜"), KeywordPair("초밥", "롤"), KeywordPair("파스타", "리조또"),
            KeywordPair("스테이크", "바비큐"), KeywordPair("샐러드", "콜슬로"), KeywordPair("만두", "딤섬"),
            KeywordPair("순대", "소시지"), KeywordPair("토스트", "브루스케타"), KeywordPair("빙수", "아이스크림"),
            KeywordPair("케이크", "머핀"), KeywordPair("도넛", "베이글")
        ),
        "동물" to listOf(
             KeywordPair("강아지", "늑대"), KeywordPair("고양이", "삵"), KeywordPair("호랑이", "표범"),
             KeywordPair("사자", "치타"), KeywordPair("코끼리", "하마"), KeywordPair("기린", "낙타"),
             KeywordPair("말", "당나귀"), KeywordPair("토끼", "산토끼"), KeywordPair("곰", "너구리"),
             KeywordPair("판다", "너구리"), KeywordPair("여우", "코요테"), KeywordPair("원숭이", "침팬지"),
             KeywordPair("돌고래", "고래"), KeywordPair("상어", "가오리"), KeywordPair("독수리", "매"),
             KeywordPair("펭귄", "바다오리"), KeywordPair("닭", "칠면조"), KeywordPair("오리", "거위"),
             KeywordPair("개구리", "두꺼비"), KeywordPair("뱀", "장어")
        ),
        "직업" to listOf(
            KeywordPair("의사", "간호사"), KeywordPair("경찰", "경비"), KeywordPair("소방관", "구조대원"),
            KeywordPair("교사", "강사"), KeywordPair("요리사", "주방장"), KeywordPair("변호사", "법무사"),
            KeywordPair("검사", "판사"), KeywordPair("기자", "작가"), KeywordPair("PD", "촬영감독"),
            KeywordPair("배우", "모델"), KeywordPair("가수", "댄서"), KeywordPair("아이돌", "연습생"),
            KeywordPair("개발자", "프로그래머"), KeywordPair("디자이너", "일러스트레이터"), KeywordPair("건축가", "토목기사"),
            KeywordPair("파일럿", "승무원"), KeywordPair("선수", "코치"), KeywordPair("감독", "코치"),
            KeywordPair("유튜버", "스트리머"), KeywordPair("사장", "매니저")
        ),
        "장소" to listOf(
            KeywordPair("학교", "학원"), KeywordPair("병원", "약국"), KeywordPair("편의점", "마트"),
            KeywordPair("카페", "베이커리"), KeywordPair("식당", "뷔페"), KeywordPair("영화관", "극장"),
            KeywordPair("놀이공원", "워터파크"), KeywordPair("도서관", "서점"), KeywordPair("헬스장", "체육관"),
            KeywordPair("수영장", "사우나"), KeywordPair("공항", "터미널"), KeywordPair("기차역", "버스터미널"),
            KeywordPair("해변", "강가"), KeywordPair("산", "언덕"), KeywordPair("캠핑장", "펜션"),
            KeywordPair("호텔", "리조트"), KeywordPair("회사", "사무실"), KeywordPair("회의실", "강의실"),
            KeywordPair("주차장", "차고"), KeywordPair("백화점", "아울렛")
        ),
        "물건" to listOf(
            KeywordPair("휴대폰", "태블릿"), KeywordPair("노트북", "데스크탑"), KeywordPair("마우스", "터치패드"),
            KeywordPair("키보드", "키패드"), KeywordPair("이어폰", "헤드폰"), KeywordPair("카메라", "캠코더"),
            KeywordPair("시계", "스마트워치"), KeywordPair("지갑", "파우치"), KeywordPair("가방", "백팩"),
            KeywordPair("우산", "양산"), KeywordPair("책", "잡지"), KeywordPair("연필", "샤프"),
            KeywordPair("볼펜", "만년필"), KeywordPair("의자", "소파"), KeywordPair("책상", "테이블"),
            KeywordPair("침대", "매트리스"), KeywordPair("거울", "유리"), KeywordPair("전등", "스탠드"),
            KeywordPair("리모컨", "컨트롤러"), KeywordPair("TV", "모니터")
        ),
        "스포츠" to listOf(
            KeywordPair("축구", "풋살"), KeywordPair("야구", "소프트볼"), KeywordPair("농구", "길거리농구"),
            KeywordPair("배구", "족구"), KeywordPair("테니스", "배드민턴"), KeywordPair("탁구", "피구"),
            KeywordPair("골프", "스크린골프"), KeywordPair("수영", "다이빙"), KeywordPair("마라톤", "조깅"),
            KeywordPair("복싱", "킥복싱"), KeywordPair("태권도", "가라테"), KeywordPair("유도", "레슬링"),
            KeywordPair("검도", "펜싱"), KeywordPair("스케이트", "롤러스케이트"), KeywordPair("스키", "스노보드"),
            KeywordPair("서핑", "웨이크보드"), KeywordPair("클라이밍", "암벽등반"), KeywordPair("사이클", "자전거"),
            KeywordPair("양궁", "사격"), KeywordPair("볼링", "컬링")
        ),
        "영화 / 콘텐츠" to listOf(
            KeywordPair("영화", "드라마"), KeywordPair("애니메이션", "만화"), KeywordPair("공포영화", "스릴러"),
            KeywordPair("로맨스", "멜로"), KeywordPair("액션", "범죄"), KeywordPair("SF", "판타지"),
            KeywordPair("다큐멘터리", "교양"), KeywordPair("예능", "토크쇼"), KeywordPair("시트콤", "코미디"),
            KeywordPair("넷플릭스", "유튜브"), KeywordPair("극장판", "OVA"), KeywordPair("웹드라마", "숏폼"),
            KeywordPair("시리즈", "시즌물"), KeywordPair("리메이크", "스핀오프"), KeywordPair("속편", "프리퀄"),
            KeywordPair("OST", "BGM"), KeywordPair("예고편", "티저"), KeywordPair("엔딩", "오프닝"),
            KeywordPair("주연", "조연"), KeywordPair("감독", "제작자")
        ),
        "학교 / 공부" to listOf(
            KeywordPair("시험", "퀴즈"), KeywordPair("중간고사", "기말고사"), KeywordPair("과제", "레포트"),
            KeywordPair("발표", "토론"), KeywordPair("수업", "강의"), KeywordPair("전공", "부전공"),
            KeywordPair("동아리", "학회"), KeywordPair("교실", "강의실"), KeywordPair("칠판", "화이트보드"),
            KeywordPair("책상", "열람석"), KeywordPair("노트", "필기"), KeywordPair("공책", "노트북"),
            KeywordPair("문제집", "참고서"), KeywordPair("암기", "이해"), KeywordPair("복습", "예습"),
            KeywordPair("학점", "성적"), KeywordPair("졸업", "수료"), KeywordPair("출석", "결석"),
            KeywordPair("교수", "조교"), KeywordPair("학생", "청강생")
        ),
        "여행" to listOf(
             KeywordPair("여행", "출장"), KeywordPair("비행기", "헬기"), KeywordPair("기차", "버스"),
             KeywordPair("호텔", "모텔"), KeywordPair("숙소", "게스트하우스"), KeywordPair("배낭여행", "패키지여행"),
             KeywordPair("지도", "내비게이션"), KeywordPair("관광지", "명소"), KeywordPair("사진", " 영상"),
             KeywordPair("기념품", "선물"), KeywordPair("환전", "결제"), KeywordPair("여권", "비자"),
             KeywordPair("공항", "항구"), KeywordPair("해외", "국내"), KeywordPair("투어", "체험"),
             KeywordPair("가이드", "인솔자"), KeywordPair("일정", "코스"), KeywordPair("숙박", "체류"),
             KeywordPair("휴양", "관광"), KeywordPair("모험", "탐험")
        ),
        "일상" to listOf(
            KeywordPair("아침", "점심"), KeywordPair("저녁", "야식"), KeywordPair("출근", "외출"),
            KeywordPair("퇴근", "귀가"), KeywordPair("잠", "휴식"), KeywordPair("샤워", "세수"),
            KeywordPair("운동", "스트레칭"), KeywordPair("청소", "정리"), KeywordPair("요리", "배달"),
            KeywordPair("쇼핑", "구경"), KeywordPair("약속", "미팅"), KeywordPair("연락", "답장"),
            KeywordPair("통화", "메시지"), KeywordPair("산책", "외출"), KeywordPair("휴대폰", "SNS"),
            KeywordPair("게임", "취미"), KeywordPair("음악", "라디오"), KeywordPair("영상", "사진"),
            KeywordPair("일기", "메모"), KeywordPair("계획", "목표")
        )
    )

    override suspend fun getCategories(): List<String> {
        return keywordMap.keys.toList()
    }

    override suspend fun getKeyword(category: String): KeywordPair {
        return if (category == "랜덤") {
            val randomCategory = keywordMap.keys.random()
            keywordMap[randomCategory]?.random() ?: KeywordPair("사과", "배")
        } else {
            keywordMap[category]?.random() ?: KeywordPair("사과", "배")
        }
    }
}
