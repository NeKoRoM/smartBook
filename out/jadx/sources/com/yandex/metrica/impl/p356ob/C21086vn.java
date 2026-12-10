package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.vn */
/* JADX INFO: loaded from: classes5.dex */
public class C21086vn extends Thread implements InterfaceC21032tn {

    /* JADX INFO: renamed from: a */
    private volatile boolean f149095a;

    public C21086vn() {
        this.f149095a = true;
    }

    public C21086vn(@NonNull Runnable runnable, @NonNull String str) {
        super(runnable, str);
        this.f149095a = true;
    }

    public C21086vn(@NonNull String str) {
        super(str);
        this.f149095a = true;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21032tn
    /* JADX INFO: renamed from: c */
    public synchronized boolean mo132901c() {
        return this.f149095a;
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m133296d() {
        this.f149095a = false;
        interrupt();
    }
}
