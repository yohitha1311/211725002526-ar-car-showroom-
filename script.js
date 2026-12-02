const picker=document.getElementById('carSelect');
const viewer=document.getElementById('carModel');
picker.addEventListener('change',()=>{viewer.src='models/'+picker.value;});
