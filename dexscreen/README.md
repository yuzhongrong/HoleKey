# DexScreener 兜底查询模块 (dexscreen)

## 1. 模块简介

`dexscreen` 模块旨在利用 [DexScreener API](https://dexscreener.com/docs/api) 为全链代币查询提供强大的兜底服务。当主数据库（MarketKit/BlocksDecoded）尚未收录某些新发射的代币（尤其是 Solana 链上的新 Meme 币）时，本模块将通过 DexScreener 的实时交易对数据抓取代币元数据。

## 2. 核心组件

- **`DexScreenerApi`**: 定义了 Retrofit 请求接口，支持按合约地址搜索和按链 ID 查询。
- **`DexScreenerService`**: 外部调用入口，封装了异步请求逻辑。
- **`DexScreenerExtensions`**: 包含链映射逻辑，将 `BlockchainType` 转换为 DexScreener 识别的 `chainId`（如 `BlockchainType.Solana` -> `"solana"`）。

## 3. 集成逻辑

集成位置：`app` 模块中的 [`MarketKitWrapper`](file:///Users/sange/kotlin/unstoppable-wallet-android/app/src/main/java/io/horizontalsystems/bankwallet/core/managers/MarketKitWrapper.kt)。

### 代币搜索兜底 (tokens)

在 `tokens(reference: String)` 方法中，执行逻辑如下：

1. **优先查询**: 调用 `marketKit.tokens(reference)` 查询官方库。
2. **触发条件**: 如果官方库返回结果为空。
3. **兜底执行**: 调用 `dexScreenerService.search(reference)`。
4. **结果构造**: 将 DexScreener 返回的 `baseToken` 数据包装为钱包通用的 `Token` 对象，其中 `decimals` 暂时默认设为 9（Solana 标准）。

## 4. 支持的链

目前已完成以下链的映射：

- Solana
- Ethereum
- Binance Smart Chain (BSC)
- Base
- Arbitrum One
- Optimism
- Polygon
- Avalanche
- Gnosis
- Fantom
- ZkSync

## 5. 使用示例

```kotlin
val dexScreenerService = DexScreenerService()
// 查询新 Meme 币
dexScreenerService.getTokenInfo("solana", "CONTRACT_ADDRESS")
    .subscribe({ pairs ->
        // 处理获取到的代币名称、符号及价格
    }, { error ->
        // 错误处理
    })
```

---

# Reference

{% openapi src="<https://198140802-files.gitbook.io/~/files/v0/b/gitbook-x-prod.appspot.com/o/spaces%2F7OmRM9NOmlC1POtFwsnX%2Fuploads%2FyW7tUJPqX1ECjLZX0TfH%2Fopenapi-spec.yml?alt=media&token=155a7049-dc39-4be1-aa19-5eeb66388513>" path="/token-profiles/latest/v1" method="get" %}
[openapi-spec.yml](https://198140802-files.gitbook.io/~/files/v0/b/gitbook-x-prod.appspot.com/o/spaces%2F7OmRM9NOmlC1POtFwsnX%2Fuploads%2FyW7tUJPqX1ECjLZX0TfH%2Fopenapi-spec.yml?alt=media&token=155a7049-dc39-4be1-aa19-5eeb66388513)
{% endopenapi %}

## GET /community-takeovers/latest/v1

> Get the latest token community takeovers (rate-limit 60 requests per minute)

```json
{
  "openapi": "3.0.3",
  "info": { "title": "DEX Screener API", "version": "1.0.0" },
  "servers": [{ "url": "https://api.dexscreener.com" }],
  "paths": {
    "/community-takeovers/latest/v1": {
      "get": {
        "tags": ["Community Takeovers"],
        "summary": "Get the latest token community takeovers (rate-limit 60 requests per minute)",
        "responses": {
          "200": {
            "description": "Ok",
            "content": {
              "application/json": {
                "schema": {
                  "$ref": "#/components/schemas/CommunityTakeoverResponse"
                }
              }
            }
          }
        }
      }
    }
  },
  "components": {
    "schemas": {
      "CommunityTakeoverResponse": {
        "type": "array",
        "items": { "$ref": "#/components/schemas/CommunityTakeover" }
      },
      "CommunityTakeover": {
        "type": "object",
        "properties": {
          "url": { "type": "string", "format": "uri" },
          "chainId": { "type": "string" },
          "tokenAddress": { "type": "string" },
          "icon": { "type": "string", "format": "uri" },
          "header": { "type": "string", "format": "uri", "nullable": true },
          "description": { "type": "string", "nullable": true },
          "links": {
            "type": "array",
            "items": {
              "type": "object",
              "properties": {
                "type": { "type": "string", "nullable": true },
                "label": { "type": "string", "nullable": true },
                "url": { "type": "string", "format": "uri" }
              }
            },
            "nullable": true
          },
          "claimDate": { "type": "string", "format": "date-time" }
        }
      }
    }
  }
}
```

## GET /ads/latest/v1

> Get the latest ads (rate-limit 60 requests per minute)

```json
{
  "openapi": "3.0.3",
  "info": { "title": "DEX Screener API", "version": "1.0.0" },
  "servers": [{ "url": "https://api.dexscreener.com" }],
  "paths": {
    "/ads/latest/v1": {
      "get": {
        "tags": ["Ads"],
        "summary": "Get the latest ads (rate-limit 60 requests per minute)",
        "responses": {
          "200": {
            "description": "Ok",
            "content": {
              "application/json": {
                "schema": { "$ref": "#/components/schemas/AdsResponse" }
              }
            }
          }
        }
      }
    }
  },
  "components": {
    "schemas": {
      "AdsResponse": {
        "type": "array",
        "items": { "$ref": "#/components/schemas/Ad" }
      },
      "Ad": {
        "type": "object",
        "properties": {
          "url": { "type": "string", "format": "uri" },
          "chainId": { "type": "string" },
          "tokenAddress": { "type": "string" },
          "date": { "type": "string", "format": "date-time" },
          "type": { "type": "string" },
          "durationHours": { "type": "number", "nullable": true },
          "impressions": { "type": "number", "nullable": true }
        }
      }
    }
  }
}
```

{% openapi src="<https://198140802-files.gitbook.io/~/files/v0/b/gitbook-x-prod.appspot.com/o/spaces%2F7OmRM9NOmlC1POtFwsnX%2Fuploads%2FyW7tUJPqX1ECjLZX0TfH%2Fopenapi-spec.yml?alt=media&token=155a7049-dc39-4be1-aa19-5eeb66388513>" path="/token-boosts/latest/v1" method="get" %}
[openapi-spec.yml](https://198140802-files.gitbook.io/~/files/v0/b/gitbook-x-prod.appspot.com/o/spaces%2F7OmRM9NOmlC1POtFwsnX%2Fuploads%2FyW7tUJPqX1ECjLZX0TfH%2Fopenapi-spec.yml?alt=media&token=155a7049-dc39-4be1-aa19-5eeb66388513)
{% endopenapi %}

{% openapi src="<https://198140802-files.gitbook.io/~/files/v0/b/gitbook-x-prod.appspot.com/o/spaces%2F7OmRM9NOmlC1POtFwsnX%2Fuploads%2FyW7tUJPqX1ECjLZX0TfH%2Fopenapi-spec.yml?alt=media&token=155a7049-dc39-4be1-aa19-5eeb66388513>" path="/token-boosts/top/v1" method="get" %}
[openapi-spec.yml](https://198140802-files.gitbook.io/~/files/v0/b/gitbook-x-prod.appspot.com/o/spaces%2F7OmRM9NOmlC1POtFwsnX%2Fuploads%2FyW7tUJPqX1ECjLZX0TfH%2Fopenapi-spec.yml?alt=media&token=155a7049-dc39-4be1-aa19-5eeb66388513)
{% endopenapi %}

{% openapi src="<https://198140802-files.gitbook.io/~/files/v0/b/gitbook-x-prod.appspot.com/o/spaces%2F7OmRM9NOmlC1POtFwsnX%2Fuploads%2FyW7tUJPqX1ECjLZX0TfH%2Fopenapi-spec.yml?alt=media&token=155a7049-dc39-4be1-aa19-5eeb66388513>" path="/orders/v1/{chainId}/{tokenAddress}" method="get" %}
[openapi-spec.yml](https://198140802-files.gitbook.io/~/files/v0/b/gitbook-x-prod.appspot.com/o/spaces%2F7OmRM9NOmlC1POtFwsnX%2Fuploads%2FyW7tUJPqX1ECjLZX0TfH%2Fopenapi-spec.yml?alt=media&token=155a7049-dc39-4be1-aa19-5eeb66388513)
{% endopenapi %}

{% openapi src="<https://198140802-files.gitbook.io/~/files/v0/b/gitbook-x-prod.appspot.com/o/spaces%2F7OmRM9NOmlC1POtFwsnX%2Fuploads%2FyW7tUJPqX1ECjLZX0TfH%2Fopenapi-spec.yml?alt=media&token=155a7049-dc39-4be1-aa19-5eeb66388513>" path="/latest/dex/pairs/{chainId}/{pairId}" method="get" %}
[openapi-spec.yml](https://198140802-files.gitbook.io/~/files/v0/b/gitbook-x-prod.appspot.com/o/spaces%2F7OmRM9NOmlC1POtFwsnX%2Fuploads%2FyW7tUJPqX1ECjLZX0TfH%2Fopenapi-spec.yml?alt=media&token=155a7049-dc39-4be1-aa19-5eeb66388513)
{% endopenapi %}

{% openapi src="<https://198140802-files.gitbook.io/~/files/v0/b/gitbook-x-prod.appspot.com/o/spaces%2F7OmRM9NOmlC1POtFwsnX%2Fuploads%2FyW7tUJPqX1ECjLZX0TfH%2Fopenapi-spec.yml?alt=media&token=155a7049-dc39-4be1-aa19-5eeb66388513>" path="/latest/dex/search" method="get" %}
[openapi-spec.yml](https://198140802-files.gitbook.io/~/files/v0/b/gitbook-x-prod.appspot.com/o/spaces%2F7OmRM9NOmlC1POtFwsnX%2Fuploads%2FyW7tUJPqX1ECjLZX0TfH%2Fopenapi-spec.yml?alt=media&token=155a7049-dc39-4be1-aa19-5eeb66388513)
{% endopenapi %}

{% openapi src="<https://198140802-files.gitbook.io/~/files/v0/b/gitbook-x-prod.appspot.com/o/spaces%2F7OmRM9NOmlC1POtFwsnX%2Fuploads%2FyW7tUJPqX1ECjLZX0TfH%2Fopenapi-spec.yml?alt=media&token=155a7049-dc39-4be1-aa19-5eeb66388513>" path="/token-pairs/v1/{chainId}/{tokenAddress}" method="get" %}
[openapi-spec.yml](https://198140802-files.gitbook.io/~/files/v0/b/gitbook-x-prod.appspot.com/o/spaces%2F7OmRM9NOmlC1POtFwsnX%2Fuploads%2FyW7tUJPqX1ECjLZX0TfH%2Fopenapi-spec.yml?alt=media&token=155a7049-dc39-4be1-aa19-5eeb66388513)
{% endopenapi %}

{% openapi src="<https://198140802-files.gitbook.io/~/files/v0/b/gitbook-x-prod.appspot.com/o/spaces%2F7OmRM9NOmlC1POtFwsnX%2Fuploads%2FyW7tUJPqX1ECjLZX0TfH%2Fopenapi-spec.yml?alt=media&token=155a7049-dc39-4be1-aa19-5eeb66388513>" path="/tokens/v1/{chainId}/{tokenAddresses}" method="get" %}
[openapi-spec.yml](https://198140802-files.gitbook.io/~/files/v0/b/gitbook-x-prod.appspot.com/o/spaces%2F7OmRM9NOmlC1POtFwsnX%2Fuploads%2FyW7tUJPqX1ECjLZX0TfH%2Fopenapi-spec.yml?alt=media&token=155a7049-dc39-4be1-aa19-5eeb66388513)
{% endopenapi %}
