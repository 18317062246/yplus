window.onload = function () {
    let tbody = document.querySelector('tbody');
    let bg = document.querySelector('.bg');
    let wrong = document.getElementById('wrong');
    let as = document.querySelectorAll('a');
    for (let i = 0; i < as.length; i++) {
        as[i].addEventListener('click', function (e) {
            if (e.target.innerHTML == '编辑') {
                bg.style.display = 'block';
            }
        })
    }
    wrong.addEventListener('click', function () {
        bg.style.display = 'none'
    })
}