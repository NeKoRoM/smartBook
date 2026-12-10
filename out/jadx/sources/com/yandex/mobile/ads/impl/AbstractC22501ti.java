package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ti */
/* JADX INFO: loaded from: classes14.dex */
public abstract class AbstractC22501ti extends WebView {

    /* JADX INFO: renamed from: a */
    @JvmField
    @NotNull
    public final LinkedHashMap f158782a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    protected AbstractC22501ti(@NotNull Context context) {
        super(context);
        Intrinsics.m151744j(context, "context");
        this.f158782a = new LinkedHashMap();
        m141082g();
    }

    /* JADX INFO: renamed from: a */
    private final String m141081a(String str) {
        return str + mo133886c() + "<body style='margin:0; padding:0;'>";
    }

    /* JADX INFO: renamed from: g */
    private final void m141082g() {
        WebSettings settings = getSettings();
        Intrinsics.m151743i(settings, "getSettings(...)");
        settings.setAllowFileAccess(false);
        if (C21915k9.m138103a(11)) {
            settings.setAllowContentAccess(false);
            if (C21915k9.m138103a(16)) {
                settings.setAllowFileAccessFromFileURLs(false);
                settings.setAllowUniversalAccessFromFileURLs(false);
            }
        }
    }

    @Override // android.webkit.WebView
    @SuppressLint({"JavascriptInterface", "AddJavascriptInterface"})
    public final void addJavascriptInterface(@NotNull Object any, @NotNull String jsName) {
        Intrinsics.m151744j(any, "any");
        Intrinsics.m151744j(jsName, "jsName");
        super.addJavascriptInterface(any, jsName);
        this.f158782a.put(jsName, any);
    }

    /* JADX INFO: renamed from: b */
    public final void m141083b(@NotNull String sourcePageData) {
        Intrinsics.m151744j(sourcePageData, "sourcePageData");
        loadDataWithBaseURL("https://yandex.ru", m141081a(sourcePageData), "text/html", C16907C.UTF8_NAME, null);
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public String mo133886c() {
        return "";
    }

    /* JADX INFO: renamed from: d */
    public void mo133887d() {
        w92.m142369a((ViewGroup) this);
        Iterator it = this.f158782a.keySet().iterator();
        while (it.hasNext()) {
            removeJavascriptInterface((String) it.next());
        }
        this.f158782a.clear();
        destroy();
        dl0.m135501f(getClass().toString());
    }

    /* JADX INFO: renamed from: e */
    public final void m141084e() {
        int i3 = C21850j9.f154107b;
        try {
            WebView.class.getDeclaredMethod(C14170v8.h.f104201t0, null).invoke(this, null);
        } catch (Exception unused) {
        }
        dl0.m135499d(getClass().toString());
    }

    /* JADX INFO: renamed from: f */
    public final void m141085f() {
        int i3 = C21850j9.f154107b;
        try {
            WebView.class.getDeclaredMethod(C14170v8.h.f104203u0, null).invoke(this, null);
        } catch (Exception unused) {
        }
        dl0.m135499d(getClass().toString());
    }

    @Override // android.webkit.WebView
    public final void removeJavascriptInterface(@NotNull String jsName) {
        Intrinsics.m151744j(jsName, "jsName");
        if (C21915k9.m138103a(11)) {
            super.removeJavascriptInterface(jsName);
        }
    }

    public final void setDisplayZoomControls(boolean z2) {
        if (C21915k9.m138103a(11)) {
            getSettings().setDisplayZoomControls(z2);
        }
    }
}
