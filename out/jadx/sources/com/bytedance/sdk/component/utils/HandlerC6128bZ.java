package com.bytedance.sdk.component.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.bytedance.sdk.component.utils.bZ */
/* JADX INFO: loaded from: classes2.dex */
public class HandlerC6128bZ extends Handler {
    protected WeakReference<YFl> YFl;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.utils.bZ$YFl */
    /* JADX INFO: loaded from: classes3.dex */
    public interface YFl {
        void YFl(Message message);
    }

    public HandlerC6128bZ(Looper looper, YFl yFl) {
        super(looper);
        if (yFl != null) {
            this.YFl = new WeakReference<>(yFl);
        }
    }

    public HandlerC6128bZ(YFl yFl) {
        if (yFl != null) {
            this.YFl = new WeakReference<>(yFl);
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        YFl yFl;
        WeakReference<YFl> weakReference = this.YFl;
        if (weakReference == null || (yFl = weakReference.get()) == null || message == null) {
            return;
        }
        yFl.YFl(message);
    }
}
