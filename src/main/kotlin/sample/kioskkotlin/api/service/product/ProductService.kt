package sample.kioskkotlin.api.service.product

import org.springframework.stereotype.Service
import sample.kioskkotlin.api.service.product.response.ProductResponse
import sample.kioskkotlin.domain.product.ProductRepository
import sample.kioskkotlin.domain.product.ProductSellingStatus

@Service
class ProductService(
    private val productRepository: ProductRepository
) {

    fun getSellingProducts(): List<ProductResponse> {
        val products = productRepository
            .findAllBySellingStatusIn(ProductSellingStatus.forDisplay())

        return products.map(ProductResponse::of)
    }

}
