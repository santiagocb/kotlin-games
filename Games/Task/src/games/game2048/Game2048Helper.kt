package games.game2048

/*
 * This function moves all the non-null elements to the beginning of the list
 * (by removing nulls) and merges equal elements.
 * The parameter 'merge' specifies the way how to merge equal elements:
 * it returns a new element that should be present in the resulting list
 * instead of two merged elements.
 *
 * If the function 'merge("a")' returns "aa",
 * then the function 'moveAndMergeEqual' transforms the input in the following way:
 *   a, a, b -> aa, b
 *   a, null -> a
 *   b, null, a, a -> b, aa
 *   a, a, null, a -> aa, a
 *   a, null, a, a -> aa, a
 *
 * You can find more examples in 'TestGame2048Helper'.
*/
fun <T : Any> List<T?>.moveAndMergeEqual(merge: (T) -> T): List<T> {
        val filteredList = this.filterNotNull()

        val result = mutableListOf<T>()

        var i = 0
        while (i < filteredList.size) {
                if (i < filteredList.size - 1 && filteredList[i] == filteredList[i + 1]) {
                        // Merge the current element with the next one
                        result.add(merge(filteredList[i]))
                        i += 2 // Skip the next element since it is merged
                } else {
                        // Add the current element as is
                        result.add(filteredList[i])
                        i += 1
                }
        }

        // Step 4: Return the result as an immutable List
        return result
}
