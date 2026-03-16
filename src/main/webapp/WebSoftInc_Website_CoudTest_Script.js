
    fetch("WebSoftInc_Website_CloudTest_servlet", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({ test: "" })
    })
    .then(response => response.json())
    .then(data => {
        document.getElementById("output").textContent = "Du bist der Besucher mit der Nummer  " + data.nummer;
        console.log("Aus Backend empfangene Nummer ist: " + data.nummer)
    })
    .catch(error => console.error("Fehler:", error));
