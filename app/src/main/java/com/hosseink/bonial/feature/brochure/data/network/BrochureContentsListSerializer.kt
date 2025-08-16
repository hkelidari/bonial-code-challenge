package com.hosseink.bonial.feature.brochure.data.network

import com.hosseink.bonial.feature.brochure.data.network.model.ContentTypeDto
import com.hosseink.bonial.feature.brochure.data.network.model.ContentsDto
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonTransformingSerializer
import kotlinx.serialization.json.contentOrNull
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonPrimitive

object BrochureContentsListSerializer :
    JsonTransformingSerializer<List<ContentsDto>>(ListSerializer(ContentsDto.serializer())) {

    private const val KEY_CONTENT_TYPE = "contentType"
    private const val KEY_CONTENT = "content"
    private val VALID_BROCHURE_TYPES = ContentTypeDto.entries
        .map { it.value }
        .toSet()

    override fun transformDeserialize(element: JsonElement): JsonElement {

        if (element !is JsonArray) {
            return element
        }

        val filteredList = element.jsonArray.filter { item ->

            if (item !is JsonObject) return@filter false

            val type = item[KEY_CONTENT_TYPE]?.jsonPrimitive?.contentOrNull
            val content = item[KEY_CONTENT]

            type in VALID_BROCHURE_TYPES && content is JsonObject
        }

        return JsonArray(filteredList)

    }
}