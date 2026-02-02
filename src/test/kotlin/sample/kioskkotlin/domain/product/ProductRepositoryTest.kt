package sample.kioskkotlin.domain.product

import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.tuple
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.boot.test.context.SpringBootTest
import org.springframework.test.context.ActiveProfiles
import sample.kioskkotlin.domain.product.ProductSellingStatus.*

@ActiveProfiles(profiles = ["test"])
@SpringBootTest
class ProductRepositoryTest {

    @Autowired
    private lateinit var productRepository: ProductRepository

    @DisplayName("원하는 판매 상태를 가진 상품들을 조회한다.")
    @Test
    fun `원하는 판매 상태를 가진 상품들을 조회한다`() {

        // given
        val product1 = Product(
            productNumber = "001",
            type = ProductType.HANDMADE,
            sellingStatus = SELLING,
            name = "아메리카노",
            price = 4000
        )
        val product2 = Product(
            productNumber = "002",
            type = ProductType.HANDMADE,
            sellingStatus = HOLD,
            name = "카페라떼",
            price = 4500
        )
        val product3 = Product(
            productNumber = "003",
            type = ProductType.HANDMADE,
            sellingStatus = STOP_SELLING,
            name = "팥빙수",
            price = 7000
        )
        productRepository.saveAll(listOf(product1, product2, product3))

        // when
        val products = productRepository.findAllBySellingStatusIn(listOf(SELLING, HOLD))

        // then
        assertThat(products)
            .hasSize(2)
            .extracting("productNumber", "name", "sellingStatus")
            .containsExactlyInAnyOrder(
                tuple("001", "아메리카노", SELLING),
                tuple("002", "카페라떼", HOLD)
            )

    }


}
