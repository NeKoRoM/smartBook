package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.webkit.JavascriptInterface;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.O0 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8506O0 {
    public static String[] A07 = {"MaUhfef1XHChQSOAsPU", "01oMUC4JT554rhL", "9TYVZPZrh7WqyaB", "ShOi1FYvFM9bF84GqYiu0GZZ4HOF35Af", "s", "YvdeaQsxQHJ3CZVDgFIjqRdATcpqYXuO", "b384kAccrLIUxrnk6NdGu", "f4PnsWwvvRSNWXAtteJ0H"};
    public final String A00 = C8506O0.class.getSimpleName();
    public final WeakReference<AtomicBoolean> A01;
    public final WeakReference<AtomicBoolean> A02;
    public final WeakReference<InterfaceC70980S> A03;
    public final WeakReference<InterfaceC8507O1> A04;
    public final WeakReference<C8738Rk> A05;
    public final WeakReference<C8928Up> A06;

    public C8506O0(C8928Up c8928Up, InterfaceC8507O1 interfaceC8507O1, C8738Rk c8738Rk, AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, C9237Zs c9237Zs) {
        this.A06 = new WeakReference<>(c8928Up);
        this.A04 = new WeakReference<>(interfaceC8507O1);
        this.A05 = new WeakReference<>(c8738Rk);
        this.A01 = new WeakReference<>(atomicBoolean);
        this.A02 = new WeakReference<>(atomicBoolean2);
        this.A03 = new WeakReference<>(c9237Zs.A0E());
    }

    private InterfaceC70980S A00() {
        InterfaceC70980S funnel = this.A03.get();
        if (funnel == null) {
            return new C9416co();
        }
        return funnel;
    }

    @JavascriptInterface
    public void alert(String str) {
        Log.e(this.A00, str);
    }

    @JavascriptInterface
    public String getAnalogInfo() {
        return AbstractC8351LV.A01(C75718N.A02());
    }

    @JavascriptInterface
    public void logFunnel(int i3, String str) {
        A00().AHS(i3, str);
    }

    @JavascriptInterface
    public void onMainAssetLoaded() {
        A00().AHT();
        if (this.A06.get() != null && this.A01.get() != null && this.A02.get() != null && this.A02.get().get()) {
            this.A01.get().set(true);
            A00().AHU();
            if (this.A06.get().isShown()) {
                A00().AHV();
                new Handler(Looper.getMainLooper()).post(new C8930Ur(this.A05));
            }
            InterfaceC8507O1 interfaceC8507O1 = this.A04.get();
            if (interfaceC8507O1 != null) {
                new Handler(Looper.getMainLooper()).post(new RunnableC8505Nz(this, interfaceC8507O1));
            }
        }
    }

    @JavascriptInterface
    public void onPageInitialized() {
        C8928Up webView = this.A06.get();
        if (webView == null || webView.A06()) {
            A00().AHW(true);
            return;
        }
        InterfaceC8507O1 interfaceC8507O1 = this.A04.get();
        if (interfaceC8507O1 == null) {
            A00().AHW(true);
            return;
        }
        InterfaceC70980S interfaceC70980SA00 = A00();
        String[] strArr = A07;
        if (strArr[3].charAt(2) == strArr[5].charAt(2)) {
            throw new RuntimeException();
        }
        A07[6] = "MExJxptNjWm815DyzsGP1";
        interfaceC70980SA00.AHW(false);
        interfaceC8507O1.ACx();
    }
}
