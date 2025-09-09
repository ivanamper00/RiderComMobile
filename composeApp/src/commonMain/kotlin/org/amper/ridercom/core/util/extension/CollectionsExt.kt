package org.amper.ridercom.core.util.extension

inline fun <reified T> Collection<T>.pushToLast(element: T): MutableList<T> {
    return this.toMutableList().apply {
        add(element)
    }
}

inline fun <reified T> Collection<T>.pushToLast(element: List<T>): MutableList<T> {
    return this.toMutableList().apply {
        addAll(element)
    }
}