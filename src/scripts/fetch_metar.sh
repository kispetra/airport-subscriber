#!/bin/bash
APP_URL="http://localhost:8081"

AIRPORTS=$(curl -s "$APP_URL/subscriptions" | jq -r '.[].icaoCode')

for ICAO in $AIRPORTS; do
    METAR=$(curl -s "https://tgftp.nws.noaa.gov/data/observations/metar/stations/${ICAO}.TXT" | tail -n 1)

    if [ -n "$METAR" ]; then

        RESPONSE=$(curl -s -X POST "$APP_URL/airport/$ICAO/METAR" \
            -H "Content-Type: application/json" \
            -d "{\"data\":\"$METAR\"}")

        echo "Sent METAR for $ICAO: $RESPONSE"
    else
        echo "No METAR data for $ICAO"
    fi
done
