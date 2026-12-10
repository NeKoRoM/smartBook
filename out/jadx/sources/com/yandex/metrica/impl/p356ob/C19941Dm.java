package com.yandex.metrica.impl.p356ob;

import android.annotation.SuppressLint;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Dm */
/* JADX INFO: loaded from: classes11.dex */
public class C19941Dm implements InterfaceC20041Hm {

    /* JADX INFO: renamed from: a */
    private volatile String f145013a;

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"PrivateApi"})
    /* JADX INFO: renamed from: a */
    public String m130188a() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            return (String) cls.getMethod("getProcessName", null).invoke(cls.getMethod("currentActivityThread", null).invoke(null, null), null);
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public String m130190b() {
        if (this.f145013a != null) {
            return this.f145013a;
        }
        synchronized (this) {
            try {
                if (this.f145013a == null) {
                    this.f145013a = m130188a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f145013a;
    }
}
