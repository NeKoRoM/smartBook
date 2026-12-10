package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import kotlin.jvm.internal.Intrinsics;
import p000a.C0225w;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;
import ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.C27057n;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27374e;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.i */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC27565i {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.i$a */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class a extends AbstractC27565i {

        /* JADX INFO: renamed from: a */
        public final Throwable f193302a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Throwable error) {
            super(0);
            Intrinsics.m151744j(error, "error");
            this.f193302a = error;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.m151739e(this.f193302a, ((a) obj).f193302a);
        }

        public final int hashCode() {
            return this.f193302a.hashCode();
        }

        public final String toString() {
            return C27057n.m166929a(new StringBuilder("ProcessAuthFailed(error="), this.f193302a, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.i$b */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class b extends AbstractC27565i {

        /* JADX INFO: renamed from: a */
        public final boolean f193303a;

        public b(boolean z2) {
            super(0);
            this.f193303a = z2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && this.f193303a == ((b) obj).f193303a;
        }

        public final int hashCode() {
            boolean z2 = this.f193303a;
            if (z2) {
                return 1;
            }
            return z2 ? 1 : 0;
        }

        public final String toString() {
            return "Action.ProcessAuthNotRequired";
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.i$c */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class c extends AbstractC27565i {

        /* JADX INFO: renamed from: a */
        public final String f193304a;

        /* JADX INFO: renamed from: b */
        public final boolean f193305b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String passphrase) {
            super(0);
            Intrinsics.m151744j(passphrase, "passphrase");
            this.f193304a = passphrase;
            this.f193305b = true;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.m151739e(this.f193304a, cVar.f193304a) && this.f193305b == cVar.f193305b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v3 */
        public final int hashCode() {
            int iHashCode = this.f193304a.hashCode() * 31;
            boolean z2 = this.f193305b;
            ?? r2 = z2;
            if (z2) {
                r2 = 1;
            }
            return iHashCode + r2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ProcessAuthRequired(passphrase=");
            sb.append(this.f193304a);
            sb.append(", linkWalletToApp=");
            return C0225w.m145a(sb, this.f193305b, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.i$d */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class d extends AbstractC27565i {

        /* JADX INFO: renamed from: a */
        public final Throwable f193306a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Throwable error) {
            super(0);
            Intrinsics.m151744j(error, "error");
            this.f193306a = error;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && Intrinsics.m151739e(this.f193306a, ((d) obj).f193306a);
        }

        public final int hashCode() {
            return this.f193306a.hashCode();
        }

        public final String toString() {
            return C27057n.m166929a(new StringBuilder("ProcessAuthSessionBroken(error="), this.f193306a, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.i$e */
    public static final class e extends AbstractC27565i {

        /* JADX INFO: renamed from: a */
        public static final e f193307a = new e();

        public e() {
            super(0);
        }

        public final String toString() {
            return "Action.ProcessAuthSuccess";
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.i$f */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class f extends AbstractC27565i {

        /* JADX INFO: renamed from: a */
        public static final f f193308a = new f();

        public f() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.i$g */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class g extends AbstractC27565i {

        /* JADX INFO: renamed from: a */
        public final AbstractC27374e.e f193309a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(AbstractC27374e.e authTypeState) {
            super(0);
            Intrinsics.m151744j(authTypeState, "authTypeState");
            this.f193309a = authTypeState;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof g) && Intrinsics.m151739e(this.f193309a, ((g) obj).f193309a);
        }

        public final int hashCode() {
            return this.f193309a.hashCode();
        }

        public final String toString() {
            return "ProcessAuthWrongAnswer(authTypeState=" + this.f193309a + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.i$h */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class h extends AbstractC27565i {

        /* JADX INFO: renamed from: a */
        public final boolean f193310a;

        /* JADX INFO: renamed from: b */
        public final Amount f193311b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Amount amount, boolean z2) {
            super(0);
            Intrinsics.m151744j(amount, "amount");
            this.f193310a = z2;
            this.f193311b = amount;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return this.f193310a == hVar.f193310a && Intrinsics.m151739e(this.f193311b, hVar.f193311b);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v4 */
        public final int hashCode() {
            boolean z2 = this.f193310a;
            ?? r2 = z2;
            if (z2) {
                r2 = 1;
            }
            return this.f193311b.hashCode() + (r2 * 31);
        }

        public final String toString() {
            return "Start(linkWalletToApp=" + this.f193310a + ", amount=" + this.f193311b + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.i$i */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class i extends AbstractC27565i {

        /* JADX INFO: renamed from: a */
        public final Throwable f193312a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Throwable error) {
            super(0);
            Intrinsics.m151744j(error, "error");
            this.f193312a = error;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof i) && Intrinsics.m151739e(this.f193312a, ((i) obj).f193312a);
        }

        public final int hashCode() {
            return this.f193312a.hashCode();
        }

        public final String toString() {
            return C27057n.m166929a(new StringBuilder("StartFailed(error="), this.f193312a, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.i$j */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class j extends AbstractC27565i {

        /* JADX INFO: renamed from: a */
        public final AbstractC27374e.e f193313a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(AbstractC27374e.e authTypeState) {
            super(0);
            Intrinsics.m151744j(authTypeState, "authTypeState");
            this.f193313a = authTypeState;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof j) && Intrinsics.m151739e(this.f193313a, ((j) obj).f193313a);
        }

        public final int hashCode() {
            return this.f193313a.hashCode();
        }

        public final String toString() {
            return "StartSuccess(authTypeState=" + this.f193313a + ')';
        }
    }

    public AbstractC27565i() {
    }

    public /* synthetic */ AbstractC27565i(int i3) {
        this();
    }
}
