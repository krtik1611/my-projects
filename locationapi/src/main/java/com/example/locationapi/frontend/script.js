function findPlaces() {

    const type = document.getElementById("placeType").value;
    const resultsDiv = document.getElementById("results");

    resultsDiv.innerHTML = "🔍 Finding nearby places...";

    navigator.geolocation.getCurrentPosition(async position => {

        const userLat = position.coords.latitude;
        const userLng = position.coords.longitude;

        const nearestUrl =
            `http://localhost:8080/api/location/nearest`
            + `?lat=${userLat}`
            + `&lng=${userLng}`
            + `&type=${type}`;

        const nearestRes = await fetch(nearestUrl);
        const nearestData = await nearestRes.json();

        resultsDiv.innerHTML = "";

        for (let place of nearestData.results.slice(0, 10)) {

            const placeLat = place.geometry.location.lat;
            const placeLng = place.geometry.location.lng;

            const distanceUrl =
                `http://localhost:8080/api/location/distance-one`
                + `?userLat=${userLat}`
                + `&userLng=${userLng}`
                + `&placeLat=${placeLat}`
                + `&placeLng=${placeLng}`;

            const distanceRes = await fetch(distanceUrl);
            const distanceData = await distanceRes.json();
            const element = distanceData.rows[0].elements[0];

            const card = `
                <div class="card">
                    <h3>${place.name}</h3>
                    <p>📍 ${place.vicinity}</p>
                    <p>📏 Distance: ${element.distance.text}</p>
                    <p>⏱ Time: ${element.duration.text}</p>
                </div>
            `;

            resultsDiv.innerHTML += card;
        }

    }, () => {
        alert("Location access denied");
    });
}