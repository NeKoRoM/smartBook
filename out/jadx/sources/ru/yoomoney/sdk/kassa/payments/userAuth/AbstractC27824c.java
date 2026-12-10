package ru.yoomoney.sdk.kassa.payments.userAuth;

import kotlin.jvm.internal.Intrinsics;
import p000a.C0225w;
import p000a.C0245y;
import ru.yoomoney.sdk.auth.api.account.model.UserAccount;
import ru.yoomoney.sdk.kassa.payments.metrics.AbstractC27357z;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.c */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC27824c {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.c$a */
    /* JADX INFO: loaded from: classes.dex */
    public static final class a extends AbstractC27824c {

        /* JADX INFO: renamed from: a */
        public static final a f194031a = new a();

        public a() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.c$b */
    public static final class b extends AbstractC27824c {

        /* JADX INFO: renamed from: a */
        public static final b f194032a = new b();

        public b() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.c$c */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class c extends AbstractC27824c {

        /* JADX INFO: renamed from: a */
        public static final c f194033a = new c();

        public c() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.c$d */
    public static final class d extends AbstractC27824c {

        /* JADX INFO: renamed from: a */
        public final String f194034a;

        /* JADX INFO: renamed from: b */
        public final UserAccount f194035b;

        /* JADX INFO: renamed from: c */
        public final String f194036c;

        /* JADX INFO: renamed from: d */
        public final AbstractC27357z f194037d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, UserAccount userAccount, String str2, AbstractC27357z typeAuth) {
            super(0);
            Intrinsics.m151744j(typeAuth, "typeAuth");
            this.f194034a = str;
            this.f194035b = userAccount;
            this.f194036c = str2;
            this.f194037d = typeAuth;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return Intrinsics.m151739e(this.f194034a, dVar.f194034a) && Intrinsics.m151739e(this.f194035b, dVar.f194035b) && Intrinsics.m151739e(this.f194036c, dVar.f194036c) && Intrinsics.m151739e(this.f194037d, dVar.f194037d);
        }

        public final int hashCode() {
            String str = this.f194034a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            UserAccount userAccount = this.f194035b;
            int iHashCode2 = (iHashCode + (userAccount == null ? 0 : userAccount.hashCode())) * 31;
            String str2 = this.f194036c;
            return this.f194037d.hashCode() + ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31);
        }

        public final String toString() {
            return "Authorized(token=" + this.f194034a + ", userAccount=" + this.f194035b + ", tmxSessionId=" + this.f194036c + ", typeAuth=" + this.f194037d + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.c$e */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class e extends AbstractC27824c {

        /* JADX INFO: renamed from: a */
        public final String f194038a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String cryptogram) {
            super(0);
            Intrinsics.m151744j(cryptogram, "cryptogram");
            this.f194038a = cryptogram;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && Intrinsics.m151739e(this.f194038a, ((e) obj).f194038a);
        }

        public final int hashCode() {
            return this.f194038a.hashCode();
        }

        public final String toString() {
            return C0245y.m153a(new StringBuilder("GetTransferData(cryptogram="), this.f194038a, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.userAuth.c$f */
    /* JADX INFO: loaded from: classes.dex */
    public static final class f extends AbstractC27824c {

        /* JADX INFO: renamed from: a */
        public final boolean f194039a;

        public f(boolean z2) {
            super(0);
            this.f194039a = z2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof f) && this.f194039a == ((f) obj).f194039a;
        }

        public final int hashCode() {
            boolean z2 = this.f194039a;
            if (z2) {
                return 1;
            }
            return z2 ? 1 : 0;
        }

        public final String toString() {
            return C0225w.m145a(new StringBuilder("RequireAuth(isYooMoneyCouldBeOpened="), this.f194039a, ')');
        }
    }

    public AbstractC27824c() {
    }

    public /* synthetic */ AbstractC27824c(int i3) {
        this();
    }
}
