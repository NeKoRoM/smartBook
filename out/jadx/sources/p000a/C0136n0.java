package p000a;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import spay.sdk.domain.model.response.PaymentTokenResponseBody;

/* JADX INFO: renamed from: a.n0 */
/* JADX INFO: loaded from: classes12.dex */
public final class C0136n0 implements InterfaceC0137n1<PaymentTokenResponseBody> {

    /* JADX INFO: renamed from: a */
    @SerializedName("paymentToken")
    @Nullable
    private final String f751a;

    /* JADX INFO: renamed from: b */
    @SerializedName("initiateBankInvoiceId")
    @Nullable
    private final String f752b;

    @Override // p000a.InterfaceC0137n1
    /* JADX INFO: renamed from: a */
    public final Object mo18a() {
        String str = this.f751a;
        if (str != null) {
            return new PaymentTokenResponseBody(str, this.f752b);
        }
        throw new C0177r1("paymentToken");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0136n0)) {
            return false;
        }
        C0136n0 c0136n0 = (C0136n0) obj;
        return Intrinsics.m151739e(this.f751a, c0136n0.f751a) && Intrinsics.m151739e(this.f752b, c0136n0.f752b);
    }

    public final int hashCode() {
        String str = this.f751a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f752b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PaymentTokenResponseBodyDto(paymentToken=");
        sb.append(this.f751a);
        sb.append(", initiateBankInvoiceId=");
        return C0245y.m153a(sb, this.f752b, ')');
    }
}
