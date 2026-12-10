package com.group_ib.sdk;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: renamed from: com.group_ib.sdk.i1 */
/* JADX INFO: loaded from: classes4.dex */
public class HandlerC12549i1 extends Handler implements InterfaceC12576o1 {

    /* JADX INFO: renamed from: b */
    public final MobileSdkService f94289b;

    public HandlerC12549i1(Looper looper, MobileSdkService mobileSdkService) {
        super(looper);
        this.f94289b = mobileSdkService;
    }

    public HandlerC12549i1(MobileSdkService mobileSdkService) {
        this.f94289b = mobileSdkService;
    }

    /* JADX INFO: renamed from: a */
    public void mo88987a() {
        sendEmptyMessage(2);
    }

    /* JADX INFO: renamed from: a */
    public void mo88988a(int i3) {
    }

    public void run() {
        sendEmptyMessage(1);
    }
}
