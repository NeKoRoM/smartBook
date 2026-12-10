package ru.yoomoney.sdk.kassa.payments.confirmation.sbp;

import kotlin.jvm.internal.Intrinsics;
import p000a.C0245y;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.o */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC27084o {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.o$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class a extends AbstractC27084o {

        /* JADX INFO: renamed from: a */
        public final String f191962a;

        /* JADX INFO: renamed from: b */
        public final String f191963b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String confirmationUrl, String paymentId) {
            super(0);
            Intrinsics.m151744j(confirmationUrl, "confirmationUrl");
            Intrinsics.m151744j(paymentId, "paymentId");
            this.f191962a = confirmationUrl;
            this.f191963b = paymentId;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m151739e(this.f191962a, aVar.f191962a) && Intrinsics.m151739e(this.f191963b, aVar.f191963b);
        }

        public final int hashCode() {
            return this.f191963b.hashCode() + (this.f191962a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ContinueSBPConfirmation(confirmationUrl=");
            sb.append(this.f191962a);
            sb.append(", paymentId=");
            return C0245y.m153a(sb, this.f191963b, ')');
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.confirmation.sbp.o$b */
    public static final class b extends AbstractC27084o {

        /* JADX INFO: renamed from: a */
        public static final b f191964a = new b();

        public b() {
            super(0);
        }
    }

    public AbstractC27084o() {
    }

    public /* synthetic */ AbstractC27084o(int i3) {
        this();
    }
}
