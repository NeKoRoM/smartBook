package com.yandex.metrica.impl.p356ob;

import androidx.annotation.VisibleForTesting;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Pb */
/* JADX INFO: loaded from: classes4.dex */
public final class C20230Pb {

    /* JADX INFO: renamed from: a */
    private C21054ui f145889a;

    /* JADX INFO: renamed from: b */
    private C20155Mb f145890b;

    /* JADX INFO: renamed from: c */
    private final C19943E f145891c;

    /* JADX INFO: renamed from: d */
    private final C20180Nb f145892d;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Pb$a */
    static final class a implements C19943E.b {
        a() {
        }

        @Override // com.yandex.metrica.impl.p356ob.C19943E.b
        /* JADX INFO: renamed from: a */
        public final void mo130200a(@NotNull C19943E.a aVar) {
            C20230Pb.this.m130939b();
        }
    }

    @VisibleForTesting
    public C20230Pb(@NotNull C19943E c19943e, @NotNull C20180Nb c20180Nb) {
        this.f145891c = c19943e;
        this.f145892d = c20180Nb;
    }

    /* JADX INFO: renamed from: a */
    private final boolean m130938a() {
        boolean zM133123d;
        C21054ui c21054ui = this.f145889a;
        if (c21054ui == null) {
            return false;
        }
        C19943E.a aVarM130198c = this.f145891c.m130198c();
        Intrinsics.m151743i(aVarM130198c, "applicationStateProvider.currentState");
        if (c21054ui.m133122c().length() <= 0) {
            return false;
        }
        int iOrdinal = aVarM130198c.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            zM133123d = c21054ui.m133123d();
        } else {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            zM133123d = true;
        }
        return zM133123d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final synchronized void m130939b() {
        C21054ui c21054ui;
        try {
            boolean z2 = this.f145890b != null;
            if (m130938a() == z2) {
                return;
            }
            if (!z2) {
                if (this.f145890b == null && (c21054ui = this.f145889a) != null) {
                    this.f145890b = this.f145892d.m130818a(c21054ui);
                }
            } else {
                C20155Mb c20155Mb = this.f145890b;
                if (c20155Mb != null) {
                    c20155Mb.m130791a();
                }
                this.f145890b = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m130940a(@NotNull C20262Qi c20262Qi) {
        this.f145889a = c20262Qi.m131062n();
        this.f145891c.m130193a(new a());
        m130939b();
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m130941b(@NotNull C20262Qi c20262Qi) {
        C21054ui c21054ui;
        try {
            if (!Intrinsics.m151739e(c20262Qi.m131062n(), this.f145889a)) {
                this.f145889a = c20262Qi.m131062n();
                C20155Mb c20155Mb = this.f145890b;
                if (c20155Mb != null) {
                    c20155Mb.m130791a();
                }
                this.f145890b = null;
                if (m130938a() && this.f145890b == null && (c21054ui = this.f145889a) != null) {
                    this.f145890b = this.f145892d.m130818a(c21054ui);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
