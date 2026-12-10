package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import kotlin.jvm.internal.Intrinsics;
import p000a.C0245y;
import ru.yoomoney.sdk.kassa.payments.model.AbstractC27367a0;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;
import ru.yoomoney.sdk.kassa.payments.payment.tokenize.AbstractC27521c;
import ru.yoomoney.sdk.kassa.payments.payment.tokenize.C27522d;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.i */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC27650i {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.i$a */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class a extends AbstractC27650i {

        /* JADX INFO: renamed from: a */
        public static final a f193570a = new a();

        public a() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.i$b */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class b extends AbstractC27650i {

        /* JADX INFO: renamed from: a */
        public static final b f193571a = new b();

        public b() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.i$c */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class c extends AbstractC27650i {

        /* JADX INFO: renamed from: a */
        public final int f193572a;

        /* JADX INFO: renamed from: b */
        public final String f193573b;

        public c(String str, int i3) {
            super(0);
            this.f193572a = i3;
            this.f193573b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f193572a == cVar.f193572a && Intrinsics.m151739e(this.f193573b, cVar.f193573b);
        }

        public final int hashCode() {
            int i3 = this.f193572a * 31;
            String str = this.f193573b;
            return i3 + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ShowContract(paymentOptionId=");
            sb.append(this.f193572a);
            sb.append(", instrumentId=");
            return C0245y.m153a(sb, this.f193573b, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.i$d */
    public static final class d extends AbstractC27650i {

        /* JADX INFO: renamed from: a */
        public final AbstractC27521c f193574a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C27522d tokenizeInputModel) {
            super(0);
            Intrinsics.m151744j(tokenizeInputModel, "tokenizeInputModel");
            this.f193574a = tokenizeInputModel;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && Intrinsics.m151739e(this.f193574a, ((d) obj).f193574a);
        }

        public final int hashCode() {
            return this.f193574a.hashCode();
        }

        public final String toString() {
            return "StartTokenization(tokenizeInputModel=" + this.f193574a + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.i$e */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class e extends AbstractC27650i {

        /* JADX INFO: renamed from: a */
        public final C27421y f193575a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C27421y instrumentBankCard) {
            super(0);
            Intrinsics.m151744j(instrumentBankCard, "instrumentBankCard");
            this.f193575a = instrumentBankCard;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof e) && Intrinsics.m151739e(this.f193575a, ((e) obj).f193575a);
        }

        public final int hashCode() {
            return this.f193575a.hashCode();
        }

        public final String toString() {
            return "UnbindFailed(instrumentBankCard=" + this.f193575a + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.i$f */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class f extends AbstractC27650i {

        /* JADX INFO: renamed from: a */
        public final C27421y f193576a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C27421y instrumentBankCard) {
            super(0);
            Intrinsics.m151744j(instrumentBankCard, "instrumentBankCard");
            this.f193576a = instrumentBankCard;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof f) && Intrinsics.m151739e(this.f193576a, ((f) obj).f193576a);
        }

        public final int hashCode() {
            return this.f193576a.hashCode();
        }

        public final String toString() {
            return "UnbindInstrument(instrumentBankCard=" + this.f193576a + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.i$g */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class g extends AbstractC27650i {

        /* JADX INFO: renamed from: a */
        public final AbstractC27367a0 f193577a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(AbstractC27367a0 paymentOption) {
            super(0);
            Intrinsics.m151744j(paymentOption, "paymentOption");
            this.f193577a = paymentOption;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof g) && Intrinsics.m151739e(this.f193577a, ((g) obj).f193577a);
        }

        public final int hashCode() {
            return this.f193577a.hashCode();
        }

        public final String toString() {
            return "UnbindLinkedCard(paymentOption=" + this.f193577a + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.i$h */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class h extends AbstractC27650i {

        /* JADX INFO: renamed from: a */
        public final C27421y f193578a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C27421y instrumentBankCard) {
            super(0);
            Intrinsics.m151744j(instrumentBankCard, "instrumentBankCard");
            this.f193578a = instrumentBankCard;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof h) && Intrinsics.m151739e(this.f193578a, ((h) obj).f193578a);
        }

        public final int hashCode() {
            return this.f193578a.hashCode();
        }

        public final String toString() {
            return "UnbindSuccess(instrumentBankCard=" + this.f193578a + ')';
        }
    }

    public AbstractC27650i() {
    }

    public /* synthetic */ AbstractC27650i(int i3) {
        this();
    }
}
