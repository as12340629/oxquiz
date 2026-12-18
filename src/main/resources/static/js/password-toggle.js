(() => {
    const initPasswordToggles = () => {
        const passwordInputs = document.querySelectorAll('input[type="password"]');
        if (passwordInputs.length === 0) return;

        const eyeOpenSvg = `
            <svg width="20" height="20" viewBox="0 0 24 24" fill="none"
                 stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
                <path d="M1 12s4-8 11-8 11 8 11 8-4 8-11 8-11-8-11-8z"></path>
                <circle cx="12" cy="12" r="3"></circle>
            </svg>
        `;

        const eyeClosedSvg = `
            <svg width="20" height="20" viewBox="0 0 24 24" fill="none"
                 stroke="currentColor" stroke-width="2.2" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">
                <path d="M17.94 17.94A10.07 10.07 0 0 1 12 20c-7 0-11-8-11-8a18.45 18.45 0 0 1 5.06-5.94"></path>
                <path d="M9.9 4.24A9.12 9.12 0 0 1 12 4c7 0 11 8 11 8a18.5 18.5 0 0 1-2.16 3.19"></path>
                <line x1="1" y1="1" x2="23" y2="23"></line>
                <path d="M14.12 14.12a3 3 0 1 1-4.24-4.24"></path>
            </svg>
        `;

        passwordInputs.forEach((input) => {
            // 중복 생성 방지
            if (input.parentElement && input.parentElement.classList.contains("password-wrapper")) {
                return;
            }

            // 1. 입력칸을 감싸는 wrapper 생성
            const wrapper = document.createElement("div");
            wrapper.className = "password-wrapper";
            input.parentNode.insertBefore(wrapper, input);
            wrapper.appendChild(input);

            // 2. 커스텀 비밀번호 표시/숨김 버튼 생성
            const toggleBtn = document.createElement("button");
            toggleBtn.type = "button";
            toggleBtn.className = "password-toggle-btn";
            toggleBtn.setAttribute("aria-label", "비밀번호 표시");
            toggleBtn.setAttribute("aria-pressed", "false");
            toggleBtn.title = "비밀번호 보기";
            toggleBtn.innerHTML = eyeOpenSvg;

            // 3. 클릭 시 password <-> text 전환
            toggleBtn.addEventListener("click", () => {
                const isHidden = input.type === "password";
                input.type = isHidden ? "text" : "password";

                toggleBtn.innerHTML = isHidden ? eyeClosedSvg : eyeOpenSvg;
                toggleBtn.setAttribute("aria-label", isHidden ? "비밀번호 숨기기" : "비밀번호 표시");
                toggleBtn.setAttribute("aria-pressed", String(isHidden));
                toggleBtn.title = isHidden ? "비밀번호 숨기기" : "비밀번호 보기";

                // 클릭 후 바로 이어서 입력할 수 있도록 포커스 및 커서 위치 유지
                input.focus();
                const length = input.value.length;
                input.setSelectionRange(length, length);
            });

            wrapper.appendChild(toggleBtn);
        });
    };

    if (document.readyState === "loading") {
        document.addEventListener("DOMContentLoaded", initPasswordToggles);
    } else {
        initPasswordToggles();
    }
})();