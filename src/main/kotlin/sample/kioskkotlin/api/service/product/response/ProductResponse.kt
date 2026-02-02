package sample.kioskkotlin.api.service.product.response

import sample.kioskkotlin.domain.product.Product
import sample.kioskkotlin.domain.product.ProductSellingStatus
import sample.kioskkotlin.domain.product.ProductType

data class ProductResponse(
    val id: Long ?= null,
    val productNumber: String,
    val type: ProductType,
    val sellingStatus: ProductSellingStatus,
    val name: String,
    val price: Int
) {
    companion object {
        fun of(product: Product): ProductResponse {
            return ProductResponse(
                id = product.id,
                productNumber = product.productNumber,
                type = product.type,
                sellingStatus = product.sellingStatus,
                name = product.name,
                price = product.price
            )
        }
    }
}
