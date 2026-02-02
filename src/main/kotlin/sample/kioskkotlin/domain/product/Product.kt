package sample.kioskkotlin.domain.product

import jakarta.persistence.*

@Entity
class Product (

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long ?= null,

    val productNumber: String,

    @Enumerated(EnumType.STRING)
    val type: ProductType,

    @Enumerated(EnumType.STRING)
    var sellingStatus: ProductSellingStatus,

    val name: String,

    val price: Int

) : BaseEntity()
