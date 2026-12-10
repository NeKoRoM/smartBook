package com.group_ib.sdk;

import android.os.Message;

/* JADX INFO: renamed from: com.group_ib.sdk.k1 */
/* JADX INFO: loaded from: classes.dex */
public final class HandlerC12559k1 extends HandlerC12549i1 {

    /* JADX INFO: renamed from: c */
    public boolean f94302c;

    public HandlerC12559k1(MobileSdkService mobileSdkService) {
        super(mobileSdkService);
        this.f94302c = false;
    }

    @Override // com.group_ib.sdk.HandlerC12549i1, com.group_ib.sdk.InterfaceC12576o1
    /* JADX INFO: renamed from: a */
    public final void mo88987a() {
        if (this.f94302c) {
            removeMessages(1024);
            this.f94302c = false;
            C12572n1.m89100n("KeepAliveProvider", "keep-alive sending stopped");
        }
    }

    @Override // com.group_ib.sdk.HandlerC12549i1, com.group_ib.sdk.InterfaceC12576o1
    /* JADX INFO: renamed from: a */
    public final void mo88988a(int i3) {
        if (!this.f94302c || C12610x.f94487i <= 0) {
            return;
        }
        if (i3 == 16) {
            sendEmptyMessage(1024);
        } else {
            if (i3 != 32) {
                return;
            }
            removeMessages(1024);
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        long j3 = C12610x.f94487i;
        if (!this.f94302c || j3 <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - C12610x.f94488j;
        if (jCurrentTimeMillis >= j3) {
            MobileSdkService mobileSdkService = this.f94289b;
            HandlerC12586r handlerC12586r = mobileSdkService.f94148j;
            if (handlerC12586r != null && handlerC12586r.m89138g()) {
                mobileSdkService.f94155q.m88977a();
            }
        } else {
            j3 -= jCurrentTimeMillis;
        }
        sendEmptyMessageDelayed(1024, j3);
    }

    @Override // com.group_ib.sdk.HandlerC12549i1, com.group_ib.sdk.InterfaceC12576o1
    public final void run() {
        if (this.f94302c) {
            return;
        }
        String str = C12610x.f94479a;
        C12610x.f94488j = System.currentTimeMillis();
        long j3 = C12610x.f94487i;
        if (j3 > 0) {
            sendEmptyMessageDelayed(1024, j3);
            C12572n1.m89100n("KeepAliveProvider", "keep-alive sending initiated with period " + j3 + " ms");
        }
        this.f94302c = true;
    }
}
