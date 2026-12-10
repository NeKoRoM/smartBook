package p000a;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.m0 */
/* JADX INFO: loaded from: classes9.dex */
public final class C0126m0 extends AbstractC0079h3 {

    /* JADX INFO: renamed from: i */
    public C0066g0 f671i;

    /* JADX INFO: renamed from: a.m0$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class a implements AbstractC0058f2.a {

        /* JADX INFO: renamed from: a */
        public final C0066g0 f672a;

        public a(C0066g0 c0066g0) {
            this.f672a = c0066g0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.m151739e(this.f672a, ((a) obj).f672a);
        }

        public final int hashCode() {
            C0066g0 c0066g0 = this.f672a;
            if (c0066g0 == null) {
                return 0;
            }
            return c0066g0.hashCode();
        }

        public final String toString() {
            return "NoInternetConnectionArgs(listener=" + this.f672a + ')';
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0126m0(C0125m dynatraceUtil, InterfaceC0087i1 sPayDataContract, C0112k6 clearSdkUtil) {
        super(dynatraceUtil, sPayDataContract, clearSdkUtil);
        Intrinsics.m151744j(dynatraceUtil, "dynatraceUtil");
        Intrinsics.m151744j(sPayDataContract, "sPayDataContract");
        Intrinsics.m151744j(clearSdkUtil, "clearSdkUtil");
    }

    @Override // p000a.AbstractC0058f2
    /* JADX INFO: renamed from: g */
    public final void mo53g(AbstractC0058f2.a aVar) {
        if (aVar == null) {
            return;
        }
        Unit unit = null;
        a aVar2 = aVar instanceof a ? (a) aVar : null;
        if (aVar2 != null) {
            this.f671i = aVar2.f672a;
            unit = Unit.f175455a;
        }
        if (unit != null) {
            return;
        }
        throw new IllegalStateException("No arguments passed to " + C0126m0.class.getSimpleName() + ": " + aVar);
    }
}
