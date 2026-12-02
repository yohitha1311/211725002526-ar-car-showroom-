const picker = document.getElementById('carSelect');
const viewer = document.getElementById('carModel');

const cars = {
  'sport-car.glb': 'Sport Coupe',
  'hatchback.glb': 'City Hatchback',
  'honda-civic.glb': 'Honda Civic'
};

picker.addEventListener('change', () => {
  const selectedCar = picker.value;

  viewer.src = 'models/' + selectedCar;
  viewer.alt = '3D model of ' + cars[selectedCar];

  console.log('Selected Car:', cars[selectedCar]);
});

console.log('AR Car Showroom Loaded Successfully!');
