package com.yandex.metrica.impl.p356ob;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.zn */
/* JADX INFO: loaded from: classes3.dex */
public class C21194zn {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final C21167yn f149411a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private volatile InterfaceExecutorC21005sn f149412b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private volatile Executor f149413c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private volatile InterfaceExecutorC21005sn f149414d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private volatile InterfaceExecutorC21005sn f149415e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private volatile C20978rn f149416f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private volatile InterfaceExecutorC21005sn f149417g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private volatile InterfaceExecutorC21005sn f149418h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private volatile InterfaceExecutorC21005sn f149419i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private volatile InterfaceExecutorC21005sn f149420j;

    /* JADX INFO: renamed from: k */
    @Nullable
    private volatile InterfaceExecutorC21005sn f149421k;

    /* JADX INFO: renamed from: l */
    @Nullable
    private volatile Executor f149422l;

    public C21194zn() {
        this(new C21167yn());
    }

    @VisibleForTesting
    C21194zn(@NonNull C21167yn c21167yn) {
        this.f149411a = c21167yn;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public InterfaceExecutorC21005sn m133547a() {
        if (this.f149417g == null) {
            synchronized (this) {
                try {
                    if (this.f149417g == null) {
                        this.f149411a.getClass();
                        this.f149417g = new C20978rn("YMM-CSE");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f149417g;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C21086vn m133548a(@NonNull Runnable runnable) {
        this.f149411a.getClass();
        return ThreadFactoryC21113wn.m133347a("YMM-HMSR", runnable);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public InterfaceExecutorC21005sn m133549b() {
        if (this.f149420j == null) {
            synchronized (this) {
                try {
                    if (this.f149420j == null) {
                        this.f149411a.getClass();
                        this.f149420j = new C20978rn("YMM-DE");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f149420j;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public C21086vn m133550b(@NonNull Runnable runnable) {
        this.f149411a.getClass();
        return ThreadFactoryC21113wn.m133347a("YMM-IB", runnable);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public C20978rn m133551c() {
        if (this.f149416f == null) {
            synchronized (this) {
                try {
                    if (this.f149416f == null) {
                        this.f149411a.getClass();
                        this.f149416f = new C20978rn("YMM-UH-1");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f149416f;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public InterfaceExecutorC21005sn m133552d() {
        if (this.f149412b == null) {
            synchronized (this) {
                try {
                    if (this.f149412b == null) {
                        this.f149411a.getClass();
                        this.f149412b = new C20978rn("YMM-MC");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f149412b;
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public InterfaceExecutorC21005sn m133553e() {
        if (this.f149418h == null) {
            synchronized (this) {
                try {
                    if (this.f149418h == null) {
                        this.f149411a.getClass();
                        this.f149418h = new C20978rn("YMM-CTH");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f149418h;
    }

    @NonNull
    /* JADX INFO: renamed from: f */
    public InterfaceExecutorC21005sn m133554f() {
        if (this.f149414d == null) {
            synchronized (this) {
                try {
                    if (this.f149414d == null) {
                        this.f149411a.getClass();
                        this.f149414d = new C20978rn("YMM-MSTE");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f149414d;
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public InterfaceExecutorC21005sn m133555g() {
        if (this.f149421k == null) {
            synchronized (this) {
                try {
                    if (this.f149421k == null) {
                        this.f149411a.getClass();
                        this.f149421k = new C20978rn("YMM-RTM");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f149421k;
    }

    @NonNull
    /* JADX INFO: renamed from: h */
    public InterfaceExecutorC21005sn m133556h() {
        if (this.f149419i == null) {
            synchronized (this) {
                try {
                    if (this.f149419i == null) {
                        this.f149411a.getClass();
                        this.f149419i = new C20978rn("YMM-SDCT");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f149419i;
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public Executor m133557i() {
        if (this.f149413c == null) {
            synchronized (this) {
                try {
                    if (this.f149413c == null) {
                        this.f149411a.getClass();
                        this.f149413c = new C19867An();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f149413c;
    }

    @NonNull
    /* JADX INFO: renamed from: j */
    public InterfaceExecutorC21005sn m133558j() {
        if (this.f149415e == null) {
            synchronized (this) {
                try {
                    if (this.f149415e == null) {
                        this.f149411a.getClass();
                        this.f149415e = new C20978rn("YMM-TP");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f149415e;
    }

    @NonNull
    /* JADX INFO: renamed from: k */
    public Executor m133559k() {
        if (this.f149422l == null) {
            synchronized (this) {
                try {
                    if (this.f149422l == null) {
                        C21167yn c21167yn = this.f149411a;
                        c21167yn.getClass();
                        this.f149422l = new ExecutorC21140xn(c21167yn, new Handler(Looper.getMainLooper()));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f149422l;
    }
}
