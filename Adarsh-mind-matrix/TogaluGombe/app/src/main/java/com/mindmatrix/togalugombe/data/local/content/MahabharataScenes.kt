package com.mindmatrix.togalugombe.data.local.content

import com.mindmatrix.togalugombe.data.local.entity.SceneEntity

object MahabharataScenes {
    fun get(playId: Long): List<SceneEntity> = listOf(
        SceneEntity(
            playId = playId, orderIndex = 1,
            titleEn = "Birth of the Kuru Princes", titleKn = "ಕುರು ವಂಶದ ಕುಡಿಗಳ ಜನನ",
            summaryEn = "The birth of the hundred Kauravas and the five Pandavas in the Kuru dynasty.",
            summaryKn = "ಕುರು ವಂಶದಲ್ಲಿ ನೂರು ಕೌರವರು ಮತ್ತು ಐವರು ಪಾಂಡವರ ಜನನ.",
            imageUrl = "res:puppet_placeholder", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 2,
            titleEn = "Gurukula Training", titleKn = "ಗುರುಕುಲದಲ್ಲಿ ಶಿಕ್ಷಣ",
            summaryEn = "The princes receive training in weapons and wisdom from Guru Dronacharya.",
            summaryKn = "ಪಾಂಡವರು ಮತ್ತು ಕೌರವರು ಗುರು ದ್ರೋಣಾಚಾರ್ಯರಿಂದ ಶಸ್ತ್ರಾಸ್ತ್ರ ಮತ್ತು ಶಾಸ್ತ್ರಗಳ ಶಿಕ್ಷಣ ಪಡೆಯುತ್ತಾರೆ.",
            imageUrl = "res:puppet_placeholder", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 3,
            titleEn = "The Jealousy of Duryodhana", titleKn = "ದುರ್ಯೋಧನನ ಅಸೂಯೆ",
            summaryEn = "Duryodhana becomes jealous of the Pandavas' skills and popularity.",
            summaryKn = "ಪಾಂಡವರ ಕೌಶಲ್ಯ ಮತ್ತು ಜನಪ್ರಿಯತೆಯನ್ನು ಕಂಡು ದುರ್ಯೋಧನನಿಗೆ ಅಸೂಯೆ ಉಂಟಾಗುತ್ತದೆ.",
            imageUrl = "res:puppet_placeholder", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 4,
            titleEn = "House of Lac (Lakshagriha)", titleKn = "ಲಕ್ಷಾಗೃಹದ ಸಂಚು",
            summaryEn = "The Pandavas escape a trap set by Duryodhana to burn them alive in a house of lac.",
            summaryKn = "ಅರಗಿನ ಮನೆಯಲ್ಲಿ ಪಾಂಡವರನ್ನು ದಹಿಸಲು ದುರ್ಯೋಧನ ಹೂಡಿದ ಸಂಚಿನಿಂದ ಅವರು ತಪ್ಪಿಸಿಕೊಳ್ಳುತ್ತಾರೆ.",
            imageUrl = "res:puppet_placeholder", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 5,
            titleEn = "Draupadi Swayamvara", titleKn = "ದ್ರೌಪದಿ ಸ್ವಯಂವರ",
            summaryEn = "Arjuna wins the hand of Princess Draupadi by hitting the target with his arrow.",
            summaryKn = "ಅರ್ಜುನನು ಗುರಿಯನ್ನು ಭೇದಿಸಿ ದ್ರೌಪದಿಯನ್ನು ಸ್ವಯಂವರದಲ್ಲಿ ಗೆಲ್ಲುತ್ತಾನೆ.",
            imageUrl = "res:puppet_placeholder", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 6,
            titleEn = "The Kingdom Divided", titleKn = "ರಾಜ್ಯದ ವಿಭಜನೆ",
            summaryEn = "The kingdom is divided, and the Pandavas build the beautiful Indraprastha.",
            summaryKn = "ರಾಜ್ಯವನ್ನು ವಿಭಜಿಸಲಾಗುತ್ತದೆ ಮತ್ತು ಪಾಂಡವರು ಸುಂದರವಾದ ಇಂದ್ರಪ್ರಸ್ಥವನ್ನು ನಿರ್ಮಿಸುತ್ತಾರೆ.",
            imageUrl = "res:puppet_placeholder", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 7,
            titleEn = "The Game of Dice", titleKn = "ಪಗಡೆಯಾಟ",
            summaryEn = "Yudhishthira loses everything, including his brothers and Draupadi, in a rigged dice game.",
            summaryKn = "ಧರ್ಮರಾಯನು ಕಪಟ ಪಗಡೆಯಾಟದಲ್ಲಿ ತನ್ನ ರಾಜ್ಯ, ಸಹೋದರರು ಮತ್ತು ದ್ರೌಪದಿಯನ್ನು ಸೋಲುತ್ತಾನೆ.",
            imageUrl = "res:puppet_bhima", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 8,
            titleEn = "Draupadi's Humiliation", titleKn = "ದ್ರೌಪದಿಯ ವಸ್ತ್ರಾಪಹರಣ",
            summaryEn = "Krishna protects Draupadi's honor in the Kuru assembly when no one else helps.",
            summaryKn = "ಕೌರವರ ಸಭೆಯಲ್ಲಿ ದ್ರೌಪದಿಯ ಮಾನಭಂಗಕ್ಕೆ ಯತ್ನಿಸಿದಾಗ ಶ್ರೀಕೃಷ್ಣನು ಅವಳನ್ನು ರಕ್ಷಿಸುತ್ತಾನೆ.",
            imageUrl = "res:puppet_krishna", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 9,
            titleEn = "Forest Exile", titleKn = "ವನವಾಸ",
            summaryEn = "The Pandavas spend 12 years in the forest and one year in disguise.",
            summaryKn = "ಪಾಂಡವರು ೧೨ ವರ್ಷಗಳ ಕಾಲ ವನವಾಸ ಮತ್ತು ಒಂದು ವರ್ಷ ಅಜ್ಞಾತವಾಸವನ್ನು ಅನುಭವಿಸುತ್ತಾರೆ.",
            imageUrl = "res:puppet_placeholder", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 10,
            titleEn = "Krishna's Peace Offer", titleKn = "ಕೃಷ್ಣನ ರಾಯಭಾರ",
            summaryEn = "Krishna visits Hastinapura to offer peace, but Duryodhana refuses to give even an inch of land.",
            summaryKn = "ಕೃಷ್ಣನು ಶಾಂತಿ ಸಂಧಾನಕ್ಕಾಗಿ ಹಸ್ತಿನಾಪುರಕ್ಕೆ ಹೋಗುತ್ತಾನೆ, ಆದರೆ ದುರ್ಯೋಧನನು ಒಪ್ಪುವುದಿಲ್ಲ.",
            imageUrl = "res:puppet_krishna", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 11,
            titleEn = "The Bhagavad Gita", titleKn = "ಶ್ರೀಮದ್ಭಗವದ್ಗೀತೆ",
            summaryEn = "Krishna delivers the Gita to Arjuna on the battlefield of Kurukshetra.",
            summaryKn = "ಕುರುಕ್ಷೇತ್ರದ ಯುದ್ಧಭೂಮಿಯಲ್ಲಿ ಕೃಷ್ಣನು ಅರ್ಜುನನಿಗೆ ಗೀತೋಪದೇಶವನ್ನು ಮಾಡುತ್ತಾನೆ.",
            imageUrl = "res:puppet_krishna", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 12,
            titleEn = "The Battle Begins", titleKn = "ಕುರುಕ್ಷೇತ್ರ ಯುದ್ಧದ ಆರಂಭ",
            summaryEn = "The great war between the Pandavas and Kauravas begins for Dharma.",
            summaryKn = "ಧರ್ಮಕ್ಕಾಗಿ ಪಾಂಡವರು ಮತ್ತು ಕೌರವರ ನಡುವೆ ಮಹಾಯುದ್ಧವು ಪ್ರಾರಂಭವಾಗುತ್ತದೆ.",
            imageUrl = "res:puppet_placeholder", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 13,
            titleEn = "Fall of Bhishma", titleKn = "ಭೀಷ್ಮ ಪತನ",
            summaryEn = "Bhishma Pitamaha, the eldest of the Kurus, falls in the battle.",
            summaryKn = "ಕುರು ವಂಶದ ಹಿರಿಯ ಭೀಷ್ಮ ಪಿತಾಮಹರು ಯುದ್ಧದಲ್ಲಿ ಪತನಗೊಳ್ಳುತ್ತಾರೆ.",
            imageUrl = "res:puppet_placeholder", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 14,
            titleEn = "Abhimanyu and Chakravyuha", titleKn = "ಅಭಿಮನ್ಯು ಮತ್ತು ಚಕ್ರವ್ಯೂಹ",
            summaryEn = "Arjuna's son Abhimanyu bravely enters the complex Chakravyuha but is killed.",
            summaryKn = "ಅರ್ಜುನನ ಮಗ ಅಭಿಮನ್ಯು ಚಕ್ರವ್ಯೂಹವನ್ನು ಭೇದಿಸಿ ವೀರಮರಣವನ್ನಪ್ಪುತ್ತಾನೆ.",
            imageUrl = "res:puppet_placeholder", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 15,
            titleEn = "Karna vs Arjuna", titleKn = "ಕರ್ಣ-ಅರ್ಜುನ ಕಾಳಗ",
            summaryEn = "The two greatest warriors face each other in a final, decisive duel.",
            summaryKn = "ಇಬ್ಬರು ಶ್ರೇಷ್ಠ ವೀರರಾದ ಕರ್ಣ ಮತ್ತು ಅರ್ಜುನ ಮುಖಾಮುಖಿಯಾಗಿ ಹೋರಾಡುತ್ತಾರೆ.",
            imageUrl = "res:puppet_placeholder", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 16,
            titleEn = "The Duel of Maces", titleKn = "ಗದಾಯುದ್ಧ",
            summaryEn = "Bhima and Duryodhana fight a final duel with maces to end the war.",
            summaryKn = "ಭೀಮ ಮತ್ತು ದುರ್ಯೋಧನರ ನಡುವೆ ಯುದ್ಧವನ್ನು ಕೊನೆಗೊಳಿಸಲು ಗದಾಯುದ್ಧ ನಡೆಯುತ್ತದೆ.",
            imageUrl = "res:puppet_bhima", videoUrl = ""
        ),
        SceneEntity(
            playId = playId, orderIndex = 17,
            titleEn = "The Victory of Pandavas", titleKn = "ಪಾಂಡವರ ವಿಜಯ",
            summaryEn = "The Pandavas emerge victorious in the war, and Yudhishthira is crowned king.",
            summaryKn = "ಪಾಂಡವರು ಯುದ್ಧದಲ್ಲಿ ವಿಜಯಶಾಲಿಗಳಾಗುತ್ತಾರೆ ಮತ್ತು ಧರ್ಮರಾಯನ ಪಟ್ಟಾಭಿಷೇಕವಾಗುತ್ತದೆ.",
            imageUrl = "res:puppet_placeholder", videoUrl = ""
        )
    )
}
