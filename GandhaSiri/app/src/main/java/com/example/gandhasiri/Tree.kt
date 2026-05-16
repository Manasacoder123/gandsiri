package com.example.gandhasiri

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tree_table")
data class Tree(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val treeId: String,
    val girth: Double,
    val latitude: Double,
    val longitude: Double,
    val timestamp: Long = System.currentTimeMillis()
)