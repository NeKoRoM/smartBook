package p000a;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import spay.sdk.domain.model.response.UserInfo;

/* JADX INFO: renamed from: a.q0 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0166q0 implements InterfaceC0137n1<UserInfo> {

    /* JADX INFO: renamed from: a */
    @SerializedName("lastName")
    @Nullable
    private final String f912a;

    /* JADX INFO: renamed from: b */
    @SerializedName("firstName")
    @Nullable
    private final String f913b;

    /* JADX INFO: renamed from: c */
    @SerializedName("gender")
    @Nullable
    private final Integer f914c;

    @Override // p000a.InterfaceC0137n1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final UserInfo mo18a() {
        String str = this.f912a;
        if (str == null) {
            throw new C0177r1("lastName");
        }
        String str2 = this.f913b;
        if (str2 != null) {
            return new UserInfo(str, str2, this.f914c);
        }
        throw new C0177r1("firstName");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0166q0)) {
            return false;
        }
        C0166q0 c0166q0 = (C0166q0) obj;
        return Intrinsics.m151739e(this.f912a, c0166q0.f912a) && Intrinsics.m151739e(this.f913b, c0166q0.f913b) && Intrinsics.m151739e(this.f914c, c0166q0.f914c);
    }

    public final int hashCode() {
        String str = this.f912a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f913b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.f914c;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "UserInfoDto(lastName=" + this.f912a + ", firstName=" + this.f913b + ", gender=" + this.f914c + ')';
    }
}
