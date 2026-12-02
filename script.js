const picker = document.getElementById('carSelect');
const viewer = document.getElementById('carModel');

picker.addEventListener('change', () => {
    viewer.src = 'models/' + picker.value;
});

// Honda Civic model support
picker.addEventListener('change', () => {
    console.log('Selected car:', picker.value);
});
