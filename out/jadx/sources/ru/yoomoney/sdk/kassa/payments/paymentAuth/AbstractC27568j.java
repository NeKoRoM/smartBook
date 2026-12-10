package ru.yoomoney.sdk.kassa.payments.paymentAuth;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.j */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC27568j {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.j$a */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class a extends AbstractC27568j {

        /* JADX INFO: renamed from: a */
        public final Integer f193318a;

        /* JADX INFO: renamed from: b */
        public final Integer f193319b;

        public a(Integer num, Integer num2) {
            super(0);
            this.f193318a = num;
            this.f193319b = num2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m151739e(this.f193318a, aVar.f193318a) && Intrinsics.m151739e(this.f193319b, aVar.f193319b);
        }

        public final int hashCode() {
            Integer num = this.f193318a;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            Integer num2 = this.f193319b;
            return iHashCode + (num2 != null ? num2.hashCode() : 0);
        }

        public final String toString() {
            return "Effect.ProcessAuthWrongAnswer";
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentAuth.j$b */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class b extends AbstractC27568j {

        /* JADX INFO: renamed from: a */
        public static final b f193320a = new b();

        public b() {
            super(0);
        }

        public final String toString() {
            return "Effect.ShowSuccess";
        }
    }

    public AbstractC27568j() {
    }

    public /* synthetic */ AbstractC27568j(int i3) {
        this();
    }
}
