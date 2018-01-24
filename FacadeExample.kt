class Checkout(
    private val inStock: (String) -> Boolean,
    private val approve: (String) -> Boolean,
    private val ship: (String) -> Unit
) {
    fun placeOrder(item: String): Boolean {
        if (!inStock(item) || !approve(item)) return false
        ship(item)
        return true
    }
}

fun main() {
    Checkout({ true }, { true }, ::println).placeOrder("book")
}
