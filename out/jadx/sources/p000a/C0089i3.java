package p000a;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import spay.sdk.domain.model.response.bnpl.ButtonBnpl;

/* JADX INFO: renamed from: a.i3 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0089i3 implements InterfaceC0137n1<ButtonBnpl> {

    /* JADX INFO: renamed from: a */
    @SerializedName("activeButtonLogo")
    @NotNull
    private final String f489a;

    /* JADX INFO: renamed from: b */
    @SerializedName("inactiveButtonLogo")
    @NotNull
    private final String f490b;

    /* JADX INFO: renamed from: c */
    @SerializedName("header")
    @Nullable
    private final String f491c;

    /* JADX INFO: renamed from: d */
    @SerializedName("content")
    @Nullable
    private final String f492d;

    @Override // p000a.InterfaceC0137n1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ButtonBnpl mo18a() {
        String str = this.f489a;
        String str2 = this.f490b;
        String str3 = this.f491c;
        if (str3 == null) {
            throw new C0177r1("header");
        }
        String str4 = this.f492d;
        if (str4 != null) {
            return new ButtonBnpl(str, str2, str3, str4);
        }
        throw new C0177r1("content");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0089i3)) {
            return false;
        }
        C0089i3 c0089i3 = (C0089i3) obj;
        return Intrinsics.m151739e(this.f489a, c0089i3.f489a) && Intrinsics.m151739e(this.f490b, c0089i3.f490b) && Intrinsics.m151739e(this.f491c, c0089i3.f491c) && Intrinsics.m151739e(this.f492d, c0089i3.f492d);
    }

    public final int hashCode() {
        int iM152a = C0239x3.m152a(this.f490b, this.f489a.hashCode() * 31);
        String str = this.f491c;
        int iHashCode = (iM152a + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f492d;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ButtonBnplDto(activeButtonLogo=");
        sb.append(this.f489a);
        sb.append(", inactiveButtonLogo=");
        sb.append(this.f490b);
        sb.append(", header=");
        sb.append(this.f491c);
        sb.append(", content=");
        return C0245y.m153a(sb, this.f492d, ')');
    }
}
