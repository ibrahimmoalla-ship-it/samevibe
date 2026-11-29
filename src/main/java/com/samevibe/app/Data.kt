package com.samevibe.app

data class Activity(
    val id: Int, val title: String, val place: String, val date: String,
    val match: Int, val joined: Int, val total: Int, val category: String
)

val categories = listOf(
    "Football", "Basketball", "Volleyball", "Salle de sport", "Randonnée",
    "Camping", "Voyages", "Sorties et loisirs", "Gaming", "Autres"
)

val activities = listOf(
    Activity(0, "Match 5v5 au Lac 1", "Lac 1, Tunis", "Sam. 18:30", 92, 7, 10, "Football"),
    Activity(1, "Rando Zaghouan", "Zaghouan", "Dim. 08:00", 74, 12, 15, "Randonnée"),
    Activity(2, "Soirée jeux à La Marsa", "La Marsa", "Ven. 20:00", 88, 5, 8, "Gaming"),
    Activity(3, "Week-end camping Tabarka", "Tabarka", "Sam. 09:00", 65, 6, 12, "Camping")
)
