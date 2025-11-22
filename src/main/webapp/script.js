const API_BASE = 'http://localhost:8080/api';
let currentCity = null;
let selectedDestinations = new Set();

// Load cities on page load
window.onload = function() {
    loadCities();
};

async function loadCities() {
    try {
        const response = await fetch(`${API_BASE}/cities`);
        const cities = await response.json();
        
        const select = document.getElementById('citySelect');
        cities.forEach(city => {
            const option = document.createElement('option');
            option.value = city;
            option.textContent = city;
            select.appendChild(option);
        });
    } catch (error) {
        console.error('Error loading cities:', error);
        alert('Error loading cities. Make sure the server is running.');
    }
}

async function loadCityDestinations() {
    const citySelect = document.getElementById('citySelect');
    const cityName = citySelect.value;
    
    if (!cityName) {
        document.getElementById('destinationsSection').style.display = 'none';
        document.getElementById('budgetSection').style.display = 'none';
        return;
    }
    
    try {
        const response = await fetch(`${API_BASE}/city?name=${encodeURIComponent(cityName)}`);
        const city = await response.json();
        
        currentCity = city;
        selectedDestinations.clear();
        displayDestinations(city.destinations);
        
        document.getElementById('destinationsSection').style.display = 'block';
        document.getElementById('budgetSection').style.display = 'block';
        updateSelectedDestinations();
    } catch (error) {
        console.error('Error loading destinations:', error);
        alert('Error loading destinations for this city.');
    }
}

function displayDestinations(destinations) {
    const container = document.getElementById('destinationsList');
    container.innerHTML = '<div class="destinations-grid"></div>';
    const grid = container.querySelector('.destinations-grid');
    
    destinations.forEach(dest => {
        const card = document.createElement('div');
        card.className = 'destination-card';
        card.onclick = () => toggleDestination(dest.name, card);
        
        card.innerHTML = `
            <h3>${dest.name}</h3>
            <p>${dest.description}</p>
            <span class="category">${dest.category}</span>
            <div class="fee">Entry Fee: ₹${dest.entryFee}</div>
        `;
        
        grid.appendChild(card);
    });
}

function toggleDestination(destName, cardElement) {
    if (selectedDestinations.has(destName)) {
        selectedDestinations.delete(destName);
        cardElement.classList.remove('selected');
    } else {
        selectedDestinations.add(destName);
        cardElement.classList.add('selected');
    }
    updateSelectedDestinations();
    calculateBudget();
}

function updateSelectedDestinations() {
    const container = document.getElementById('selectedDestinations');
    container.innerHTML = '';
    
    if (selectedDestinations.size === 0) {
        container.innerHTML = '<p style="color: #999; font-style: italic;">No destinations selected. Click on destination cards to select them.</p>';
        return;
    }
    
    selectedDestinations.forEach(dest => {
        const span = document.createElement('span');
        span.className = 'selected-dest-item';
        span.textContent = dest;
        container.appendChild(span);
    });
}

async function calculateBudget() {
    const citySelect = document.getElementById('citySelect');
    const cityName = citySelect.value;
    
    if (!cityName || selectedDestinations.size === 0) {
        document.getElementById('budgetResult').classList.remove('show');
        return;
    }
    
    const days = parseInt(document.getElementById('days').value) || 1;
    const dailyExpense = parseFloat(document.getElementById('dailyExpense').value) || 0;
    
    try {
        const response = await fetch(`${API_BASE}/budget`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({
                cityName: cityName,
                destinations: Array.from(selectedDestinations),
                days: days,
                dailyExpense: dailyExpense
            })
        });
        
        const result = await response.json();
        displayBudget(result.budget, days, dailyExpense);
    } catch (error) {
        console.error('Error calculating budget:', error);
        alert('Error calculating budget. Make sure the server is running.');
    }
}

function displayBudget(totalBudget, days, dailyExpense) {
    const resultDiv = document.getElementById('budgetResult');
    
    // Calculate breakdown
    const entryFees = calculateEntryFees();
    const accommodation = days * 2000;
    const food = days * dailyExpense;
    const transportation = days * 500;
    
    resultDiv.innerHTML = `
        <h3>Total Estimated Budget</h3>
        <div class="amount">₹${totalBudget.toLocaleString('en-IN')}</div>
        <div class="breakdown">
            <div class="breakdown-item"><strong>Entry Fees:</strong> ₹${entryFees.toLocaleString('en-IN')}</div>
            <div class="breakdown-item"><strong>Accommodation (${days} days @ ₹2,000/day):</strong> ₹${accommodation.toLocaleString('en-IN')}</div>
            <div class="breakdown-item"><strong>Food (${days} days @ ₹${dailyExpense}/day):</strong> ₹${food.toLocaleString('en-IN')}</div>
            <div class="breakdown-item"><strong>Transportation (${days} days @ ₹500/day):</strong> ₹${transportation.toLocaleString('en-IN')}</div>
        </div>
    `;
    
    resultDiv.classList.add('show');
}

function calculateEntryFees() {
    if (!currentCity) return 0;
    
    let total = 0;
    selectedDestinations.forEach(destName => {
        const dest = currentCity.destinations.find(d => d.name === destName);
        if (dest) {
            total += dest.entryFee;
        }
    });
    
    return total;
}

