package com.mindmatrix.togalugombe.data.local.content

import com.mindmatrix.togalugombe.data.local.entity.SceneEntity

object RamayanaScenes {
    fun get(playId: Long): List<SceneEntity> = listOf(
        SceneEntity(
            playId = playId, orderIndex = 1,
            titleEn = "The Divine Birth", titleKn = "ಶ್ರೀರಾಮನ ಜನನ",
            summaryEn = "Prince Rama is born in Ayodhya to King Dasharatha. He is the eldest of four brothers and a divine avatar.",
            summaryKn = "ಅಯೋಧ್ಯೆಯ ರಾಜ ದಶರಥನಿಗೆ ಶ್ರೀರಾಮ ಜನಿಸುತ್ತಾನೆ. ಅವನು ನಾಲ್ವರು ಸಹೋದರರಲ್ಲಿ ಹಿರಿಯವನು ಮತ್ತು ವಿಷ್ಣುವಿನ ಅವತಾರ.",
            imageUrl = "res:scene1", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 2,
            titleEn = "Education & Training", titleKn = "ವಿದ್ಯಾಭ್ಯಾಸ ಮತ್ತು ತರಬೇತಿ",
            summaryEn = "Rama and his brothers receive training in warfare and scriptures from Sage Vashistha.",
            summaryKn = "ರಾಮ ಮತ್ತು ಅವನ ಸಹೋದರರು ವಸಿಷ್ಠ ಮಹರ್ಷಿಗಳಿಂದ ಯುದ್ಧಕಲೆ ಮತ್ತು ಶಾಸ್ತ್ರಗಳ ತರಬೇತಿ ಪಡೆಯುತ್ತಾರೆ.",
            imageUrl = "res:scene2", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 3,
            titleEn = "Sage Vishwamitra's Request", titleKn = "ವಿಶ್ವಾಮಿತ್ರನ ಆಗಮನ",
            summaryEn = "Sage Vishwamitra asks for Rama's help to protect his holy yajna from demons.",
            summaryKn = "ವಿಶ್ವಾಮಿತ್ರ ಮಹರ್ಷಿಗಳು ತಮ್ಮ ಯಾಗವನ್ನು ರಾಕ್ಷಸರಿಂದ ರಕ್ಷಿಸಲು ರಾಮನ ಸಹಾಯವನ್ನು ಕೋರುತ್ತಾರೆ.",
            imageUrl = "res:scene3", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 4,
            titleEn = "Defeating Tataka", titleKn = "ತಾಟಕಿ ಸಂಹಾರ",
            summaryEn = "Rama kills the demoness Tataka, freeing the forest from her terror.",
            summaryKn = "ರಾಮನು ತಾಟಕಿ ಎಂಬ ರಾಕ್ಷಸಿಯನ್ನು ಸಂಹರಿಸಿ, ಕಾಡನ್ನು ಅವಳ ಭಯದಿಂದ ಮುಕ್ತಗೊಳಿಸುತ್ತಾನೆ.",
            imageUrl = "res:scene4", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 5,
            titleEn = "Ahalya's Redemption", titleKn = "ಅಹಲ್ಯೋದ್ಧಾರ",
            summaryEn = "The touch of Rama's feet restores Ahalya from her stone form to her human self.",
            summaryKn = "ರಾಮನ ಪಾದಸ್ಪರ್ಶದಿಂದ ಕಲ್ಲಾಗಿದ್ದ ಅಹಲ್ಯೆಯು ಶಾಪವಿಮೋಚನೆಗೊಂಡು ಪುನಃ ಮನುಷ್ಯ ರೂಪ ಪಡೆಯುತ್ತಾಳೆ.",
            imageUrl = "res:scene5", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 6,
            titleEn = "Sita Swayamvara", titleKn = "ಸೀತಾ ಸ್ವಯಂವರ",
            summaryEn = "Rama lifts and breaks the mighty Shiva Dhanush to win the hand of Princess Sita.",
            summaryKn = "ರಾಮನು ಶಿವಧನುಸ್ಸನ್ನು ಎತ್ತಿ ಮುರಿಯುವ ಮೂಲಕ ಸೀತಾದೇವಿಯನ್ನು ವಿವಾಹವಾಗುತ್ತಾನೆ.",
            imageUrl = "res:scene6", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 7,
            titleEn = "The Royal Wedding", titleKn = "ಭವ್ಯ ವಿವಾಹ",
            summaryEn = "Rama and Sita are married in a grand ceremony in Mithila.",
            summaryKn = "ಮಿಥಿಲೆಯಲ್ಲಿ ರಾಮ ಮತ್ತು ಸೀತೆಯರ ವಿವಾಹ ಮಹೋತ್ಸವವು ವಿಜೃಂಭಣೆಯಿಂದ ನಡೆಯುತ್ತದೆ.",
            imageUrl = "res:scene7", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 8,
            titleEn = "The Vow of Exile", titleKn = "ವನವಾಸದ ಆಜ್ಞೆ",
            summaryEn = "Queen Kaikeyi asks King Dasharatha to send Rama to the forest for 14 years.",
            summaryKn = "ಕೈಕೇಯಿಯು ದಶರಥ ಮಹಾರಾಜನಲ್ಲಿ ರಾಮನನ್ನು ೧೪ ವರ್ಷಗಳ ಕಾಲ ವನವಾಸಕ್ಕೆ ಕಳುಹಿಸಲು ಕೋರುತ್ತಾಳೆ.",
            imageUrl = "res:scene8", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 9,
            titleEn = "Departure to Forest", titleKn = "ವನವಾಸದ ಆರಂಭ",
            summaryEn = "Rama, Sita, and Lakshmana leave Ayodhya for their exile.",
            summaryKn = "ರಾಮ, ಸೀತಾ ಮತ್ತು ಲಕ್ಷ್ಮಣ ಅಯೋಧ್ಯೆಯನ್ನು ಬಿಟ್ಟು ಕಾಡಿಗೆ ಹೊರಡುತ್ತಾರೆ.",
            imageUrl = "res:scene9", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 10,
            titleEn = "Crossing the Ganga", titleKn = "ಗಂಗಾ ನದಿ ದಾಟುವಿಕೆ",
            summaryEn = "With the help of Guha, they cross the holy river Ganga.",
            summaryKn = "ಗುಹನ ಸಹಾಯದಿಂದ ಅವರು ಪವಿತ್ರ ಗಂಗಾ ನದಿಯನ್ನು ದಾಟುತ್ತಾರೆ.",
            imageUrl = "res:scene10", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 11,
            titleEn = "Life at Panchavati", titleKn = "ಪಂಚವಟಿಯ ವಾಸ",
            summaryEn = "They build a cottage in the scenic forest of Panchavati.",
            summaryKn = "ಅವರು ಸುಂದರವಾದ ಪಂಚವಟಿ ಅರಣ್ಯದಲ್ಲಿ ಒಂದು ಪರ್ಣಶಾಲೆಯನ್ನು ನಿರ್ಮಿಸಿಕೊಳ್ಳುತ್ತಾರೆ.",
            imageUrl = "res:scene11", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 12,
            titleEn = "The Golden Deer", titleKn = "ಮಾಯಾ ಜಿಂಕೆ",
            summaryEn = "Maricha appears as a golden deer to lure Rama away from the cottage.",
            summaryKn = "ರಾವಣನ ಆಜ್ಞೆಯಂತೆ ಮಾರೀಚನು ಮಾಯಾ ಜಿಂಕೆಯಾಗಿ ಬಂದು ರಾಮನನ್ನು ದೂರ ಕರೆಯುತ್ತಾನೆ.",
            imageUrl = "res:scene12", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 13,
            titleEn = "Sita's Abduction", titleKn = "ಸೀತಾ ಅಪಹರಣ",
            summaryEn = "Ravana kidnaps Sita in disguise while Rama and Lakshmana are away.",
            summaryKn = "ರಾಮ ಮತ್ತು ಲಕ್ಷ್ಮಣರಿಲ್ಲದ ಸಮಯದಲ್ಲಿ ರಾವಣನು ಸೀತೆಯನ್ನು ಅಪಹರಿಸುತ್ತಾನೆ.",
            imageUrl = "res:scene13", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 14,
            titleEn = "Hanuman Meets Rama", titleKn = "ಹನುಮಂತನ ಭೇಟಿ",
            summaryEn = "Hanuman meets Rama and Lakshmana in Kishkindha and pledges his loyalty.",
            summaryKn = "ಕಿಷ್ಕಿಂಧೆಯಲ್ಲಿ ಹನುಮಂತನು ರಾಮನನ್ನು ಭೇಟಿಯಾಗಿ ಅವನ ಪರಮ ಭಕ್ತನಾಗುತ್ತಾನೆ.",
            imageUrl = "res:scene14", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 15,
            titleEn = "Hanuman in Lanka", titleKn = "ಲಂಕೆಯಲ್ಲಿ ಹನುಮಂತ",
            summaryEn = "Hanuman leaps across the ocean and finds Sita in the Ashoka Vatika.",
            summaryKn = "ಹನುಮಂತನು ಸಮುದ್ರವನ್ನು ಹಾರಿ ಲಂಕೆಯಲ್ಲಿರುವ ಅಶೋಕ ವನದಲ್ಲಿ ಸೀತೆಯನ್ನು ಪತ್ತೆಹಚ್ಚುತ್ತಾನೆ.",
            imageUrl = "res:scene15", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 16,
            titleEn = "Burning of Lanka", titleKn = "ಲಂಕಾ ದಹನ",
            summaryEn = "Hanuman sets fire to the city of Lanka to show his power to Ravana.",
            summaryKn = "ಹನುಮಂತನು ರಾವಣನ ಲಂಕೆಗೆ ಬೆಂಕಿ ಹಚ್ಚಿ ತನ್ನ ಶಕ್ತಿಯನ್ನು ತೋರಿಸುತ್ತಾನೆ.",
            imageUrl = "res:scene16", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 17,
            titleEn = "Building Rama Setu", titleKn = "ರಾಮಸೇತು ನಿರ್ಮಾಣ",
            summaryEn = "The Vanara army builds a bridge across the ocean to reach Lanka.",
            summaryKn = "ವಾನರ ಸೈನ್ಯವು ಲಂಕೆಯನ್ನು ತಲುಪಲು ಸಮುದ್ರದ ಮೇಲೆ ಸೇತುವೆಯನ್ನು ನಿರ್ಮಿಸುತ್ತದೆ.",
            imageUrl = "res:scene17", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 18,
            titleEn = "The Battle Begins", titleKn = "ಮಹಾಯುದ್ಧದ ಆರಂಭ",
            summaryEn = "A fierce war breaks out between Rama's army and Ravana's forces.",
            summaryKn = "ರಾಮ ಮತ್ತು ರಾವಣನ ಸೈನ್ಯದ ನಡುವೆ ಭೀಕರ ಯುದ್ಧವು ಪ್ರಾರಂಭವಾಗುತ್ತದೆ.",
            imageUrl = "res:scene18", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 19,
            titleEn = "Ravana Slain", titleKn = "ರಾವಣ ಸಂಹಾರ",
            summaryEn = "Rama kills Ravana with the Brahmastra, signifying the victory of good over evil.",
            summaryKn = "ರಾಮನು ಬ್ರಹ್ಮಾಸ್ತ್ರದಿಂದ ರಾವಣನನ್ನು ಸಂಹರಿಸಿ ಅಧರ್ಮದ ಮೇಲೆ ಧರ್ಮದ ಜಯವನ್ನು ಸಾಧಿಸುತ್ತಾನೆ.",
            imageUrl = "res:scene19", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 20,
            titleEn = "Return to Ayodhya", titleKn = "ಅಯೋಧ್ಯೆಗೆ ಮರಳಿ",
            summaryEn = "Rama returns to Ayodhya and is crowned the Emperor in a grand ceremony.",
            summaryKn = "ರಾಮನು ಅಯೋಧ್ಯೆಗೆ ಮರಳಿ ಪಟ್ಟಾಭಿಷಿಕ್ತನಾಗುವ ಮೂಲಕ ಸುಭಿಕ್ಷವಾದ ಆಡಳಿತ ಆರಂಭವಾಗುತ್ತದೆ.",
            imageUrl = "res:scene20", videoUrl = ""
        )
    )
}
