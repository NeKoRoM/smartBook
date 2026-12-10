package p000a;

import kotlin.jvm.internal.Intrinsics;
import spay.sdk.domain.model.response.PaymentTokenResponseBody;
import spay.sdk.domain.model.response.SPayApiError;

/* JADX INFO: renamed from: a.p8 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC0164p8 {

    /* JADX INFO: renamed from: a.p8$a */
    public static final class a extends AbstractC0164p8 {

        /* JADX INFO: renamed from: a */
        public final SPayApiError f904a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SPayApiError SPayApiError) {
            super(0);
            Intrinsics.m151744j(SPayApiError, "SPayApiError");
            this.f904a = SPayApiError;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && Intrinsics.m151739e(this.f904a, ((a) obj).f904a);
        }

        public final int hashCode() {
            return this.f904a.hashCode();
        }

        public final String toString() {
            return "Error(SPayApiError=" + this.f904a + ')';
        }
    }

    /* JADX INFO: renamed from: a.p8$b */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class b extends AbstractC0164p8 {

        /* JADX INFO: renamed from: a */
        public final PaymentTokenResponseBody f905a;

        /* JADX INFO: renamed from: b */
        public final boolean f906b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(PaymentTokenResponseBody paymentTokenResponseBody, boolean z2) {
            super(0);
            Intrinsics.m151744j(paymentTokenResponseBody, "paymentTokenResponseBody");
            this.f905a = paymentTokenResponseBody;
            this.f906b = z2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.m151739e(this.f905a, bVar.f905a) && this.f906b == bVar.f906b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v3 */
        public final int hashCode() {
            int iHashCode = this.f905a.hashCode() * 31;
            boolean z2 = this.f906b;
            ?? r2 = z2;
            if (z2) {
                r2 = 1;
            }
            return iHashCode + r2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Success(paymentTokenResponseBody=");
            sb.append(this.f905a);
            sb.append(", isBnplFailed=");
            return C0225w.m145a(sb, this.f906b, ')');
        }
    }

    public AbstractC0164p8() {
    }

    public /* synthetic */ AbstractC0164p8(int i3) {
        this();
    }
}
