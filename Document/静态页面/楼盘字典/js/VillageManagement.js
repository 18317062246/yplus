window.onload=function(){
    const bg = document.querySelector('.bg');
    const wrong = document.getElementById('wrong');
    const cancel = document.getElementById('cancel');
    const tbody = document.querySelector('tbody');
    const mask = document.querySelector('.mask');
    const added = document.querySelector('.added');
    const error = document.getElementById('error');
    const qx = document.getElementById('qx');
    const add = document.getElementById('add');
    tbody.addEventListener('click',function(e){
        const as = document.querySelectorAll('tbody a');
        for(let i = 0 ;i< as.length; i++){
            if(e.target.innerHTML === '审核'){
                bg.style.display = 'block';
                mask.style.display = 'block';
            }
        }
    })
    wrong.addEventListener('click',function(){
        bg.style.display = 'none'
        mask.style.display = 'none'
    })
    cancel.addEventListener('click',function(){
        bg.style.display = 'none'
        mask.style.display = 'none'
    })
    add.addEventListener('click',function(){
        bg.style.display ='block';
        added.style.display='block';
    })
    qx.addEventListener('click',function(){
        bg.style.display='none'
        added.style.display='none'
    })
    error.addEventListener('click',function(){
        bg.style.display='none'
        added.style.display='none'
    })
   
}