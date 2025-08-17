package com.hosseink.bonial.feature.brochure.data.network.model

val publisherDto1 = PublisherDto(
    id = "1",
    name = "Retailer 1"
)

val publisherDto2 = PublisherDto(
    id = "2",
    name = "Retailer 2"
)

val contentDto1 = ContentDto(
    id = "1",
    brochureImage = "url 1",
    publisher = publisherDto1

)

val contentDto2 = ContentDto(
    id = "2",
    brochureImage = "url 2",
    publisher = publisherDto2

)

val contentsDto1 = ContentsDto(
    contentType = ContentTypeDto.BROCHURE,
    content = contentDto1
)

val contentsDto2 = ContentsDto(
    contentType = ContentTypeDto.BROCHURE_PREMIUM,
    content = contentDto2
)

