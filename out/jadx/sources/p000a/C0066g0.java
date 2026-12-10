package p000a;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: a.g0 */
/* JADX INFO: loaded from: classes5.dex */
@Parcelize
public final class C0066g0 implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<C0066g0> CREATOR = new a();

    /* JADX INFO: renamed from: b */
    public final Function1 f412b;

    /* JADX INFO: renamed from: a.g0$a */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class a implements Parcelable.Creator<C0066g0> {
        @Override // android.os.Parcelable.Creator
        public final C0066g0 createFromParcel(Parcel parcel) {
            Intrinsics.m151744j(parcel, "parcel");
            return new C0066g0(null);
        }

        @Override // android.os.Parcelable.Creator
        public final C0066g0[] newArray(int i3) {
            return new C0066g0[i3];
        }
    }

    public C0066g0(Function1 function1) {
        this.f412b = function1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel out, int i3) {
        Intrinsics.m151744j(out, "out");
    }
}
