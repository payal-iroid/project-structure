package com.example.androidprojectstructure.data.source.local

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

object TempDataSource {

    /**
     * use this object file to store temporary data source in app
     * */


    val listOfPair = listOf(
        Pair(1, "Deepak"),
        Pair(2, "Deepak"),
        Pair(3, "Deepak"),
        Pair(4, "Deepak"),
        Pair(4, "Deepak"),
        Pair(56, "Deepak"),
        Pair(5, "Deepak"),
        Pair(66, "Deepak"),
        Pair(56, "Deepak"),
        Pair(5, "Deepak"),
        Pair(5, "Deepak"),
    )


    private const val JSON_DATA = """[
    {
      "message_id": 70,
      "match_id": 17,
      "user_id": 7,
      "username": "Deepak Tiwari",
      "message": "Amet minim mollit non deserunt ullamco est sit aliqua dolor.",
      "created_at": 1715063489,
      "is_message": false
    },
    {
      "message_id": 69,
      "match_id": 17,
      "user_id": 7,
      "username": "Deepak Tiwari",
      "message": "hello2",
      "created_at": 1715063421,
      "is_message": true
    },
    {
      "message_id": 68,
      "match_id": 17,
      "user_id": 7,
      "username": "Deepak Tiwari",
      "message": "hello \n",
      "created_at": 1715063031,
      "is_message": false
    },
    {
      "message_id": 67,
      "match_id": 17,
      "user_id": 7,
      "username": "Deepak Tiwari",
      "message": "ffg",
      "created_at": 1715062398,
      "is_message": false
    },
    {
      "message_id": 66,
      "match_id": 17,
      "user_id": 7,
      "username": "Deepak Tiwari",
      "message": "dff",
      "created_at": 1715062184,
      "is_message": true
    },
    {
      "message_id": 65,
      "match_id": 17,
      "user_id": 13,
      "username": "2ADeepak Tiwari",
      "message": "he3",
      "created_at": 1715061795,
      "is_message": false
    },
    {
      "message_id": 64,
      "match_id": 17,
      "user_id": 13,
      "username": "2ADeepak Tiwari",
      "message": "dddd",
      "created_at": 1715061788,
      "is_message": false
    },
    {
      "message_id": 63,
      "match_id": 17,
      "user_id": 13,
      "username": "2ADeepak Tiwari",
      "message": "last",
      "created_at": 1715061672,
      "is_message": false
    }
  ]"""

    //Tabs List
    val tabs = listOf("Upcoming", "Past")

}


@Composable
fun TestScreen(screenName: String = "Test Screen", onClick: () -> Unit = {}) {
    Box(modifier = Modifier.fillMaxSize()) {
        Text(text = screenName, modifier = Modifier
            .clickable(onClick = onClick)
            .align(Alignment.Center))
    }
}