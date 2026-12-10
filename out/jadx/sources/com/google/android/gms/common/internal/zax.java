package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes9.dex */
@SafeParcelable.Class(creator = "SignInButtonConfigCreator")
public final class zax extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zax> CREATOR = new zay();

    @SafeParcelable.VersionField(m74630id = 1)
    final int zaa;

    @SafeParcelable.Field(getter = "getButtonSize", m74627id = 2)
    private final int zab;

    @SafeParcelable.Field(getter = "getColorScheme", m74627id = 3)
    private final int zac;

    @Nullable
    @SafeParcelable.Field(getter = "getScopes", m74627id = 4)
    @Deprecated
    private final Scope[] zad;

    @SafeParcelable.Constructor
    zax(@SafeParcelable.Param(m74628id = 1) int i3, @SafeParcelable.Param(m74628id = 2) int i4, @SafeParcelable.Param(m74628id = 3) int i5, @Nullable @SafeParcelable.Param(m74628id = 4) Scope[] scopeArr) {
        this.zaa = i3;
        this.zab = i4;
        this.zac = i5;
        this.zad = scopeArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int i4 = this.zaa;
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, i4);
        SafeParcelWriter.writeInt(parcel, 2, this.zab);
        SafeParcelWriter.writeInt(parcel, 3, this.zac);
        SafeParcelWriter.writeTypedArray(parcel, 4, this.zad, i3, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
