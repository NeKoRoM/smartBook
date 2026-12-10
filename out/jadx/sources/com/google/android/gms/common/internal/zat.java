package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes.dex */
@SafeParcelable.Class(creator = "ResolveAccountRequestCreator")
public final class zat extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zat> CREATOR = new zau();

    @SafeParcelable.VersionField(m74630id = 1)
    final int zaa;

    @SafeParcelable.Field(getter = "getAccount", m74627id = 2)
    private final Account zab;

    @SafeParcelable.Field(getter = "getSessionId", m74627id = 3)
    private final int zac;

    @Nullable
    @SafeParcelable.Field(getter = "getSignInAccountHint", m74627id = 4)
    private final GoogleSignInAccount zad;

    @SafeParcelable.Constructor
    zat(@SafeParcelable.Param(m74628id = 1) int i3, @SafeParcelable.Param(m74628id = 2) Account account, @SafeParcelable.Param(m74628id = 3) int i4, @Nullable @SafeParcelable.Param(m74628id = 4) GoogleSignInAccount googleSignInAccount) {
        this.zaa = i3;
        this.zab = account;
        this.zac = i4;
        this.zad = googleSignInAccount;
    }

    public zat(Account account, int i3, @Nullable GoogleSignInAccount googleSignInAccount) {
        this(2, account, i3, googleSignInAccount);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int i4 = this.zaa;
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, i4);
        SafeParcelWriter.writeParcelable(parcel, 2, this.zab, i3, false);
        SafeParcelWriter.writeInt(parcel, 3, this.zac);
        SafeParcelWriter.writeParcelable(parcel, 4, this.zad, i3, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
