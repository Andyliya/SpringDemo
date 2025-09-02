// 页面加载完成后执行
document.addEventListener('DOMContentLoaded', function() {
    // 1. 初始化代码高亮（依赖 highlight.min.js）
    hljs.highlightAll();

    // 2. 为代码块添加「复制代码」按钮
    const preBlocks = document.querySelectorAll('pre');
    preBlocks.forEach(block => {
        // 创建复制按钮
        const copyBtn = document.createElement('button');
        copyBtn.innerHTML = '<i class="fa fa-copy"></i> 复制代码';
        // 按钮样式（内联样式避免依赖额外CSS，也可移到styles.css）
        copyBtn.style.cssText = `
            position: absolute;
            top: 10px;
            right: 10px;
            padding: 4px 8px;
            background-color: rgba(0,0,0,0.3);
            color: white;
            border: none;
            border-radius: 4px;
            cursor: pointer;
            font-size: 0.8rem;
            transition: background-color 0.3s ease;
        `;

        // 按钮hover效果
        copyBtn.addEventListener('mouseover', () => {
            copyBtn.style.backgroundColor = 'rgba(0,0,0,0.5)';
        });
        copyBtn.addEventListener('mouseout', () => {
            copyBtn.style.backgroundColor = 'rgba(0,0,0,0.3)';
        });

        // 复制功能
        copyBtn.addEventListener('click', () => {
            const code = block.querySelector('code').textContent;
            // 复制到剪贴板
            navigator.clipboard.writeText(code).then(() => {
                copyBtn.innerHTML = '<i class="fa fa-check"></i> 复制成功';
                // 2秒后恢复原文本
                setTimeout(() => {
                    copyBtn.innerHTML = '<i class="fa fa-copy"></i> 复制代码';
                }, 2000);
            }).catch(err => {
                copyBtn.innerHTML = '<i class="fa fa-exclamation"></i> 复制失败';
                console.error('复制失败：', err);
            });
        });

        // 将按钮添加到代码块
        block.appendChild(copyBtn);
    });
});