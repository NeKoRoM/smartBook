package com.yandex.mobile.ads.impl;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ik */
/* JADX INFO: loaded from: classes11.dex */
public final class C21801ik implements wf1 {

    /* JADX INFO: renamed from: a */
    private final k40 f153804a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private g40 f153805b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private C21435cx f153806c;

    public C21801ik(k40 k40Var) {
        this.f153804a = k40Var;
    }

    /* JADX INFO: renamed from: a */
    public final int m137496a(od1 od1Var) throws IOException {
        g40 g40Var = this.f153805b;
        g40Var.getClass();
        C21435cx c21435cx = this.f153806c;
        c21435cx.getClass();
        return g40Var.mo134116a(c21435cx, od1Var);
    }

    /* JADX INFO: renamed from: a */
    public final void m137497a() {
        g40 g40Var = this.f153805b;
        if (g40Var instanceof zw0) {
            ((zw0) g40Var).m143639a();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m137498a(long j3, long j4) {
        g40 g40Var = this.f153805b;
        g40Var.getClass();
        g40Var.mo134117a(j3, j4);
    }

    /* JADX INFO: renamed from: a */
    public final void m137499a(InterfaceC21568et interfaceC21568et, Uri uri, Map map, long j3, long j4, i40 i40Var) throws IOException {
        C21435cx c21435cx = new C21435cx(interfaceC21568et, j3, j4);
        this.f153806c = c21435cx;
        if (this.f153805b != null) {
            return;
        }
        g40[] g40VarArrMo134006a = this.f153804a.mo134006a(uri, map);
        if (g40VarArrMo134006a.length == 1) {
            this.f153805b = g40VarArrMo134006a[0];
        } else {
            for (g40 g40Var : g40VarArrMo134006a) {
                try {
                    if (g40Var.mo134119a(c21435cx)) {
                        this.f153805b = g40Var;
                        c21435cx.mo135108c();
                        break;
                    } else if (this.f153805b == null && c21435cx.mo135097a() != j3) {
                        throw new IllegalStateException();
                    }
                } catch (EOFException unused) {
                    if (this.f153805b != null) {
                        continue;
                    } else if (c21435cx.mo135097a() != j3) {
                        throw new IllegalStateException();
                    }
                } catch (Throwable th) {
                    if (this.f153805b == null && c21435cx.mo135097a() != j3) {
                        throw new IllegalStateException();
                    }
                    c21435cx.mo135108c();
                    throw th;
                }
                c21435cx.mo135108c();
            }
            if (this.f153805b == null) {
                StringBuilder sb = new StringBuilder("None of the available extractors (");
                int i3 = u12.f159069a;
                StringBuilder sb2 = new StringBuilder();
                for (int i4 = 0; i4 < g40VarArrMo134006a.length; i4++) {
                    sb2.append(g40VarArrMo134006a[i4].getClass().getSimpleName());
                    if (i4 < g40VarArrMo134006a.length - 1) {
                        sb2.append(", ");
                    }
                }
                sb.append(sb2.toString());
                sb.append(") could read the stream.");
                String string = sb.toString();
                uri.getClass();
                throw new b12(string);
            }
        }
        this.f153805b.mo134118a(i40Var);
    }

    /* JADX INFO: renamed from: b */
    public final long m137500b() {
        C21435cx c21435cx = this.f153806c;
        if (c21435cx != null) {
            return c21435cx.mo135097a();
        }
        return -1L;
    }

    /* JADX INFO: renamed from: c */
    public final void m137501c() {
        g40 g40Var = this.f153805b;
        if (g40Var != null) {
            g40Var.release();
            this.f153805b = null;
        }
        this.f153806c = null;
    }
}
