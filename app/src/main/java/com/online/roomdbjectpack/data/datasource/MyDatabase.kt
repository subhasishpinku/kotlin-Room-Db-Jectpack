package com.online.roomdbjectpack.data.datasource

import androidx.room.Database
import androidx.room.RoomDatabase
import com.online.roomdbjectpack.data.entity.StudentEntity

@Database(
    entities = [StudentEntity::class],
    version = 1
)
abstract class MyDatabase :RoomDatabase(){
    abstract val dao: MyDao
}