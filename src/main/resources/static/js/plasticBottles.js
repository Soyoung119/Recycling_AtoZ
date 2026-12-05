let map;

async function init() {

    navigator.geolocation.getCurrentPosition(async position => {

        const lat = position.coords.latitude;
        const lng = position.coords.longitude;

        const { Map } = await google.maps.importLibrary("maps");
        const { AdvancedMarkerElement } = await google.maps.importLibrary("marker");

        map = new Map(document.getElementById("map"), {
            center: { lat: lat, lng: lng },
            zoom: 15,
            mapId: "DEMO_MAP_ID"
        });

        const circle = new google.maps.Circle({
            map: map,
            center: { lat: lat, lng: lng },
            radius: 1000,
            strokeColor: "#4285F4",
            strokeOpacity: 0.8,
            strokeWeight: 2,
            fillColor: "#4285F4",
            fillOpacity: 0.15
        });

        const response = await fetch(
            `/recycling/api/plastic-bottles?lat=${lat}&lng=${lng}&radius=1000`
        );

        if (!response.ok) {
            throw new Error(`HTTP error: ${response.status}`);
        }

        const places = await response.json();

        const infoWindow = new google.maps.InfoWindow();

        places.forEach(place => {

            const marker = new AdvancedMarkerElement({
                position: {
                    lat: place.location.latitude,
                    lng: place.location.longitude
                },
                map: map,
                title: place.displayName.text,
                gmpClickable: true
            });

            marker.addEventListener("gmp-click", async () => {
                const content = document.createElement("div");

                const name = document.createElement("strong");
                name.textContent = place.displayName.text;

                const address = document.createElement("p");
                address.textContent = place.formattedAddress;

                content.append(name, address);

                if (place.photos && place.photos.length > 0) {

                    const loading = document.createElement("p");
                    loading.textContent = "Loading photo...";
                    content.append(loading);

                    infoWindow.setContent(content);
                    infoWindow.open({
                        map: map,
                        anchor: marker
                    });

                    try {
                        const photoName = place.photos[0].name;

                        const photoResponse = await fetch(
                            `/recycling/api/photo?name=${encodeURIComponent(photoName)}`
                        );

                        if (!photoResponse.ok) {
                            throw new Error(`Photo HTTP error: ${photoResponse.status}`);
                        }

                        const photoData = await photoResponse.json();

                        console.log("Photo URL:", photoData.photoUri);

                        const img = document.createElement("img");
                        img.src = photoData.photoUri;
                        img.alt = place.displayName.text;
                        img.style.width = "250px";
                        img.style.maxWidth = "100%";
                        img.style.height = "auto";
                        img.style.marginTop = "10px";

                        loading.remove();
                        content.append(img);

                        infoWindow.setContent(content);

                    } catch (error) {
                        console.error("Photo error:", error);
                        loading.textContent = "Unable to load photo.";
                    }

                } else {
                    console.log("No photos available for this place.");

                    infoWindow.setContent(content);
                    infoWindow.open({
                        map: map,
                        anchor: marker
                    });
                }
            });
        });

    }, error => {
        console.error('Location error:', error);
    });
}

void init();
