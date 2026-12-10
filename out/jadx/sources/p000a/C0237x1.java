package p000a;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import spay.sdk.domain.model.response.bnpl.BnplPayment;

/* JADX INFO: renamed from: a.x1 */
/* JADX INFO: loaded from: classes12.dex */
public final class C0237x1 implements InterfaceC0137n1<BnplPayment> {

    /* JADX INFO: renamed from: a */
    @SerializedName("date")
    @Nullable
    private final String f1264a;

    /* JADX INFO: renamed from: b */
    @SerializedName("amount")
    @Nullable
    private final Long f1265b;

    /* JADX INFO: renamed from: c */
    @SerializedName("currencyCode")
    @Nullable
    private final String f1266c;

    @Override // p000a.InterfaceC0137n1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final BnplPayment mo18a() {
        String str = this.f1264a;
        if (str == null) {
            throw new C0177r1("date");
        }
        Long l2 = this.f1265b;
        if (l2 == null) {
            throw new C0177r1("amount");
        }
        long jLongValue = l2.longValue();
        String str2 = this.f1266c;
        if (str2 != null) {
            return new BnplPayment(str, jLongValue, str2);
        }
        throw new C0177r1("currencyCode");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0237x1)) {
            return false;
        }
        C0237x1 c0237x1 = (C0237x1) obj;
        return Intrinsics.m151739e(this.f1264a, c0237x1.f1264a) && Intrinsics.m151739e(this.f1265b, c0237x1.f1265b) && Intrinsics.m151739e(this.f1266c, c0237x1.f1266c);
    }

    public final int hashCode() {
        String str = this.f1264a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l2 = this.f1265b;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str2 = this.f1266c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BnplPaymentDto(date=");
        sb.append(this.f1264a);
        sb.append(", amount=");
        sb.append(this.f1265b);
        sb.append(", currencyCode=");
        return C0245y.m153a(sb, this.f1266c, ')');
    }
}
