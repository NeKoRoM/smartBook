package com.yandex.metrica.impl.p356ob;

import android.os.HandlerThread;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.un */
/* JADX INFO: loaded from: classes8.dex */
public class HandlerThreadC21059un extends HandlerThread implements InterfaceC21032tn {

    /* JADX INFO: renamed from: a */
    private volatile boolean f148929a;

    public HandlerThreadC21059un(@NonNull String str) {
        super(str);
        this.f148929a = true;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC21032tn
    /* JADX INFO: renamed from: c */
    public synchronized boolean mo132901c() {
        return this.f148929a;
    }
}
