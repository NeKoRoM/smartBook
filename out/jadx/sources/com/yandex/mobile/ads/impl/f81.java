package com.yandex.mobile.ads.impl;

import android.net.Uri;
import java.io.IOException;
import java.util.Map;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: loaded from: classes14.dex */
public final class f81 implements g40 {

    /* JADX INFO: renamed from: a */
    private i40 f152317a;

    /* JADX INFO: renamed from: b */
    private vv1 f152318b;

    /* JADX INFO: renamed from: c */
    private boolean f152319c;

    static {
        new k40() { // from class: com.yandex.mobile.ads.impl.gk2
            @Override // com.yandex.mobile.ads.impl.k40
            /* JADX INFO: renamed from: a */
            public final g40[] mo134005a() {
                return f81.m136115a();
            }

            @Override // com.yandex.mobile.ads.impl.k40
            /* JADX INFO: renamed from: a */
            public /* synthetic */ g40[] mo134006a(Uri uri, Map map) {
                return gm2.m136768a(this, uri, map);
            }
        };
    }

    @EnsuresNonNullIf
    /* JADX INFO: renamed from: a */
    private boolean m136114a(C21435cx c21435cx) throws IOException {
        h81 h81Var = new h81();
        if (h81Var.m136916a(c21435cx, true) && (h81Var.f153102a & 2) == 2) {
            int iMin = Math.min(h81Var.f153106e, 8);
            ca1 ca1Var = new ca1(iMin);
            c21435cx.mo135105b(ca1Var.m134762c(), 0, iMin, false);
            ca1Var.m134766e(0);
            if (ca1Var.m134753a() >= 5 && ca1Var.m134782t() == 127 && ca1Var.m134784v() == 1179402563) {
                this.f152318b = new z70();
            } else {
                ca1Var.m134766e(0);
                try {
                    if (eb2.m135752a(1, ca1Var, true)) {
                        this.f152318b = new db2();
                    } else {
                        ca1Var.m134766e(0);
                        if (k91.m138106b(ca1Var)) {
                            this.f152318b = new k91();
                        }
                    }
                } catch (ga1 unused) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ g40[] m136115a() {
        return new g40[]{new f81()};
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final int mo134116a(h40 h40Var, od1 od1Var) throws IOException {
        if (this.f152317a == null) {
            throw new IllegalStateException();
        }
        if (this.f152318b == null) {
            C21435cx c21435cx = (C21435cx) h40Var;
            if (!m136114a(c21435cx)) {
                throw ga1.m136630a("Failed to determine bitstream type", (Exception) null);
            }
            c21435cx.mo135108c();
        }
        if (!this.f152319c) {
            ty1 ty1VarMo135627a = this.f152317a.mo135627a(0, 1);
            this.f152317a.mo135628a();
            this.f152318b.m142247a(this.f152317a, ty1VarMo135627a);
            this.f152319c = true;
        }
        return this.f152318b.m142244a((C21435cx) h40Var, od1Var);
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final void mo134117a(long j3, long j4) {
        vv1 vv1Var = this.f152318b;
        if (vv1Var != null) {
            vv1Var.m142246a(j3, j4);
        }
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final void mo134118a(i40 i40Var) {
        this.f152317a = i40Var;
    }

    @Override // com.yandex.mobile.ads.impl.g40
    /* JADX INFO: renamed from: a */
    public final boolean mo134119a(h40 h40Var) throws IOException {
        try {
            return m136114a((C21435cx) h40Var);
        } catch (ga1 unused) {
            return false;
        }
    }

    @Override // com.yandex.mobile.ads.impl.g40
    public final void release() {
    }
}
