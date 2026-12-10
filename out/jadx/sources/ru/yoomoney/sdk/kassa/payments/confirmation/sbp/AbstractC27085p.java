package ru.yoomoney.sdk.kassa.payments.confirmation.sbp;

import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.kassa.payments.confirmation.sberpay.C27057n;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.p */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC27085p {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.p$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class a extends AbstractC27085p {

        /* JADX INFO: renamed from: a */
        public static final a f191965a = new a();

        public a() {
            super(0);
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.p$b */
    public static final class b extends AbstractC27085p {

        /* JADX INFO: renamed from: a */
        public final Throwable f191966a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Throwable throwable) {
            super(0);
            Intrinsics.m151744j(throwable, "throwable");
            this.f191966a = throwable;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && Intrinsics.m151739e(this.f191966a, ((b) obj).f191966a);
        }

        public final int hashCode() {
            return this.f191966a.hashCode();
        }

        public final String toString() {
            return C27057n.m166929a(new StringBuilder("LoadingDataFailed(throwable="), this.f191966a, ')');
        }
    }

    public AbstractC27085p() {
    }

    public /* synthetic */ AbstractC27085p(int i3) {
        this();
    }
}
