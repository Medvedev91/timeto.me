package me.timeto.shared

object ActivityUtils {

    fun <T> buildRecursiveChildrenMap(
        allRecursivesData: List<RecursiveData<T>>,
    ): Map<Int, List<T>> {
        val resMap: Map<Int, MutableList<RecursiveData<T>>> =
            allRecursivesData.associate { it.id to mutableListOf() }
        allRecursivesData.forEach { recursiveData ->
            fun addRecursive(parentRecursiveData: RecursiveData<T>) {
                val childrenRecursivesData: List<RecursiveData<T>> =
                    allRecursivesData.filter { it.parentId == parentRecursiveData.id }
                resMap[recursiveData.id]!!.addAll(childrenRecursivesData)
                childrenRecursivesData.forEach { addRecursive(it) }
            }
            addRecursive(recursiveData)
        }
        return resMap.map { it.key to it.value.map { it.item } }.toMap()
    }

    data class RecursiveData<T>(
        val id: Int,
        val parentId: Int?,
        val item: T,
    )
}
