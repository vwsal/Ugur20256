package com.example.data

data class Teacher(
    val id: String,
    val name: String,
    val subject: String,
    val experienceYears: Int,
    val bio: String,
    val rating: Double,
    val imageUrl: String = ""
)

data class TopStudent(
    val id: String,
    val name: String,
    val university: String,
    val specialty: String,
    val score: Double,
    val year: String,
    val quote: String
)

data class OnlineQuiz(
    val id: String,
    val title: String,
    val category: String, // "I Qrup", "II Qrup", "III Qrup", "IV Qrup", "Buraxılış"
    val questionCount: Int,
    val durationMinutes: Int,
    val questions: List<QuizQuestion>
)

data class QuizQuestion(
    val id: Int,
    val questionText: String,
    val options: List<String>,
    val correctOptionIndex: Int
)

data class BranchLocation(
    val title: String,
    val address: String,
    val metro: String,
    val phone: String,
    val workingHours: String
)

object UgurDataSource {
    val sampleTeachers = listOf(
        Teacher("1", "Elşən Məmmədov", "Riyaziyyat", 15, "BSU Riyaziyyat fakültəsi məzunu, 15+ il hazırlıq təcrübəsi. Tələbələrinin 70%-i 600+ bal toplamışdır.", 4.9),
        Teacher("2", "Aygün Əliyeva", "Azərbaycan Dili və Ədəbiyyatı", 12, "ADPU Filologiya fakültəsi. Respublika olimpiada qaliblərinin hazırlayıcısı.", 4.8),
        Teacher("3", "Rauf Qasımov", "Fizika", 14, "AMEA fizika institutu elmi işçi, abituriyentlərə fizikanın sirlərini asan üsulla öyrədir.", 4.9),
        Teacher("4", "Nərgiz Həsənova", "İngilis Dili", 10, "İELTS 8.5 sertifikatlı, xarici metodika ilə intensiv ingilis dili və abituriyent hazırlığı.", 4.7),
        Teacher("5", "Kamran Əhmədov", "Kimya - Biologiya", 11, "Tibbi universitet hazırlığı üzrə respublika üzrə ən yüksək nəticə göstərən müəllimlərdən biri.", 4.9),
        Teacher("6", "Leyla Məmmədova", "Tarix", 9, "Azərbaycan və Dünya tarixi üzrə qızıl medalçılar yetişdirmiş peşəkar pedaqoq.", 4.8)
    )

    val sampleStudents = listOf(
        TopStudent("s1", "Tural Məmmədzadə", "Bakalavriat - ADA Universiteti", "Kompüter Elmləri", 698.5, "2025", "Uğur Hazırlıq Mərkəzinin sınaqları və müəllimlərimin əməyi sayəsində arzuladığım ixtisasda təhsil alıram."),
        TopStudent("s2", "Fidan Quliyeva", "ADİU (UNEC)", "Maliyyə", 682.0, "2025", "Hər həftə keçirilən sınaqlar imtahan həyəcanımı tamamilə aradan qaldırdı."),
        TopStudent("s3", "Orxan Babayev", "Bakı Mühəndislik Universiteti", "İnformasiya Texnologiyaları", 675.3, "2024", "Müəllimlərin fərdi yanaşması və dərsdənkənar məşğələlər qələbəmin əsas açarı oldu."),
        TopStudent("s4", "Zeynəb Rəhimova", "Azərbaycan Tibb Universiteti", "Müalicə işi", 665.0, "2025", "Həkim olmaq arzumu Uğur ilə gerçəkləşdirdim. Hər kəsə tövsiyə edirəm!")
    )

    val sampleQuizzes = listOf(
        OnlineQuiz(
            id = "q1",
            title = "Riyaziyyat - Blok İmtahanı Sınağı #1",
            category = "I Qrup",
            questionCount = 5,
            durationMinutes = 10,
            questions = listOf(
                QuizQuestion(1, "Əgər x + 5 = 12 olarsa, 3x - 4 ifadəsinin qiymətini tapın.", listOf("13", "17", "21", "25"), 1),
                QuizQuestion(2, "Tənliyi həll edin: 2^(x-1) = 32", listOf("3", "5", "6", "4"), 2),
                QuizQuestion(3, "Loqarifmin hesablanması: log_3(81) bərabərdir:", listOf("2", "3", "4", "9"), 2),
                QuizQuestion(4, "Tərəfləri 6 sm və 8 sm olan düzbucaqlının diaqonalını tapın:", listOf("10 sm", "12 sm", "14 sm", "16 sm"), 0),
                QuizQuestion(5, "Sin(30°) + Cos(60°) ifadəsinin qiyməti nədir?", listOf("0.5", "1", "1.5", "2"), 1)
            )
        ),
        OnlineQuiz(
            id = "q2",
            title = "Azərbaycan Dili - Buraxılış İmtahanı Sınağı",
            category = "Buraxılış",
            questionCount = 5,
            durationMinutes = 10,
            questions = listOf(
                QuizQuestion(1, "Hansı sözdə vurğu son hecaya düşmür?", listOf("kitabxana", "məktəb", "kompüter", "stəkan"), 2),
                QuizQuestion(2, "Feli sifət tərkibi olan cümləni müəyyən edin:", listOf("Gələn qonaqları qarşıladıq.", "Kitabı oxuyub qurtardı.", "O, səhər tezdən durdu.", "Gözəl mahnı oxuyurdu."), 0),
                QuizQuestion(3, "Sinonim sözlər cütlüyünü göstərin:", listOf("Ağ - qara", "İsti - soyuq", "Cəsarətli - qorxmaz", "Böyük - kiçik"), 2),
                QuizQuestion(4, "Hansı cümlədə əvəzlik şəxs bildirir?", listOf("Bu kitab mənimdir.", "Kim gəldi?", "O, dərslərini əla oxuyur.", "Hansı məsələni həll etdin?"), 2),
                QuizQuestion(5, "Frazeoloji birləşməni seçin:", listOf("Qaçmaq", "Gözdən düşmək", "Yazmaq", "Oturmaq"), 1)
            )
        )
    )

    val sampleBranches = listOf(
        BranchLocation("Baş Filial (Nərimanov)", "Əhməd Rəcəbli küç. 25, Nərimanov rayonu", "Nərimanov m.", "(012) 555-12-34", "09:00 - 20:00 (Həftənin hər günü)"),
        BranchLocation("Elmlər Filialı", "Hüseyn Cavid prospekti 42, Yasamal rayonu", "Elmlər Akademiyası m.", "(012) 444-56-78", "09:00 - 20:00 (Həftənin hər günü)"),
        BranchLocation("Xalqlar Filialı", "Qara Qarayev prospekti 88, Çingiz Mustafayev küç.", "Xalqlar Dostluğu m.", "(012) 333-90-12", "09:00 - 20:00 (Həftənin hər günü)")
    )

    val sampleExamResults = listOf(
        ExamResultEntity("100234", "Anar Məmmədov", "Azərbaycan", "I Qrup", 582.5, 145.0, 92.0, 88.0, "Sınaq İmtahanı №4", 12, "10.05.2026"),
        ExamResultEntity("100567", "Nigar Qasımova", "Azərbaycan", "III Qrup", 620.0, 130.0, 98.0, 95.0, "Sınaq İmtahanı №4", 5, "10.05.2026"),
        ExamResultEntity("100890", "Elmir Əliyev", "Azərbaycan", "II Qrup", 510.0, 115.0, 85.0, 75.0, "Sınaq İmtahanı №4", 45, "10.05.2026"),
        ExamResultEntity("100111", "Leyla Hüseynova", "Rus", "IV Qrup", 650.5, 140.0, 96.0, 92.0, "Sınaq İmtahanı №4", 3, "10.05.2026")
    )
}
