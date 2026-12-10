package ru.yoomoney.sdk.kassa.payments.confirmation.sbp;

import kotlin.jvm.internal.Intrinsics;
import p000a.C0229w3;
import p000a.C0245y;
import ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.C27057n;
import ru.yoomoney.sdk.kassa.payments.model.EnumC27373d0;
import ru.yoomoney.sdk.kassa.payments.model.EnumC27414t0;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.n */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC27083n {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.n$a */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class a extends AbstractC27083n {

        /* JADX INFO: renamed from: a */
        public final String f191953a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String confirmationData) {
            super(0);
            Intrinsics.m151744j(confirmationData, "confirmationData");
            this.f191953a = confirmationData;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.m151739e(this.f191953a, ((a) obj).f191953a);
        }

        public final int hashCode() {
            return this.f191953a.hashCode();
        }

        public final String toString() {
            return C0245y.m153a(new StringBuilder("GetConfirmationDetails(confirmationData="), this.f191953a, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.n$b */
    public static final class b extends AbstractC27083n {

        /* JADX INFO: renamed from: a */
        public final Throwable f191954a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Throwable throwable) {
            super(0);
            Intrinsics.m151744j(throwable, "throwable");
            this.f191954a = throwable;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.m151739e(this.f191954a, ((b) obj).f191954a);
        }

        public final int hashCode() {
            return this.f191954a.hashCode();
        }

        public final String toString() {
            return C27057n.m166929a(new StringBuilder("GetConfirmationDetailsFailed(throwable="), this.f191954a, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.n$c */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class c extends AbstractC27083n {

        /* JADX INFO: renamed from: a */
        public final String f191955a;

        /* JADX INFO: renamed from: b */
        public final String f191956b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String paymentId, String confirmationUrl) {
            super(0);
            Intrinsics.m151744j(paymentId, "paymentId");
            Intrinsics.m151744j(confirmationUrl, "confirmationUrl");
            this.f191955a = paymentId;
            this.f191956b = confirmationUrl;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return Intrinsics.m151739e(this.f191955a, cVar.f191955a) && Intrinsics.m151739e(this.f191956b, cVar.f191956b);
        }

        public final int hashCode() {
            return this.f191956b.hashCode() + (this.f191955a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("GetConfirmationDetailsSuccess(paymentId=");
            sb.append(this.f191955a);
            sb.append(", confirmationUrl=");
            return C0245y.m153a(sb, this.f191956b, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.n$d */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class d extends AbstractC27083n {

        /* JADX INFO: renamed from: a */
        public final Throwable f191957a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Throwable throwable) {
            super(0);
            Intrinsics.m151744j(throwable, "throwable");
            this.f191957a = throwable;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && Intrinsics.m151739e(this.f191957a, ((d) obj).f191957a);
        }

        public final int hashCode() {
            return this.f191957a.hashCode();
        }

        public final String toString() {
            return C27057n.m166929a(new StringBuilder("GetPaymentDetailsFailed(throwable="), this.f191957a, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.n$e */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class e extends AbstractC27083n {

        /* JADX INFO: renamed from: a */
        public final String f191958a;

        /* JADX INFO: renamed from: b */
        public final String f191959b;

        /* JADX INFO: renamed from: c */
        public final EnumC27373d0 f191960c;

        /* JADX INFO: renamed from: d */
        public final EnumC27414t0 f191961d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String confirmationUrl, String paymentId, EnumC27373d0 status, EnumC27414t0 enumC27414t0) {
            super(0);
            Intrinsics.m151744j(confirmationUrl, "confirmationUrl");
            Intrinsics.m151744j(paymentId, "paymentId");
            Intrinsics.m151744j(status, "status");
            this.f191958a = confirmationUrl;
            this.f191959b = paymentId;
            this.f191960c = status;
            this.f191961d = enumC27414t0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return Intrinsics.m151739e(this.f191958a, eVar.f191958a) && Intrinsics.m151739e(this.f191959b, eVar.f191959b) && this.f191960c == eVar.f191960c && this.f191961d == eVar.f191961d;
        }

        public final int hashCode() {
            int iHashCode = (this.f191960c.hashCode() + C0229w3.m149a(this.f191959b, this.f191958a.hashCode() * 31, 31)) * 31;
            EnumC27414t0 enumC27414t0 = this.f191961d;
            return iHashCode + (enumC27414t0 == null ? 0 : enumC27414t0.hashCode());
        }

        public final String toString() {
            return "GetPaymentDetailsSuccess(confirmationUrl=" + this.f191958a + ", paymentId=" + this.f191959b + ", status=" + this.f191960c + ", userPaymentProcess=" + this.f191961d + ')';
        }
    }

    public AbstractC27083n() {
    }

    public /* synthetic */ AbstractC27083n(int i3) {
        this();
    }
}
