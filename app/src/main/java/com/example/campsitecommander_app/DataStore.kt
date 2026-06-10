package com.example.campsitecommander

object DataStore {
    const val MAX = 50
    var count = 3 // start with 3 sample items

    var arrItemName = arrayOf(
        "Tent", "Marshmallows", "Flashlight",
        *Array(MAX-3) { "" }
    )
    var arrCategory = arrayOf(
        "Shelter", "Food", "Safety",
        *Array(MAX-3) { "" }
    )
    var arrQuantity = arrayOf(
        1, 3, 2,
        *Array(MAX-3) { 0 }
    )
    var arrComments = arrayOf(
        "4-person waterproof", "For S'mores (Mega size)", "Check batteries (AA)",
        *Array(MAX-3) { "" }
    )
}

