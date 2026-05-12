package com.mindmatrix.togalugombe.data.local

import com.mindmatrix.togalugombe.data.local.content.MahabharataScenes
import com.mindmatrix.togalugombe.data.local.content.PuppetGalleryContent
import com.mindmatrix.togalugombe.data.local.content.RamayanaScenes
import com.mindmatrix.togalugombe.data.local.entity.HistoryFeedEntity
import com.mindmatrix.togalugombe.data.local.entity.PlayEntity
import com.mindmatrix.togalugombe.data.local.entity.ProductEntity
import com.mindmatrix.togalugombe.data.local.entity.PuppetEntity
import com.mindmatrix.togalugombe.data.local.entity.SceneEntity
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DatabaseSeeder @Inject constructor(private val db: AppDatabase) {

    suspend fun seedIfEmpty() {
        // ALWAYS clear and re-seed during development to ensure new images/data are applied
        db.clearAllTables()

        // 1. Plays
        val playIds = db.playDao().insertAll(
            listOf(
                PlayEntity(
                    titleEn = "Ramayana", titleKn = "ರಾಮಾಯಣ",
                    descriptionEn = "The Epic Story of Lord Rama.", descriptionKn = "ಶ್ರೀರಾಮನ ಮಹಾಕಥೆ.",
                    coverUrl = "res:shop1",
                    musicUrl = null
                ),
                PlayEntity(
                    titleEn = "Mahabharata", titleKn = "ಮಹಾಭಾರತ",
                    descriptionEn = "The Great War of Dharma.", descriptionKn = "ಧರ್ಮಯುದ್ಧ.",
                    coverUrl = "res:shop2",
                    musicUrl = null
                )
            )
        )
        val ramId = playIds[0]
        val mahId = playIds[1]

        // 2. Scenes
        db.sceneDao().insertAll(RamayanaScenes.get(ramId))
        db.sceneDao().insertAll(MahabharataScenes.get(mahId))

        // 3. Puppets (Authentic Togalu Gombe characters)
        db.puppetDao().insertAll(PuppetGalleryContent.get(ramId))

        // 4. Products (Workshops & Miniature Shop)
        db.productDao().insertAll(listOf(
            // Workshops
            ProductEntity(
                type = "WORKSHOP", 
                titleEn = "Puppet Making Basics", titleKn = "ಗೊಂಬೆ ತಯಾರಿಕೆ ಮೂಲಗಳು", 
                descriptionEn = "Master Krishnappa", descriptionKn = "ಮತ್ತೂರು ಕೃಷ್ಣಪ್ಪ", 
                priceInr = 1500, imageUrl = "res:shop1"
            ),
            ProductEntity(
                type = "WORKSHOP", 
                titleEn = "Leather Curing & Dyeing", titleKn = "ಚರ್ಮ ಹದಗೊಳಿಸುವಿಕೆ ಮತ್ತು ಬಣ್ಣ", 
                descriptionEn = "Smt. Manjula Devi", descriptionKn = "ಶ್ರೀಮತಿ ಮಂಜುಳಾ ದೇವಿ", 
                priceInr = 2000, imageUrl = "res:shop2"
            ),
            ProductEntity(
                type = "WORKSHOP", 
                titleEn = "Shadow Theater Performance", titleKn = "ನೆರಳು ನಾಟಕ ಪ್ರದರ್ಶನ", 
                descriptionEn = "Togalu Gombeyaata Troupe", descriptionKn = "ತೊಗಲು ಗೊಂಬೆಯಾಟ ತಂಡ", 
                priceInr = 800, imageUrl = "res:shop3"
            ),
            ProductEntity(
                type = "WORKSHOP", 
                titleEn = "Traditional Storytelling", titleKn = "ಸಂಪ್ರದಾಯಿಕ ಕಥೆ ಹೇಳುವಿಕೆ", 
                descriptionEn = "Folk Artist Ramesh", descriptionKn = "ಜಾನಪದ ಕಲಾವಿದ ರಮೇಶ್", 
                priceInr = 1200, imageUrl = "res:shop4"
            ),

            // Shop Miniatures
            ProductEntity(
                type = "MINIATURE", 
                titleEn = "Hanuman Miniature Puppet", titleKn = "ಹನುಮಂತ ಹಸ್ತಚಾಲಿತ ಗೊಂಬೆ", 
                descriptionEn = "Hand-crafted miniature puppet with intricate perforations", descriptionKn = "ಕೈಯಿಂದ ಮಾಡಿದ ಗೊಂಬೆ", 
                priceInr = 3500, imageUrl = "res:shop1"
            ),
            ProductEntity(
                type = "MINIATURE", 
                titleEn = "Rama & Sita Set", titleKn = "ರಾಮ ಮತ್ತು ಸೀತಾ ಸೆಟ್", 
                descriptionEn = "Beautifully painted leather puppet pair for home decor", descriptionKn = "ರಾಮ ಮತ್ತು ಸೀತಾ ಜೋಡಿ", 
                priceInr = 6000, imageUrl = "res:shop2"
            ),
            ProductEntity(
                type = "MINIATURE", 
                titleEn = "Ravana Display Piece", titleKn = "ರಾವಣ ಪ್ರದರ್ಶನ ಗೊಂಬೆ", 
                descriptionEn = "Large decorative puppet showcasing traditional craftsmanship", descriptionKn = "ರಾವಣನ ಗೊಂಬೆ", 
                priceInr = 4500, imageUrl = "res:shop3"
            ),
            ProductEntity(
                type = "MINIATURE", 
                titleEn = "DIY Puppet Kit", titleKn = "ಸ್ವಯಂ ಗೊಂಬೆ ತಯಾರಿಕಾ ಕಿಟ್", 
                descriptionEn = "Complete kit with materials and instructions for beginners", descriptionKn = "ಗೊಂಬೆ ತಯಾರಿಕಾ ಕಿಟ್", 
                priceInr = 2500, imageUrl = "res:shop4"
            )
        ))

        // 5. History Feed (Cinematic Documentary Content)
        db.historyFeedDao().insertAll(listOf(
            HistoryFeedEntity(
                titleEn = "Togalu Gombeyaata Performance",
                titleKn = "ತೊಗಲು ಗೊಂಬೆಯಾಟ ಪ್ರದರ್ಶನ",
                descriptionEn = "A mesmerizing display of traditional shadow puppetry from Karnataka.",
                descriptionKn = "ಕರ್ನಾಟಕದ ಸಾಂಪ್ರದಾಯಿಕ ತೊಗಲು ಗೊಂಬೆಯಾಟದ ಅದ್ಭುತ ಪ್ರದರ್ಶನ.",
                videoUrl = "k-wIerVfM30", // YouTube Video ID
                thumbnailUrl = "res:shop1",
                duration = "12:45",
                category = "Performance"
            ),
            HistoryFeedEntity(
                titleEn = "Leather Puppet Making Process",
                titleKn = "ಚರ್ಮದ ಗೊಂಬೆ ತಯಾರಿಸುವ ವಿಧಾನ",
                descriptionEn = "Go behind the scenes and learn how masters carve and color the leather.",
                descriptionKn = "ಚರ್ಮದ ಗೊಂಬೆಗಳನ್ನು ಹೇಗೆ ತಯಾರಿಸುತ್ತಾರೆ ಎಂದು ತಿಳಿದುಕೊಳ್ಳಿ.",
                videoUrl = "Dnd0jXJ0o6k",
                thumbnailUrl = "res:shop2",
                duration = "08:20",
                category = "Craftsmanship"
            ),
            HistoryFeedEntity(
                titleEn = "Indian Shadow Puppetry Heritage",
                titleKn = "ಭಾರತೀಯ ತೊಗಲು ಗೊಂಬೆಯಾಟದ ಪರಂಪರೆ",
                descriptionEn = "Explore the deep history and evolution of shadow theater in India.",
                descriptionKn = "ಭಾರತೀಯ ತೊಗಲು ಗೊಂಬೆಯಾಟದ ಇತಿಹಾಸ ಮತ್ತು ವಿಕಾಸವನ್ನು ತಿಳಿಯಿರಿ.",
                videoUrl = "0hWq92D9C5Q",
                thumbnailUrl = "res:shop3",
                duration = "15:10",
                category = "History"
            ),
            HistoryFeedEntity(
                titleEn = "Ramayana Shadow Theater",
                titleKn = "ರಾಮಾಯಣ ನೆರಳು ನಾಟಕ",
                descriptionEn = "Experience the epic story of Ramayana brought to life through shadows.",
                descriptionKn = "ನೆರಳುಗಳ ಮೂಲಕ ರಾಮಾಯಣದ ಮಹಾಕಥೆಯನ್ನು ಅನುಭವಿಸಿ.",
                videoUrl = "jW9SshnZ04g",
                thumbnailUrl = "res:shop4",
                duration = "22:30",
                category = "Storytelling"
            ),
            HistoryFeedEntity(
                titleEn = "Karnataka Folk Artists Interview",
                titleKn = "ಕರ್ನಾಟಕದ ಜಾನಪದ ಕಲಾವಿದರ ಸಂದರ್ಶನ",
                descriptionEn = "Conversations with the masters keeping this ancient art form alive.",
                descriptionKn = "ಈ ಪ್ರಾಚೀನ ಕಲೆಯನ್ನು ಉಳಿಸುತ್ತಿರುವ ಕಲಾವಿದರೊಂದಿಗೆ ಮಾತುಕತೆ.",
                videoUrl = "V-Gk-X8y4X0",
                thumbnailUrl = "res:shop1",
                duration = "10:15",
                category = "Interview"
            )
        ))
    }
}
