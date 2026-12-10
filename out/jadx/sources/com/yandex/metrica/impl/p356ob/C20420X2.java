package com.yandex.metrica.impl.p356ob;

import android.annotation.SuppressLint;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.out.reveue.MBridgeRevenueParamsEntity;
import com.yandex.metrica.AppMetricaInitializerJsInterface;
import com.yandex.metrica.AppMetricaJsInterface;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.X2 */
/* JADX INFO: loaded from: classes9.dex */
public class C20420X2 {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final List<InterfaceC20365Um<C20066Im>> f146703a = new ArrayList();

    /* JADX INFO: renamed from: b */
    @Nullable
    private C20066Im f146704b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.X2$a */
    class a implements InterfaceC20365Um<C20066Im> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f146705a;

        a(C20420X2 c20420x2, String str) {
            this.f146705a = str;
        }

        @Override // com.yandex.metrica.impl.p356ob.InterfaceC20365Um
        /* JADX INFO: renamed from: b */
        public void mo130081b(C20066Im c20066Im) {
            C20066Im c20066Im2 = c20066Im;
            if (c20066Im2.m133570c()) {
                c20066Im2.m133568c(this.f146705a);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m131584a(@NonNull String str) {
        a aVar = new a(this, str);
        synchronized (this) {
            try {
                C20066Im c20066Im = this.f146704b;
                if (c20066Im == null) {
                    this.f146703a.add(aVar);
                } else {
                    aVar.mo130081b(c20066Im);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @SuppressLint({"AddJavascriptInterface"})
    /* JADX INFO: renamed from: a */
    public void m131585a(@NonNull WebView webView, @NonNull C21079vg c21079vg) {
        if (!C20345U2.m131417a(17)) {
            m131584a("WebView interface is not available on Android < 17.");
            return;
        }
        try {
            if (!webView.getSettings().getJavaScriptEnabled()) {
                m131584a("WebView interface setup failed because javascript is disabled for the WebView.");
                return;
            }
            webView.addJavascriptInterface(new AppMetricaJsInterface(c21079vg), MBridgeRevenueParamsEntity.ATTRIBUTION_PLATFORM_APP_METRICA);
            webView.addJavascriptInterface(new AppMetricaInitializerJsInterface(c21079vg), "AppMetricaInitializer");
            C20395W2 c20395w2 = new C20395W2(this, "WebView interface setup is successful.");
            synchronized (this) {
                try {
                    C20066Im c20066Im = this.f146704b;
                    if (c20066Im == null) {
                        this.f146703a.add(c20395w2);
                    } else {
                        c20395w2.mo130081b(c20066Im);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            C20445Y2 c20445y2 = new C20445Y2(this, th2, "WebView interface setup failed because of an exception.");
            synchronized (this) {
                try {
                    C20066Im c20066Im2 = this.f146704b;
                    if (c20066Im2 == null) {
                        this.f146703a.add(c20445y2);
                    } else {
                        c20445y2.mo130081b(c20066Im2);
                    }
                } catch (Throwable th3) {
                    throw th3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m131586a(@NonNull C20066Im c20066Im) {
        synchronized (this) {
            this.f146704b = c20066Im;
        }
        Iterator<InterfaceC20365Um<C20066Im>> it = this.f146703a.iterator();
        while (it.hasNext()) {
            it.next().mo130081b(c20066Im);
        }
        this.f146703a.clear();
    }
}
