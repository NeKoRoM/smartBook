package com.group_ib.sdk;

import android.os.Message;

/* JADX INFO: renamed from: com.group_ib.sdk.f0 */
/* JADX INFO: loaded from: classes.dex */
public final class HandlerC12533f0 extends HandlerC12549i1 {

    /* JADX INFO: renamed from: c */
    public final long f94227c;

    public HandlerC12533f0(MobileSdkService mobileSdkService) {
        super(mobileSdkService);
        this.f94227c = 10000L;
    }

    @Override // com.group_ib.sdk.HandlerC12549i1, com.group_ib.sdk.InterfaceC12576o1
    /* JADX INFO: renamed from: a */
    public final void mo88987a() {
        removeMessages(256);
    }

    @Override // com.group_ib.sdk.HandlerC12549i1, com.group_ib.sdk.InterfaceC12576o1
    /* JADX INFO: renamed from: a */
    public final void mo88988a(int i3) {
        if (i3 == 16) {
            removeMessages(256);
            sendEmptyMessageDelayed(256, this.f94227c);
        } else {
            if (i3 != 32) {
                return;
            }
            removeMessages(256);
        }
    }

    @Override // android.os.Handler
    public final synchronized void handleMessage(Message message) {
        if (message.what == 256) {
            this.f94289b.m88967O();
            sendEmptyMessageDelayed(256, this.f94227c);
        }
    }

    @Override // com.group_ib.sdk.HandlerC12549i1, com.group_ib.sdk.InterfaceC12576o1
    public final void run() {
        sendEmptyMessage(256);
    }
}
