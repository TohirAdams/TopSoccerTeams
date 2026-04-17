package com.example.topsoccerteams

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Arrays

class MainActivity : AppCompatActivity() {
    val teams = arrayOf<String>("Mamelodi Sundowns FC",
        "Bidvest Wits",
        "Orlando Pirates",
        "Kaizer Chiefs",
        "Cape Town City FC")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val teamsTextView = findViewById<TextView>(R.id.teamsTextView)

        var teamsDisplay = ""
        var counter = 0
        while(counter < teams.count()) {
            teamsDisplay += "${teams[counter]}\n"
            counter++

        }
        fun getShortestTeamName(teamList:
        Array<String>:String {
            if (teamList.isEmpty())return "No teams found"

            var shortest = teamList[0]
            for (team in teamList) {
                if (team.length < shortest.length) {
                    shortest = team
                }
            }
        })

        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}