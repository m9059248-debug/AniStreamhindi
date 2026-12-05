package com.anistream.hindi

import android.app.Activity
import android.app.AlertDialog
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private val bg = Color.rgb(5, 6, 11)
    private val card = Color.rgb(15, 17, 27)
    private val red = Color.rgb(255, 0, 60)
    private val white = Color.WHITE
    private val grey = Color.LTGRAY

    private var currentTab = "Anime"
    private val animeList = mutableListOf<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showHome()
    }

    private fun style(view: TextView, size: Float = 15f) {
        view.setTextColor(white)
        view.textSize = size
    }

    private fun rounded(color: Int, radius: Int = 14): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius * resources.displayMetrics.density
        }
    }

    private fun dp(n: Int) =
        (n * resources.displayMetrics.density).toInt()

    private fun params(w: Int, h: Int) =
        LinearLayout.LayoutParams(w, h)

    private fun text(value: String, size: Float = 15f): TextView {
        return TextView(this).apply {
            text = value
            style(this, size)
        }
    }

    private fun button(value: String, action: () -> Unit): TextView {
        return TextView(this).apply {
            text = value
            gravity = Gravity.CENTER
            style(this, 14f)
            setTypeface(null, Typeface.BOLD)
            background = rounded(red, 12)
            setPadding(dp(12), dp(13), dp(12), dp(13))
            setOnClickListener { action() }
        }
    }

    private fun field(hintText: String, multiline: Boolean = false): EditText {
        return EditText(this).apply {
            hint = hintText
            setHintTextColor(Color.GRAY)
            setTextColor(white)
            textSize = 14f
            setPadding(dp(13), dp(10), dp(13), dp(10))
            background = rounded(Color.rgb(24, 26, 37), 10)
            isSingleLine = !multiline
            if (multiline) minLines = 3
        }
    }

    private fun column(): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(15), dp(16), dp(20))
        }
    }

    private fun heading(parent: LinearLayout, value: String) {
        val t = text(value, 19f)
        t.setTypeface(null, Typeface.BOLD)
        parent.addView(t, params(-1, -2).apply {
            topMargin = dp(23)
            bottomMargin = dp(12)
        })
    }

    private fun addField(
        parent: LinearLayout,
        label: String,
        hint: String,
        multiline: Boolean = false
    ): EditText {
        val title = text(label, 12f)
        title.setTextColor(grey)
        parent.addView(title, params(-1, -2).apply {
            topMargin = dp(12)
            bottomMargin = dp(5)
        })

        val input = field(hint, multiline)
        parent.addView(input, params(-1, if (multiline) 105 else 49))
        return input
    }

    private fun showPage(content: LinearLayout) {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(bg)
        }

        val scroll = ScrollView(this)
        scroll.addView(content)
        root.addView(scroll, LinearLayout.LayoutParams(-1, 0, 1f))
        setContentView(root)
    }

    // HOME SCREEN

    private fun showHome() {
        val content = column()

        val header = LinearLayout(this).apply {
            gravity = Gravity.CENTER_VERTICAL
        }

        val logo = text("AniStream", 26f)
        logo.setTypeface(null, Typeface.BOLD)
        header.addView(logo)

        val hindi = text(" Hindi", 17f)
        hindi.setTextColor(red)
        hindi.setTypeface(null, Typeface.BOLD)
        header.addView(hindi)

        val spacer = android.view.View(this)
        header.addView(spacer, LinearLayout.LayoutParams(0, 1, 1f))

        val admin = button("⚠ Admin") {
            showAdminLogin()
        }
        header.addView(admin, params(-2, -2))

        content.addView(header)

        val banner = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(30), dp(20), dp(25))
            background = rounded(Color.rgb(29, 12, 25), 18)
        }

        banner.addView(text("✦ ANISTREAM IN HINDI", 13f))

        val hero = text("Watch Anime\nin Hindi", 32f)
        hero.setTypeface(null, Typeface.BOLD)
        banner.addView(hero, params(-1, -2).apply {
            topMargin = dp(15)
        })

        banner.addView(text(
            "Discover your favourite anime series and movies.",
            13f
        ))

        banner.addView(button("▶ Explore Anime") {
            Toast.makeText(this, "Anime library", Toast.LENGTH_SHORT).show()
        }, params(-2, -2).apply {
            topMargin = dp(20)
        })

        content.addView(banner, params(-1, -2).apply {
            topMargin = dp(25)
        })

        val search = field("🔍 Search series, movies or anime...")
        content.addView(search, params(-1, 52).apply {
            topMargin = dp(20)
        })

        heading(content, "🔥 Ongoing Series")
        animeCard(content, "Demon Slayer", "Action • Adventure")
        animeCard(content, "Solo Leveling", "Fantasy • Action")

        heading(content, "🎬 Anime Movies")
        animeCard(content, "Your Name", "Romance • Drama")

        heading(content, "✨ All Anime")
        if (animeList.isEmpty()) {
            content.addView(text(
                "Your anime collection will appear here.",
                13f
            ))
        } else {
            animeList.forEach {
                animeCard(content, it, "Added to AniStream")
            }
        }

        val nav = LinearLayout(this).apply {
            gravity = Gravity.CENTER
            setPadding(0, dp(12), 0, dp(12))
            background = rounded(Color.rgb(15, 16, 24), 18)
        }

        listOf("⌂\nHome", "⚡\nOngoing", "▣\nSeries", "🎬\nMovies")
            .forEach {
                val item = text(it, 12f)
                item.gravity = Gravity.CENTER
                nav.addView(item, LinearLayout.LayoutParams(0, dp(48), 1f))
            }

        content.addView(nav, params(-1, -2).apply {
            topMargin = dp(20)
        })

        showPage(content)
    }

    private fun animeCard(
        parent: LinearLayout,
        title: String,
        detail: String
    ) {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(15), dp(15), dp(15), dp(15))
            background = rounded(card)
        }

        val name = text(title, 17f)
        name.setTypeface(null, Typeface.BOLD)
        box.addView(name)

        val info = text(detail, 12f)
        info.setTextColor(grey)
        box.addView(info)

        parent.addView(box, params(-1, -2).apply {
            bottomMargin = dp(10)
        })
    }

    // ADMIN LOGIN PLACEHOLDER

    private fun showAdminLogin() {
        val input = field("Admin Gmail")
        AlertDialog.Builder(this)
            .setTitle("AniStream Admin")
            .setMessage(
                "Admin access will be verified using the secure owner-controlled login system."
            )
            .setView(input)
            .setNegativeButton("Cancel", null)
            .setPositiveButton("Continue") { _, _ ->
                Toast.makeText(
                    this,
                    "Secure authentication setup is required.",
                    Toast.LENGTH_LONG
                ).show()
            }
            .show()
    }

    // ADMIN PANEL

    private fun showAdmin() {
        val content = column()

        val top = LinearLayout(this)
        top.gravity = Gravity.CENTER_VERTICAL

        top.addView(text("🔥 AniStream Admin", 21f),
            LinearLayout.LayoutParams(0, -2, 1f))

        top.addView(button("Home") { showHome() })

        content.addView(top)

        val tabs = listOf(
            "Anime", "Analytics", "Comments",
            "Popup", "Admins"
        )

        val tabRow = LinearLayout(this)
        tabRow.orientation = LinearLayout.HORIZONTAL

        tabs.forEach { tab ->
            val b = TextView(this).apply {
                text = tab
                gravity = Gravity.CENTER
                textSize = 11f
                setTextColor(white)
                background = rounded(
                    if (currentTab == tab) red else card, 8
                )
                setPadding(dp(8), dp(12), dp(8), dp(12))
                setOnClickListener {
                    currentTab = tab
                    showAdmin()
                }
            }

            tabRow.addView(b, LinearLayout.LayoutParams(
                0, -2, 1f
            ).apply {
                marginEnd = dp(4)
            })
        }

        content.addView(tabRow, params(-1, -2).apply {
            topMargin = dp(20)
        })

        when (currentTab) {
            "Anime" -> animeAdmin(content)
            "Analytics" -> analyticsAdmin(content)
            "Comments" -> simpleSection(content, "Comments Management")
            "Popup" -> simpleSection(content, "Popup Management")
            "Admins" -> adminManagement(content)
        }

        showPage(content)
    }

    private fun animeAdmin(parent: LinearLayout) {
        heading(parent, "🔎 Search Anime (Auto-Fill)")

        val search = addField(
            parent, "Search Anime",
            "e.g. Solo Leveling, Demon Slayer, Naruto"
        )

        parent.addView(button("🔍 Search Anime") {
            Toast.makeText(
                this,
                "Anime search API will be connected next.",
                Toast.LENGTH_SHORT
            ).show()
        }, params(-1, -2).apply {
            topMargin = dp(12)
        })

        heading(parent, "➕ Add New Anime")

        val type = Spinner(this).apply {
            adapter = ArrayAdapter(
                this@MainActivity,
                android.R.layout.simple_spinner_dropdown_item,
                listOf("Anime Series", "Anime Movie")
            )
        }
        parent.addView(type, params(-1, 48))

        val id = addField(parent, "Anime ID", "e.g. solo-leveling")
        val name = addField(parent, "Anime Name", "Anime Name")
        val poster = addField(parent, "Poster Thumbnail URL", "Poster URL")
        val wide = addField(parent, "Wide Thumbnail URL", "Wide Thumbnail URL")
        val description = addField(
            parent, "Anime Description",
            "Anime Description", true
        )
        val genre = addField(
            parent, "Genre",
            "Action, Adventure, Fantasy"
        )
        val season = addField(
            parent, "Season / Format",
            "Season 1 / Movie"
        )

        heading(parent, "Available Languages")

        val languages = listOf(
            "Hindi", "English", "Japanese", "Tamil", "Telugu"
        )

        val selected = mutableListOf<String>()

        languages.forEach { language ->
            val check = CheckBox(this).apply {
                text = language
                setTextColor(white)
                buttonTintList = android.content.res.ColorStateList.valueOf(red)
                setOnCheckedChangeListener { _, checked ->
                    if (checked) selected.add(language)
                    else selected.remove(language)
                }
            }
            parent.addView(check)
        }

        val status = Spinner(this).apply {
            adapter = ArrayAdapter(
                this@MainActivity,
                android.R.layout.simple_spinner_dropdown_item,
                listOf("Ongoing", "Completed", "Upcoming")
            )
        }

        heading(parent, "Status")
        parent.addView(status, params(-1, 48))

        parent.addView(button("➕ Add Anime to Database") {
            if (name.text.isNullOrBlank() ||
                id.text.isNullOrBlank()) {
                Toast.makeText(
                    this,
                    "Anime ID and Name required",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                Toast.makeText(
                    this,
                    "Database connection will be added next.",
                    Toast.LENGTH_LONG
                ).show()
            }
        }, params(-1, -2).apply {
            topMargin = dp(20)
        })

        heading(parent, "📚 Anime Library")

        animeList.forEach {
            animeCard(parent, it, "Anime")
        }

        heading(parent, "➕ Add Episode / Movie Link")

        addField(parent, "Episode Number", "Episode Number")
        addField(parent, "Episode Title", "Episode Title")

        for (quality in listOf("480p", "720p", "1080p")) {
            heading(parent, "🔥 $quality")
            addField(parent, "$quality Stream Link", "Stream URL")
            addField(parent, "$quality Download Link", "Download URL")
        }

        parent.addView(button("➕ Add Link") {
            Toast.makeText(
                this, "Episode database setup pending.",
                Toast.LENGTH_SHORT
            ).show()
        })

        heading(parent, "📦 Multi Episodes")

        addField(parent, "Start Episode Number", "1")
        addField(parent, "Number of Episodes", "12")

        parent.addView(button("⚙ Generate Episode Rows") {
            Toast.makeText(
                this,
                "Bulk episode form will be connected next.",
                Toast.LENGTH_SHORT
            ).show()
        })
    }

    private fun analyticsAdmin(parent: LinearLayout) {
        heading(parent, "📊 App Analytics")
        listOf(
            "Total Visitors",
            "Total Anime Views",
            "Total Likes",
            "Total Comments",
            "Total Anime",
            "Total Profiles"
        ).forEach {
            animeCard(parent, it, "Will load from app database")
        }
    }

    private fun simpleSection(
        parent: LinearLayout,
        title: String
    ) {
        heading(parent, title)
        parent.addView(text(
            "This section will be connected to the app database.",
            13f
        ))
    }

    private fun adminManagement(parent: LinearLayout) {
        heading(parent, "🔐 Admin Management")

        addField(parent, "Admin Name", "Enter admin name")
        addField(parent, "Admin Gmail", "Enter Gmail")

        heading(parent, "Permissions")

        listOf(
            "Add Anime", "Edit Anime", "Add Episodes",
            "Schedule", "Analytics", "Comments",
            "Popup"
        ).forEach {
            val check = CheckBox(this).apply {
                text = it
                setTextColor(white)
            }
            parent.addView(check)
        }

        parent.addView(button("➕ Add Admin") {
            Toast.makeText(
                this,
                "Owner authentication and secure admin database required.",
                Toast.LENGTH_LONG
            ).show()
        })

        heading(parent, "Admin List")
        parent.addView(text(
            "Only server-verified admins will be listed here.",
            13f
        ))
    }
}
