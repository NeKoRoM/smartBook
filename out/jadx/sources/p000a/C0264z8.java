package p000a;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import spay.sdk.domain.model.response.PaymentOrderResponseBody;

/* JADX INFO: renamed from: a.z8 */
/* JADX INFO: loaded from: classes13.dex */
public final class C0264z8 implements InterfaceC0137n1<PaymentOrderResponseBody> {

    /* JADX INFO: renamed from: a */
    @SerializedName("operationId")
    @Nullable
    private final String f1344a;

    /* JADX INFO: renamed from: b */
    @SerializedName("errorCode")
    @Nullable
    private final String f1345b;

    /* JADX INFO: renamed from: c */
    @SerializedName("description")
    @Nullable
    private final String f1346c;

    /* JADX INFO: renamed from: d */
    @SerializedName("info")
    @Nullable
    private final String f1347d;

    /* JADX INFO: renamed from: e */
    @SerializedName("formUrl")
    @Nullable
    private final String f1348e;

    /* JADX INFO: renamed from: f */
    @SerializedName("redirect")
    @Nullable
    private final String f1349f;

    /* JADX INFO: renamed from: g */
    @SerializedName("termUrl")
    @Nullable
    private final String f1350g;

    /* JADX INFO: renamed from: h */
    @SerializedName("acsUrl")
    @Nullable
    private final String f1351h;

    /* JADX INFO: renamed from: i */
    @SerializedName("paReq")
    @Nullable
    private final String f1352i;

    /* JADX INFO: renamed from: j */
    @SerializedName("cReq")
    @Nullable
    private final String f1353j;

    /* JADX INFO: renamed from: k */
    @SerializedName("threeDSMethodUrl")
    @Nullable
    private final String f1354k;

    /* JADX INFO: renamed from: l */
    @SerializedName("threeDSMethodNotificationUrl")
    @Nullable
    private final String f1355l;

    /* JADX INFO: renamed from: m */
    @SerializedName("threeDSServerTransId")
    @Nullable
    private final String f1356m;

    /* JADX INFO: renamed from: n */
    @SerializedName("threeDSMethodData")
    @Nullable
    private final String f1357n;

    /* JADX INFO: renamed from: o */
    @SerializedName("acsRenderingType")
    @Nullable
    private final String f1358o;

    /* JADX INFO: renamed from: p */
    @SerializedName("acsSignedContent")
    @Nullable
    private final String f1359p;

    @Override // p000a.InterfaceC0137n1
    /* JADX INFO: renamed from: a */
    public final Object mo18a() {
        return new PaymentOrderResponseBody(this.f1344a, this.f1345b, this.f1346c, this.f1347d, this.f1348e, this.f1349f, this.f1350g, this.f1351h, this.f1352i, this.f1353j, this.f1354k, this.f1355l, this.f1356m, this.f1357n, this.f1358o, this.f1359p);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0264z8)) {
            return false;
        }
        C0264z8 c0264z8 = (C0264z8) obj;
        return Intrinsics.m151739e(this.f1344a, c0264z8.f1344a) && Intrinsics.m151739e(this.f1345b, c0264z8.f1345b) && Intrinsics.m151739e(this.f1346c, c0264z8.f1346c) && Intrinsics.m151739e(this.f1347d, c0264z8.f1347d) && Intrinsics.m151739e(this.f1348e, c0264z8.f1348e) && Intrinsics.m151739e(this.f1349f, c0264z8.f1349f) && Intrinsics.m151739e(this.f1350g, c0264z8.f1350g) && Intrinsics.m151739e(this.f1351h, c0264z8.f1351h) && Intrinsics.m151739e(this.f1352i, c0264z8.f1352i) && Intrinsics.m151739e(this.f1353j, c0264z8.f1353j) && Intrinsics.m151739e(this.f1354k, c0264z8.f1354k) && Intrinsics.m151739e(this.f1355l, c0264z8.f1355l) && Intrinsics.m151739e(this.f1356m, c0264z8.f1356m) && Intrinsics.m151739e(this.f1357n, c0264z8.f1357n) && Intrinsics.m151739e(this.f1358o, c0264z8.f1358o) && Intrinsics.m151739e(this.f1359p, c0264z8.f1359p);
    }

    public final int hashCode() {
        String str = this.f1344a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f1345b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f1346c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f1347d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f1348e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f1349f;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f1350g;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.f1351h;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.f1352i;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.f1353j;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.f1354k;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.f1355l;
        int iHashCode12 = (iHashCode11 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.f1356m;
        int iHashCode13 = (iHashCode12 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.f1357n;
        int iHashCode14 = (iHashCode13 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.f1358o;
        int iHashCode15 = (iHashCode14 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.f1359p;
        return iHashCode15 + (str16 != null ? str16.hashCode() : 0);
    }

    public final String toString() {
        return "PaymentOrderResponseBodyDto(operationId=" + this.f1344a + ", errorCode=" + this.f1345b + ", description=" + this.f1346c + ", info=" + this.f1347d + ", formUrl=" + this.f1348e + ", redirect=" + this.f1349f + ", termUrl=" + this.f1350g + ", acsUrl=" + this.f1351h + ", paReq=" + this.f1352i + ", cReq=" + this.f1353j + ", threeDSMethodUrl=" + this.f1354k + ", threeDSMethodNotificationUrl=" + this.f1355l + ", threeDSServerTransId=" + this.f1356m + ", threeDSMethodData=" + this.f1357n + ", acsRenderingType=" + this.f1358o + ", acsSignedContent=" + this.f1359p + ')';
    }
}
