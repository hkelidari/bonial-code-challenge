package com.hosseink.bonial.feature.brochure.data.network.model

val brochureSuccessResponse = """
{
  "_embedded": {
    "contents": [
      {
        "contentType": "brochure",
        "content": {
          "contentId": "1",
          "brochureImage": "url 1",
          "publisher": {"id": "1", "name": "Retailer 1"}
        }
      },
      {
        "contentType": "brochurePremium",
        "content": {
          "contentId": "2",
          "brochureImage": "url 2",
          "publisher": {"id": "2", "name": "Retailer 2"}
        }
      }
    ]
  }
}
""".trimIndent()

val brochureSuccessEmptyResponse = """
{
  "_embedded": {
    "contents": []
  }
}
""".trimIndent()

const val brochureErrorResponse = "I am not a json!"