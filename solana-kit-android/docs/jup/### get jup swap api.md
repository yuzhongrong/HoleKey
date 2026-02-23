### get jup swap api.md

> ## Documentation Index
>
> Fetch the complete documentation index at: https://dev.jup.ag/llms.txt
> Use this file to discover all available pages before exploring further.

# Get Order

> Swap via Ultra by getting a quote from the Order endpoint.

To get an Ultra Swap order, you need to pass in the required parameters such as:

| Parameter         | Description                                                                                                                             |
| :---------------- | :-------------------------------------------------------------------------------------------------------------------------------------- |
| `inputMint`       | The input token mint address                                                                                                            |
| `outputMint`      | The output token mint address                                                                                                           |
| `amount`          | The amount of input token to swap, in native token units (before decimals)                                                              |
| `taker`           | The user's wallet address (**Note:** If the `taker` is not provided, there will still be an Order Response with no `transaction` field) |
| `referralAccount` | The referral account address - refer to the [Add Fees To Ultra Swap](/docs/ultra/add-fees-to-ultra) guide for the step by step process  |
| `referralFee`     | The referral fee in basis points (bps)                                                                                                  |

```js Get Order theme={null}
const orderResponse = await (
  await fetch(
    "https://api.jup.ag/ultra/v1/order" +
      "?inputMint=So11111111111111111111111111111111111111112" +
      "&outputMint=EPjFWdd5AufqSSqeM2qN1xzybapC8G4wEGGkZwyTDt1v" +
      "&amount=100000000" +
      "&taker=jdocuPgEAjMfihABsPgKEvYtsmMzjUHeq9LX4Hvs7f3",
    {
      headers: {
        "x-api-key": "your-api-key",
      },
    }
  )
).json();
```

## Order Response

In the order response, you will receive a number of fields that are important to note of, such as the `swapType`, `slippageBps`, etc.

<Note>
  Refer to [Response](/docs/ultra/response) section for example responses.
  Refer to [API Reference](/api-reference/ultra) section for the full response fields.
</Note>

The main fields you should need:

- `transaction`: The base64 encoded transaction that you need to sign before submitting to the network.
- `requestId`: The request ID of the order to be used in the `Execute Order` endpoint.

Now, you are able to get a swap order, next steps is to make a post request to the `Execute Order` endpoint. [Let's go](/docs/ultra/execute-order)!

> ## Documentation Index
>
> Fetch the complete documentation index at: https://dev.jup.ag/llms.txt
> Use this file to discover all available pages before exploring further.

# Execute Order

> Swap via Ultra by signing then submitting the transaction to the Execute endpoint .

## Sign Transaction

Using the Solana `web3.js@1` library, you can sign the transaction as follows:

<Accordion title="Set up dependencies and wallet for signing">
  **Set up dependencies for signing**

```bash theme={null}
npm install @solana/web3.js@1
```

**Set up Development Wallet**

  <Info>
    You can paste in your private key for testing but this is not recommended for production.

    * Either use your private key in the project directly, you can do it via a `.env` file.
    * Or set up your private key in the [Solana CLI](https://solana.com/docs/intro/installation#create-wallet).

  </Info>

  <CodeGroup>
    ```javascript Store private key in .env theme={null}
    // In your .env file
    PRIVATE_KEY=""

    // In your index.js (or any file that needs the private key)
    import { Keypair } from '@solana/web3.js';
    import dotenv from 'dotenv';
    require('dotenv').config();

    const wallet = Keypair.fromSecretKey(bs58.decode(process.env.PRIVATE_KEY || '')));
    ```

    ```javascript Store private key in Solana CLI theme={null}
    import { Keypair } from '@solana/web3.js';
    import fs from 'fs';

    const privateKeyArray = JSON.parse(fs.readFileSync('/Path/to/.config/solana/id.json', 'utf8').trim());
    const wallet = Keypair.fromSecretKey(new Uint8Array(privateKeyArray));
    ```

  </CodeGroup>
</Accordion>

```js Sign Transaction theme={null}
import { VersionedTransaction } from "@solana/web3.js";

// ... Get Order's response

// Extract the transaction from the order response
const transactionBase64 = orderResponse.transaction;

// Deserialize, sign and serialize the transaction
const transaction = VersionedTransaction.deserialize(
  Buffer.from(transactionBase64, "base64")
);
transaction.sign([wallet]);
const signedTransaction = Buffer.from(transaction.serialize()).toString(
  "base64"
);
```

## Execute Order

By making a post request to the `/execute` endpoint, Jupiter executes the swap transaction on behalf of you/your users through our own proprietary transaction sending infrastructure. This already includes handling of slippage, priority fees, transaction landing and more.

To make a post request to execute a swap order, you need to pass in the required parameters,:

- `signedTransaction`: The signed and serialized base64 encodedtransaction [like above](#sign-transaction)
- `requestId`: The order response's request ID [from Get Order](/docs/ultra/get-order)

```js Execute Order theme={null}
const executeResponse = await (
  await fetch("https://api.jup.ag/ultra/v1/execute", {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
      "x-api-key": "your-api-key",
    },
    body: JSON.stringify({
      signedTransaction: signedTransaction,
      requestId: orderResponse.requestId,
    }),
  })
).json();
```

## Transaction Status Polling

After our transaction sending service has submitted your swap, we will actively poll for your transaction status as part of the `/execute` endpoint. You will receive a response with the status of the swap.

<Tip>
  * You can submit with the same `signedTransaction` and `requestId` for **up to 2 minutes regardless of state**, to poll for the transaction status.
  * The transaction will not double execute since it has the same signature.
  * If connection got dropped, you can try again with the same `signedTransaction` and `requestId` to poll for the status of the swap.
  * If there is no status, the order likely expired (did not get processed onchain and failed), but reach out to us if cases like this happen.
</Tip>

```js Transaction Status Polling theme={null}
if (executeResponse.status === "Success") {
  console.log("Swap successful:", JSON.stringify(executeResponse, null, 2));
  console.log(`https://solscan.io/tx/${executeResponse.signature}`);
} else {
  console.error("Swap failed:", JSON.stringify(executeResponse, null, 2));
  console.log(`https://solscan.io/tx/${executeResponse.signature}`);
}
```

> ## Documentation Index
>
> Fetch the complete documentation index at: https://dev.jup.ag/llms.txt
> Use this file to discover all available pages before exploring further.

# Search Token

The Ultra Swap API provides an endpoint to search tokens in the background for you and returns you the search results, along with the mint information.

This is useful in most user applications, as users need to choose which tokens they want to swap. This also provides a seamless developer experience as integrating this allows us to handle and abstract the token search mechanism, allowing you to focus on other user features.

<Info>
  **SEARCH**

- Search for a token and its information by its **symbol, name or mint address**.
- Comma-separate to search for multiple.
- Limit to 100 mint addresses in query.
- Default to 20 mints in response when searching via symbol or name.
  </Info>

```js theme={null}
const searchResponse = await (
  await fetch(
    `https://api.jup.ag/ultra/v1/search?query=So11111111111111111111111111111111111111112`,
    {
      headers: {
        "x-api-key": "your-api-key",
      },
    }
  )
).json();
```

## Search Response

The search response will return an array of mints, along with their information.

<Tip>
  **USEFUL MINT INFORMATION**

- Token Metadata like name, symbol, icon to display token information to users
- [Organic Score](/docs/tokens/organic-score), Holder count, Market cap, etc can be useful to help make a better trading decision
- And much more!

Do note that the response is subject to changes as we continue to improve.

Refer to [Ultra Swap API Reference](/api-reference/ultra/search) for full schema.
</Tip>

> ## Documentation Index
>
> Fetch the complete documentation index at: https://dev.jup.ag/llms.txt
> Use this file to discover all available pages before exploring further.

# Get Holdings

> Ultra Swap API to get the detailed token holdings of an account.

```js theme={null}
const holdingsResponse = await (
  await fetch(
    `https://api.jup.ag/ultra/v1/holdings/3X2LFoTQecbpqCR7G5tL1kczqBKurjKPHhKSZrJ4wgWc`,
    {
      headers: {
        "x-api-key": "your-api-key",
      },
    }
  )
).json();

console.log(JSON.stringify(holdingsResponse, null, 2));
```

## Holdings Response

The holdings response will return the following:

- A list of token holdings for the user's wallet address.
- Token account information for each token holding.
- Note that the top level response outside of `tokens` is the native SOL balance.

:::tip
For tokens with more than thousands of token holdings, the response may be slow - depending on the number of token holdings, the response time may vary.

If you only need the native SOL balance, you can use `/holdings/{address}/native` to get the native SOL balance.
:::

**Successful example response:**

```json theme={null}
{
  "amount": "1000000000",
  "uiAmount": 1,
  "uiAmountString": "1",
  "tokens": {
    "jupSoLaHXQiZZTSfEWMTRRgpnyFm8f6sZdosWBjx93v": [
      {
        "account": "tokenaccountaddress",
        "amount": "1000000000",
        "uiAmount": 1,
        "uiAmountString": "1",
        "isFrozen": false,
        "isAssociatedTokenAccount": true,
        "decimals": 9,
        "programId": "TokenkegQfeZyiNwAJbNbGKPFXCWuBvf9Ss623VQ5DA"
      }
    ]
  }
}
```

**Failed example response:**

```json theme={null}
{
  "error": "Invalid address"
}
```

> ## Documentation Index
>
> Fetch the complete documentation index at: https://dev.jup.ag/llms.txt
> Use this file to discover all available pages before exploring further.

# Get Shield

> Ultra Swap API to retrieve token information and associated warnings for the specified mint addresses.

This is useful when integrating with Jupiter Ultra Swap or any other APIs, allowing you or your user to be informed of any potential malicious mints before conducting your transaction.

```js theme={null}
const shieldResponse = await (
  await fetch(
    `https://api.jup.ag/ultra/v1/shield?mints=So11111111111111111111111111111111111111112,EPjFWdd5AufqSSqeM2qN1xzybapC8G4wEGGkZwyTDt1v,someTokenAddressForEducationalPurposes`,
    {
      headers: {
        "x-api-key": "your-api-key",
      },
    }
  )
).json();
```

## Shield Response

The shield response will return a list of objects, containing the token information and warnings of the mints passed in.

Do note that this is subject to changes, and we will be adding more warnings and improving the accuracy of the warnings over time.

For the full list of potential warnings, refer to the [Shield API Reference](/api-reference/ultra/shield).

**Successful example response:**

```json expandable theme={null}
{
  "warnings": {
    "someTokenAddressForEducationalPurposes": [
      {
        "type": "NOT_VERIFIED",
        "message": "This token is not verified, make sure the mint address is correct before trading",
        "severity": "info"
      },
      {
        "type": "LOW_ORGANIC_ACTIVITY",
        "message": "This token has low organic activity",
        "severity": "info"
      },
      {
        "type": "NEW_LISTING",
        "message": "This token is newly listed",
        "severity": "info"
      }
    ],
    "EPjFWdd5AufqSSqeM2qN1xzybapC8G4wEGGkZwyTDt1v": [
      {
        "type": "HAS_FREEZE_AUTHORITY",
        "message": "The authority's owner has the ability to freeze your token account, preventing you from further trading",
        "severity": "warning"
      },
      {
        "type": "HAS_MINT_AUTHORITY",
        "message": "The authority's owner has the ability to mint more tokens",
        "severity": "info"
      }
    ],
    "So11111111111111111111111111111111111111112": []
  }
}
```

> ## Documentation Index
>
> Fetch the complete documentation index at: https://dev.jup.ag/llms.txt
> Use this file to discover all available pages before exploring further.

# Ultra Swap API

> Overview of Jupiter Ultra Swap API

<CardGroup>
  <Card title="order" href="/api-reference/ultra/order" icon="file-lines" horizontal>
    Request for a base64-encoded unsigned swap transaction to be used in `POST /ultra/v1/execute`
  </Card>

  <Card title="execute" href="/api-reference/ultra/execute" icon="file-lines" horizontal>
    Execute the signed transaction and get the execution status
  </Card>

  <Card title="holdings" href="/api-reference/ultra/holdings" icon="file-lines" horizontal>
    Request for token balances of an account
  </Card>

  <Card title="shield" href="/api-reference/ultra/shield" icon="file-lines" horizontal>
    Request for token information and warnings of mints
  </Card>

  <Card title="balances (deprecated)" href="/api-reference/ultra/balances" icon="file-lines" horizontal>
    Request for token balances of an account
  </Card>

  <Card title="search" href="/api-reference/ultra/search" icon="file-lines" horizontal>
    Request a search by token's symbol, name or mint address
  </Card>

  <Card title="routers" href="/api-reference/ultra/routers" icon="file-lines" horizontal>
    Request for the list of routers available in the routing engine of Ultra Swap, which is [Juno](/docs/routing#juno-liquidity-engine)
  </Card>
</CardGroup>
