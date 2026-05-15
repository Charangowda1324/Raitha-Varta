package com.raithavarta.data.local

import androidx.room.TypeConverter
import com.raithavarta.data.local.entity.ActionType

class Converters {
    @TypeConverter fun fromActionType(value: ActionType): String = value.name
    @TypeConverter fun toActionType(value: String): ActionType = ActionType.valueOf(value)
}
