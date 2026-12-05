
package com.anistream.hindi

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {

    private val bg = Color.rgb(4, 5, 8)
    private val red = Color.rgb(255, 0, 60)
    private val white = Color.WHITE
    private val grey = Color.rgb(155, 155, 165)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showHome()
    }

    private fun showHome() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
        }

        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18.dp(), 18.dp(), 18.dp(), 20.dp())
        }

        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }

        val logo = TextView(this).apply {
            text = "AniStream"
            textSize = 27f
            setTextColor(white)
            setTypeface(null, Typeface.BOLD)
        }

        val hindi = TextView(this).apply {
            text = " Hindi"
            textSize = 17f
            setTextColor(red)
            setTypeface(null, Typeface.BOLD)
        }

        header.addView(logo)
        header.addView(hindi)

        val profile = TextView(this).apply {
            text = "👤"
            textSize = 23f
            gravity = Gravity.CENTER
            background = rounded(Color.rgb(25, 25, 32), 50)
        }

        header.addView(
            profile,
            LinearLayout.LayoutParams(45.dp(), 45.dp()).apply {
                gravity = Gravity.END
                weight = 1f
            }
        )

        profile.setOnClickListener {
            Toast.makeText(this, "Profile coming soon", Toast.LENGTH_SHORT).show()
        }

        content.addView(header)

        val search = EditText(this).apply {
            hint = "Search anime..."
            setHintTextColor(grey)
            setTextColor(white)
            textSize = 15f
            isSingleLine = true
            setPadding(16.dp(), 10.dp(), 16.dp(), 10.dp())
            background = rounded(Color.rgb(23, 24, 31), 14)
        }

        content.addView(search, params(-1, 52).apply {
            topMargin = 22.dp()
        })

        heading(content, "Explore Languages")

        val languages = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
        }

        listOf("Hindi", "English", "Japanese", "All").forEach {
            val button = smallButton(it)
            languages.addView(button, LinearLayout.LayoutParams(
                0, 42.dp(), 1f
            ).apply {
                marginEnd = 6.dp()
            })
        }

        content.addView(languages)

        heading(content, "🔥 Ongoing Anime")

        animeCard(content, "Demon Slayer", "Hindi • Action • Adventure")
        animeCard(content, "Solo Leveling", "Hindi • Fantasy • Action")
        animeCard(content, "One Piece", "Adventure • Ongoing")

        heading(content, "🎬 Anime Movies")
        animeCard(content, "Your Name", "Movie • Romance • Drama")

        heading(content, "✨ All Anime")
        animeCard(content, "Attack on Titan", "Action • Fantasy")
        animeCard(content, "Jujutsu Kaisen", "Action • Supernatural")

        scroll.addView(content)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))

        val nav = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setPadding(4.dp(), 8.dp(), 4.dp(), 8.dp())
            setBackgroundColor(Color.rgb(12, 13, 19))
        }

        listOf("⌂\nHome", "⌕\nSearch", "⇩\nDownloads", "●\nProfile").forEach {
            val item = TextView(this).apply {
                text = it
                textSize = 12f
                gravity = Gravity.CENTER
                setTextColor(white)
                setPadding(5.dp(), 5.dp(), 5.dp(), 5.dp())
            }
            nav.addView(item, LinearLayout.LayoutParams(0, 55.dp(), 1f))
        }

        root.addView(nav)
        setContentView(root)
    }

    private fun heading(parent: LinearLayout, title: String) {
        val view = TextView(this).apply {
            text = title
            textSize = 19f
            setTextColor(white)
            setTypeface(null, Typeface.BOLD)
        }

        parent.addView(view, params(-1, -2).apply {
            topMargin = 25.dp()
            bottomMargin = 13.dp()
        })
    }

    private fun animeCard(
        parent: LinearLayout,
        title: String,
        detail: String
    ) {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(15.dp(), 14.dp(), 15.dp(), 14.dp())
            background = rounded(Color.rgb(17, 18, 26), 14)
        }

        val name = TextView(this).apply {
            text = title
            textSize = 17f
            setTextColor(white)
            setTypeface(null, Typeface.BOLD)
        }

        val info = TextView(this).apply {
            text = detail
            textSize = 12f
            setTextColor(grey)
        }

        val watch = TextView(this).apply {
            text = "VIEW ANIME  →"
            textSize = 12f
            setTextColor(red)
            setTypeface(null, Typeface.BOLD)
        }

        card.addView(name)
        card.addView(info, params(-1, -2).apply {
            topMargin = 6.dp()
        })
        card.addView(watch, params(-1, -2).apply {
            topMargin = 12.dp()
        })

        card.setOnClickListener {
            Toast.makeText(this, "$title selected", Toast.LENGTH_SHORT).show()
        }

        parent.addView(card, params(-1, -2).apply {
            bottomMargin = 10.dp()
        })
    }

    private fun smallButton(label: String): TextView {
        return TextView(this).apply {
            text = label
            textSize = 12f
            gravity = Gravity.CENTER
            setTextColor(white)
            background = rounded(Color.rgb(30, 30, 39), 10)
        }
    }

    private fun rounded(color: Int, radius: Int): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius.dp().toFloat()
        }
    }

    private fun params(width: Int, height: Int) =
        LinearLayout.LayoutParams(width, height)

    private fun Int.dp(): Int =
        (this * resources.displayMetrics.density).toInt()
}
