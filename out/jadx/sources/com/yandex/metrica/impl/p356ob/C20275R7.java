package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.R7 */
/* JADX INFO: loaded from: classes12.dex */
public class C20275R7 {

    /* JADX INFO: renamed from: a */
    @Nullable
    private String f146065a;

    /* JADX INFO: renamed from: b */
    private final Context f146066b;

    /* JADX INFO: renamed from: c */
    private final List<InterfaceC20300S7> f146067c;

    /* JADX INFO: renamed from: d */
    private final C20076J7 f146068d;

    /* JADX INFO: renamed from: e */
    private boolean f146069e;

    /* JADX INFO: renamed from: f */
    private boolean f146070f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private InterfaceC20300S7 f146071g;

    /* JADX INFO: renamed from: h */
    @NonNull
    private final C20119L0 f146072h;

    public C20275R7(@NonNull Context context, @NonNull C20346U3 c20346u3) {
        this(context, C20345U2.m131417a(21) ? Arrays.asList(new C20720i8(context, c20346u3), new C20400W7()) : Collections.singletonList(new C20400W7()), new C20119L0(), new C20076J7());
    }

    @VisibleForTesting
    C20275R7(@NonNull Context context, @NonNull List<InterfaceC20300S7> list, @NonNull C20119L0 c20119l0, @NonNull C20076J7 c20076j7) {
        this.f146066b = context;
        this.f146067c = list;
        this.f146072h = c20119l0;
        this.f146068d = c20076j7;
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m131146a() {
        InterfaceC20300S7 next;
        try {
            if (!this.f146070f) {
                synchronized (this) {
                    try {
                        Iterator<InterfaceC20300S7> it = this.f146067c.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            C20076J7 c20076j7 = this.f146068d;
                            String strMo131286c = next.mo131286c();
                            c20076j7.getClass();
                            System.loadLibrary(strMo131286c);
                            break;
                        }
                        this.f146071g = next;
                        if (next != null) {
                            try {
                                next.mo131284a(false);
                            } catch (Throwable unused) {
                            }
                            this.f146065a = this.f146072h.m130679b(this.f146066b, this.f146071g.mo131281a());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            this.f146070f = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m131147a(@NonNull String str) {
        InterfaceC20300S7 interfaceC20300S7 = this.f146071g;
        if (interfaceC20300S7 != null) {
            interfaceC20300S7.mo131282a(str);
        }
    }

    @WorkerThread
    /* JADX INFO: renamed from: a */
    public synchronized void m131148a(boolean z2, @NonNull String str, @Nullable String str2) {
        String str3;
        try {
            if (z2) {
                synchronized (this) {
                    try {
                        m131146a();
                        synchronized (this) {
                            InterfaceC20300S7 interfaceC20300S7 = this.f146071g;
                            if ((interfaceC20300S7 != null) && (str3 = this.f146065a) != null && !this.f146069e) {
                                interfaceC20300S7.mo131283a(str, str3, str2);
                                this.f146069e = true;
                            }
                        }
                    } catch (Throwable unused) {
                        this.f146069e = false;
                    }
                }
            }
            synchronized (this) {
                synchronized (this) {
                    InterfaceC20300S7 interfaceC20300S8 = this.f146071g;
                    if ((interfaceC20300S8 != null) && this.f146069e) {
                        interfaceC20300S8.mo131285b();
                    }
                    this.f146069e = false;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
