package com.yandex.metrica.impl.p356ob;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.io.File;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Uh */
/* JADX INFO: loaded from: classes9.dex */
public class C20360Uh {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f146443a;

    /* JADX INFO: renamed from: b */
    @NonNull
    private final C20119L0 f146444b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private final InterfaceExecutorC21005sn f146445c;

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C20257Qd f146446d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final InterfaceC20236Ph f146447e;

    /* JADX INFO: renamed from: f */
    @NonNull
    private final InterfaceC20216Om f146448f;

    /* JADX INFO: renamed from: g */
    @NonNull
    private final InterfaceC20356Ud f146449g;

    /* JADX INFO: renamed from: h */
    @NonNull
    private final C21089w f146450h;

    /* JADX INFO: renamed from: i */
    private boolean f146451i;

    public C20360Uh(@NonNull Context context) {
        this(context, new C20119L0(), new C20257Qd(), new C20191Nm(), new C20281Rd(context), C20219P0.m130902i().m130922s().m133556h(), C20219P0.m130902i().m130924u(), C20219P0.m130902i().m130903a());
    }

    @VisibleForTesting
    C20360Uh(@NonNull Context context, @NonNull C20119L0 c20119l0, @NonNull C20257Qd c20257Qd, @NonNull InterfaceC20216Om interfaceC20216Om, @NonNull InterfaceC20356Ud interfaceC20356Ud, @NonNull InterfaceExecutorC21005sn interfaceExecutorC21005sn, @NonNull InterfaceC20236Ph interfaceC20236Ph, @NonNull C21089w c21089w) {
        this.f146451i = false;
        this.f146443a = context;
        this.f146444b = c20119l0;
        this.f146446d = c20257Qd;
        this.f146448f = interfaceC20216Om;
        this.f146449g = interfaceC20356Ud;
        this.f146445c = interfaceExecutorC21005sn;
        this.f146447e = interfaceC20236Ph;
        this.f146450h = c21089w;
    }

    /* JADX INFO: renamed from: a */
    static void m131457a(C20360Uh c20360Uh, long j3) {
        c20360Uh.f146447e.mo130485a(c20360Uh.f146448f.mo130850b() + j3);
    }

    /* JADX INFO: renamed from: c */
    static void m131459c(C20360Uh c20360Uh) {
        synchronized (c20360Uh) {
            c20360Uh.f146451i = false;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m131460a(@NonNull C20262Qi c20262Qi, @NonNull C20622ei c20622ei) {
        try {
            C19962Ei c19962EiM131038M = c20262Qi.m131038M();
            if (c19962EiM131038M == null) {
                return;
            }
            File fileM130675a = this.f146444b.m130675a(this.f146443a, "certificate.p12");
            boolean z2 = fileM130675a != null && fileM130675a.exists();
            if (z2) {
                c20622ei.m132035a(fileM130675a);
            }
            long jMo130850b = this.f146448f.mo130850b();
            long jMo130482a = this.f146447e.mo130482a();
            if ((!z2 || jMo130850b >= jMo130482a) && !this.f146451i) {
                String strM131053e = c20262Qi.m131053e();
                if (!TextUtils.isEmpty(strM131053e) && this.f146449g.mo131171a()) {
                    this.f146451i = true;
                    this.f146450h.m133299a(C21089w.f149096c, this.f146445c, new C20310Sh(this, strM131053e, fileM130675a, c20622ei, c19962EiM131038M));
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
