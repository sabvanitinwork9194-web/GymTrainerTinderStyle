package com.example.gymtrainertinderstyle

import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.yuyakaido.android.cardstackview.*

class MainActivity : AppCompatActivity() {

    private lateinit var cardStackView: CardStackView
    private lateinit var manager: CardStackLayoutManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        cardStackView = findViewById(R.id.cardStackView)

        // 1. Initialize Layout Manager (The Tinder Logic)
        manager = CardStackLayoutManager(this, object : CardStackListener {
            override fun onCardSwiped(direction: Direction?) {
                // Handle logic when user swipes left or right
            }
            override fun onCardDragging(direction: Direction?, ratio: Float) {}
            override fun onCardRewound() {}
            override fun onCardCanceled() {}
            override fun onCardAppeared(view: View?, position: Int) {}
            override fun onCardDisappeared(view: View?, position: Int) {}
        })

        // 2. Customize Visuals
        manager.setStackFrom(StackFrom.None)
        manager.setVisibleCount(3)
        manager.setTranslationInterval(8.0f)
        manager.setScaleInterval(0.95f)
        manager.setSwipeThreshold(0.3f)
        manager.setDirections(Direction.HORIZONTAL)

        // 3. Set Adapter
        val trainers = listOf(
            Trainer(1, "Alex Johnson", 28, "5 Yrs Exp.", "$45/hr", "2.5 mi", 4.9, listOf("HIIT", "Yoga"), R.drawable.trainer_sample),
            Trainer(2, "Sarah Miller", 25, "3 Yrs Exp.", "$50/hr", "1.2 mi", 4.8, listOf("Strength"), R.drawable.trainer_sample)
        )

        cardStackView.layoutManager = manager
        cardStackView.adapter = TrainerAdapter(trainers)
    }
}