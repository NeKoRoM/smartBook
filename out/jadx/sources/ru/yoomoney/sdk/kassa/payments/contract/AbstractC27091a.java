package ru.yoomoney.sdk.kassa.payments.contract;

import kotlin.jvm.internal.Intrinsics;
import p000a.C0225w;
import p000a.C0245y;
import ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.C27057n;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27369b0;
import ru.yoomoney.sdk.kassa.payments.model.C27406p0;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;
import ru.yoomoney.sdk.kassa.payments.payment.selectOption.C27518a;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.a */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC27091a {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.a$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class a extends AbstractC27091a {

        /* JADX INFO: renamed from: a */
        public final boolean f191997a;

        public a(boolean z2) {
            super(0);
            this.f191997a = z2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && this.f191997a == ((a) obj).f191997a;
        }

        public final int hashCode() {
            boolean z2 = this.f191997a;
            if (z2) {
                return 1;
            }
            return z2 ? 1 : 0;
        }

        public final String toString() {
            return C0225w.m145a(new StringBuilder("ChangeAllowWalletLinking(isAllowed="), this.f191997a, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.a$b */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class b extends AbstractC27091a {

        /* JADX INFO: renamed from: a */
        public final boolean f191998a;

        public b(boolean z2) {
            super(0);
            this.f191998a = z2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && this.f191998a == ((b) obj).f191998a;
        }

        public final int hashCode() {
            boolean z2 = this.f191998a;
            if (z2) {
                return 1;
            }
            return z2 ? 1 : 0;
        }

        public final String toString() {
            return C0225w.m145a(new StringBuilder("ChangeSavePaymentMethod(savePaymentMethod="), this.f191998a, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.a$c */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class c extends AbstractC27091a {

        /* JADX INFO: renamed from: a */
        public static final c f191999a = new c();

        public c() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.a$d */
    public static final class d extends AbstractC27091a {

        /* JADX INFO: renamed from: a */
        public final Throwable f192000a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C27406p0 error) {
            super(0);
            Intrinsics.m151744j(error, "error");
            this.f192000a = error;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && Intrinsics.m151739e(this.f192000a, ((d) obj).f192000a);
        }

        public final int hashCode() {
            return this.f192000a.hashCode();
        }

        public final String toString() {
            return C27057n.m166929a(new StringBuilder("LoadContractFailed(error="), this.f192000a, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.a$e */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class e extends AbstractC27091a {

        /* JADX INFO: renamed from: a */
        public final C27518a f192001a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C27518a outputModel) {
            super(0);
            Intrinsics.m151744j(outputModel, "outputModel");
            this.f192001a = outputModel;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && Intrinsics.m151739e(this.f192001a, ((e) obj).f192001a);
        }

        public final int hashCode() {
            return this.f192001a.hashCode();
        }

        public final String toString() {
            return "LoadContractSuccess(outputModel=" + this.f192001a + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.a$f */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class f extends AbstractC27091a {

        /* JADX INFO: renamed from: a */
        public static final f f192002a = new f();

        public f() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.a$g */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class g extends AbstractC27091a {

        /* JADX INFO: renamed from: a */
        public static final g f192003a = new g();

        public g() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.a$h */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class h extends AbstractC27091a {

        /* JADX INFO: renamed from: a */
        public final AbstractC27369b0 f192004a;

        public h(AbstractC27369b0 abstractC27369b0) {
            super(0);
            this.f192004a = abstractC27369b0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof h) && Intrinsics.m151739e(this.f192004a, ((h) obj).f192004a);
        }

        public final int hashCode() {
            AbstractC27369b0 abstractC27369b0 = this.f192004a;
            if (abstractC27369b0 == null) {
                return 0;
            }
            return abstractC27369b0.hashCode();
        }

        public final String toString() {
            return "Tokenize(paymentOptionInfo=" + this.f192004a + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.a$i */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class i extends AbstractC27091a {

        /* JADX INFO: renamed from: a */
        public static final i f192005a = new i();

        public i() {
            super(0);
        }

        public final String toString() {
            return "Action.TokenizeCancelled";
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.contract.a$j */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class j extends AbstractC27091a {

        /* JADX INFO: renamed from: a */
        public final C27421y f192006a;

        /* JADX INFO: renamed from: b */
        public final String f192007b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C27421y instrument, String str) {
            super(0);
            Intrinsics.m151744j(instrument, "instrument");
            this.f192006a = instrument;
            this.f192007b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return Intrinsics.m151739e(this.f192006a, jVar.f192006a) && Intrinsics.m151739e(this.f192007b, jVar.f192007b);
        }

        public final int hashCode() {
            int iHashCode = this.f192006a.hashCode() * 31;
            String str = this.f192007b;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("TokenizePaymentInstrument(instrument=");
            sb.append(this.f192006a);
            sb.append(", csc=");
            return C0245y.m153a(sb, this.f192007b, ')');
        }
    }

    public AbstractC27091a() {
    }

    public /* synthetic */ AbstractC27091a(int i3) {
        this();
    }
}
