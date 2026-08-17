console.log("Lantern Ledger app loaded.");


// =========================================================
// SERVICE WORKER
// =========================================================

if ("serviceWorker" in navigator) {

    window.addEventListener("load", async () => {

        try {

            const registration =
                await navigator.serviceWorker.register("/sw.js");

            console.log(
                "Service worker registered:",
                registration.scope
            );

        } catch (error) {

            console.error(
                "Service worker registration failed:",
                error
            );

        }

    });

}


// =========================================================
// INDEXED DB
// =========================================================

const DB_NAME = "LanternLedgerDB";
const DB_VERSION = 1;
const STORE_NAME = "settings";


function openDatabase() {

    return new Promise((resolve, reject) => {

        const request =
            indexedDB.open(DB_NAME, DB_VERSION);


        request.onupgradeneeded = event => {

            const db = event.target.result;

            if (!db.objectStoreNames.contains(STORE_NAME)) {

                db.createObjectStore(
                    STORE_NAME,
                    {
                        keyPath: "key"
                    }
                );

            }

        };


        request.onsuccess = () => {

            resolve(request.result);

        };


        request.onerror = () => {

            reject(request.error);

        };

    });

}


// =========================================================
// SAVE SETTING
// =========================================================

async function saveSetting(key, value) {

    const db = await openDatabase();

    return new Promise((resolve, reject) => {

        const transaction =
            db.transaction(
                STORE_NAME,
                "readwrite"
            );

        const store =
            transaction.objectStore(STORE_NAME);


        store.put({
            key: key,
            value: value
        });


        transaction.oncomplete = () => {

            db.close();

            resolve();

        };


        transaction.onerror = () => {

            db.close();

            reject(transaction.error);

        };

    });

}


// =========================================================
// LOAD SETTING
// =========================================================

async function getSetting(key) {

    const db = await openDatabase();

    return new Promise((resolve, reject) => {

        const transaction =
            db.transaction(
                STORE_NAME,
                "readonly"
            );

        const store =
            transaction.objectStore(STORE_NAME);


        const request =
            store.get(key);


        request.onsuccess = () => {

            db.close();

            resolve(
                request.result
                    ? request.result.value
                    : null
            );

        };


        request.onerror = () => {

            db.close();

            reject(request.error);

        };

    });

}


// =========================================================
// TEST
// =========================================================

(async () => {

    try {

        await saveSetting(
            "lantern-status",
            "active"
        );

        const status =
            await getSetting("lantern-status");

        console.log(
            "IndexedDB:",
            status
        );

    } catch (error) {

        console.error(
            "IndexedDB error:",
            error
        );

    }

})();