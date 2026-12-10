package com.yandex.metrica.impl.p356ob;

import android.webkit.WebView;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.lm */
/* JADX INFO: loaded from: classes.dex */
class RunnableC20815lm implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C20869nm f148186a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ WebView f148187b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ CountDownLatch f148188c;

    RunnableC20815lm(C20842mm c20842mm, C20869nm c20869nm, WebView webView, CountDownLatch countDownLatch) {
        this.f148186a = c20869nm;
        this.f148187b = webView;
        this.f148188c = countDownLatch;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f148186a.f148287h = this.f148187b.getUrl();
            this.f148186a.f148288i = this.f148187b.getOriginalUrl();
            this.f148188c.countDown();
        } catch (Throwable unused) {
        }
    }
}
