object PatternTest {
    @JvmStatic
    fun main(args: Array<String>) {
        val sent = mutableListOf<String>()
        val checkout = Checkout({ it.isNotEmpty() }, { it == "book" }) { sent.add(it) }
        check(!checkout.placeOrder(""))
        check(!checkout.placeOrder("pen"))
        check(checkout.placeOrder("book"))
        check(sent == listOf("book"))
        println("Tests passed")
    }
}
