window.onload = function () {
    let add = document.getElementById('add');
    let bg = document.querySelector('.bg');
    let wrong = document.getElementById('wrong');
    let cancel = document.getElementById('cancel');
    let mask = document.querySelector('.bg .mask');
    let remove = document.querySelector('.bg .remove');
    let sure = document.querySelector('.sure');
    let qx = document.querySelector('.qx');
    let error = document.querySelector('.error');
    // 点击显示
    add.addEventListener('click', function () {
        bg.style.display = "block";
        mask.style.display = "block";
        remove.style.display = 'none';
    })
    // 点击关闭
    wrong.onclick = function () {
        bg.style.display = "none";
    };
    cancel.onclick = function () {
        bg.style.display = "none";
    }
    let tbody = document.querySelector('tbody');
    tbody.addEventListener('click', (e) => {
        if (e.target.innerHTML == '编辑') {
            bg.style.display = "block";
            mask.style.display = 'block';
            remove.style.display = 'none';
        }
        if (e.target.innerHTML == '删除') {
            bg.style.display = 'block';
            remove.style.display = 'block';
            mask.style.display = "none";

            sure.addEventListener('click', function () {
                e.target.parentNode.parentNode.remove()
                bg.style.display = 'none'
            })
            qx.addEventListener('click', function () {
                bg.style.display = 'none';
            })
            error.addEventListener('click', function () {
                bg.style.display = 'none';
            })
        }
    })

}