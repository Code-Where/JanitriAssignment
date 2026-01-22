package com.codewhere.janitri.common.uiEvents

sealed class UiEvents{
    data class ShowToast(val message: String): UiEvents()
}