package com.bytedance.sdk.component.adexpress.p125wN;

import android.webkit.JavascriptInterface;
import com.bytedance.sdk.component.YFl.UZM;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes14.dex */
public class AlY {
    private WeakReference<UZM> YFl;

    public AlY(UZM uzm) {
        this.YFl = new WeakReference<>(uzm);
    }

    public void YFl(UZM uzm) {
        this.YFl = new WeakReference<>(uzm);
    }

    @JavascriptInterface
    public void invokeMethod(String str) {
        WeakReference<UZM> weakReference = this.YFl;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.YFl.get().invokeMethod(str);
    }
}
