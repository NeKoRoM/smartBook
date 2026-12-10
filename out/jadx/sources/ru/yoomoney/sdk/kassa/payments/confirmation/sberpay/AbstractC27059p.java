package ru.yoomoney.sdk.kassa.payments.confirmation.sberpay;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.p */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractC27059p {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.p$a */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class a extends AbstractC27059p {

        /* JADX INFO: renamed from: a */
        public final Throwable f191870a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Throwable throwable) {
            super(0);
            Intrinsics.m151744j(throwable, "throwable");
            this.f191870a = throwable;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.m151739e(this.f191870a, ((a) obj).f191870a);
        }

        public final int hashCode() {
            return this.f191870a.hashCode();
        }

        public final String toString() {
            return C27057n.m166929a(new StringBuilder("LoadSberPayInfoFailed(throwable="), this.f191870a, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.p$b */
    public static final class b extends AbstractC27059p {

        /* JADX INFO: renamed from: a */
        public static final b f191871a = new b();

        public b() {
            super(0);
        }
    }

    public AbstractC27059p() {
    }

    public /* synthetic */ AbstractC27059p(int i3) {
        this();
    }
}
