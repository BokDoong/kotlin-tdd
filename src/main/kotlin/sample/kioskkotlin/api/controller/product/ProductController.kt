package sample.kioskkotlin.api.controller.product

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController
import sample.kioskkotlin.api.service.product.response.ProductResponse

@RestController
class ProductController(
    private val productService: sample.kioskkotlin.api.service.product.ProductService
) {

    @GetMapping("/products/selling")
    fun getSellingProducts(): List<ProductResponse> {
        return productService.getSellingProducts()
    }

}
