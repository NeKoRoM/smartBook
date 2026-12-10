package com.yandex.mobile.ads.impl;

import android.os.AsyncTask;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes14.dex */
public abstract class gg2 extends AsyncTask<Object, Void, String> {

    /* JADX INFO: renamed from: a */
    private InterfaceC21672a f152792a;

    /* JADX INFO: renamed from: b */
    protected final InterfaceC21673b f152793b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gg2$a */
    public interface InterfaceC21672a {
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gg2$b */
    /* JADX INFO: loaded from: classes.dex */
    public interface InterfaceC21673b {
    }

    public gg2(InterfaceC21673b interfaceC21673b) {
        this.f152793b = interfaceC21673b;
    }

    /* JADX INFO: renamed from: a */
    public final void m136697a(InterfaceC21672a interfaceC21672a) {
        this.f152792a = interfaceC21672a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        InterfaceC21672a interfaceC21672a = this.f152792a;
        if (interfaceC21672a != null) {
            ((kg2) interfaceC21672a).m138215a();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m136699a(ThreadPoolExecutor threadPoolExecutor) {
        executeOnExecutor(threadPoolExecutor, new Object[0]);
    }
}
