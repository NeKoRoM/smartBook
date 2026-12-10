package ru.yoomoney.sdk.kassa.payments.unbind;

import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.r */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractC27811r {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.r$a */
    /* JADX INFO: loaded from: classes.dex */
    public static final class a extends AbstractC27811r {

        /* JADX INFO: renamed from: a */
        public final C27421y f193983a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C27421y instrumentBankCard) {
            super(0);
            Intrinsics.m151744j(instrumentBankCard, "instrumentBankCard");
            this.f193983a = instrumentBankCard;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.m151739e(this.f193983a, ((a) obj).f193983a);
        }

        public final int hashCode() {
            return this.f193983a.hashCode();
        }

        public final String toString() {
            return "UnbindComplete(instrumentBankCard=" + this.f193983a + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.r$b */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class b extends AbstractC27811r {

        /* JADX INFO: renamed from: a */
        public final C27421y f193984a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C27421y instrumentBankCard) {
            super(0);
            Intrinsics.m151744j(instrumentBankCard, "instrumentBankCard");
            this.f193984a = instrumentBankCard;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.m151739e(this.f193984a, ((b) obj).f193984a);
        }

        public final int hashCode() {
            return this.f193984a.hashCode();
        }

        public final String toString() {
            return "UnbindFailed(instrumentBankCard=" + this.f193984a + ')';
        }
    }

    public AbstractC27811r() {
    }

    public /* synthetic */ AbstractC27811r(int i3) {
        this();
    }
}
