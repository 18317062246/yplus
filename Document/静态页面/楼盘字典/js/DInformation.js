window.onload = function () {
    let bg = document.querySelector('.bg');
    let wrong = document.getElementById('wrong');
    let cancel = document.getElementById('cancel');
    let mask = document.querySelector('.bg .mask');
    let edit = document.querySelector('.bg .edit');
    let qx = document.getElementById('qx');
    let cuo = document.getElementById('cuo');
    let q = document.getElementById('q');
    let error = document.getElementById('error');
    let con_bot = document.querySelector('.con-bot');
    let as = document.querySelectorAll('.item-left a');
    let edit_field = document.querySelector('.edit-field');
    let add = document.querySelector('.jt');
    let m_form = document.querySelector('.mask form');
    let e_form = document.querySelector('.edit form');
    let item = document.querySelector('.mask form .item')
    // let item = document.querySelector('.mask form .item');
    con_bot.addEventListener('click', (e) => {
        if (e.target.innerHTML == '新增') {
            bg.style.display = "block";
            mask.style.display = 'block';
            edit.style.display = 'none';
            edit_field.style.display = 'none';

        }
        if (e.target.innerHTML == '编辑') {
            bg.style.display = 'block';
            edit.style.display = 'block';
            mask.style.display = "none";
            edit_field.style.display = 'none';
        }
    })
    wrong.addEventListener('click', function () {
        bg.style.display = "none";
    })
    cancel.addEventListener('click', function () {
        bg.style.display = "none";
    })
    qx.addEventListener('click', function () {
        bg.style.display = "none";
    })
    q.addEventListener('click', function () {
        bg.style.display = "none";
    })
    for (let i = 0; i < as.length; i++) {
        as[i].addEventListener('click', function () {
            bg.style.display = "block";
            edit.style.display = 'none';
            mask.style.display = "none";
            edit_field.style.display = "block"
        })
    }
    error.addEventListener('click', function () {
        bg.style.display = "none";
    })
    cuo.addEventListener('click', function () {
        bg.style.display = "none";
    })
    add.addEventListener('click', function (e) {
        item = document.createElement("div");
        item.innerHTML = `
        <div class="item items">
            <div class="i-left">
                <label>
                    <span>*</span>
                    显示排序
                </label>
                <input type="text" placeholder="请输入序号">
            </div>
            <div class="i-right">
                <label>
                    <span>*</span>
                    新增字段名
                </label>
                <input type="text" placeholder="请输入字段名">
            </div>
            <span class="jt jts">
                <i class="iconfont icon-cuo cuo"></i>
            </span>
        </div>
        `;
        m_form.appendChild(item);
    }) 
    m_form.addEventListener('click', (e) => {
        if (e.target.className.indexOf('cuo') !== -1) {
            e.target.parentNode.parentNode.remove();
        }
    })
    e_form.addEventListener('click', (e) => {
        if (e.target.className.indexOf('cuo') !== -1) {
            e.target.parentNode.parentNode.remove();
        }
    })

}