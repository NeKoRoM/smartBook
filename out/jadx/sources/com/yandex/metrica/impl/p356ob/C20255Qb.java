package com.yandex.metrica.impl.p356ob;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Qb */
/* JADX INFO: loaded from: classes11.dex */
public final class C20255Qb {

    /* JADX INFO: renamed from: a */
    private final InterfaceC20393W0 f145959a;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.Qb$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final boolean f145960a;

        /* JADX INFO: renamed from: b */
        private final int f145961b;

        /* JADX INFO: renamed from: c */
        private final int f145962c;

        /* JADX INFO: renamed from: d */
        @Nullable
        private final String f145963d;

        public a() {
            this(false, 0, 0, null, 15);
        }

        public a(boolean z2, int i3, int i4, @Nullable String str) {
            this.f145960a = z2;
            this.f145961b = i3;
            this.f145962c = i4;
            this.f145963d = str;
        }

        public /* synthetic */ a(boolean z2, int i3, int i4, String str, int i5) {
            this((i5 & 1) != 0 ? false : z2, (i5 & 2) != 0 ? 0 : i3, (i5 & 4) != 0 ? 0 : i4, (i5 & 8) != 0 ? null : str);
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        public final String m131016a() {
            return this.f145963d;
        }

        /* JADX INFO: renamed from: b */
        public final int m131017b() {
            return this.f145961b;
        }

        /* JADX INFO: renamed from: c */
        public final int m131018c() {
            return this.f145962c;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m131019d() {
            return this.f145960a;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f145960a == aVar.f145960a && this.f145961b == aVar.f145961b && this.f145962c == aVar.f145962c && Intrinsics.m151739e(this.f145963d, aVar.f145963d);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v8 */
        /* JADX WARN: Type inference failed for: r0v9 */
        public int hashCode() {
            boolean z2 = this.f145960a;
            ?? r2 = z2;
            if (z2) {
                r2 = 1;
            }
            int i3 = ((((r2 * 31) + this.f145961b) * 31) + this.f145962c) * 31;
            String str = this.f145963d;
            return i3 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "RequestReport(success=" + this.f145960a + ", httpStatus=" + this.f145961b + ", size=" + this.f145962c + ", failureReason=" + this.f145963d + ")";
        }
    }

    public C20255Qb(@NotNull C21054ui c21054ui, @NotNull InterfaceC20393W0 interfaceC20393W0) {
        this.f145959a = c21054ui.m133124e() ? interfaceC20393W0 : null;
    }

    /* JADX INFO: renamed from: a */
    public final void m131014a() {
        InterfaceC20393W0 interfaceC20393W0 = this.f145959a;
        if (interfaceC20393W0 != null) {
            interfaceC20393W0.mo129982d("egress_diagnostics", "Unable to open url connection, check config url.");
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m131015a(@NotNull a aVar) {
        InterfaceC20393W0 interfaceC20393W0 = this.f145959a;
        if (interfaceC20393W0 != null) {
            Map mapR = MapsKt.m151213r(TuplesKt.m150704a("status", aVar.m131019d() ? "OK" : "FAILED"), TuplesKt.m150704a("http_status", Integer.valueOf(aVar.m131017b())), TuplesKt.m150704a("size", Integer.valueOf(aVar.m131018c())));
            String strM131016a = aVar.m131016a();
            if (strM131016a != null) {
                mapR.put("reason", strM131016a);
            }
            interfaceC20393W0.reportEvent("egress_status", MapsKt.m151201B(mapR));
        }
    }
}
