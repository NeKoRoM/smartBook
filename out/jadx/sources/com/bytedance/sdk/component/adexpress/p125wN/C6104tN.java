package com.bytedance.sdk.component.adexpress.p125wN;

import android.webkit.JavascriptInterface;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.bytedance.sdk.component.adexpress.wN.tN */
/* JADX INFO: loaded from: classes5.dex */
public class C6104tN {
    private WeakReference<InterfaceC6102Sg> YFl;

    public C6104tN(InterfaceC6102Sg interfaceC6102Sg) {
        this.YFl = new WeakReference<>(interfaceC6102Sg);
    }

    public void YFl(InterfaceC6102Sg interfaceC6102Sg) {
        this.YFl = new WeakReference<>(interfaceC6102Sg);
    }

    @JavascriptInterface
    public void adAnalysisData(String str) {
        WeakReference<InterfaceC6102Sg> weakReference = this.YFl;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.YFl.get();
    }

    @JavascriptInterface
    public String adInfo() {
        WeakReference<InterfaceC6102Sg> weakReference = this.YFl;
        return (weakReference == null || weakReference.get() == null) ? "" : this.YFl.get().adInfo();
    }

    @JavascriptInterface
    public String appInfo() {
        WeakReference<InterfaceC6102Sg> weakReference = this.YFl;
        return (weakReference == null || weakReference.get() == null) ? "" : this.YFl.get().appInfo();
    }

    @JavascriptInterface
    public void changeVideoState(String str) {
        WeakReference<InterfaceC6102Sg> weakReference = this.YFl;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.YFl.get().changeVideoState(str);
    }

    @JavascriptInterface
    public void chooseAdResult(String str) {
        WeakReference<InterfaceC6102Sg> weakReference = this.YFl;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.YFl.get().chooseAdResult(str);
    }

    @JavascriptInterface
    public void clickEvent(String str) {
        WeakReference<InterfaceC6102Sg> weakReference = this.YFl;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.YFl.get().clickEvent(str);
    }

    @JavascriptInterface
    public void dynamicTrack(String str) {
        WeakReference<InterfaceC6102Sg> weakReference = this.YFl;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.YFl.get().dynamicTrack(str);
    }

    @JavascriptInterface
    public String getCurrentVideoState() {
        WeakReference<InterfaceC6102Sg> weakReference = this.YFl;
        return (weakReference == null || weakReference.get() == null) ? "" : this.YFl.get().getCurrentVideoState();
    }

    @JavascriptInterface
    public String getData(String str) {
        WeakReference<InterfaceC6102Sg> weakReference = this.YFl;
        return (weakReference == null || weakReference.get() == null) ? "" : this.YFl.get().getData(str);
    }

    @JavascriptInterface
    public String getTemplateInfo() {
        WeakReference<InterfaceC6102Sg> weakReference = this.YFl;
        return (weakReference == null || weakReference.get() == null) ? "" : this.YFl.get().getTemplateInfo();
    }

    @JavascriptInterface
    public void initRenderFinish() {
        WeakReference<InterfaceC6102Sg> weakReference = this.YFl;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.YFl.get().initRenderFinish();
    }

    @JavascriptInterface
    public void muteVideo(String str) {
        WeakReference<InterfaceC6102Sg> weakReference = this.YFl;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.YFl.get().muteVideo(str);
    }

    @JavascriptInterface
    public void renderDidFinish(String str) {
        WeakReference<InterfaceC6102Sg> weakReference = this.YFl;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.YFl.get().renderDidFinish(str);
    }

    @JavascriptInterface
    public void requestPauseVideo(String str) {
        WeakReference<InterfaceC6102Sg> weakReference = this.YFl;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.YFl.get().YFl(str);
    }

    @JavascriptInterface
    public void skipVideo() {
        WeakReference<InterfaceC6102Sg> weakReference = this.YFl;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.YFl.get().skipVideo();
    }
}
