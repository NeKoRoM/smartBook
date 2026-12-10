package com.pgl.ssdk;

import android.os.HandlerThread;

/* JADX INFO: renamed from: com.pgl.ssdk.N */
/* JADX INFO: loaded from: classes3.dex */
public class HandlerC18303N extends HandlerC18306Q implements InterfaceC18304O {

    /* JADX INFO: renamed from: b */
    private final HandlerThread f130469b;

    HandlerC18303N(HandlerThread handlerThread, HandlerC18306Q.a aVar) {
        super(handlerThread.getLooper(), aVar);
        this.f130469b = handlerThread;
    }

    /* JADX INFO: renamed from: a */
    public void m119237a(String str) {
        HandlerThread handlerThread = this.f130469b;
        if (handlerThread != null) {
            handlerThread.setName(str);
        }
    }
}
