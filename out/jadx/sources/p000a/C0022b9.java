package p000a;

import com.google.gson.annotations.SerializedName;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import spay.sdk.domain.model.response.SessionIdResponseBody;

/* JADX INFO: renamed from: a.b9 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0022b9 implements InterfaceC0137n1<SessionIdResponseBody> {

    /* JADX INFO: renamed from: a */
    @SerializedName("deeplink")
    @Nullable
    private final String f110a;

    /* JADX INFO: renamed from: b */
    @SerializedName("state")
    @Nullable
    private final String f111b;

    /* JADX INFO: renamed from: c */
    @SerializedName(JsonStorageKeyNames.SESSION_ID_KEY)
    @Nullable
    private final String f112c;

    /* JADX INFO: renamed from: d */
    @SerializedName("clientId")
    @Nullable
    private final String f113d;

    /* JADX INFO: renamed from: e */
    @SerializedName("nonce")
    @Nullable
    private final String f114e;

    /* JADX INFO: renamed from: f */
    @SerializedName("isBnplEnabled")
    @Nullable
    private final Boolean f115f;

    @Override // p000a.InterfaceC0137n1
    /* JADX INFO: renamed from: a */
    public final Object mo18a() throws Exception {
        String str = this.f110a;
        if (str == null) {
            Intrinsics.m151744j(this, "<this>");
            throw new Exception("Неверный запрос/ответ");
        }
        String str2 = this.f111b;
        if (str2 == null) {
            Intrinsics.m151744j(this, "<this>");
            throw new Exception("Неверный запрос/ответ");
        }
        String str3 = this.f112c;
        if (str3 == null) {
            Intrinsics.m151744j(this, "<this>");
            throw new Exception("Неверный запрос/ответ");
        }
        String str4 = this.f113d;
        if (str4 == null) {
            Intrinsics.m151744j(this, "<this>");
            throw new Exception("Неверный запрос/ответ");
        }
        String str5 = this.f114e;
        if (str5 != null) {
            return new SessionIdResponseBody(str, str2, str3, str4, str5, this.f115f);
        }
        Intrinsics.m151744j(this, "<this>");
        throw new Exception("Неверный запрос/ответ");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0022b9)) {
            return false;
        }
        C0022b9 c0022b9 = (C0022b9) obj;
        return Intrinsics.m151739e(this.f110a, c0022b9.f110a) && Intrinsics.m151739e(this.f111b, c0022b9.f111b) && Intrinsics.m151739e(this.f112c, c0022b9.f112c) && Intrinsics.m151739e(this.f113d, c0022b9.f113d) && Intrinsics.m151739e(this.f114e, c0022b9.f114e) && Intrinsics.m151739e(this.f115f, c0022b9.f115f);
    }

    public final int hashCode() {
        String str = this.f110a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f111b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f112c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f113d;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f114e;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.f115f;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "SessionIdResponseBodyDto(deeplink=" + this.f110a + ", state=" + this.f111b + ", sessionId=" + this.f112c + ", clientId=" + this.f113d + ", nonce=" + this.f114e + ", isBnplEnabled=" + this.f115f + ')';
    }
}
