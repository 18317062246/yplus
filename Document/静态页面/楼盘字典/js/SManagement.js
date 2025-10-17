window.onload = function () {
    // 添加
    let add = document.getElementById('add');
    // 背景
    let bg = document.querySelector('.bg');
    // 遮罩层
    let mask = bg.querySelector('.mask');
    // 错误
    let wrong = document.getElementById('wrong');
    // 取消
    let cancel = document.getElementById('cancel');
    let edit = document.getElementById('edit');
    let m_edit = document.querySelector('.m-edit');
    let error = document.getElementById('error');
    let qx = document.getElementById('qx');
    let remove = document.querySelector('.remove');
    let sure = document.querySelector('.remove .sure');
    let r_qx = document.querySelector('.remove .qx');
    let del = document.querySelector('.del');
    let s_wrong = document.getElementById('s-wrong');
    let btn = document.getElementById('btn');
    let tbody = document.querySelector('tbody');
    let school = document.getElementById('school');
    // 新增
    // 点击显示
    add.onclick = function () {
        bg.style.display = "block";
        mask.style.display = "block";
        remove.style.display='none'

    };
    // 点击关闭
    wrong.addEventListener('click', function () {
        bg.style.display = "none";
    });
    cancel.addEventListener('click', function () {
        bg.style.display = "none";
    })
    // 编辑
    function is_edit() {
        let flag = true;
        let cal = document.getElementsByName('test');
        for (let i = 0; i < cal.length; i++) {
            if (cal[i].checked) {
                bg.style.display = "block";
                m_edit.style.display = "block";
                flag = false;
                break;
            }
        }
        if (flag) {
            alert("至少选择一个");
        }
        return flag;
    }
    edit.onclick = function () {
        is_edit();

    }
    error.addEventListener('click', function () {
        bg.style.display = "none";
    });
    qx.addEventListener('click', function () {
        bg.style.display = "none";
    });
    
    // 删除
    function is_del() {
        let flag = true;
        let cal = document.getElementsByName('test');
        for (let i = 0; i < cal.length; i++) {
            if (cal[i].checked) {
                bg.style.display = "block";
                remove.style.display = "block";
                flag = false;
                break;
            }
        }
        if (flag) {
            alert("至少选择一个");
        }
        return flag;
    }
    del.addEventListener('click', function () {
        mask.style.display='none'
        m_edit.style.display = "none";
        is_del();
    })
    sure.addEventListener('click', function () {
        let ipt = document.getElementsByName('test');
        for (let i = 0; i < ipt.length; i++) {
            if (ipt[i].checked == true) {
                ipt[i].parentNode.parentNode.remove();
                bg.style.display ="none";
            }

        }
    });
    r_qx.addEventListener('click', function () {
        bg.style.display = "none";
    });

    // 学校详细
    tbody.addEventListener('click',e=>{
        if(e.target.className==='school'){
            bg.style.display ="block";
            school.style.display='block';
        }
    })
    s_wrong.addEventListener('click', function () {
        bg.style.display = "none";
        school.style.display='none';

    });
    btn.addEventListener('click', function () {
        bg.style.display = "none";
        school.style.display='none';

    });

}