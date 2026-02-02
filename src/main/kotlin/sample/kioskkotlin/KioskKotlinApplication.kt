package sample.kioskkotlin

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.data.jpa.repository.config.EnableJpaAuditing

@EnableJpaAuditing
@SpringBootApplication
class KioskKotlinApplication

fun main(args: Array<String>) {
    runApplication<KioskKotlinApplication>(*args)
}
