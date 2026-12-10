package com.yandex.metrica.impl.p356ob;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.qn */
/* JADX INFO: loaded from: classes7.dex */
public class C20951qn {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C20924pn f148521a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private volatile C20978rn f148522b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private volatile InterfaceExecutorC21005sn f148523c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private volatile InterfaceExecutorC21005sn f148524d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private volatile Handler f148525e;

    public C20951qn() {
        this(new C20924pn());
    }

    @VisibleForTesting
    C20951qn(@NonNull C20924pn c20924pn) {
        this.f148521a = c20924pn;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public InterfaceExecutorC21005sn m132830a() {
        if (this.f148523c == null) {
            synchronized (this) {
                try {
                    if (this.f148523c == null) {
                        this.f148521a.getClass();
                        this.f148523c = new C20978rn("YMM-APT");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f148523c;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public C20978rn m132831b() {
        if (this.f148522b == null) {
            synchronized (this) {
                try {
                    if (this.f148522b == null) {
                        this.f148521a.getClass();
                        this.f148522b = new C20978rn("YMM-YM");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f148522b;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public Handler m132832c() {
        if (this.f148525e == null) {
            synchronized (this) {
                try {
                    if (this.f148525e == null) {
                        this.f148521a.getClass();
                        this.f148525e = new Handler(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f148525e;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public InterfaceExecutorC21005sn m132833d() {
        if (this.f148524d == null) {
            synchronized (this) {
                try {
                    if (this.f148524d == null) {
                        this.f148521a.getClass();
                        this.f148524d = new C20978rn("YMM-RS");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f148524d;
    }
}
