--------- beginning of main
--------- beginning of system
2026-01-31 17:24:02.386 31572-582   SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] ========== Starting sync ==========
2026-01-31 17:24:02.386 31572-582   SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Step 1: Syncing pending transactions...
2026-01-31 17:24:02.386 31572-582   SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Pending] ========== Starting pending tx sync ==========
2026-01-31 17:24:02.387 31572-582   SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Pending] Found 0 pending transactions
2026-01-31 17:24:02.387 31572-582   SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Pending] No pending transactions, skipping
2026-01-31 17:24:02.387 31572-582   SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Step 1: Pending sync completed
2026-01-31 17:24:02.395 31572-582   SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Last non-pending tx hash: ij8kyXgKJE4LJmA3ZyhgdEBMBsuqopT66hzTYEvrjX8btYDK6UeVngL1SNqXepvZKGmQ68X7b4BhS4wvF5NmkKq
2026-01-31 17:24:02.395 31572-582   SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Last non-pending tx timestamp: 1769728697
2026-01-31 17:24:02.398 31572-1657  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Checkpoint tx details: from=null, to=null, amount=null, tokenTransfers=1
2026-01-31 17:24:02.398 31572-1657  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Step 2: Fetching signatures from RPC node...
2026-01-31 17:24:02.399 31572-1657  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] RPC URL: https://mainnet.helius-rpc.com/?api-key=0ad72fea-567e-4f87-ab99-2a1985319fec
2026-01-31 17:24:02.400 31572-1657  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Querying 9 addresses (1 main + 8 token accounts)
2026-01-31 17:24:02.400 31572-1657  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Using strategy: until-based (checkpoint: ij8kyXgKJE4LJmA3ZyhgdEBMBsuqopT66hzTYEvrjX8btYDK6UeVngL1SNqXepvZKGmQ68X7b4BhS4wvF5NmkKq)
2026-01-31 17:24:02.400 31572-1657  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Fetching signatures from 9 addresses...
2026-01-31 17:24:02.400 31572-1657  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Fetching signatures for address[0]: mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2
2026-01-31 17:24:02.400 31572-1657  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Using until-based pagination strategy (checkpoint: ij8kyXgKJE4LJmA3ZyhgdEBMBsuqopT66hzTYEvrjX8btYDK6UeVngL1SNqXepvZKGmQ68X7b4BhS4wvF5NmkKq)
2026-01-31 17:24:02.400 31572-1657  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Fetching signature chunk - until: null
2026-01-31 17:24:02.994 31572-2037  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Signature chunk received: 18 signatures
2026-01-31 17:24:02.995 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Fetched 18 signatures (until: null)
2026-01-31 17:24:02.995 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer]   [0] ij8kyXgKJE4LJmA3ZyhgdEBMBsuqopT66hzTYEvrjX8btYDK6UeVngL1SNqXepvZKGmQ68X7b4BhS4wvF5NmkKq (blockTime: 1769728698)
2026-01-31 17:24:02.995 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer]   [1] 3DESkcKaWaPAaVkAg4Jy4nxzEn2qeBKTCaXPbujda7VqcSMYpc5pRwG6gm9rfvVrzgL2NagpPFZ4SLgXHmHrApNw (blockTime: 1769728476)
2026-01-31 17:24:02.995 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer]   [2] 2iQr7o3WCtb4gPRck3MM9pXWTJmVxmnRXvSgjZu26B4BHdbefJ9aQVjLyNkxUpXrUeUXryf5V2e69A2FGurf8Cbw (blockTime: 1769636420)
2026-01-31 17:24:02.995 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer]   [3] 22tkguuGq9XFjsdgZVSZZDBHoRFGnZrUs4oTYf39Vbs5pHo9Q9bfzmStvQwrwBttjkzH3b1k39PVi3CxQryH8pRh (blockTime: 1769575990)
2026-01-31 17:24:02.995 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer]   [4] 3HpqsVNDJ1fkkn29twp3Cru2rsBizcL9K96pZRLCuHnu1RPXJHTNgGXWJ5vkEJ47viTrxyTYDhJSzRgkKpRn3Xc1 (blockTime: 1769571844)
2026-01-31 17:24:02.995 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer]   [5] 3ed7XWSd5fovYvC837EDHf9aVEZWoWMpUyW6ZCrjTEwamqDzzeAjPGK4vUbdmaJ4NG7MvH5KQPW5Q6uWAfuewJLK (blockTime: 1769527423)
2026-01-31 17:24:02.995 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer]   [6] 3S6HsNHwvkbf1syBvMFmEkXRePgnuGGbkvfdQPkZFinm8N5rURi52z4THxqnDUpdMy14u4T9hydUC2fDTqk2B8RV (blockTime: 1769326681)
2026-01-31 17:24:02.995 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer]   [7] 58UHGihsqxDYVeU9LPAFsTESrYpBL7vHCuqDKdTn34Npz2GQyz3ejmChf3UWzYo4Gvw7pVYqWXUkVR78DsitU9sE (blockTime: 1769271561)
2026-01-31 17:24:02.995 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer]   [8] 4NCXu5E4TNBn5SQp6R4Kmz5Wh9QWjCyrcS4k8Uu4HkeghyEb1duRAgo8qTbgVBJZfGF9HKAMi5p3VHPxcqgnS2de (blockTime: 1769247036)
2026-01-31 17:24:02.995 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer]   [9] 2kM4Un4Nsp8R6UEz1CpsbsibHRRikBifbvr1VjmNEWXze7KzEBpYJk7vHpcBi8dkjCKXjeDjRy27rGD9SgSKfFr9 (blockTime: 1769247036)
2026-01-31 17:24:02.995 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer]   [10] 5NtvMz2t7EKDzkEXwC8m9Wdpqtj2UmerayTUxYHQUhEefdWqRuTeqhrqMYUgAt4insYeD1uWUupukmKmXzviLMne (blockTime: 1769247030)
2026-01-31 17:24:02.995 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer]   [11] cDdiqj8bgUiff4pFUUtdpXUtXwD19veLSEQMda3JqrCHkVJ7Uf1WmY4WuLc5Q8HXhooGZdGjCJEJGGmiB3oY1To (blockTime: 1769246706)
2026-01-31 17:24:02.995 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer]   [12] Q4tPoVMzmnWubMc9Y1XtWHDqpJadGfryXsagiyVCDcuVXrrp7JS8U8TtEM5Wngm2S5SmhcKT8f55KwDrJe6cp4N (blockTime: 1769125681)
2026-01-31 17:24:02.995 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer]   [13] 36Hz1TnhjmoF2kZjFcaHEA1qMuKZ2sHNVmKMSooJef28K9RipjDmLeVyH1ovorCoRfLzZsJEypPMm9ot7Z34vumG (blockTime: 1769099989)
2026-01-31 17:24:02.995 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer]   [14] 2Mji4fMxuK2SP5QdY4jsAxKzgDGjVTq3r85WwGE9ZHpVn4xtjYH4vaq1EGBWH6pquooArQsVJjKhc2HApk74RHNR (blockTime: 1769097653)
2026-01-31 17:24:02.995 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer]   [15] 4MK17aUh9gk7RePswT9bCrwyFYxKpBq6qUm89Eh2v4ATZRmcTvavWcaZD97CQ71z8xW69gckNH2jFRYCriT1yF4 (blockTime: 1769096279)
2026-01-31 17:24:02.995 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer]   [16] b4QLPq5YyKghz2mpLzGYUsLj8YAAZiqkfMuzKXUrrR7pRKttyuYbGEPjF9dpQ5kb9AGpukGX5QzFRQ1KGYBbdqA (blockTime: 1769010962)
2026-01-31 17:24:02.995 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer]   [17] 23JnqxuGbZ79YPou6qd7E5h6nbmHygvZTbxoH25649e8BHzEn9CUf9ymyD5ngjioJrTs8d8JsJKQp1vVRBJUs7j7 (blockTime: 1769009425)
2026-01-31 17:24:02.995 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Found checkpoint at index 0, added 0 new signatures before it
2026-01-31 17:24:02.995 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Total fetched: 0 new signatures
2026-01-31 17:24:02.995 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Pagination completed, total new signatures: 0
2026-01-31 17:24:02.995 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Address[0] returned 0 signatures
2026-01-31 17:24:02.995 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Fetching signatures for address[1]: JAWr2rZ7Zkt4p78LwzRL8WYZgJYMR4X3Br59byAbJFve
2026-01-31 17:24:02.995 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Using until-based pagination strategy (checkpoint: ij8kyXgKJE4LJmA3ZyhgdEBMBsuqopT66hzTYEvrjX8btYDK6UeVngL1SNqXepvZKGmQ68X7b4BhS4wvF5NmkKq)
2026-01-31 17:24:02.995 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Fetching signature chunk - until: null
2026-01-31 17:24:03.418 31572-2037  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Signature chunk received: 0 signatures
2026-01-31 17:24:03.418 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] No more signatures, stopping pagination
2026-01-31 17:24:03.418 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Pagination completed, total new signatures: 0
2026-01-31 17:24:03.418 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Address[1] returned 0 signatures
2026-01-31 17:24:03.418 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Fetching signatures for address[2]: Hmjn2W89bDWWym6mAT2F97P4iYDoEsvbAPYjviT6yvFd
2026-01-31 17:24:03.418 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Using until-based pagination strategy (checkpoint: ij8kyXgKJE4LJmA3ZyhgdEBMBsuqopT66hzTYEvrjX8btYDK6UeVngL1SNqXepvZKGmQ68X7b4BhS4wvF5NmkKq)
2026-01-31 17:24:03.418 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Fetching signature chunk - until: null
2026-01-31 17:24:03.801 31572-2037  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Signature chunk received: 0 signatures
2026-01-31 17:24:03.802 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] No more signatures, stopping pagination
2026-01-31 17:24:03.802 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Pagination completed, total new signatures: 0
2026-01-31 17:24:03.802 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Address[2] returned 0 signatures
2026-01-31 17:24:03.802 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Fetching signatures for address[3]: CJf3cMeCJVTHKN3AGRac32vJJKdbHrkxuFomJzdpWARV
2026-01-31 17:24:03.802 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Using until-based pagination strategy (checkpoint: ij8kyXgKJE4LJmA3ZyhgdEBMBsuqopT66hzTYEvrjX8btYDK6UeVngL1SNqXepvZKGmQ68X7b4BhS4wvF5NmkKq)
2026-01-31 17:24:03.802 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Fetching signature chunk - until: null
2026-01-31 17:24:04.166 31572-2037  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Signature chunk received: 0 signatures
2026-01-31 17:24:04.166 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] No more signatures, stopping pagination
2026-01-31 17:24:04.166 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Pagination completed, total new signatures: 0
2026-01-31 17:24:04.166 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Address[3] returned 0 signatures
2026-01-31 17:24:04.166 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Fetching signatures for address[4]: 9MR7vg3iucrumPeNGZVeUvQo3DJJ3pSt7qrc7hULyQKe
2026-01-31 17:24:04.166 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Using until-based pagination strategy (checkpoint: ij8kyXgKJE4LJmA3ZyhgdEBMBsuqopT66hzTYEvrjX8btYDK6UeVngL1SNqXepvZKGmQ68X7b4BhS4wvF5NmkKq)
2026-01-31 17:24:04.166 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Fetching signature chunk - until: null
2026-01-31 17:24:04.549 31572-2037  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Signature chunk received: 0 signatures
2026-01-31 17:24:04.550 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] No more signatures, stopping pagination
2026-01-31 17:24:04.550 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Pagination completed, total new signatures: 0
2026-01-31 17:24:04.550 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Address[4] returned 0 signatures
2026-01-31 17:24:04.550 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Fetching signatures for address[5]: F64AVrndRQ39ddxR6gZUmSD23b4A5guGZvpiskaRKxsw
2026-01-31 17:24:04.550 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Using until-based pagination strategy (checkpoint: ij8kyXgKJE4LJmA3ZyhgdEBMBsuqopT66hzTYEvrjX8btYDK6UeVngL1SNqXepvZKGmQ68X7b4BhS4wvF5NmkKq)
2026-01-31 17:24:04.550 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Fetching signature chunk - until: null
2026-01-31 17:24:04.937 31572-2037  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Signature chunk received: 0 signatures
2026-01-31 17:24:04.938 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] No more signatures, stopping pagination
2026-01-31 17:24:04.938 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Pagination completed, total new signatures: 0
2026-01-31 17:24:04.938 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Address[5] returned 0 signatures
2026-01-31 17:24:04.938 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Fetching signatures for address[6]: 6qZXncJ54E7DFcdw9caWkEDbrY2FqiDP3SdssbMSqKcR
2026-01-31 17:24:04.938 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Using until-based pagination strategy (checkpoint: ij8kyXgKJE4LJmA3ZyhgdEBMBsuqopT66hzTYEvrjX8btYDK6UeVngL1SNqXepvZKGmQ68X7b4BhS4wvF5NmkKq)
2026-01-31 17:24:04.938 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Fetching signature chunk - until: null
2026-01-31 17:24:05.327 31572-2037  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Signature chunk received: 1 signatures
2026-01-31 17:24:05.328 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Fetched 1 signatures (until: null)
2026-01-31 17:24:05.328 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer]   [0] 3HpqsVNDJ1fkkn29twp3Cru2rsBizcL9K96pZRLCuHnu1RPXJHTNgGXWJ5vkEJ47viTrxyTYDhJSzRgkKpRn3Xc1 (blockTime: 1769571844)
2026-01-31 17:24:05.328 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Checkpoint not found, added all 1 signatures, total: 1
2026-01-31 17:24:05.328 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Reached end of history (got 1 < 50)
2026-01-31 17:24:05.328 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Pagination completed, total new signatures: 1
2026-01-31 17:24:05.329 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Address[6] returned 1 signatures
2026-01-31 17:24:05.329 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Fetching signatures for address[7]: HugLydr6J8CHVRWyjCagW1amvwvdLftGivEJc2XPuEXn
2026-01-31 17:24:05.329 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Using until-based pagination strategy (checkpoint: ij8kyXgKJE4LJmA3ZyhgdEBMBsuqopT66hzTYEvrjX8btYDK6UeVngL1SNqXepvZKGmQ68X7b4BhS4wvF5NmkKq)
2026-01-31 17:24:05.329 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Fetching signature chunk - until: null
2026-01-31 17:24:05.988 31572-2037  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Signature chunk received: 5 signatures
2026-01-31 17:24:05.988 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Fetched 5 signatures (until: null)
2026-01-31 17:24:05.988 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer]   [0] ij8kyXgKJE4LJmA3ZyhgdEBMBsuqopT66hzTYEvrjX8btYDK6UeVngL1SNqXepvZKGmQ68X7b4BhS4wvF5NmkKq (blockTime: 1769728698)
2026-01-31 17:24:05.988 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer]   [1] 3DESkcKaWaPAaVkAg4Jy4nxzEn2qeBKTCaXPbujda7VqcSMYpc5pRwG6gm9rfvVrzgL2NagpPFZ4SLgXHmHrApNw (blockTime: 1769728476)
2026-01-31 17:24:05.988 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer]   [2] 4EcFHxbB6mAPA76dm2Gtq2mNpHZoRQhxzLwK8JbkrGr8gNmJidgdf2FGybM3xCfvADxFEMbsQ36moN7BouipP5ww (blockTime: 1769682562)
2026-01-31 17:24:05.989 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer]   [3] 2iQr7o3WCtb4gPRck3MM9pXWTJmVxmnRXvSgjZu26B4BHdbefJ9aQVjLyNkxUpXrUeUXryf5V2e69A2FGurf8Cbw (blockTime: 1769636420)
2026-01-31 17:24:05.989 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer]   [4] 3ed7XWSd5fovYvC837EDHf9aVEZWoWMpUyW6ZCrjTEwamqDzzeAjPGK4vUbdmaJ4NG7MvH5KQPW5Q6uWAfuewJLK (blockTime: 1769527423)
2026-01-31 17:24:05.989 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Found checkpoint at index 0, added 0 new signatures before it
2026-01-31 17:24:05.989 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Total fetched: 0 new signatures
2026-01-31 17:24:05.989 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Pagination completed, total new signatures: 0
2026-01-31 17:24:05.989 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Address[7] returned 0 signatures
2026-01-31 17:24:05.989 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Fetching signatures for address[8]: 2uguKHq6jGgruypK2n3NSNG8x9WpmMZEQ1BP5pnvHAiM
2026-01-31 17:24:05.989 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Using until-based pagination strategy (checkpoint: ij8kyXgKJE4LJmA3ZyhgdEBMBsuqopT66hzTYEvrjX8btYDK6UeVngL1SNqXepvZKGmQ68X7b4BhS4wvF5NmkKq)
2026-01-31 17:24:05.989 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Fetching signature chunk - until: null
2026-01-31 17:24:06.409 31572-2037  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Signature chunk received: 4 signatures
2026-01-31 17:24:06.412 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Fetched 4 signatures (until: null)
2026-01-31 17:24:06.414 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer]   [0] 3S6HsNHwvkbf1syBvMFmEkXRePgnuGGbkvfdQPkZFinm8N5rURi52z4THxqnDUpdMy14u4T9hydUC2fDTqk2B8RV (blockTime: 1769326681)
2026-01-31 17:24:06.414 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer]   [1] 4iRY7xhTKaDqXXRb2EG2CTic2rFFLUz8GtKdpRL1EHdHMoRE9wi5yMAk51u5Y9HcQUubxCcNu85HxwNVmzWXyAD8 (blockTime: 1769309864)
2026-01-31 17:24:06.414 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer]   [2] 58UHGihsqxDYVeU9LPAFsTESrYpBL7vHCuqDKdTn34Npz2GQyz3ejmChf3UWzYo4Gvw7pVYqWXUkVR78DsitU9sE (blockTime: 1769271561)
2026-01-31 17:24:06.415 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer]   [3] 5NtvMz2t7EKDzkEXwC8m9Wdpqtj2UmerayTUxYHQUhEefdWqRuTeqhrqMYUgAt4insYeD1uWUupukmKmXzviLMne (blockTime: 1769247030)
2026-01-31 17:24:06.415 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Checkpoint not found, added all 4 signatures, total: 4
2026-01-31 17:24:06.415 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Reached end of history (got 4 < 50)
2026-01-31 17:24:06.415 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Pagination completed, total new signatures: 4
2026-01-31 17:24:06.415 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Address[8] returned 4 signatures
2026-01-31 17:24:06.415 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Total unique signatures after merging: 5
2026-01-31 17:24:06.415 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Step 2: Got 5 unique signatures from RPC
2026-01-31 17:24:06.415 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] RPC signatures time range: 1769247030 to 1769571844
2026-01-31 17:24:06.415 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] RPC Signature[0]: hash=3HpqsVNDJ1fkkn29twp3Cru2rsBizcL9K96pZRLCuHnu1RPXJHTNgGXWJ5vkEJ47viTrxyTYDhJSzRgkKpRn3Xc1, blockTime=1769571844, err=null, slot=396402272, memo=null
2026-01-31 17:24:06.415 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] RPC Signature[1]: hash=3S6HsNHwvkbf1syBvMFmEkXRePgnuGGbkvfdQPkZFinm8N5rURi52z4THxqnDUpdMy14u4T9hydUC2fDTqk2B8RV, blockTime=1769326681, err=null, slot=395791777, memo=null
2026-01-31 17:24:06.415 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] RPC Signature[2]: hash=4iRY7xhTKaDqXXRb2EG2CTic2rFFLUz8GtKdpRL1EHdHMoRE9wi5yMAk51u5Y9HcQUubxCcNu85HxwNVmzWXyAD8, blockTime=1769309864, err=null, slot=395749828, memo=null
2026-01-31 17:24:06.415 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] RPC Signature[3]: hash=58UHGihsqxDYVeU9LPAFsTESrYpBL7vHCuqDKdTn34Npz2GQyz3ejmChf3UWzYo4Gvw7pVYqWXUkVR78DsitU9sE, blockTime=1769271561, err=null, slot=395654431, memo=null
2026-01-31 17:24:06.415 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] RPC Signature[4]: hash=5NtvMz2t7EKDzkEXwC8m9Wdpqtj2UmerayTUxYHQUhEefdWqRuTeqhrqMYUgAt4insYeD1uWUupukmKmXzviLMne, blockTime=1769247030, err=null, slot=395592984, memo=null
2026-01-31 17:24:06.415 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Step 3: Fetching SOL transfers from Solscan...
2026-01-31 17:24:06.418 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [SolscanClient] Fetching SOL transfers: page=0, limit=50, account=mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2
2026-01-31 17:24:07.315 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [SolscanClient] SOL response code: 404, body: 
2026-01-31 17:24:07.318 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  E  [SolscanClient] SOL parsing error: End of input at character 0 of  (Ask Gemini)
                                                                                                    org.json.JSONException: End of input at character 0 of 
                                                                                                    	at org.json.JSONTokener.syntaxError(JSONTokener.java:460)
                                                                                                    	at org.json.JSONTokener.nextValue(JSONTokener.java:101)
                                                                                                    	at org.json.JSONObject.<init>(JSONObject.java:168)
                                                                                                    	at org.json.JSONObject.<init>(JSONObject.java:185)
                                                                                                    	at io.horizontalsystems.solanakit.transactions.SolscanClient.solTransfersChunk(SolscanClient.kt:84)
                                                                                                    	at io.horizontalsystems.solanakit.transactions.SolscanClient.solTransfers(SolscanClient.kt:33)
                                                                                                    	at io.horizontalsystems.solanakit.transactions.TransactionSyncer.sync(TransactionSyncer.kt:142)
                                                                                                    	at io.horizontalsystems.solanakit.transactions.TransactionSyncer$sync$1.invokeSuspend(Unknown Source:14)
                                                                                                    	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(ContinuationImpl.kt:33)
                                                                                                    	at kotlinx.coroutines.DispatchedTask.run(DispatchedTask.kt:100)
                                                                                                    	at kotlinx.coroutines.internal.LimitedDispatcher$Worker.run(LimitedDispatcher.kt:124)
                                                                                                    	at kotlinx.coroutines.scheduling.TaskImpl.run(Tasks.kt:89)
                                                                                                    	at kotlinx.coroutines.scheduling.CoroutineScheduler.runSafely(CoroutineScheduler.kt:586)
                                                                                                    	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.executeTask(CoroutineScheduler.kt:820)
                                                                                                    	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(CoroutineScheduler.kt:717)
                                                                                                    	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(CoroutineScheduler.kt:704)
2026-01-31 17:24:07.318 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  W  [Syncer] Step 3: Solscan SOL transfers failed (continuing without it): org.json.JSONException: End of input at character 0 of 
2026-01-31 17:24:07.318 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Step 4: Fetching SPL transfers from Solscan...
2026-01-31 17:24:07.321 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [SolscanClient] Fetching SPL transfers: page=0, limit=50
2026-01-31 17:24:07.663 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [SolscanClient] SPL response code: 404, body: 
2026-01-31 17:24:07.665 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  E  [SolscanClient] SPL parsing error: End of input at character 0 of  (Ask Gemini)
                                                                                                    org.json.JSONException: End of input at character 0 of 
                                                                                                    	at org.json.JSONTokener.syntaxError(JSONTokener.java:460)
                                                                                                    	at org.json.JSONTokener.nextValue(JSONTokener.java:101)
                                                                                                    	at org.json.JSONObject.<init>(JSONObject.java:168)
                                                                                                    	at org.json.JSONObject.<init>(JSONObject.java:185)
                                                                                                    	at io.horizontalsystems.solanakit.transactions.SolscanClient.splTransfersChunk(SolscanClient.kt:136)
                                                                                                    	at io.horizontalsystems.solanakit.transactions.SolscanClient.splTransfers(SolscanClient.kt:55)
                                                                                                    	at io.horizontalsystems.solanakit.transactions.TransactionSyncer.sync(TransactionSyncer.kt:154)
                                                                                                    	at io.horizontalsystems.solanakit.transactions.TransactionSyncer$sync$1.invokeSuspend(Unknown Source:14)
                                                                                                    	at kotlin.coroutines.jvm.internal.BaseContinuationImpl.resumeWith(ContinuationImpl.kt:33)
                                                                                                    	at kotlinx.coroutines.DispatchedTask.run(DispatchedTask.kt:100)
                                                                                                    	at kotlinx.coroutines.internal.LimitedDispatcher$Worker.run(LimitedDispatcher.kt:124)
                                                                                                    	at kotlinx.coroutines.scheduling.TaskImpl.run(Tasks.kt:89)
                                                                                                    	at kotlinx.coroutines.scheduling.CoroutineScheduler.runSafely(CoroutineScheduler.kt:586)
                                                                                                    	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.executeTask(CoroutineScheduler.kt:820)
                                                                                                    	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.runWorker(CoroutineScheduler.kt:717)
                                                                                                    	at kotlinx.coroutines.scheduling.CoroutineScheduler$Worker.run(CoroutineScheduler.kt:704)
2026-01-31 17:24:07.665 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  W  [Syncer] Step 4: Solscan SPL transfers failed (continuing without it): org.json.JSONException: End of input at character 0 of 
2026-01-31 17:24:07.665 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Total Solscan txs: 0
2026-01-31 17:24:07.665 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Step 5: Getting mint accounts...
2026-01-31 17:24:07.665 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Found 0 unique mint addresses
2026-01-31 17:24:07.665 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Step 5: Got 0 mint accounts
2026-01-31 17:24:07.665 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Step 6: Building token accounts...
2026-01-31 17:24:07.665 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Step 6: Built 0 token accounts
2026-01-31 17:24:07.665 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Step 7: Merging transactions...
2026-01-31 17:24:07.665 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Merge] Starting merge: 5 RPC signatures, 0 Solscan txs
2026-01-31 17:24:07.666 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Merge] MintAccounts available: 
2026-01-31 17:24:07.666 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Merge] Grouped into 0 unique tx hashes
2026-01-31 17:24:07.666 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Merge] Finished: 5 total transactions
2026-01-31 17:24:07.666 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Step 7: Merged 5 transactions
2026-01-31 17:24:07.666 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Step 7.5: Enhancing 5 transactions via RPC...
2026-01-31 17:24:07.672 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] User has 8 token accounts in storage
2026-01-31 17:24:07.673 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Fetching details for tx: 3HpqsVNDJ1fkkn29twp3Cru2rsBizcL9K96pZRLCuHnu1RPXJHTNgGXWJ5vkEJ47viTrxyTYDhJSzRgkKpRn3Xc1
2026-01-31 17:24:07.958 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Total accountKeys: 25 (base: 9, writable: 11, readonly: 5)
2026-01-31 17:24:07.959 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (pre): mint=So11111111111111111111111111111111111111112, uiAmount=5.316558667, rawAmount=5316558667
2026-01-31 17:24:07.959 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (pre): mint=Hefh4Yv3cUGstf7wvEFPuKY7zAEhPxAvgZaoQnytW8md, uiAmount=3.053679224729023E8, rawAmount=305367922472902286
2026-01-31 17:24:07.959 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (pre): mint=FZN7QZ8ZUUAxMPfxYEYkH3cXUASzH8EqA6B4tyCL8f1j, uiAmount=218.75607109, rawAmount=218756071090
2026-01-31 17:24:07.960 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (pre): mint=BuXNnC8nfggPssdQhtLAVFu5dQ8BLCZit5QHzvLnhrSQ, uiAmount=3.053679224729023E8, rawAmount=305367922472902286
2026-01-31 17:24:07.960 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (pre): mint=So11111111111111111111111111111111111111112, uiAmount=262.360529119, rawAmount=262360529119
2026-01-31 17:24:07.960 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (pre): mint=So11111111111111111111111111111111111111112, uiAmount=55394.640997937, rawAmount=55394640997937
2026-01-31 17:24:07.960 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (post): mint=Hefh4Yv3cUGstf7wvEFPuKY7zAEhPxAvgZaoQnytW8md, uiAmount=12294.901772214, rawAmount=12294901772214
2026-01-31 17:24:07.960 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (post): mint=So11111111111111111111111111111111111111112, uiAmount=5.316568667, rawAmount=5316568667
2026-01-31 17:24:07.960 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (post): mint=Hefh4Yv3cUGstf7wvEFPuKY7zAEhPxAvgZaoQnytW8md, uiAmount=3.0535562757113004E8, rawAmount=305355627571130072
2026-01-31 17:24:07.961 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (post): mint=FZN7QZ8ZUUAxMPfxYEYkH3cXUASzH8EqA6B4tyCL8f1j, uiAmount=218.765022934, rawAmount=218765022934
2026-01-31 17:24:07.961 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (post): mint=BuXNnC8nfggPssdQhtLAVFu5dQ8BLCZit5QHzvLnhrSQ, uiAmount=3.0535562757113004E8, rawAmount=305355627571130072
2026-01-31 17:24:07.961 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (post): mint=So11111111111111111111111111111111111111112, uiAmount=262.360569079, rawAmount=262360569079
2026-01-31 17:24:07.961 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (post): mint=So11111111111111111111111111111111111111112, uiAmount=55394.650947977, rawAmount=55394650947977
2026-01-31 17:24:08.194 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  W  [Enhance] Failed to fetch 1 mint accounts (rentEpoch overflow?): Expected a long but was 18446744073709551615 at path $.result.value[0].rentEpoch
2026-01-31 17:24:08.195 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Created fallback MintAccount for Hefh4Yv3cUGstf7wvEFPuKY7zAEhPxAvgZaoQnytW8md (decimals=9)
2026-01-31 17:24:08.196 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Final TokenTransfer: mint=Hefh4Yv3cUGstf7wvEFPuKY7zAEhPxAvgZaoQnytW8md, symbol=null, uiAmount=12294.901772213999720406718552112579345703125, decimals=9
2026-01-31 17:24:08.196 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Successfully enhanced tx: 3HpqsVNDJ1fkkn29twp3Cru2rsBizcL9K96pZRLCuHnu1RPXJHTNgGXWJ5vkEJ47viTrxyTYDhJSzRgkKpRn3Xc1. SOL diff: 0.012050427, Tokens: 1
2026-01-31 17:24:08.196 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Fetching details for tx: 3S6HsNHwvkbf1syBvMFmEkXRePgnuGGbkvfdQPkZFinm8N5rURi52z4THxqnDUpdMy14u4T9hydUC2fDTqk2B8RV
2026-01-31 17:24:08.350 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Total accountKeys: 29 (base: 7, writable: 10, readonly: 12)
2026-01-31 17:24:08.351 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (pre): mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, uiAmount=1.297006, rawAmount=1297006
2026-01-31 17:24:08.351 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (pre): mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, uiAmount=6.708715, rawAmount=6708715
2026-01-31 17:24:08.351 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (pre): mint=So11111111111111111111111111111111111111112, uiAmount=10.812686435, rawAmount=10812686435
2026-01-31 17:24:08.351 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (pre): mint=EPjFWdd5AufqSSqeM2qN1xzybapC8G4wEGGkZwyTDt1v, uiAmount=580.78303, rawAmount=580783030
2026-01-31 17:24:08.351 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (pre): mint=EPjFWdd5AufqSSqeM2qN1xzybapC8G4wEGGkZwyTDt1v, uiAmount=398427.35005, rawAmount=398427350050
2026-01-31 17:24:08.351 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (pre): mint=So11111111111111111111111111111111111111112, uiAmount=2153.397645752, rawAmount=2153397645752
2026-01-31 17:24:08.352 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (pre): mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, uiAmount=10287.939088, rawAmount=10287939088
2026-01-31 17:24:08.352 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (pre): mint=EPjFWdd5AufqSSqeM2qN1xzybapC8G4wEGGkZwyTDt1v, uiAmount=47346.038865, rawAmount=47346038865
2026-01-31 17:24:08.352 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (post): mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, uiAmount=6.0E-6, rawAmount=6
2026-01-31 17:24:08.352 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (post): mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, uiAmount=6.708715, rawAmount=6708715
2026-01-31 17:24:08.352 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (post): mint=So11111111111111111111111111111111111111112, uiAmount=10.812736863, rawAmount=10812736863
2026-01-31 17:24:08.352 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (post): mint=EPjFWdd5AufqSSqeM2qN1xzybapC8G4wEGGkZwyTDt1v, uiAmount=580.78303, rawAmount=580783030
2026-01-31 17:24:08.353 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (post): mint=EPjFWdd5AufqSSqeM2qN1xzybapC8G4wEGGkZwyTDt1v, uiAmount=398433.725545, rawAmount=398433725545
2026-01-31 17:24:08.353 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (post): mint=So11111111111111111111111111111111111111112, uiAmount=2153.347217745, rawAmount=2153347217745
2026-01-31 17:24:08.353 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (post): mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, uiAmount=10289.236088, rawAmount=10289236088
2026-01-31 17:24:08.353 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (post): mint=EPjFWdd5AufqSSqeM2qN1xzybapC8G4wEGGkZwyTDt1v, uiAmount=47339.66337, rawAmount=47339663370
2026-01-31 17:24:08.589 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  W  [Enhance] Failed to fetch 1 mint accounts (rentEpoch overflow?): Expected a long but was 18446744073709551615 at path $.result.value[0].rentEpoch
2026-01-31 17:24:08.589 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Created fallback MintAccount for 6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN (decimals=6)
2026-01-31 17:24:08.590 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Final TokenTransfer: mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, symbol=null, uiAmount=-1.29700000000000010325591835551317654307013071957044303417205810546875, decimals=6
2026-01-31 17:24:08.590 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Successfully enhanced tx: 3S6HsNHwvkbf1syBvMFmEkXRePgnuGGbkvfdQPkZFinm8N5rURi52z4THxqnDUpdMy14u4T9hydUC2fDTqk2B8RV. SOL diff: 0.050371438, Tokens: 1
2026-01-31 17:24:08.590 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Fetching details for tx: 4iRY7xhTKaDqXXRb2EG2CTic2rFFLUz8GtKdpRL1EHdHMoRE9wi5yMAk51u5Y9HcQUubxCcNu85HxwNVmzWXyAD8
2026-01-31 17:24:08.738 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Total accountKeys: 6 (base: 6, writable: 0, readonly: 0)
2026-01-31 17:24:08.739 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (pre): mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, uiAmount=0.0, rawAmount=0
2026-01-31 17:24:08.739 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (pre): mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, uiAmount=1.297006, rawAmount=1297006
2026-01-31 17:24:08.739 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (post): mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, uiAmount=1.297006, rawAmount=1297006
2026-01-31 17:24:08.739 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (post): mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, uiAmount=0.0, rawAmount=0
2026-01-31 17:24:08.740 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Final TokenTransfer: mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, symbol=null, uiAmount=1.297006000000000103256070360657759010791778564453125, decimals=6
2026-01-31 17:24:08.740 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Successfully enhanced tx: 4iRY7xhTKaDqXXRb2EG2CTic2rFFLUz8GtKdpRL1EHdHMoRE9wi5yMAk51u5Y9HcQUubxCcNu85HxwNVmzWXyAD8. SOL diff: null, Tokens: 1
2026-01-31 17:24:08.740 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Fetching details for tx: 58UHGihsqxDYVeU9LPAFsTESrYpBL7vHCuqDKdTn34Npz2GQyz3ejmChf3UWzYo4Gvw7pVYqWXUkVR78DsitU9sE
2026-01-31 17:24:08.890 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Total accountKeys: 10 (base: 10, writable: 0, readonly: 0)
2026-01-31 17:24:08.890 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (pre): mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, uiAmount=1.297006, rawAmount=1297006
2026-01-31 17:24:08.891 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (post): mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, uiAmount=0.0, rawAmount=0
2026-01-31 17:24:08.891 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (post): mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, uiAmount=1.297006, rawAmount=1297006
2026-01-31 17:24:08.891 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Final TokenTransfer: mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, symbol=null, uiAmount=-1.297006000000000103256070360657759010791778564453125, decimals=6
2026-01-31 17:24:08.892 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Successfully enhanced tx: 58UHGihsqxDYVeU9LPAFsTESrYpBL7vHCuqDKdTn34Npz2GQyz3ejmChf3UWzYo4Gvw7pVYqWXUkVR78DsitU9sE. SOL diff: 0.002194280, Tokens: 1
2026-01-31 17:24:08.892 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Fetching details for tx: 5NtvMz2t7EKDzkEXwC8m9Wdpqtj2UmerayTUxYHQUhEefdWqRuTeqhrqMYUgAt4insYeD1uWUupukmKmXzviLMne
2026-01-31 17:24:09.053 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Total accountKeys: 29 (base: 11, writable: 8, readonly: 10)
2026-01-31 17:24:09.053 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (pre): mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, uiAmount=5.458199, rawAmount=5458199
2026-01-31 17:24:09.053 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (pre): mint=So11111111111111111111111111111111111111112, uiAmount=0.630499798, rawAmount=630499798
2026-01-31 17:24:09.054 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (pre): mint=EPjFWdd5AufqSSqeM2qN1xzybapC8G4wEGGkZwyTDt1v, uiAmount=23.022387, rawAmount=23022387
2026-01-31 17:24:09.054 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (pre): mint=So11111111111111111111111111111111111111112, uiAmount=8017.930010198, rawAmount=8017930010198
2026-01-31 17:24:09.054 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (pre): mint=EPjFWdd5AufqSSqeM2qN1xzybapC8G4wEGGkZwyTDt1v, uiAmount=1260488.257072, rawAmount=1260488257072
2026-01-31 17:24:09.054 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (pre): mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, uiAmount=25982.443348, rawAmount=25982443348
2026-01-31 17:24:09.054 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (pre): mint=EPjFWdd5AufqSSqeM2qN1xzybapC8G4wEGGkZwyTDt1v, uiAmount=156845.415463, rawAmount=156845415463
2026-01-31 17:24:09.054 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (post): mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, uiAmount=1.297006, rawAmount=1297006
2026-01-31 17:24:09.055 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (post): mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, uiAmount=5.458199, rawAmount=5458199
2026-01-31 17:24:09.055 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (post): mint=So11111111111111111111111111111111111111112, uiAmount=0.630549798, rawAmount=630549798
2026-01-31 17:24:09.055 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (post): mint=EPjFWdd5AufqSSqeM2qN1xzybapC8G4wEGGkZwyTDt1v, uiAmount=23.022387, rawAmount=23022387
2026-01-31 17:24:09.055 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (post): mint=So11111111111111111111111111111111111111112, uiAmount=8017.979960198, rawAmount=8017979960198
2026-01-31 17:24:09.055 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (post): mint=EPjFWdd5AufqSSqeM2qN1xzybapC8G4wEGGkZwyTDt1v, uiAmount=1260481.915446, rawAmount=1260481915446
2026-01-31 17:24:09.055 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (post): mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, uiAmount=25981.146342, rawAmount=25981146342
2026-01-31 17:24:09.055 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Token balance (post): mint=EPjFWdd5AufqSSqeM2qN1xzybapC8G4wEGGkZwyTDt1v, uiAmount=156851.757089, rawAmount=156851757089
2026-01-31 17:24:09.055 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Final TokenTransfer: mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, symbol=null, uiAmount=1.297006000000000103256070360657759010791778564453125, decimals=6
2026-01-31 17:24:09.056 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Enhance] Successfully enhanced tx: 5NtvMz2t7EKDzkEXwC8m9Wdpqtj2UmerayTUxYHQUhEefdWqRuTeqhrqMYUgAt4insYeD1uWUupukmKmXzviLMne. SOL diff: 0.052125705, Tokens: 1
2026-01-31 17:24:09.056 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Step 7.5: Enhancement completed
2026-01-31 17:24:09.056 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] FinalTx[0]: hash=3HpqsVNDJ1fkkn29twp3Cru2rsBizcL9K96pZRLCuHnu1RPXJHTNgGXWJ5vkEJ47viTrxyTYDhJSzRgkKpRn3Xc1, from=mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2, to=HZeLxbZ9uHtSpwZC3LBr4Nubd14iHwz7bRSghRZf5VCG, amount=0.012050427, fee=0.000011147, tokenTransfers=1
2026-01-31 17:24:09.056 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] FinalTx[1]: hash=3S6HsNHwvkbf1syBvMFmEkXRePgnuGGbkvfdQPkZFinm8N5rURi52z4THxqnDUpdMy14u4T9hydUC2fDTqk2B8RV, from=mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2, to=mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2, amount=0.050371438, fee=0.000006141, tokenTransfers=1
2026-01-31 17:24:09.056 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] FinalTx[2]: hash=4iRY7xhTKaDqXXRb2EG2CTic2rFFLUz8GtKdpRL1EHdHMoRE9wi5yMAk51u5Y9HcQUubxCcNu85HxwNVmzWXyAD8, from=null, to=null, amount=null, fee=0.000008203, tokenTransfers=1
2026-01-31 17:24:09.056 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] FinalTx[3]: hash=58UHGihsqxDYVeU9LPAFsTESrYpBL7vHCuqDKdTn34Npz2GQyz3ejmChf3UWzYo4Gvw7pVYqWXUkVR78DsitU9sE, from=mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2, to=Da9aFtgWewYAzQiEN5N7iEJhm6a2jQzr3Zo5yNNafBNW, amount=0.002194280, fee=0.000155000, tokenTransfers=1
2026-01-31 17:24:09.056 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] FinalTx[4]: hash=5NtvMz2t7EKDzkEXwC8m9Wdpqtj2UmerayTUxYHQUhEefdWqRuTeqhrqMYUgAt4insYeD1uWUupukmKmXzviLMne, from=mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2, to=5pVN5XZB8cYBjNLFrsBCPWkCQBan5K5Mq2dWGzwPgGJV, amount=0.052125705, fee=0.000086425, tokenTransfers=1
2026-01-31 17:24:09.056 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Step 8: Handling transactions...
2026-01-31 17:24:09.056 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Manager] handle() called with 5 transactions, 0 token accounts
2026-01-31 17:24:09.057 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Manager] Processing 5 synced transactions...
2026-01-31 17:24:09.058 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Manager] Found 0 existing transactions in storage
2026-01-31 17:24:09.058 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Manager] Adding 5 transactions to storage...
2026-01-31 17:24:09.065 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Manager] Emitting 5 transactions to flow
2026-01-31 17:24:09.065 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === Converting transaction: 3HpqsVNDJ1fkkn29twp3Cru2rsBizcL9K96pZRLCuHnu1RPXJHTNgGXWJ5vkEJ47viTrxyTYDhJSzRgkKpRn3Xc1 ===
2026-01-31 17:24:09.065 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    timestamp: 1769571844, pending: false, error: null
2026-01-31 17:24:09.065 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    SOL amount: 0.012050427, from: mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2, to: HZeLxbZ9uHtSpwZC3LBr4Nubd14iHwz7bRSghRZf5VCG
2026-01-31 17:24:09.065 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    tokenTransfers count: 1
2026-01-31 17:24:09.065 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Added SOL outgoing transfer: 0.012050427
2026-01-31 17:24:09.065 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    TokenTransfer[0]: mint=Hefh4Yv3cUGstf7wvEFPuKY7zAEhPxAvgZaoQnytW8md, incoming=true
2026-01-31 17:24:09.065 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      amount (should be UI unit): 12294.901772213999720406718552112579345703125 decimals=9
2026-01-31 17:24:09.065 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      MintAccount: name=null, symbol=null, decimals=9, isNft=false
2026-01-31 17:24:09.070 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      coinManager.getToken result: AIXBC
2026-01-31 17:24:09.070 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      [CoinValue] token=AIXBC, tokenDecimals=9, displayAmount=12294.901772213999720406718552112579345703125
2026-01-31 17:24:09.070 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      Added to incomingTransfers
2026-01-31 17:24:09.070 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Final: incomingTransfers=1, outgoingTransfers=1
2026-01-31 17:24:09.071 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Primary transfers: incoming=1 (12294.901772213999720406718552112579345703125), outgoing=1 (0.012050427)
2026-01-31 17:24:09.071 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Result: SolanaUnknownTransactionRecord (swap or complex tx)
2026-01-31 17:24:09.071 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === End converting 3HpqsVNDJ1fkkn29twp3Cru2rsBizcL9K96pZRLCuHnu1RPXJHTNgGXWJ5vkEJ47viTrxyTYDhJSzRgkKpRn3Xc1 ===
2026-01-31 17:24:09.071 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === Converting transaction: 3HpqsVNDJ1fkkn29twp3Cru2rsBizcL9K96pZRLCuHnu1RPXJHTNgGXWJ5vkEJ47viTrxyTYDhJSzRgkKpRn3Xc1 ===
2026-01-31 17:24:09.071 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    timestamp: 1769571844, pending: false, error: null
2026-01-31 17:24:09.071 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    SOL amount: 0.012050427, from: mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2, to: HZeLxbZ9uHtSpwZC3LBr4Nubd14iHwz7bRSghRZf5VCG
2026-01-31 17:24:09.071 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    tokenTransfers count: 1
2026-01-31 17:24:09.071 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Added SOL outgoing transfer: 0.012050427
2026-01-31 17:24:09.071 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    TokenTransfer[0]: mint=Hefh4Yv3cUGstf7wvEFPuKY7zAEhPxAvgZaoQnytW8md, incoming=true
2026-01-31 17:24:09.071 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      amount (should be UI unit): 12294.901772213999720406718552112579345703125 decimals=9
2026-01-31 17:24:09.071 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      MintAccount: name=null, symbol=null, decimals=9, isNft=false
2026-01-31 17:24:09.075 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      coinManager.getToken result: AIXBC
2026-01-31 17:24:09.075 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      [CoinValue] token=AIXBC, tokenDecimals=9, displayAmount=12294.901772213999720406718552112579345703125
2026-01-31 17:24:09.075 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      Added to incomingTransfers
2026-01-31 17:24:09.075 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Final: incomingTransfers=1, outgoingTransfers=1
2026-01-31 17:24:09.075 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Primary transfers: incoming=1 (12294.901772213999720406718552112579345703125), outgoing=1 (0.012050427)
2026-01-31 17:24:09.075 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Result: SolanaUnknownTransactionRecord (swap or complex tx)
2026-01-31 17:24:09.075 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === End converting 3HpqsVNDJ1fkkn29twp3Cru2rsBizcL9K96pZRLCuHnu1RPXJHTNgGXWJ5vkEJ47viTrxyTYDhJSzRgkKpRn3Xc1 ===
2026-01-31 17:24:09.075 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === Converting transaction: 3S6HsNHwvkbf1syBvMFmEkXRePgnuGGbkvfdQPkZFinm8N5rURi52z4THxqnDUpdMy14u4T9hydUC2fDTqk2B8RV ===
2026-01-31 17:24:09.075 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    timestamp: 1769326681, pending: false, error: null
2026-01-31 17:24:09.075 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    SOL amount: 0.050371438, from: mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2, to: mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2
2026-01-31 17:24:09.075 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    tokenTransfers count: 1
2026-01-31 17:24:09.076 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Added SOL incoming transfer (swap result): 0.050371438
2026-01-31 17:24:09.076 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    TokenTransfer[0]: mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, incoming=false
2026-01-31 17:24:09.076 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      amount (should be UI unit): 1.29700000000000010325591835551317654307013071957044303417205810546875 decimals=6
2026-01-31 17:24:09.076 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      MintAccount: name=null, symbol=null, decimals=6, isNft=false
2026-01-31 17:24:09.079 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      coinManager.getToken result: TRUMP
2026-01-31 17:24:09.079 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      [CoinValue] token=TRUMP, tokenDecimals=6, displayAmount=-1.29700000000000010325591835551317654307013071957044303417205810546875
2026-01-31 17:24:09.079 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      Added to outgoingTransfers
2026-01-31 17:24:09.079 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Final: incomingTransfers=1, outgoingTransfers=1
2026-01-31 17:24:09.080 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Primary transfers: incoming=1 (0.050371438), outgoing=1 (1.29700000000000010325591835551317654307013071957044303417205810546875)
2026-01-31 17:24:09.080 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Result: SolanaUnknownTransactionRecord (swap or complex tx)
2026-01-31 17:24:09.080 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === End converting 3S6HsNHwvkbf1syBvMFmEkXRePgnuGGbkvfdQPkZFinm8N5rURi52z4THxqnDUpdMy14u4T9hydUC2fDTqk2B8RV ===
2026-01-31 17:24:09.080 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === Converting transaction: 4iRY7xhTKaDqXXRb2EG2CTic2rFFLUz8GtKdpRL1EHdHMoRE9wi5yMAk51u5Y9HcQUubxCcNu85HxwNVmzWXyAD8 ===
2026-01-31 17:24:09.080 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    timestamp: 1769309864, pending: false, error: null
2026-01-31 17:24:09.080 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    SOL amount: null, from: null, to: null
2026-01-31 17:24:09.080 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    tokenTransfers count: 1
2026-01-31 17:24:09.080 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    TokenTransfer[0]: mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, incoming=true
2026-01-31 17:24:09.080 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      amount (should be UI unit): 1.297006000000000103256070360657759010791778564453125 decimals=6
2026-01-31 17:24:09.080 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      MintAccount: name=null, symbol=null, decimals=6, isNft=false
2026-01-31 17:24:09.083 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      coinManager.getToken result: TRUMP
2026-01-31 17:24:09.083 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      [CoinValue] token=TRUMP, tokenDecimals=6, displayAmount=1.297006000000000103256070360657759010791778564453125
2026-01-31 17:24:09.083 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      Added to incomingTransfers
2026-01-31 17:24:09.083 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Final: incomingTransfers=1, outgoingTransfers=0
2026-01-31 17:24:09.083 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Primary transfers: incoming=1 (1.297006000000000103256070360657759010791778564453125), outgoing=0 (null)
2026-01-31 17:24:09.083 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Result: SolanaIncomingTransactionRecord
2026-01-31 17:24:09.083 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === End converting 4iRY7xhTKaDqXXRb2EG2CTic2rFFLUz8GtKdpRL1EHdHMoRE9wi5yMAk51u5Y9HcQUubxCcNu85HxwNVmzWXyAD8 ===
2026-01-31 17:24:09.083 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === Converting transaction: 58UHGihsqxDYVeU9LPAFsTESrYpBL7vHCuqDKdTn34Npz2GQyz3ejmChf3UWzYo4Gvw7pVYqWXUkVR78DsitU9sE ===
2026-01-31 17:24:09.083 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    timestamp: 1769271561, pending: false, error: null
2026-01-31 17:24:09.083 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    SOL amount: 0.002194280, from: mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2, to: Da9aFtgWewYAzQiEN5N7iEJhm6a2jQzr3Zo5yNNafBNW
2026-01-31 17:24:09.083 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    tokenTransfers count: 1
2026-01-31 17:24:09.083 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Added SOL outgoing transfer: 0.002194280
2026-01-31 17:24:09.083 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    TokenTransfer[0]: mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, incoming=false
2026-01-31 17:24:09.083 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      amount (should be UI unit): 1.297006000000000103256070360657759010791778564453125 decimals=6
2026-01-31 17:24:09.083 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      MintAccount: name=null, symbol=null, decimals=6, isNft=false
2026-01-31 17:24:09.086 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      coinManager.getToken result: TRUMP
2026-01-31 17:24:09.086 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      [CoinValue] token=TRUMP, tokenDecimals=6, displayAmount=-1.297006000000000103256070360657759010791778564453125
2026-01-31 17:24:09.086 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      Added to outgoingTransfers
2026-01-31 17:24:09.086 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Final: incomingTransfers=0, outgoingTransfers=2
2026-01-31 17:24:09.086 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Primary transfers: incoming=0 (null), outgoing=1 (1.297006000000000103256070360657759010791778564453125)
2026-01-31 17:24:09.086 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Result: SolanaOutgoingTransactionRecord
2026-01-31 17:24:09.086 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === End converting 58UHGihsqxDYVeU9LPAFsTESrYpBL7vHCuqDKdTn34Npz2GQyz3ejmChf3UWzYo4Gvw7pVYqWXUkVR78DsitU9sE ===
2026-01-31 17:24:09.086 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === Converting transaction: 5NtvMz2t7EKDzkEXwC8m9Wdpqtj2UmerayTUxYHQUhEefdWqRuTeqhrqMYUgAt4insYeD1uWUupukmKmXzviLMne ===
2026-01-31 17:24:09.086 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    timestamp: 1769247030, pending: false, error: null
2026-01-31 17:24:09.086 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    SOL amount: 0.052125705, from: mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2, to: 5pVN5XZB8cYBjNLFrsBCPWkCQBan5K5Mq2dWGzwPgGJV
2026-01-31 17:24:09.086 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    tokenTransfers count: 1
2026-01-31 17:24:09.086 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Added SOL outgoing transfer: 0.052125705
2026-01-31 17:24:09.086 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    TokenTransfer[0]: mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, incoming=true
2026-01-31 17:24:09.087 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      amount (should be UI unit): 1.297006000000000103256070360657759010791778564453125 decimals=6
2026-01-31 17:24:09.087 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      MintAccount: name=null, symbol=null, decimals=6, isNft=false
2026-01-31 17:24:09.089 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      coinManager.getToken result: TRUMP
2026-01-31 17:24:09.089 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      [CoinValue] token=TRUMP, tokenDecimals=6, displayAmount=1.297006000000000103256070360657759010791778564453125
2026-01-31 17:24:09.089 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      Added to incomingTransfers
2026-01-31 17:24:09.089 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Final: incomingTransfers=1, outgoingTransfers=1
2026-01-31 17:24:09.089 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Primary transfers: incoming=1 (1.297006000000000103256070360657759010791778564453125), outgoing=1 (0.052125705)
2026-01-31 17:24:09.089 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Result: SolanaUnknownTransactionRecord (swap or complex tx)
2026-01-31 17:24:09.089 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === End converting 5NtvMz2t7EKDzkEXwC8m9Wdpqtj2UmerayTUxYHQUhEefdWqRuTeqhrqMYUgAt4insYeD1uWUupukmKmXzviLMne ===
2026-01-31 17:24:09.090 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === Converting transaction: 3HpqsVNDJ1fkkn29twp3Cru2rsBizcL9K96pZRLCuHnu1RPXJHTNgGXWJ5vkEJ47viTrxyTYDhJSzRgkKpRn3Xc1 ===
2026-01-31 17:24:09.090 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    timestamp: 1769571844, pending: false, error: null
2026-01-31 17:24:09.090 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    SOL amount: 0.012050427, from: mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2, to: HZeLxbZ9uHtSpwZC3LBr4Nubd14iHwz7bRSghRZf5VCG
2026-01-31 17:24:09.090 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    tokenTransfers count: 1
2026-01-31 17:24:09.090 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Added SOL outgoing transfer: 0.012050427
2026-01-31 17:24:09.090 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    TokenTransfer[0]: mint=Hefh4Yv3cUGstf7wvEFPuKY7zAEhPxAvgZaoQnytW8md, incoming=true
2026-01-31 17:24:09.090 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      amount (should be UI unit): 12294.901772213999720406718552112579345703125 decimals=9
2026-01-31 17:24:09.090 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      MintAccount: name=null, symbol=null, decimals=9, isNft=false
2026-01-31 17:24:09.094 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      coinManager.getToken result: AIXBC
2026-01-31 17:24:09.094 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      [CoinValue] token=AIXBC, tokenDecimals=9, displayAmount=12294.901772213999720406718552112579345703125
2026-01-31 17:24:09.094 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      Added to incomingTransfers
2026-01-31 17:24:09.094 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Final: incomingTransfers=1, outgoingTransfers=1
2026-01-31 17:24:09.094 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Primary transfers: incoming=1 (12294.901772213999720406718552112579345703125), outgoing=1 (0.012050427)
2026-01-31 17:24:09.094 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Result: SolanaUnknownTransactionRecord (swap or complex tx)
2026-01-31 17:24:09.094 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === End converting 3HpqsVNDJ1fkkn29twp3Cru2rsBizcL9K96pZRLCuHnu1RPXJHTNgGXWJ5vkEJ47viTrxyTYDhJSzRgkKpRn3Xc1 ===
2026-01-31 17:24:09.094 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === Converting transaction: 3S6HsNHwvkbf1syBvMFmEkXRePgnuGGbkvfdQPkZFinm8N5rURi52z4THxqnDUpdMy14u4T9hydUC2fDTqk2B8RV ===
2026-01-31 17:24:09.094 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    timestamp: 1769326681, pending: false, error: null
2026-01-31 17:24:09.094 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    SOL amount: 0.050371438, from: mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2, to: mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2
2026-01-31 17:24:09.094 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    tokenTransfers count: 1
2026-01-31 17:24:09.094 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Added SOL incoming transfer (swap result): 0.050371438
2026-01-31 17:24:09.094 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    TokenTransfer[0]: mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, incoming=false
2026-01-31 17:24:09.094 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      amount (should be UI unit): 1.29700000000000010325591835551317654307013071957044303417205810546875 decimals=6
2026-01-31 17:24:09.094 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      MintAccount: name=null, symbol=null, decimals=6, isNft=false
2026-01-31 17:24:09.097 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      coinManager.getToken result: TRUMP
2026-01-31 17:24:09.097 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      [CoinValue] token=TRUMP, tokenDecimals=6, displayAmount=-1.29700000000000010325591835551317654307013071957044303417205810546875
2026-01-31 17:24:09.097 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      Added to outgoingTransfers
2026-01-31 17:24:09.097 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Final: incomingTransfers=1, outgoingTransfers=1
2026-01-31 17:24:09.097 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Primary transfers: incoming=1 (0.050371438), outgoing=1 (1.29700000000000010325591835551317654307013071957044303417205810546875)
2026-01-31 17:24:09.097 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Result: SolanaUnknownTransactionRecord (swap or complex tx)
2026-01-31 17:24:09.097 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === End converting 3S6HsNHwvkbf1syBvMFmEkXRePgnuGGbkvfdQPkZFinm8N5rURi52z4THxqnDUpdMy14u4T9hydUC2fDTqk2B8RV ===
2026-01-31 17:24:09.097 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === Converting transaction: 58UHGihsqxDYVeU9LPAFsTESrYpBL7vHCuqDKdTn34Npz2GQyz3ejmChf3UWzYo4Gvw7pVYqWXUkVR78DsitU9sE ===
2026-01-31 17:24:09.097 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    timestamp: 1769271561, pending: false, error: null
2026-01-31 17:24:09.097 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    SOL amount: 0.002194280, from: mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2, to: Da9aFtgWewYAzQiEN5N7iEJhm6a2jQzr3Zo5yNNafBNW
2026-01-31 17:24:09.097 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    tokenTransfers count: 1
2026-01-31 17:24:09.097 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Added SOL outgoing transfer: 0.002194280
2026-01-31 17:24:09.097 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    TokenTransfer[0]: mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, incoming=false
2026-01-31 17:24:09.098 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      amount (should be UI unit): 1.297006000000000103256070360657759010791778564453125 decimals=6
2026-01-31 17:24:09.098 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      MintAccount: name=null, symbol=null, decimals=6, isNft=false
2026-01-31 17:24:09.098 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === Converting transaction: ij8kyXgKJE4LJmA3ZyhgdEBMBsuqopT66hzTYEvrjX8btYDK6UeVngL1SNqXepvZKGmQ68X7b4BhS4wvF5NmkKq ===
2026-01-31 17:24:09.098 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    timestamp: 1769728697, pending: false, error: null
2026-01-31 17:24:09.098 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    SOL amount: null, from: null, to: null
2026-01-31 17:24:09.098 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    tokenTransfers count: 1
2026-01-31 17:24:09.098 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    TokenTransfer[0]: mint=4MPGEXpxmi51CC1y57uP6rJ3SKUPvtca8m3tzLgQcBLV, incoming=false
2026-01-31 17:24:09.098 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      amount (should be UI unit): 926569833331 decimals=9
2026-01-31 17:24:09.098 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      MintAccount: name=null, symbol=null, decimals=9, isNft=false
2026-01-31 17:24:09.103 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      coinManager.getToken result: DEPLAY
2026-01-31 17:24:09.103 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      [CoinValue] token=DEPLAY, tokenDecimals=9, displayAmount=-926569833331
2026-01-31 17:24:09.103 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      Added to outgoingTransfers
2026-01-31 17:24:09.103 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Final: incomingTransfers=0, outgoingTransfers=1
2026-01-31 17:24:09.103 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Primary transfers: incoming=0 (null), outgoing=1 (926569833331)
2026-01-31 17:24:09.103 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Result: SolanaOutgoingTransactionRecord
2026-01-31 17:24:09.103 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === End converting ij8kyXgKJE4LJmA3ZyhgdEBMBsuqopT66hzTYEvrjX8btYDK6UeVngL1SNqXepvZKGmQ68X7b4BhS4wvF5NmkKq ===
2026-01-31 17:24:09.103 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === Converting transaction: 3DESkcKaWaPAaVkAg4Jy4nxzEn2qeBKTCaXPbujda7VqcSMYpc5pRwG6gm9rfvVrzgL2NagpPFZ4SLgXHmHrApNw ===
2026-01-31 17:24:09.103 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    timestamp: 1769728476, pending: false, error: null
2026-01-31 17:24:09.103 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    SOL amount: 0.002037589, from: mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2, to: 997BKjm4Xh4MZeRemAaZUjehvGLZroycFi3GeEt5M7K
2026-01-31 17:24:09.103 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    tokenTransfers count: 1
2026-01-31 17:24:09.103 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Added SOL outgoing transfer: 0.002037589
2026-01-31 17:24:09.103 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    TokenTransfer[0]: mint=4MPGEXpxmi51CC1y57uP6rJ3SKUPvtca8m3tzLgQcBLV, incoming=true
2026-01-31 17:24:09.103 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      amount (should be UI unit): 925.5698333310000407436746172606945037841796875 decimals=9
2026-01-31 17:24:09.103 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      MintAccount: name=null, symbol=null, decimals=9, isNft=false
2026-01-31 17:24:09.108 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      coinManager.getToken result: TRUMP
2026-01-31 17:24:09.108 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      [CoinValue] token=TRUMP, tokenDecimals=6, displayAmount=-1.297006000000000103256070360657759010791778564453125
2026-01-31 17:24:09.108 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      Added to outgoingTransfers
2026-01-31 17:24:09.108 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Final: incomingTransfers=0, outgoingTransfers=2
2026-01-31 17:24:09.108 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Primary transfers: incoming=0 (null), outgoing=1 (1.297006000000000103256070360657759010791778564453125)
2026-01-31 17:24:09.108 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Result: SolanaOutgoingTransactionRecord
2026-01-31 17:24:09.108 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === End converting 58UHGihsqxDYVeU9LPAFsTESrYpBL7vHCuqDKdTn34Npz2GQyz3ejmChf3UWzYo4Gvw7pVYqWXUkVR78DsitU9sE ===
2026-01-31 17:24:09.108 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === Converting transaction: 5NtvMz2t7EKDzkEXwC8m9Wdpqtj2UmerayTUxYHQUhEefdWqRuTeqhrqMYUgAt4insYeD1uWUupukmKmXzviLMne ===
2026-01-31 17:24:09.108 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    timestamp: 1769247030, pending: false, error: null
2026-01-31 17:24:09.108 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    SOL amount: 0.052125705, from: mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2, to: 5pVN5XZB8cYBjNLFrsBCPWkCQBan5K5Mq2dWGzwPgGJV
2026-01-31 17:24:09.108 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    tokenTransfers count: 1
2026-01-31 17:24:09.108 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Added SOL outgoing transfer: 0.052125705
2026-01-31 17:24:09.108 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    TokenTransfer[0]: mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, incoming=true
2026-01-31 17:24:09.109 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      amount (should be UI unit): 1.297006000000000103256070360657759010791778564453125 decimals=6
2026-01-31 17:24:09.109 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      MintAccount: name=null, symbol=null, decimals=6, isNft=false
2026-01-31 17:24:09.110 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      coinManager.getToken result: DEPLAY
2026-01-31 17:24:09.110 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      [CoinValue] token=DEPLAY, tokenDecimals=9, displayAmount=925.5698333310000407436746172606945037841796875
2026-01-31 17:24:09.110 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      Added to incomingTransfers
2026-01-31 17:24:09.110 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Final: incomingTransfers=1, outgoingTransfers=1
2026-01-31 17:24:09.110 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Primary transfers: incoming=1 (925.5698333310000407436746172606945037841796875), outgoing=1 (0.002037589)
2026-01-31 17:24:09.110 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Result: SolanaUnknownTransactionRecord (swap or complex tx)
2026-01-31 17:24:09.110 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === End converting 3DESkcKaWaPAaVkAg4Jy4nxzEn2qeBKTCaXPbujda7VqcSMYpc5pRwG6gm9rfvVrzgL2NagpPFZ4SLgXHmHrApNw ===
2026-01-31 17:24:09.110 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === Converting transaction: 4EcFHxbB6mAPA76dm2Gtq2mNpHZoRQhxzLwK8JbkrGr8gNmJidgdf2FGybM3xCfvADxFEMbsQ36moN7BouipP5ww ===
2026-01-31 17:24:09.110 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    timestamp: 1769682562, pending: false, error: null
2026-01-31 17:24:09.110 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    SOL amount: null, from: null, to: null
2026-01-31 17:24:09.110 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    tokenTransfers count: 1
2026-01-31 17:24:09.110 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    TokenTransfer[0]: mint=4MPGEXpxmi51CC1y57uP6rJ3SKUPvtca8m3tzLgQcBLV, incoming=true
2026-01-31 17:24:09.110 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      amount (should be UI unit): 1 decimals=9
2026-01-31 17:24:09.110 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      MintAccount: name=null, symbol=null, decimals=9, isNft=false
2026-01-31 17:24:09.112 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      coinManager.getToken result: TRUMP
2026-01-31 17:24:09.112 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      [CoinValue] token=TRUMP, tokenDecimals=6, displayAmount=1.297006000000000103256070360657759010791778564453125
2026-01-31 17:24:09.112 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      Added to incomingTransfers
2026-01-31 17:24:09.112 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Final: incomingTransfers=1, outgoingTransfers=1
2026-01-31 17:24:09.112 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Primary transfers: incoming=1 (1.297006000000000103256070360657759010791778564453125), outgoing=1 (0.052125705)
2026-01-31 17:24:09.112 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Result: SolanaUnknownTransactionRecord (swap or complex tx)
2026-01-31 17:24:09.112 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === End converting 5NtvMz2t7EKDzkEXwC8m9Wdpqtj2UmerayTUxYHQUhEefdWqRuTeqhrqMYUgAt4insYeD1uWUupukmKmXzviLMne ===
2026-01-31 17:24:09.112 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Manager] handle() completed
2026-01-31 17:24:09.112 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] Step 8: Transactions handled
2026-01-31 17:24:09.112 31572-2114  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  [Syncer] ========== Sync completed successfully ==========
2026-01-31 17:24:09.113 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      coinManager.getToken result: DEPLAY
2026-01-31 17:24:09.113 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      [CoinValue] token=DEPLAY, tokenDecimals=9, displayAmount=1
2026-01-31 17:24:09.113 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      Added to incomingTransfers
2026-01-31 17:24:09.113 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Final: incomingTransfers=1, outgoingTransfers=0
2026-01-31 17:24:09.113 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Primary transfers: incoming=1 (1), outgoing=0 (null)
2026-01-31 17:24:09.113 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Result: SolanaIncomingTransactionRecord
2026-01-31 17:24:09.113 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === End converting 4EcFHxbB6mAPA76dm2Gtq2mNpHZoRQhxzLwK8JbkrGr8gNmJidgdf2FGybM3xCfvADxFEMbsQ36moN7BouipP5ww ===
2026-01-31 17:24:09.113 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === Converting transaction: 2iQr7o3WCtb4gPRck3MM9pXWTJmVxmnRXvSgjZu26B4BHdbefJ9aQVjLyNkxUpXrUeUXryf5V2e69A2FGurf8Cbw ===
2026-01-31 17:24:09.113 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    timestamp: 1769636420, pending: false, error: null
2026-01-31 17:24:09.113 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    SOL amount: 0.000155000, from: mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2, to: null
2026-01-31 17:24:09.113 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    tokenTransfers count: 1
2026-01-31 17:24:09.113 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Added SOL outgoing transfer: 0.000155000
2026-01-31 17:24:09.113 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    TokenTransfer[0]: mint=4MPGEXpxmi51CC1y57uP6rJ3SKUPvtca8m3tzLgQcBLV, incoming=false
2026-01-31 17:24:09.113 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      amount (should be UI unit): 6858.51373756999964825809001922607421875 decimals=9
2026-01-31 17:24:09.113 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      MintAccount: name=null, symbol=null, decimals=9, isNft=false
2026-01-31 17:24:09.117 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      coinManager.getToken result: DEPLAY
2026-01-31 17:24:09.117 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      [CoinValue] token=DEPLAY, tokenDecimals=9, displayAmount=-6858.51373756999964825809001922607421875
2026-01-31 17:24:09.117 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      Added to outgoingTransfers
2026-01-31 17:24:09.117 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Final: incomingTransfers=0, outgoingTransfers=2
2026-01-31 17:24:09.117 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Primary transfers: incoming=0 (null), outgoing=1 (6858.51373756999964825809001922607421875)
2026-01-31 17:24:09.117 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Result: SolanaOutgoingTransactionRecord
2026-01-31 17:24:09.118 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === End converting 2iQr7o3WCtb4gPRck3MM9pXWTJmVxmnRXvSgjZu26B4BHdbefJ9aQVjLyNkxUpXrUeUXryf5V2e69A2FGurf8Cbw ===
2026-01-31 17:24:09.118 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === Converting transaction: 22tkguuGq9XFjsdgZVSZZDBHoRFGnZrUs4oTYf39Vbs5pHo9Q9bfzmStvQwrwBttjkzH3b1k39PVi3CxQryH8pRh ===
2026-01-31 17:24:09.118 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    timestamp: 1769575990, pending: false, error: null
2026-01-31 17:24:09.118 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    SOL amount: 0.070155000, from: mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2, to: 9HiWuqYvdLpHgCLFMzj84EJ55VpkGCVXTNGd7s4hZa1s
2026-01-31 17:24:09.118 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    tokenTransfers count: 0
2026-01-31 17:24:09.118 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Added SOL outgoing transfer: 0.070155000
2026-01-31 17:24:09.118 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Final: incomingTransfers=0, outgoingTransfers=1
2026-01-31 17:24:09.118 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Primary transfers: incoming=0 (null), outgoing=1 (0.070155000)
2026-01-31 17:24:09.118 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Result: SolanaOutgoingTransactionRecord
2026-01-31 17:24:09.118 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === End converting 22tkguuGq9XFjsdgZVSZZDBHoRFGnZrUs4oTYf39Vbs5pHo9Q9bfzmStvQwrwBttjkzH3b1k39PVi3CxQryH8pRh ===
2026-01-31 17:24:09.118 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === Converting transaction: 3HpqsVNDJ1fkkn29twp3Cru2rsBizcL9K96pZRLCuHnu1RPXJHTNgGXWJ5vkEJ47viTrxyTYDhJSzRgkKpRn3Xc1 ===
2026-01-31 17:24:09.118 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    timestamp: 1769571844, pending: false, error: null
2026-01-31 17:24:09.118 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    SOL amount: 0.012050427, from: mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2, to: HZeLxbZ9uHtSpwZC3LBr4Nubd14iHwz7bRSghRZf5VCG
2026-01-31 17:24:09.118 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    tokenTransfers count: 1
2026-01-31 17:24:09.118 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Added SOL outgoing transfer: 0.012050427
2026-01-31 17:24:09.118 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    TokenTransfer[0]: mint=Hefh4Yv3cUGstf7wvEFPuKY7zAEhPxAvgZaoQnytW8md, incoming=true
2026-01-31 17:24:09.118 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      amount (should be UI unit): 12294.901772213999720406718552112579345703125 decimals=9
2026-01-31 17:24:09.118 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      MintAccount: name=null, symbol=null, decimals=9, isNft=false
2026-01-31 17:24:09.122 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      coinManager.getToken result: AIXBC
2026-01-31 17:24:09.122 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      [CoinValue] token=AIXBC, tokenDecimals=9, displayAmount=12294.901772213999720406718552112579345703125
2026-01-31 17:24:09.122 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      Added to incomingTransfers
2026-01-31 17:24:09.122 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Final: incomingTransfers=1, outgoingTransfers=1
2026-01-31 17:24:09.122 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Primary transfers: incoming=1 (12294.901772213999720406718552112579345703125), outgoing=1 (0.012050427)
2026-01-31 17:24:09.122 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Result: SolanaUnknownTransactionRecord (swap or complex tx)
2026-01-31 17:24:09.122 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === End converting 3HpqsVNDJ1fkkn29twp3Cru2rsBizcL9K96pZRLCuHnu1RPXJHTNgGXWJ5vkEJ47viTrxyTYDhJSzRgkKpRn3Xc1 ===
2026-01-31 17:24:09.122 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === Converting transaction: 3ed7XWSd5fovYvC837EDHf9aVEZWoWMpUyW6ZCrjTEwamqDzzeAjPGK4vUbdmaJ4NG7MvH5KQPW5Q6uWAfuewJLK ===
2026-01-31 17:24:09.122 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    timestamp: 1769527423, pending: false, error: null
2026-01-31 17:24:09.122 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    SOL amount: 0.012044896, from: mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2, to: GXtwfvTrR6qtAHoRXEKwTioxfHPWkSowFx31gbQiYr79
2026-01-31 17:24:09.122 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    tokenTransfers count: 1
2026-01-31 17:24:09.123 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Added SOL outgoing transfer: 0.012044896
2026-01-31 17:24:09.123 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    TokenTransfer[0]: mint=4MPGEXpxmi51CC1y57uP6rJ3SKUPvtca8m3tzLgQcBLV, incoming=true
2026-01-31 17:24:09.123 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      amount (should be UI unit): 6858.51373756999964825809001922607421875 decimals=9
2026-01-31 17:24:09.123 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      MintAccount: name=null, symbol=null, decimals=9, isNft=false
2026-01-31 17:24:09.126 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      coinManager.getToken result: DEPLAY
2026-01-31 17:24:09.127 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      [CoinValue] token=DEPLAY, tokenDecimals=9, displayAmount=6858.51373756999964825809001922607421875
2026-01-31 17:24:09.127 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      Added to incomingTransfers
2026-01-31 17:24:09.127 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Final: incomingTransfers=1, outgoingTransfers=1
2026-01-31 17:24:09.127 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Primary transfers: incoming=1 (6858.51373756999964825809001922607421875), outgoing=1 (0.012044896)
2026-01-31 17:24:09.127 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Result: SolanaUnknownTransactionRecord (swap or complex tx)
2026-01-31 17:24:09.127 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === End converting 3ed7XWSd5fovYvC837EDHf9aVEZWoWMpUyW6ZCrjTEwamqDzzeAjPGK4vUbdmaJ4NG7MvH5KQPW5Q6uWAfuewJLK ===
2026-01-31 17:24:09.127 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === Converting transaction: 3S6HsNHwvkbf1syBvMFmEkXRePgnuGGbkvfdQPkZFinm8N5rURi52z4THxqnDUpdMy14u4T9hydUC2fDTqk2B8RV ===
2026-01-31 17:24:09.127 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    timestamp: 1769326681, pending: false, error: null
2026-01-31 17:24:09.127 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    SOL amount: 0.050371438, from: mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2, to: mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2
2026-01-31 17:24:09.127 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    tokenTransfers count: 1
2026-01-31 17:24:09.127 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Added SOL incoming transfer (swap result): 0.050371438
2026-01-31 17:24:09.127 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    TokenTransfer[0]: mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, incoming=false
2026-01-31 17:24:09.127 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      amount (should be UI unit): 1.29700000000000010325591835551317654307013071957044303417205810546875 decimals=6
2026-01-31 17:24:09.127 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      MintAccount: name=null, symbol=null, decimals=6, isNft=false
2026-01-31 17:24:09.130 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      coinManager.getToken result: TRUMP
2026-01-31 17:24:09.130 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      [CoinValue] token=TRUMP, tokenDecimals=6, displayAmount=-1.29700000000000010325591835551317654307013071957044303417205810546875
2026-01-31 17:24:09.131 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      Added to outgoingTransfers
2026-01-31 17:24:09.131 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Final: incomingTransfers=1, outgoingTransfers=1
2026-01-31 17:24:09.131 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Primary transfers: incoming=1 (0.050371438), outgoing=1 (1.29700000000000010325591835551317654307013071957044303417205810546875)
2026-01-31 17:24:09.131 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Result: SolanaUnknownTransactionRecord (swap or complex tx)
2026-01-31 17:24:09.131 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === End converting 3S6HsNHwvkbf1syBvMFmEkXRePgnuGGbkvfdQPkZFinm8N5rURi52z4THxqnDUpdMy14u4T9hydUC2fDTqk2B8RV ===
2026-01-31 17:24:09.131 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === Converting transaction: 4iRY7xhTKaDqXXRb2EG2CTic2rFFLUz8GtKdpRL1EHdHMoRE9wi5yMAk51u5Y9HcQUubxCcNu85HxwNVmzWXyAD8 ===
2026-01-31 17:24:09.131 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    timestamp: 1769309864, pending: false, error: null
2026-01-31 17:24:09.131 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    SOL amount: null, from: null, to: null
2026-01-31 17:24:09.131 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    tokenTransfers count: 1
2026-01-31 17:24:09.131 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    TokenTransfer[0]: mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, incoming=true
2026-01-31 17:24:09.131 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      amount (should be UI unit): 1.297006000000000103256070360657759010791778564453125 decimals=6
2026-01-31 17:24:09.131 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      MintAccount: name=null, symbol=null, decimals=6, isNft=false
2026-01-31 17:24:09.133 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      coinManager.getToken result: TRUMP
2026-01-31 17:24:09.133 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      [CoinValue] token=TRUMP, tokenDecimals=6, displayAmount=1.297006000000000103256070360657759010791778564453125
2026-01-31 17:24:09.133 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      Added to incomingTransfers
2026-01-31 17:24:09.133 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Final: incomingTransfers=1, outgoingTransfers=0
2026-01-31 17:24:09.133 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Primary transfers: incoming=1 (1.297006000000000103256070360657759010791778564453125), outgoing=0 (null)
2026-01-31 17:24:09.133 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Result: SolanaIncomingTransactionRecord
2026-01-31 17:24:09.133 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === End converting 4iRY7xhTKaDqXXRb2EG2CTic2rFFLUz8GtKdpRL1EHdHMoRE9wi5yMAk51u5Y9HcQUubxCcNu85HxwNVmzWXyAD8 ===
2026-01-31 17:24:09.133 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === Converting transaction: 58UHGihsqxDYVeU9LPAFsTESrYpBL7vHCuqDKdTn34Npz2GQyz3ejmChf3UWzYo4Gvw7pVYqWXUkVR78DsitU9sE ===
2026-01-31 17:24:09.133 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    timestamp: 1769271561, pending: false, error: null
2026-01-31 17:24:09.133 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    SOL amount: 0.002194280, from: mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2, to: Da9aFtgWewYAzQiEN5N7iEJhm6a2jQzr3Zo5yNNafBNW
2026-01-31 17:24:09.133 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    tokenTransfers count: 1
2026-01-31 17:24:09.133 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Added SOL outgoing transfer: 0.002194280
2026-01-31 17:24:09.133 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    TokenTransfer[0]: mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, incoming=false
2026-01-31 17:24:09.133 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      amount (should be UI unit): 1.297006000000000103256070360657759010791778564453125 decimals=6
2026-01-31 17:24:09.133 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      MintAccount: name=null, symbol=null, decimals=6, isNft=false
2026-01-31 17:24:09.136 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      coinManager.getToken result: TRUMP
2026-01-31 17:24:09.136 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      [CoinValue] token=TRUMP, tokenDecimals=6, displayAmount=-1.297006000000000103256070360657759010791778564453125
2026-01-31 17:24:09.136 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      Added to outgoingTransfers
2026-01-31 17:24:09.136 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Final: incomingTransfers=0, outgoingTransfers=2
2026-01-31 17:24:09.136 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Primary transfers: incoming=0 (null), outgoing=1 (1.297006000000000103256070360657759010791778564453125)
2026-01-31 17:24:09.136 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Result: SolanaOutgoingTransactionRecord
2026-01-31 17:24:09.136 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === End converting 58UHGihsqxDYVeU9LPAFsTESrYpBL7vHCuqDKdTn34Npz2GQyz3ejmChf3UWzYo4Gvw7pVYqWXUkVR78DsitU9sE ===
2026-01-31 17:24:09.136 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === Converting transaction: 5NtvMz2t7EKDzkEXwC8m9Wdpqtj2UmerayTUxYHQUhEefdWqRuTeqhrqMYUgAt4insYeD1uWUupukmKmXzviLMne ===
2026-01-31 17:24:09.136 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    timestamp: 1769247030, pending: false, error: null
2026-01-31 17:24:09.136 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    SOL amount: 0.052125705, from: mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2, to: 5pVN5XZB8cYBjNLFrsBCPWkCQBan5K5Mq2dWGzwPgGJV
2026-01-31 17:24:09.136 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    tokenTransfers count: 1
2026-01-31 17:24:09.136 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Added SOL outgoing transfer: 0.052125705
2026-01-31 17:24:09.136 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    TokenTransfer[0]: mint=6p6xgHyF7AeE6TZkSmFsko444wqoP15icUSqi2jfGiPN, incoming=true
2026-01-31 17:24:09.136 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      amount (should be UI unit): 1.297006000000000103256070360657759010791778564453125 decimals=6
2026-01-31 17:24:09.136 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      MintAccount: name=null, symbol=null, decimals=6, isNft=false
2026-01-31 17:24:09.138 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      coinManager.getToken result: TRUMP
2026-01-31 17:24:09.138 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      [CoinValue] token=TRUMP, tokenDecimals=6, displayAmount=1.297006000000000103256070360657759010791778564453125
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D      Added to incomingTransfers
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Final: incomingTransfers=1, outgoingTransfers=1
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Primary transfers: incoming=1 (1.297006000000000103256070360657759010791778564453125), outgoing=1 (0.052125705)
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Result: SolanaUnknownTransactionRecord (swap or complex tx)
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === End converting 5NtvMz2t7EKDzkEXwC8m9Wdpqtj2UmerayTUxYHQUhEefdWqRuTeqhrqMYUgAt4insYeD1uWUupukmKmXzviLMne ===
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === Converting transaction: cDdiqj8bgUiff4pFUUtdpXUtXwD19veLSEQMda3JqrCHkVJ7Uf1WmY4WuLc5Q8HXhooGZdGjCJEJGGmiB3oY1To ===
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    timestamp: 1769246706, pending: false, error: null
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    SOL amount: 0.100000000, from: 6SKRfAf7EZRS4epdNyDXevNVy8MD5pqyNcvfUJqg4MJ9, to: mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    tokenTransfers count: 0
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Added SOL incoming transfer: 0.100000000
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Final: incomingTransfers=1, outgoingTransfers=0
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Primary transfers: incoming=1 (0.100000000), outgoing=0 (null)
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Result: SolanaIncomingTransactionRecord
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === End converting cDdiqj8bgUiff4pFUUtdpXUtXwD19veLSEQMda3JqrCHkVJ7Uf1WmY4WuLc5Q8HXhooGZdGjCJEJGGmiB3oY1To ===
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === Converting transaction: Q4tPoVMzmnWubMc9Y1XtWHDqpJadGfryXsagiyVCDcuVXrrp7JS8U8TtEM5Wngm2S5SmhcKT8f55KwDrJe6cp4N ===
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    timestamp: 1769125681, pending: false, error: null
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    SOL amount: 0.001155000, from: mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2, to: 6SKRfAf7EZRS4epdNyDXevNVy8MD5pqyNcvfUJqg4MJ9
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    tokenTransfers count: 0
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Added SOL outgoing transfer: 0.001155000
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Final: incomingTransfers=0, outgoingTransfers=1
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Primary transfers: incoming=0 (null), outgoing=1 (0.001155000)
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Result: SolanaOutgoingTransactionRecord
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === End converting Q4tPoVMzmnWubMc9Y1XtWHDqpJadGfryXsagiyVCDcuVXrrp7JS8U8TtEM5Wngm2S5SmhcKT8f55KwDrJe6cp4N ===
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === Converting transaction: 36Hz1TnhjmoF2kZjFcaHEA1qMuKZ2sHNVmKMSooJef28K9RipjDmLeVyH1ovorCoRfLzZsJEypPMm9ot7Z34vumG ===
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    timestamp: 1769099989, pending: false, error: null
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    SOL amount: 0.001155000, from: mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2, to: 6SKRfAf7EZRS4epdNyDXevNVy8MD5pqyNcvfUJqg4MJ9
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    tokenTransfers count: 0
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Added SOL outgoing transfer: 0.001155000
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Final: incomingTransfers=0, outgoingTransfers=1
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Primary transfers: incoming=0 (null), outgoing=1 (0.001155000)
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Result: SolanaOutgoingTransactionRecord
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === End converting 36Hz1TnhjmoF2kZjFcaHEA1qMuKZ2sHNVmKMSooJef28K9RipjDmLeVyH1ovorCoRfLzZsJEypPMm9ot7Z34vumG ===
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === Converting transaction: 2Mji4fMxuK2SP5QdY4jsAxKzgDGjVTq3r85WwGE9ZHpVn4xtjYH4vaq1EGBWH6pquooArQsVJjKhc2HApk74RHNR ===
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    timestamp: 1769097653, pending: false, error: null
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    SOL amount: 0.001155000, from: mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2, to: 6SKRfAf7EZRS4epdNyDXevNVy8MD5pqyNcvfUJqg4MJ9
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    tokenTransfers count: 0
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Added SOL outgoing transfer: 0.001155000
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Final: incomingTransfers=0, outgoingTransfers=1
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Primary transfers: incoming=0 (null), outgoing=1 (0.001155000)
2026-01-31 17:24:09.139 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Result: SolanaOutgoingTransactionRecord
2026-01-31 17:24:09.140 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === End converting 2Mji4fMxuK2SP5QdY4jsAxKzgDGjVTq3r85WwGE9ZHpVn4xtjYH4vaq1EGBWH6pquooArQsVJjKhc2HApk74RHNR ===
2026-01-31 17:24:09.140 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === Converting transaction: 4MK17aUh9gk7RePswT9bCrwyFYxKpBq6qUm89Eh2v4ATZRmcTvavWcaZD97CQ71z8xW69gckNH2jFRYCriT1yF4 ===
2026-01-31 17:24:09.140 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    timestamp: 1769096279, pending: false, error: null
2026-01-31 17:24:09.140 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    SOL amount: 0.001155000, from: mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2, to: 6SKRfAf7EZRS4epdNyDXevNVy8MD5pqyNcvfUJqg4MJ9
2026-01-31 17:24:09.140 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    tokenTransfers count: 0
2026-01-31 17:24:09.140 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Added SOL outgoing transfer: 0.001155000
2026-01-31 17:24:09.140 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Final: incomingTransfers=0, outgoingTransfers=1
2026-01-31 17:24:09.140 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Primary transfers: incoming=0 (null), outgoing=1 (0.001155000)
2026-01-31 17:24:09.140 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Result: SolanaOutgoingTransactionRecord
2026-01-31 17:24:09.140 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === End converting 4MK17aUh9gk7RePswT9bCrwyFYxKpBq6qUm89Eh2v4ATZRmcTvavWcaZD97CQ71z8xW69gckNH2jFRYCriT1yF4 ===
2026-01-31 17:24:09.140 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === Converting transaction: b4QLPq5YyKghz2mpLzGYUsLj8YAAZiqkfMuzKXUrrR7pRKttyuYbGEPjF9dpQ5kb9AGpukGX5QzFRQ1KGYBbdqA ===
2026-01-31 17:24:09.140 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    timestamp: 1769010962, pending: false, error: null
2026-01-31 17:24:09.140 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    SOL amount: 0.010000000, from: 6SKRfAf7EZRS4epdNyDXevNVy8MD5pqyNcvfUJqg4MJ9, to: mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2
2026-01-31 17:24:09.140 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    tokenTransfers count: 0
2026-01-31 17:24:09.140 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Added SOL incoming transfer: 0.010000000
2026-01-31 17:24:09.140 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Final: incomingTransfers=1, outgoingTransfers=0
2026-01-31 17:24:09.140 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Primary transfers: incoming=1 (0.010000000), outgoing=0 (null)
2026-01-31 17:24:09.140 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Result: SolanaIncomingTransactionRecord
2026-01-31 17:24:09.140 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === End converting b4QLPq5YyKghz2mpLzGYUsLj8YAAZiqkfMuzKXUrrR7pRKttyuYbGEPjF9dpQ5kb9AGpukGX5QzFRQ1KGYBbdqA ===
2026-01-31 17:24:09.140 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === Converting transaction: 23JnqxuGbZ79YPou6qd7E5h6nbmHygvZTbxoH25649e8BHzEn9CUf9ymyD5ngjioJrTs8d8JsJKQp1vVRBJUs7j7 ===
2026-01-31 17:24:09.140 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    timestamp: 1769009425, pending: false, error: null
2026-01-31 17:24:09.140 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    SOL amount: 0.001000000, from: 6SKRfAf7EZRS4epdNyDXevNVy8MD5pqyNcvfUJqg4MJ9, to: mereMStVypMUJixAv8poRwViVZJ3TJkJAWE1bus2Mw2
2026-01-31 17:24:09.140 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    tokenTransfers count: 0
2026-01-31 17:24:09.140 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Added SOL incoming transfer: 0.001000000
2026-01-31 17:24:09.140 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Final: incomingTransfers=1, outgoingTransfers=0
2026-01-31 17:24:09.140 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Primary transfers: incoming=1 (0.001000000), outgoing=0 (null)
2026-01-31 17:24:09.140 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D    Result: SolanaIncomingTransactionRecord
2026-01-31 17:24:09.140 31572-2116  SOLANA_SYNC             io.horizontalsystems.bankwallet.dev  D  === End converting 23JnqxuGbZ79YPou6qd7E5h6nbmHygvZTbxoH25649e8BHzEn9CUf9ymyD5ngjioJrTs8d8JsJKQp1vVRBJUs7j7 ===
