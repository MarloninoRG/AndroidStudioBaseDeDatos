package mx.edu.utng.mrg.basedatos2.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import mx.edu.utng.mrg.basedatos2.data.local.dao.PostDao
import androidx.room.Room
import mx.edu.utng.mrg.basedatos2.data.local.entity.Post
import android.content.Context

@Database(entities = [Post::class], version = 1)
abstract class AppDatabase: RoomDatabase() {

    abstract fun postDao(): PostDao

    companion object{
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase{
            return INSTANCE ?: synchronized(this){
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "post_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}