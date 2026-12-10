package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.C27057n;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27374e;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.k */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC27571k {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.k$a */
    public static final class a extends AbstractC27571k {

        /* JADX INFO: renamed from: a */
        public final AbstractC27374e.e f193322a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC27374e.e data) {
            super(0);
            Intrinsics.m151744j(data, "data");
            this.f193322a = data;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.m151739e(this.f193322a, ((a) obj).f193322a);
        }

        public final int hashCode() {
            return this.f193322a.hashCode();
        }

        public final String toString() {
            return "InputCode(data=" + this.f193322a + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.k$b */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class b extends AbstractC27571k {

        /* JADX INFO: renamed from: a */
        public final String f193323a;

        /* JADX INFO: renamed from: b */
        public final AbstractC27374e.e f193324b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String passphrase, AbstractC27374e.e data) {
            super(0);
            Intrinsics.m151744j(passphrase, "passphrase");
            Intrinsics.m151744j(data, "data");
            this.f193323a = passphrase;
            this.f193324b = data;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.m151739e(this.f193323a, bVar.f193323a) && Intrinsics.m151739e(this.f193324b, bVar.f193324b);
        }

        public final int hashCode() {
            return this.f193324b.hashCode() + (this.f193323a.hashCode() * 31);
        }

        public final String toString() {
            return "InputCodeProcess(passphrase=" + this.f193323a + ", data=" + this.f193324b + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.k$c */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class c extends AbstractC27571k {

        /* JADX INFO: renamed from: a */
        public final String f193325a;

        /* JADX INFO: renamed from: b */
        public final AbstractC27374e.e f193326b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String passphrase, AbstractC27374e.e data) {
            super(0);
            Intrinsics.m151744j(passphrase, "passphrase");
            Intrinsics.m151744j(data, "data");
            this.f193325a = passphrase;
            this.f193326b = data;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.m151739e(this.f193325a, cVar.f193325a) && Intrinsics.m151739e(this.f193326b, cVar.f193326b);
        }

        public final int hashCode() {
            return this.f193326b.hashCode() + (this.f193325a.hashCode() * 31);
        }

        public final String toString() {
            return "InputCodeVerifyExceeded(passphrase=" + this.f193325a + ", data=" + this.f193326b + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.k$d */
    /* JADX INFO: loaded from: classes2.dex */
    public static final class d extends AbstractC27571k {

        /* JADX INFO: renamed from: a */
        public static final d f193327a = new d();

        public d() {
            super(0);
        }

        public final String toString() {
            return "State.Loading";
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.k$e */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class e extends AbstractC27571k {

        /* JADX INFO: renamed from: a */
        public final AbstractC27374e.e f193328a;

        /* JADX INFO: renamed from: b */
        public final Throwable f193329b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(AbstractC27374e.e data, Throwable error) {
            super(0);
            Intrinsics.m151744j(data, "data");
            Intrinsics.m151744j(error, "error");
            this.f193328a = data;
            this.f193329b = error;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Intrinsics.m151739e(this.f193328a, eVar.f193328a) && Intrinsics.m151739e(this.f193329b, eVar.f193329b);
        }

        public final int hashCode() {
            return this.f193329b.hashCode() + (this.f193328a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ProcessError(data=");
            sb.append(this.f193328a);
            sb.append(", error=");
            return C27057n.m166929a(sb, this.f193329b, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.k$f */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class f extends AbstractC27571k {

        /* JADX INFO: renamed from: a */
        public final Throwable f193330a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Throwable error) {
            super(0);
            Intrinsics.m151744j(error, "error");
            this.f193330a = error;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof f) && Intrinsics.m151739e(this.f193330a, ((f) obj).f193330a);
        }

        public final int hashCode() {
            return this.f193330a.hashCode();
        }

        public final String toString() {
            return C27057n.m166929a(new StringBuilder("StartError(error="), this.f193330a, ')');
        }
    }

    public AbstractC27571k() {
    }

    public /* synthetic */ AbstractC27571k(int i3) {
        this();
    }
}
