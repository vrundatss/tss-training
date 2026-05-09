const cityInput = document.getElementById('cityInput');
const getWeatherBtn = document.getElementById('getWeatherBtn');
const weatherResult = document.getElementById('weatherResult');

// Possible weather types
const weatherTypes = [
  "Sunny ☀️",
  "Cloudy ☁️",
  "Rainy 🌧️",
  "Stormy ⛈️",
  "Windy 🌬️",
  "Snowy ❄️",
  "Foggy 🌫️"
];

// Function to generate random integer in range
function random(min, max) {
  return Math.floor(Math.random() * (max - min + 1)) + min;
}

// Generate fake weather data
function generateWeather(city) {
  const temperature = random(-5, 40);
  const humidity = random(20, 90);
  const windSpeed = random(1, 15);
  const condition = weatherTypes[random(0, weatherTypes.length - 1)];

  return {
    city,
    temperature,
    humidity,
    windSpeed,
    condition
  };
}

// Button click event
getWeatherBtn.addEventListener('click', () => {
  const city = cityInput.value.trim();
  if (!city) {
    weatherResult.innerHTML = "<p>Please enter a city name.</p>";
    return;
  }

  const weather = generateWeather(city);

  weatherResult.innerHTML = `
    <h2>${weather.city}</h2>
    <p><strong>Condition:</strong> ${weather.condition}</p>
    <p><strong>Temperature:</strong> ${weather.temperature} °C</p>
    <p><strong>Humidity:</strong> ${weather.humidity}%</p>
    <p><strong>Wind Speed:</strong> ${weather.windSpeed} m/s</p>
  `;
});
