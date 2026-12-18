document.addEventListener("DOMContentLoaded", () => {
    const mascot = document.getElementById("ox-mascot");
    if (!mascot) return;

    const eyes = Array.from(mascot.querySelectorAll(".eye-socket")).map((socket) => ({
        socket,
        pupil: socket.querySelector(".pupil-group"),
        maxRadius: 9,
        currentX: 0,
        currentY: 0,
        targetX: 0,
        targetY: 0
    }));

    const faceGroup = mascot.querySelector(".mascot-face");
    const speechBubble = document.getElementById("mascot-speech");
    const defaultSpeech = speechBubble ? speechBubble.dataset.defaultText : "";

    let faceCurrentX = 0;
    let faceCurrentY = 0;
    let faceTargetX = 0;
    let faceTargetY = 0;

    // 1. 마우스 이동 시 각 눈의 목표 좌표 계산
    window.addEventListener("mousemove", (e) => {
        const mouseX = e.clientX;
        const mouseY = e.clientY;

        eyes.forEach((eye) => {
            const rect = eye.socket.getBoundingClientRect();
            const centerX = rect.left + rect.width / 2;
            const centerY = rect.top + rect.height / 2;

            const dx = mouseX - centerX;
            const dy = mouseY - centerY;
            const angle = Math.atan2(dy, dx);
            const distance = Math.min(Math.hypot(dx, dy) / 22, eye.maxRadius);

            eye.targetX = Math.cos(angle) * distance;
            eye.targetY = Math.sin(angle) * distance;
        });

        // 얼굴 전체도 아주 미세하게 시선 방향으로 따라옴 (입체감)
        const mascotRect = mascot.getBoundingClientRect();
        const mCenterX = mascotRect.left + mascotRect.width / 2;
        const mCenterY = mascotRect.top + mascotRect.height / 2;
        const fAngle = Math.atan2(mouseY - mCenterY, mouseX - mCenterX);
        const fDist = Math.min(Math.hypot(mouseX - mCenterX, mouseY - mCenterY) / 80, 3.5);
        faceTargetX = Math.cos(fAngle) * fDist;
        faceTargetY = Math.sin(fAngle) * fDist;
    });

    // 마우스가 창 밖으로 나가면 정면 응시로 복귀
    document.addEventListener("mouseleave", () => {
        eyes.forEach((eye) => {
            eye.targetX = 0;
            eye.targetY = 0;
        });
        faceTargetX = 0;
        faceTargetY = 0;
    });

    // 2. 부드러운 보간(Lerp) 렌더링 루프
    function animate() {
        const ease = 0.18;

        eyes.forEach((eye) => {
            eye.currentX += (eye.targetX - eye.currentX) * ease;
            eye.currentY += (eye.targetY - eye.currentY) * ease;
            eye.pupil.setAttribute(
                "transform",
                `translate(${eye.currentX.toFixed(2)}, ${eye.currentY.toFixed(2)})`
            );
        });

        if (faceGroup) {
            faceCurrentX += (faceTargetX - faceCurrentX) * 0.12;
            faceCurrentY += (faceTargetY - faceCurrentY) * 0.12;
            faceGroup.setAttribute(
                "transform",
                `translate(${faceCurrentX.toFixed(2)}, ${faceCurrentY.toFixed(2)})`
            );
        }

        requestAnimationFrame(animate);
    }
    requestAnimationFrame(animate);

    // 3. 자연스러운 랜덤 눈 깜빡임
    function scheduleBlink() {
        const nextBlinkMs = 2600 + Math.random() * 3200;
        setTimeout(() => {
            mascot.classList.add("is-blinking");
            setTimeout(() => {
                mascot.classList.remove("is-blinking");
                scheduleBlink();
            }, 140);
        }, nextBlinkMs);
    }
    scheduleBlink();

    // 4. 캐릭터 클릭 시 점프 + 반응 멘트
    const clickMessages = [
        "정답은 O일까요, X일까요?",
        "눈이 마우스 따라가는 중!",
        "오늘 정답률 100% 도전!",
        "준비됐으면 아래 카드를 눌러봐요!"
    ];
    let clickIdx = 0;

    mascot.addEventListener("click", () => {
        mascot.classList.remove("is-bouncing");
        void mascot.offsetWidth; // 애니메이션 재실행용 리플로우
        mascot.classList.add("is-bouncing");

        if (speechBubble) {
            speechBubble.textContent = clickMessages[clickIdx % clickMessages.length];
            clickIdx++;
        }
    });

    // 5. 기능 카드에 마우스를 올리면 캐릭터 말풍선 연동
    if (speechBubble) {
        document.querySelectorAll("[data-mascot-tip]").forEach((el) => {
            el.addEventListener("mouseenter", () => {
                speechBubble.textContent = el.dataset.mascotTip;
            });
            el.addEventListener("mouseleave", () => {
                speechBubble.textContent = defaultSpeech;
            });
        });
    }
});