package com.example.open_api_practice.controller

import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.tags.Tag
import org.springframework.web.bind.annotation.*

data class Item(val id: Long, val name: String)

@Tag(name = "Item", description = "아이템 CRUD API")
@RestController
@RequestMapping("/api/items")
class SampleController {

    private val store = mutableListOf(
        Item(1, "Apple"),
        Item(2, "Banana"),
    )

    @Operation(summary = "전체 아이템 조회")
    @GetMapping
    fun getAll(): List<Item> = store

    @Operation(summary = "아이템 단건 조회")
    @GetMapping("/{id}")
    fun getOne(@PathVariable id: Long): Item =
        store.first { it.id == id }

    @Operation(summary = "아이템 생성")
    @PostMapping
    fun create(@RequestBody item: Item): Item {
        store.add(item)
        return item
    }
}
