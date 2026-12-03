package com.jithin.brotestapp.feature_to_do_List

import android.os.Parcel
import android.os.Parcelable

data class ToDoEntity(
    val id: String,
    val task: String,
    val isCompleted: Boolean,
) : Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString() ?: "",
        parcel.readString() ?: "",
        parcel.readByte() != 0.toByte()
    )

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(id)
        parcel.writeString(task)
        parcel.writeByte(if (isCompleted) 1 else 0)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<ToDoEntity> {
        override fun createFromParcel(parcel: Parcel): ToDoEntity {
            return ToDoEntity(parcel)
        }

        override fun newArray(size: Int): Array<ToDoEntity?> {
            return arrayOfNulls(size)
        }
    }
}
