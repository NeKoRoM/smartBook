package p000a;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.BankCardViewKt;
import spay.sdk.domain.model.response.PaymentToolInfo;

/* JADX INFO: renamed from: a.h1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0077h1 implements InterfaceC0137n1<PaymentToolInfo> {

    /* JADX INFO: renamed from: a */
    @SerializedName("productName")
    @Nullable
    private final String f453a;

    /* JADX INFO: renamed from: b */
    @SerializedName("paymentId")
    @Nullable
    private final Integer f454b;

    /* JADX INFO: renamed from: c */
    @SerializedName("priorityCard")
    @Nullable
    private final Boolean f455c;

    /* JADX INFO: renamed from: d */
    @SerializedName("paymentSourceType")
    @Nullable
    private final String f456d;

    /* JADX INFO: renamed from: e */
    @SerializedName("financialProductId")
    @Nullable
    private final String f457e;

    /* JADX INFO: renamed from: f */
    @SerializedName(BankCardViewKt.EXTRA_CARD_NUMBER)
    @Nullable
    private final String f458f;

    /* JADX INFO: renamed from: g */
    @SerializedName("paymentSystemType")
    @Nullable
    private final String f459g;

    /* JADX INFO: renamed from: h */
    @SerializedName("cardLogoUrl")
    @Nullable
    private final String f460h;

    @Override // p000a.InterfaceC0137n1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final PaymentToolInfo mo18a() {
        String str = this.f453a;
        if (str == null) {
            throw new C0177r1("productName");
        }
        Integer num = this.f454b;
        if (num == null) {
            throw new C0177r1("paymentId");
        }
        int iIntValue = num.intValue();
        Boolean bool = this.f455c;
        if (bool == null) {
            throw new C0177r1("priorityCard");
        }
        boolean zBooleanValue = bool.booleanValue();
        String str2 = this.f456d;
        if (str2 != null) {
            return new PaymentToolInfo(str, iIntValue, zBooleanValue, str2, this.f457e, this.f458f, this.f459g, this.f460h);
        }
        throw new C0177r1("paymentSourceType");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0077h1)) {
            return false;
        }
        C0077h1 c0077h1 = (C0077h1) obj;
        return Intrinsics.m151739e(this.f453a, c0077h1.f453a) && Intrinsics.m151739e(this.f454b, c0077h1.f454b) && Intrinsics.m151739e(this.f455c, c0077h1.f455c) && Intrinsics.m151739e(this.f456d, c0077h1.f456d) && Intrinsics.m151739e(this.f457e, c0077h1.f457e) && Intrinsics.m151739e(this.f458f, c0077h1.f458f) && Intrinsics.m151739e(this.f459g, c0077h1.f459g) && Intrinsics.m151739e(this.f460h, c0077h1.f460h);
    }

    public final int hashCode() {
        String str = this.f453a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.f454b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.f455c;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.f456d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f457e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f458f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f459g;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f460h;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PaymentToolInfoDto(productName=");
        sb.append(this.f453a);
        sb.append(", paymentId=");
        sb.append(this.f454b);
        sb.append(", priorityCard=");
        sb.append(this.f455c);
        sb.append(", paymentSourceType=");
        sb.append(this.f456d);
        sb.append(", financialProductId=");
        sb.append(this.f457e);
        sb.append(", cardNumber=");
        sb.append(this.f458f);
        sb.append(", paymentSystemType=");
        sb.append(this.f459g);
        sb.append(", cardLogoUrl=");
        return C0245y.m153a(sb, this.f460h, ')');
    }
}
