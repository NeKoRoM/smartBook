package ru.yoomoney.sdk.kassa.payments.unbind;

import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;
import ru.yoomoney.sdk.kassa.payments.model.LinkedCard;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.s */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC27812s {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.s$a */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class a extends AbstractC27812s {

        /* JADX INFO: renamed from: a */
        public final C27421y f193985a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C27421y instrumentBankCard) {
            super(0);
            Intrinsics.m151744j(instrumentBankCard, "instrumentBankCard");
            this.f193985a = instrumentBankCard;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.m151739e(this.f193985a, ((a) obj).f193985a);
        }

        public final int hashCode() {
            return this.f193985a.hashCode();
        }

        public final String toString() {
            return "ContentLinkedBankCard(instrumentBankCard=" + this.f193985a + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.s$b */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class b extends AbstractC27812s {

        /* JADX INFO: renamed from: a */
        public final LinkedCard f193986a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(LinkedCard linkedCard) {
            super(0);
            Intrinsics.m151744j(linkedCard, "linkedCard");
            this.f193986a = linkedCard;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.m151739e(this.f193986a, ((b) obj).f193986a);
        }

        public final int hashCode() {
            return this.f193986a.hashCode();
        }

        public final String toString() {
            return "ContentLinkedWallet(linkedCard=" + this.f193986a + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.s$c */
    public static final class c extends AbstractC27812s {

        /* JADX INFO: renamed from: a */
        public static final c f193987a = new c();

        public c() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.s$d */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class d extends AbstractC27812s {

        /* JADX INFO: renamed from: a */
        public final C27421y f193988a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C27421y instrumentBankCard) {
            super(0);
            Intrinsics.m151744j(instrumentBankCard, "instrumentBankCard");
            this.f193988a = instrumentBankCard;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof d) && Intrinsics.m151739e(this.f193988a, ((d) obj).f193988a);
        }

        public final int hashCode() {
            return this.f193988a.hashCode();
        }

        public final String toString() {
            return "LoadingUnbinding(instrumentBankCard=" + this.f193988a + ')';
        }
    }

    public AbstractC27812s() {
    }

    public /* synthetic */ AbstractC27812s(int i3) {
        this();
    }
}
