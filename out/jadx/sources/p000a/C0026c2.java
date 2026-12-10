package p000a;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import spay.sdk.domain.model.response.SPayApiError;

/* JADX INFO: renamed from: a.c2 */
/* JADX INFO: loaded from: classes12.dex */
@Parcelize
public final class C0026c2 implements InterfaceC0137n1<SPayApiError>, Parcelable {

    @NotNull
    public static final Parcelable.Creator<C0026c2> CREATOR = new a();

    /* JADX INFO: renamed from: a */
    @SerializedName("errorCode")
    @Nullable
    private final String f139a;

    /* JADX INFO: renamed from: b */
    @SerializedName("description")
    @Nullable
    private final String f140b;

    /* JADX INFO: renamed from: a.c2$a */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class a implements Parcelable.Creator<C0026c2> {
        @Override // android.os.Parcelable.Creator
        public final C0026c2 createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new C0026c2(parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final C0026c2[] newArray(int i3) {
            return new C0026c2[i3];
        }
    }

    public C0026c2(String str, String str2) {
        this.f139a = str;
        this.f140b = str2;
    }

    @Override // p000a.InterfaceC0137n1
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final SPayApiError mo18a() {
        String str = this.f139a;
        if (str == null) {
            throw new C0177r1("errorCode");
        }
        String str2 = this.f140b;
        if (str2 != null) {
            return new SPayApiError(str, str2);
        }
        throw new C0177r1("description");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0026c2)) {
            return false;
        }
        C0026c2 c0026c2 = (C0026c2) obj;
        return Intrinsics.m151739e(this.f139a, c0026c2.f139a) && Intrinsics.m151739e(this.f140b, c0026c2.f140b);
    }

    public final int hashCode() {
        String str = this.f139a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f140b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SPayErrorDto(errorCode=");
        sb.append(this.f139a);
        sb.append(", description=");
        return C0245y.m153a(sb, this.f140b, ')');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i3) {
        Intrinsics.m151744j(out, "out");
        out.writeString(this.f139a);
        out.writeString(this.f140b);
    }
}
