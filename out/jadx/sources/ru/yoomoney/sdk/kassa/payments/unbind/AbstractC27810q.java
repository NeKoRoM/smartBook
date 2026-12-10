package ru.yoomoney.sdk.kassa.payments.unbind;

import kotlin.jvm.internal.Intrinsics;
import p000a.C0245y;
import ru.yoomoney.sdk.kassa.payments.model.C27421y;
import ru.yoomoney.sdk.kassa.payments.model.LinkedCard;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.q */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC27810q {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.q$a */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class a extends AbstractC27810q {

        /* JADX INFO: renamed from: a */
        public final LinkedCard f193978a;

        /* JADX INFO: renamed from: b */
        public final C27421y f193979b;

        public a(LinkedCard linkedCard, C27421y c27421y) {
            super(0);
            this.f193978a = linkedCard;
            this.f193979b = c27421y;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m151739e(this.f193978a, aVar.f193978a) && Intrinsics.m151739e(this.f193979b, aVar.f193979b);
        }

        public final int hashCode() {
            LinkedCard linkedCard = this.f193978a;
            int iHashCode = (linkedCard == null ? 0 : linkedCard.hashCode()) * 31;
            C27421y c27421y = this.f193979b;
            return iHashCode + (c27421y != null ? c27421y.hashCode() : 0);
        }

        public final String toString() {
            return "StartDisplayData(linkedCard=" + this.f193978a + ", instrumentBankCard=" + this.f193979b + ')';
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.q$b */
    public static final class b extends AbstractC27810q {

        /* JADX INFO: renamed from: a */
        public final String f193980a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String instrumentId) {
            super(0);
            Intrinsics.m151744j(instrumentId, "instrumentId");
            this.f193980a = instrumentId;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.m151739e(this.f193980a, ((b) obj).f193980a);
        }

        public final int hashCode() {
            return this.f193980a.hashCode();
        }

        public final String toString() {
            return C0245y.m153a(new StringBuilder("StartUnbinding(instrumentId="), this.f193980a, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.q$c */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class c extends AbstractC27810q {

        /* JADX INFO: renamed from: a */
        public static final c f193981a = new c();

        public c() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.unbind.q$d */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class d extends AbstractC27810q {

        /* JADX INFO: renamed from: a */
        public static final d f193982a = new d();

        public d() {
            super(0);
        }
    }

    public AbstractC27810q() {
    }

    public /* synthetic */ AbstractC27810q(int i3) {
        this();
    }
}
