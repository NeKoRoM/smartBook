package p000a;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import spay.sdk.domain.model.response.PaymentPlanBnplResponseBody;
import spay.sdk.domain.model.response.bnpl.ButtonBnpl;

/* JADX INFO: renamed from: a.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C0165q implements InterfaceC0137n1<PaymentPlanBnplResponseBody> {

    /* JADX INFO: renamed from: a */
    @SerializedName("buttonBnpl")
    @Nullable
    private final C0089i3 f907a;

    /* JADX INFO: renamed from: b */
    @SerializedName("offerUrl")
    @Nullable
    private final String f908b;

    /* JADX INFO: renamed from: c */
    @SerializedName("offerText")
    @Nullable
    private final String f909c;

    /* JADX INFO: renamed from: d */
    @SerializedName("isBnplEnabled")
    @Nullable
    private final Boolean f910d;

    /* JADX INFO: renamed from: e */
    @SerializedName("graphBnpl")
    @Nullable
    private final C0145o f911e;

    @Override // p000a.InterfaceC0137n1
    /* JADX INFO: renamed from: a */
    public final Object mo18a() {
        C0089i3 c0089i3 = this.f907a;
        ButtonBnpl buttonBnplMo18a = c0089i3 != null ? c0089i3.mo18a() : null;
        String str = this.f908b;
        String str2 = this.f909c;
        Boolean bool = this.f910d;
        if (bool == null) {
            throw new C0177r1("isBnplEnabled");
        }
        boolean zBooleanValue = bool.booleanValue();
        C0145o c0145o = this.f911e;
        return new PaymentPlanBnplResponseBody(buttonBnplMo18a, str, str2, zBooleanValue, c0145o != null ? c0145o.mo18a() : null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0165q)) {
            return false;
        }
        C0165q c0165q = (C0165q) obj;
        return Intrinsics.m151739e(this.f907a, c0165q.f907a) && Intrinsics.m151739e(this.f908b, c0165q.f908b) && Intrinsics.m151739e(this.f909c, c0165q.f909c) && Intrinsics.m151739e(this.f910d, c0165q.f910d) && Intrinsics.m151739e(this.f911e, c0165q.f911e);
    }

    public final int hashCode() {
        C0089i3 c0089i3 = this.f907a;
        int iHashCode = (c0089i3 == null ? 0 : c0089i3.hashCode()) * 31;
        String str = this.f908b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f909c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.f910d;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        C0145o c0145o = this.f911e;
        return iHashCode4 + (c0145o != null ? c0145o.hashCode() : 0);
    }

    public final String toString() {
        return "PaymentPlanBnplResponseBodyDto(buttonBnpl=" + this.f907a + ", offerUrl=" + this.f908b + ", offerText=" + this.f909c + ", isBnplEnabled=" + this.f910d + ", graphBnpl=" + this.f911e + ')';
    }
}
