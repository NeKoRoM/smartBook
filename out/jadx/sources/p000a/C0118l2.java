package p000a;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import spay.sdk.domain.model.response.OrderAmount;

/* JADX INFO: renamed from: a.l2 */
/* JADX INFO: loaded from: classes13.dex */
public final class C0118l2 implements InterfaceC0137n1<OrderAmount> {

    /* JADX INFO: renamed from: a */
    @SerializedName("amount")
    @Nullable
    private final Integer f650a;

    /* JADX INFO: renamed from: b */
    @SerializedName("currency")
    @Nullable
    private final String f651b;

    @Override // p000a.InterfaceC0137n1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final OrderAmount mo18a() {
        String str;
        Integer num = this.f650a;
        String str2 = this.f651b;
        if (str2 != null) {
            Intrinsics.m151744j(str2, "<this>");
            str = Intrinsics.m151739e(str2, "643") ? "₽" : "";
        } else {
            str = null;
        }
        return new OrderAmount(num, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0118l2)) {
            return false;
        }
        C0118l2 c0118l2 = (C0118l2) obj;
        return Intrinsics.m151739e(this.f650a, c0118l2.f650a) && Intrinsics.m151739e(this.f651b, c0118l2.f651b);
    }

    public final int hashCode() {
        Integer num = this.f650a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.f651b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OrderAmountDto(amount=");
        sb.append(this.f650a);
        sb.append(", currency=");
        return C0245y.m153a(sb, this.f651b, ')');
    }
}
