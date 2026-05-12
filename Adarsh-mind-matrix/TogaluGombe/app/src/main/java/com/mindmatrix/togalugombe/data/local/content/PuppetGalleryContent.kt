package com.mindmatrix.togalugombe.data.local.content

import com.mindmatrix.togalugombe.data.local.entity.PuppetEntity

object PuppetGalleryContent {
    fun get(playId: Long): List<PuppetEntity> = listOf(
        PuppetEntity(
            nameEn = "Rama", nameKn = "ರಾಮ",
            imageUrl = "res:rama",
            symbolismEn = "Righteousness and Virtue", symbolismKn = "ಧರ್ಮ ಮತ್ತು ಸದ್ಗುಣ",
            descriptionEn = "Prince Rama, the seventh avatar of Lord Vishnu, is the embodiment of Dharma. He is the ideal son, husband, and king, who fought to uphold truth and justice.",
            descriptionKn = "ಶ್ರೀರಾಮನು ಭಗವಾನ್ ವಿಷ್ಣುವಿನ ಏಳನೇ ಅವತಾರ ಮತ್ತು ಧರ್ಮದ ಪ್ರತೀಕ. ಅವನು ಆದರ್ಶ ಮಗ, ಪತಿ ಮತ್ತು ರಾಜನಾಗಿ ಸತ್ಯ ಮತ್ತು ನ್ಯಾಯವನ್ನು ಎತ್ತಿಹಿಡಿಯಲು ಹೋರಾಡಿದನು.",
            powersEn = "Divine Archery, Unmatched Strength", powersKn = "ದಿವ್ಯ ಧನುರ್ವಿದ್ಯೆ, ಅಪ್ರತಿಮ ಬಲ",
            appearsInPlayId = playId
        ),
        PuppetEntity(
            nameEn = "Sita", nameKn = "ಸೀತಾ",
            imageUrl = "res:sita",
            symbolismEn = "Devotion and Purity", symbolismKn = "ಭಕ್ತಿ ಮತ್ತು ಪಾವಿತ್ರ್ಯತೆ",
            descriptionEn = "The princess of Mithila and wife of Rama, Sita is revered for her unwavering devotion, courage, and inner strength. She represents the ideal womanhood in mythology.",
            descriptionKn = "ಮಿಥಿಲೆಯ ರಾಜಕುಮಾರಿ ಮತ್ತು ಶ್ರೀರಾಮನ ಪತ್ನಿ. ಸೀತೆಯು ತನ್ನ ಅಚಲ ಭಕ್ತಿ, ಧೈರ್ಯ ಮತ್ತು ಆಂತರಿಕ ಶಕ್ತಿಗೆ ಹೆಸರುವಾಸಿಯಾಗಿದ್ದಾಳೆ.",
            powersEn = "Divine Forbearance, Purity", powersKn = "ಸಹನೆ, ಪಾವಿತ್ರ್ಯತೆ",
            appearsInPlayId = playId
        ),
        PuppetEntity(
            nameEn = "Hanuman", nameKn = "ಹನುಮಂತ",
            imageUrl = "res:hanuman",
            symbolismEn = "Loyalty and Selfless Service", symbolismKn = "ನಿಷ್ಠೆ ಮತ್ತು ನಿಸ್ವಾರ್ಥ ಸೇವೆ",
            descriptionEn = "The mighty monkey god and supreme devotee of Rama. Hanuman played a pivotal role in the Ramayana, known for his immense power, wisdom, and humility.",
            descriptionKn = "ಶ್ರೀರಾಮನ ಪರಮ ಭಕ್ತ ಮತ್ತು ಪರಾಕ್ರಮಿ ಹನುಮಂತ. ಅವನು ತನ್ನ ಅಪಾರ ಶಕ್ತಿ, ಜ್ಞಾನ ಮತ್ತು ವಿನಯಕ್ಕೆ ಹೆಸರುವಾಸಿಯಾಗಿದ್ದಾನೆ.",
            powersEn = "Shapeshifting, Flight, Immense Power", powersKn = "ರೂಪ ಬದಲಾಯಿಸುವಿಕೆ, ಹಾರಾಟ, ಅಪಾರ ಶಕ್ತಿ",
            appearsInPlayId = playId
        ),
        PuppetEntity(
            nameEn = "Ravana", nameKn = "ರಾವಣ",
            imageUrl = "res:ravana",
            symbolismEn = "Ego and Intellect", symbolismKn = "ಅಹಂಕಾರ ಮತ್ತು ವಿದ್ವತ್ತು",
            descriptionEn = "The King of Lanka with ten heads, Ravana was a brilliant scholar and musician, but his ego and arrogance led to his downfall. He is the primary antagonist of the Ramayana.",
            descriptionKn = "ಹತ್ತು ತಲೆಗಳ ಲಂಕಾಧಿಪತಿ ರಾವಣನು ಶ್ರೇಷ್ಠ ವಿದ್ವಾಂಸ ಮತ್ತು ಸಂಗೀತಗಾರನಾಗಿದ್ದನು, ಆದರೆ ಅವನ ಅಹಂಕಾರವು ಅವನ ವಿನಾಶಕ್ಕೆ ಕಾರಣವಾಯಿತು.",
            powersEn = "Master of Vedas, Advanced Warfare", powersKn = "ವೇದಗಳಲ್ಲಿ ಪಾಂಡಿತ್ಯ, ಯುದ್ಧಕಲೆ",
            appearsInPlayId = playId
        ),
        PuppetEntity(
            nameEn = "Lakshmana", nameKn = "ಲಕ್ಷ್ಮಣ",
            imageUrl = "res:lakshmana",
            symbolismEn = "Brotherly Sacrifice", symbolismKn = "ಸಹೋದರತ್ವದ ತ್ಯಾಗ",
            descriptionEn = "The younger brother of Rama, who followed him into exile for 14 years. He is known for his unwavering loyalty and protective nature towards Rama and Sita.",
            descriptionKn = "ಶ್ರೀರಾಮನ ಕಿರಿಯ ಸಹೋದರ. ಅವನು ರಾಮನ ಮೇಲಿನ ಭಕ್ತಿಯಿಂದ ೧೪ ವರ್ಷಗಳ ಕಾಲ ವನವಾಸದಲ್ಲಿ ರಾಮ ಮತ್ತು ಸೀತೆಯ ಸೇವೆಯನ್ನು ಮಾಡಿದನು.",
            powersEn = "Legendary Archer, Vigilance", powersKn = "ಅಪ್ರತಿಮ ಬಿಲ್ಲುಗಾರ, ಜಾಗರೂಕತೆ",
            appearsInPlayId = playId
        ),
        PuppetEntity(
            nameEn = "Jatayu", nameKn = "ಜಟಾಯು",
            imageUrl = "res:jatayu",
            symbolismEn = "Valor and Sacrifice", symbolismKn = "ಶೌರ್ಯ ಮತ್ತು ತ್ಯಾಗ",
            descriptionEn = "The noble eagle who fought Ravana heroically to save Sita during her abduction. Though he lost his life, his sacrifice earned him Rama's deepest respect.",
            descriptionKn = "ಸೀತೆಯನ್ನು ಅಪಹರಿಸುತ್ತಿದ್ದ ರಾವಣನ ವಿರುದ್ಧ ಹೋರಾಡಿದ ಧೀರ ಹದ್ದು. ಸೀತೆಯನ್ನು ರಕ್ಷಿಸುವ ಸಾಹಸದಲ್ಲಿ ತನ್ನ ಪ್ರಾಣವನ್ನೇ ತ್ಯಾಗ ಮಾಡಿದ ಮಹಾತ್ಮ.",
            powersEn = "Valiant Flight, Aerial Combat", powersKn = "ಧೀರ ಹಾರಾಟ, ವೈಮಾನಿಕ ಕಾಳಗ",
            appearsInPlayId = playId
        ),
        PuppetEntity(
            nameEn = "Dasharatha", nameKn = "ದಶರಥ",
            imageUrl = "res:dasharatha",
            symbolismEn = "Dilemma and Paternal Love", symbolismKn = "ಸಂದಿಗ್ಧತೆ ಮತ್ತು ಪಿತೃಪ್ರೇಮ",
            descriptionEn = "The King of Ayodhya and father of Rama. His life reflects the weight of promises and the pain of separation from a beloved son.",
            descriptionKn = "ಅಯೋಧ್ಯೆಯ ರಾಜ ಮತ್ತು ಶ್ರೀರಾಮನ ತಂದೆ. ಕೊಟ್ಟ ಮಾತನ್ನು ಉಳಿಸಿಕೊಳ್ಳಲು ತನ್ನ ಪ್ರಾಣಕ್ಕಿಂತ ಪ್ರಿಯನಾದ ಮಗನನ್ನು ಕಾಡಿಗೆ ಕಳುಹಿಸಿದ ಸಂದಿಗ್ಧತೆಯಲ್ಲಿ ನರಳಿದವನು.",
            powersEn = "Chariot Mastery, Just Rule", powersKn = "ರಥ ಚಲಾಯಿಸುವಿಕೆ, ನ್ಯಾಯಯುತ ಆಡಳಿತ",
            appearsInPlayId = playId
        ),
        PuppetEntity(
            nameEn = "Sugriva", nameKn = "ಸುಗ್ರೀವ",
            imageUrl = "res:sugriva",
            symbolismEn = "Friendship and Redemption", symbolismKn = "ಸ್ನೇಹ ಮತ್ತು ಶಕ್ತಿ",
            descriptionEn = "The Vanara king who befriended Rama. With Rama's help, he regained his kingdom and in return, deployed his entire army to find Sita.",
            descriptionKn = "ವಾನರ ರಾಜ ಸುಗ್ರೀವನು ಶ್ರೀರಾಮನ ಸ್ನೇಹವನ್ನು ಮಾಡಿದನು. ರಾಮನ ಸಹಾಯದಿಂದ ತನ್ನ ರಾಜ್ಯವನ್ನು ಮರಳಿ ಪಡೆದು, ಸೀತೆಯನ್ನು ಹುಡುಕಲು ನೆರವಾದನು.",
            powersEn = "Leadership, Superhuman Strength", powersKn = "ನಾಯಕತ್ವ, ಅತಿಮಾನುಷ ಶಕ್ತಿ",
            appearsInPlayId = playId
        ),
        PuppetEntity(
            nameEn = "Surpanakha", nameKn = "ಶೂರ್ಪನಖಿ",
            imageUrl = "res:surpanakha",
            symbolismEn = "Desire and Conflict", symbolismKn = "ಇಚ್ಛೆ ಮತ್ತು ಸಂಘರ್ಷ",
            descriptionEn = "Ravana's sister whose encounter with Rama and Lakshmana triggered the events leading to the great war. She represents destructive desire.",
            descriptionKn = "ರಾವಣನ ತಂಗಿ. ಇವಳ ಅಹಂಕಾರ ಮತ್ತು ಮಿತಿಮೀರಿದ ಇಚ್ಛೆಯು ರಾಮಾಯಣದ ಮಹಾಯುದ್ಧಕ್ಕೆ ನಾಂದಿ ಹಾಡಿತು.",
            powersEn = "Illusion, Shapeshifting", powersKn = "ಮಾಯಾವಿ, ರೂಪ ಬದಲಾಯಿಸುವಿಕೆ",
            appearsInPlayId = playId
        ),
        PuppetEntity(
            nameEn = "Vibhishana", nameKn = "ವಿಭೀಷಣ",
            imageUrl = "res:vibhishana",
            symbolismEn = "Moral Integrity", symbolismKn = "ನೈತಿಕ ಪ್ರಾಮಾಣಿಕತೆ",
            descriptionEn = "Ravana's younger brother who chose the path of Dharma over kinship. He joined Rama's side, proving that righteousness is above all.",
            descriptionKn = "ರಾವಣನ ಕಿರಿಯ ಸಹೋದರ. ಸಂಬಂಧಕ್ಕಿಂತ ಧರ್ಮವೇ ದೊಡ್ಡದೆಂದು ನಂಬಿ ಶ್ರೀರಾಮನ ಆಶ್ರಯ ಪಡೆದ ಸತ್ಯವಂತ.",
            powersEn = "Strategic Wisdom, Devotion", powersKn = "ಕಾರ್ಯತಂತ್ರದ ಜ್ಞಾನ, ಭಕ್ತಿ",
            appearsInPlayId = playId
        ),
        PuppetEntity(
            nameEn = "Kumbhakarna", nameKn = "ಕುಂಭಕರ್ಣ",
            imageUrl = "res:kumbhakarna",
            symbolismEn = "Tragic Loyalty", symbolismKn = "ದುರಂತ ನಿಷ್ಠೆ",
            descriptionEn = "The giant brother of Ravana, known for his deep sleep and immense hunger. Despite knowing Ravana was wrong, he fought for him out of loyalty.",
            descriptionKn = "ರಾವಣನ ದೈತ್ಯ ಸಹೋದರ. ತನ್ನ ನಿದ್ರೆ ಮತ್ತು ಹಸಿವಿಗೆ ಪ್ರಸಿದ್ಧನಾಗಿದ್ದರೂ, ರಾವಣನ ತಪ್ಪನ್ನು ಅರಿತೂ ಸಹೋದರನ ನಿಷ್ಠೆಗಾಗಿ ಯುದ್ಧ ಮಾಡಿದವನು.",
            powersEn = "Gigantic Size, Destructive Power", powersKn = "ದೈತ್ಯಾಕಾರದ ರೂಪ, ವಿನಾಶಕಾರಿ ಶಕ್ತಿ",
            appearsInPlayId = playId
        ),
        PuppetEntity(
            nameEn = "Angada", nameKn = "ಅಂಗದ",
            imageUrl = "res:angada",
            symbolismEn = "Messenger of Peace", symbolismKn = "ಶಾಂತಿದೂತ",
            descriptionEn = "The son of Vali and crown prince of Kishkindha. He served as a brave warrior and a fearless messenger in Rama's mission.",
            descriptionKn = "ವಾಲಿಯ ಪುತ್ರ ಮತ್ತು ಕಿಷ್ಕಿಂಧೆಯ ಯುವರಾಜ. ಶ್ರೀರಾಮನ ಸೈನ್ಯದಲ್ಲಿ ಧೀರ ಯೋಧನಾಗಿ ಮತ್ತು ರಾವಣನ ಸಭೆಯಲ್ಲಿ ನಿರ್ಭೀತ ದೂತನಾಗಿ ಕಾರ್ಯನಿರ್ವಹಿಸಿದವನು.",
            powersEn = "Immovable Footing, Valor", powersKn = "ಅಚಲ ನಿಲುವು, ಪರಾಕ್ರಮ",
            appearsInPlayId = playId
        )
    )
}
