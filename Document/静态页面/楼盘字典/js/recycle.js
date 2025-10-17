window.onload = function () {
    const recover = document.querySelector('.recover');
    const del = document.querySelector('.del');
    const bg = document.querySelector('.bg');
    const recovery = document.querySelector('.recovery');
    const remove = document.querySelector('.remove');
    const confirm = document.querySelector('.confirm');
    const cancel = document.querySelector('.cancel');
    const sure = document.querySelector('.sure');
    const qx = document.querySelector('.qx');
    const error = document.querySelector('.error');
    const r_error = document.querySelector('.r_error');
    // 恢复
    function is_recovery() {
        let flag = true;
        let cal = document.getElementsByName('test');
        for (let i = 0; i < cal.length; i++) {
            if (cal[i].checked) {
                bg.style.display = 'block';
                recovery.style.display = "block";
                flag = false;
                break;
            }
        }
        if (flag) {
            alert("至少选择一个");
        }
        return flag;
    }
    recover.addEventListener('click', function () {
        is_recovery()
    })

    confirm.addEventListener('click', function () {
        bg.style.display = 'none';
        recovery.style.display = 'none';
    })
    cancel.addEventListener('click', function () {
        bg.style.display = 'none';
        recovery.style.display = 'none';
    })
    // 删除
    function is_del() {
        let flag = true;
        let cal = document.getElementsByName('test');
        for (let i = 0; i < cal.length; i++) {
            if (cal[i].checked) {
                bg.style.display = 'block';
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
    del.addEventListener('click',function(){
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
    })
    qx.addEventListener('click', function () {
        bg.style.display = 'none';
        recovery.style.display = 'none';
    })
    
    let tbody = document.querySelector('tbody');
    tbody.addEventListener('click', (e) => {
        if (e.target.innerHTML == '恢复') {
            bg.style.display = "block";
            recovery.style.display = 'block';
            remove.style.display = 'none';
            sure.addEventListener('click', function () {
                bg.style.display = 'none'
            })
            qx.addEventListener('click', function () {
                bg.style.display = 'none';
            })
            error.addEventListener('click', function () {
                bg.style.display = 'none';
            })
        }
        if (e.target.innerHTML == '删除') {
            bg.style.display = 'block';
            remove.style.display = 'block';
            recovery.style.display = "none";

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