package com.leodeleon.gitexplorer.data

sealed interface DataError{
    data class Apollo(val message: String) : DataError
}