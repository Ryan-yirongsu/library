package com.example.library.web.controller

import com.example.library.service.BookService
import com.example.library.service.CartService
import com.example.library.service.LoanService
import com.example.library.web.model.User
import org.springframework.dao.DuplicateKeyException
import org.springframework.security.core.annotation.AuthenticationPrincipal
import org.springframework.security.core.userdetails.UserDetails
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.ui.set
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.servlet.mvc.support.RedirectAttributes

@Controller
@RequestMapping("/cart")
class CartController(
    private val bookService: BookService,
    private val cartService: CartService,
    private val loanService: LoanService
) {
    @PostMapping("/add/{bookId}")
    fun addToCart(
        @PathVariable bookId: Int,
        @RequestParam(required = false, defaultValue = "") searchTerm: String,
        redirectAttributes: RedirectAttributes
    ): String {
        val book = bookService.getBook(bookId)
        try {
            cartService.addBook(book)
            redirectAttributes["success"] = "${book.title} added to cart"
        } catch (e: DuplicateKeyException) {
            redirectAttributes["error"] = "${book.title} cannot be added to cart"
        }

        return "redirect:/books?title=${searchTerm}"
    }

    @GetMapping
    fun viewCart(model: Model): String {
        model["cartItems"] = cartService.items
        model["cartCount"] = cartService.getTotalItems()
        model["activePage"] = "cart"
        return "cart-view"
    }

    @PostMapping("/clear")
    fun clearCart(redirectAttributes: RedirectAttributes): String {
        cartService.clearCart()
        redirectAttributes.addFlashAttribute("message", "Clear Success")
        return "redirect:/cart"
    }

    @PostMapping("/remove/{bookId}")
    fun removeFromCart(
        @PathVariable bookId: Int,
        redirectAttributes: RedirectAttributes): String {
        cartService.removeItem(bookId)
        redirectAttributes.addFlashAttribute("message", "Removed Success")
        return "redirect:/cart"
    }

    @PostMapping("/borrow")
    fun borrowBooks(
        redirectAttributes: RedirectAttributes,
        @AuthenticationPrincipal user: User
    ):String {
        loanService.borrowBooks(user.id, cartService.items)
            .onSuccess {
                cartService.clearCart()
            redirectAttributes.addFlashAttribute("success", "Borrowed Success") }
            .onFailure {
                redirectAttributes.addFlashAttribute("error", "Failed to borrow your cart")
            }
        return "redirect:/loan"
    }
}