package com.google.android.gms.games.internal.player;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.games.zzy;

/* JADX INFO: loaded from: classes12.dex */
@UsedByReflection("GamesGmsClientImpl.java")
@SafeParcelable.Class(creator = "ProfileSettingsEntityCreator")
@SafeParcelable.Reserved({1000})
public class ProfileSettingsEntity extends com.google.android.gms.games.internal.zzc implements zzy {

    @NonNull
    public static final Parcelable.Creator<ProfileSettingsEntity> CREATOR = new zzg();

    @SafeParcelable.Field(getter = "getStatus", m74627id = 1)
    private final Status zza;

    @SafeParcelable.Field(getter = "getGamerTag", m74627id = 2)
    private final String zzb;

    @SafeParcelable.Field(getter = "isGamerTagExplicitlySet", m74627id = 3)
    private final boolean zzc;

    @SafeParcelable.Field(getter = "isProfileVisible", m74627id = 4)
    private final boolean zzd;

    @SafeParcelable.Field(getter = "isVisibilityExplicitlySet", m74627id = 5)
    private final boolean zze;

    @SafeParcelable.Field(getter = "getStockProfileImage", m74627id = 6)
    private final StockProfileImageEntity zzf;

    @SafeParcelable.Field(getter = "isProfileDiscoverable", m74627id = 7)
    private final boolean zzg;

    @SafeParcelable.Field(getter = "isAutoSignInEnabled", m74627id = 8)
    private final boolean zzh;

    @SafeParcelable.Field(getter = "getHttpErrorCode", m74627id = 9)
    private final int zzi;

    @SafeParcelable.Field(getter = "isSettingsChangesProhibited", m74627id = 10)
    private final boolean zzj;

    @SafeParcelable.Field(getter = "allowFriendInvites", m74627id = 11)
    private final boolean zzk;

    @SafeParcelable.Field(getter = "getProfileVisibility", m74627id = 12)
    private final int zzl;

    @SafeParcelable.Field(getter = "getGlobalFriendsListVisibility", m74627id = 13)
    private final int zzm;

    @SafeParcelable.Field(getter = "isAlwaysAutoSignIn", m74627id = 14)
    private final boolean zzn;

    @SafeParcelable.Constructor
    public ProfileSettingsEntity(@NonNull @SafeParcelable.Param(m74628id = 1) Status status, @NonNull @SafeParcelable.Param(m74628id = 2) String str, @SafeParcelable.Param(m74628id = 3) boolean z2, @SafeParcelable.Param(m74628id = 4) boolean z3, @SafeParcelable.Param(m74628id = 5) boolean z4, @NonNull @SafeParcelable.Param(m74628id = 6) StockProfileImageEntity stockProfileImageEntity, @SafeParcelable.Param(m74628id = 7) boolean z5, @SafeParcelable.Param(m74628id = 8) boolean z6, @SafeParcelable.Param(m74628id = 9) int i3, @SafeParcelable.Param(m74628id = 10) boolean z7, @SafeParcelable.Param(m74628id = 11) boolean z8, @SafeParcelable.Param(m74628id = 12) int i4, @SafeParcelable.Param(m74628id = 13) int i5, @SafeParcelable.Param(m74628id = 14) boolean z9) {
        this.zza = status;
        this.zzb = str;
        this.zzc = z2;
        this.zzd = z3;
        this.zze = z4;
        this.zzf = stockProfileImageEntity;
        this.zzg = z5;
        this.zzh = z6;
        this.zzi = i3;
        this.zzj = z7;
        this.zzk = z8;
        this.zzl = i4;
        this.zzm = i5;
        this.zzn = z9;
    }

    public final boolean equals(@Nullable Object obj) {
        if (!(obj instanceof zzy)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        zzy zzyVar = (zzy) obj;
        return Objects.equal(this.zzb, zzyVar.zze()) && Objects.equal(Boolean.valueOf(this.zzc), Boolean.valueOf(zzyVar.zzi())) && Objects.equal(Boolean.valueOf(this.zzd), Boolean.valueOf(zzyVar.zzk())) && Objects.equal(Boolean.valueOf(this.zze), Boolean.valueOf(zzyVar.zzm())) && Objects.equal(this.zza, zzyVar.getStatus()) && Objects.equal(this.zzf, zzyVar.zzd()) && Objects.equal(Boolean.valueOf(this.zzg), Boolean.valueOf(zzyVar.zzj())) && Objects.equal(Boolean.valueOf(this.zzh), Boolean.valueOf(zzyVar.zzh())) && this.zzi == zzyVar.zzb() && this.zzj == zzyVar.zzl() && this.zzk == zzyVar.zzf() && this.zzl == zzyVar.zzc() && this.zzm == zzyVar.zza() && this.zzn == zzyVar.zzg();
    }

    @Override // com.google.android.gms.common.api.Result
    @NonNull
    public final Status getStatus() {
        return this.zza;
    }

    public final int hashCode() {
        return Objects.hashCode(this.zzb, Boolean.valueOf(this.zzc), Boolean.valueOf(this.zzd), Boolean.valueOf(this.zze), this.zza, this.zzf, Boolean.valueOf(this.zzg), Boolean.valueOf(this.zzh), Integer.valueOf(this.zzi), Boolean.valueOf(this.zzj), Boolean.valueOf(this.zzk), Integer.valueOf(this.zzl), Integer.valueOf(this.zzm), Boolean.valueOf(this.zzn));
    }

    @NonNull
    public final String toString() {
        return Objects.toStringHelper(this).add("GamerTag", this.zzb).add("IsGamerTagExplicitlySet", Boolean.valueOf(this.zzc)).add("IsProfileVisible", Boolean.valueOf(this.zzd)).add("IsVisibilityExplicitlySet", Boolean.valueOf(this.zze)).add("Status", this.zza).add("StockProfileImage", this.zzf).add("IsProfileDiscoverable", Boolean.valueOf(this.zzg)).add("AutoSignIn", Boolean.valueOf(this.zzh)).add("httpErrorCode", Integer.valueOf(this.zzi)).add("IsSettingsChangesProhibited", Boolean.valueOf(this.zzj)).add("AllowFriendInvites", Boolean.valueOf(this.zzk)).add("ProfileVisibility", Integer.valueOf(this.zzl)).add("global_friends_list_visibility", Integer.valueOf(this.zzm)).add("always_auto_sign_in", Boolean.valueOf(this.zzn)).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i3) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 1, this.zza, i3, false);
        SafeParcelWriter.writeString(parcel, 2, this.zzb, false);
        SafeParcelWriter.writeBoolean(parcel, 3, this.zzc);
        SafeParcelWriter.writeBoolean(parcel, 4, this.zzd);
        SafeParcelWriter.writeBoolean(parcel, 5, this.zze);
        SafeParcelWriter.writeParcelable(parcel, 6, this.zzf, i3, false);
        SafeParcelWriter.writeBoolean(parcel, 7, this.zzg);
        SafeParcelWriter.writeBoolean(parcel, 8, this.zzh);
        SafeParcelWriter.writeInt(parcel, 9, this.zzi);
        SafeParcelWriter.writeBoolean(parcel, 10, this.zzj);
        SafeParcelWriter.writeBoolean(parcel, 11, this.zzk);
        SafeParcelWriter.writeInt(parcel, 12, this.zzl);
        SafeParcelWriter.writeInt(parcel, 13, this.zzm);
        SafeParcelWriter.writeBoolean(parcel, 14, this.zzn);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @Override // com.google.android.gms.games.zzy
    public final int zza() {
        return this.zzm;
    }

    @Override // com.google.android.gms.games.zzy
    public final int zzb() {
        return this.zzi;
    }

    @Override // com.google.android.gms.games.zzy
    public final int zzc() {
        return this.zzl;
    }

    @Override // com.google.android.gms.games.zzy
    @NonNull
    public final StockProfileImage zzd() {
        return this.zzf;
    }

    @Override // com.google.android.gms.games.zzy
    @NonNull
    public final String zze() {
        return this.zzb;
    }

    @Override // com.google.android.gms.games.zzy
    public final boolean zzf() {
        return this.zzk;
    }

    @Override // com.google.android.gms.games.zzy
    public final boolean zzg() {
        return this.zzn;
    }

    @Override // com.google.android.gms.games.zzy
    public final boolean zzh() {
        return this.zzh;
    }

    @Override // com.google.android.gms.games.zzy
    public final boolean zzi() {
        return this.zzc;
    }

    @Override // com.google.android.gms.games.zzy
    public final boolean zzj() {
        return this.zzg;
    }

    @Override // com.google.android.gms.games.zzy
    public final boolean zzk() {
        return this.zzd;
    }

    @Override // com.google.android.gms.games.zzy
    public final boolean zzl() {
        return this.zzj;
    }

    @Override // com.google.android.gms.games.zzy
    public final boolean zzm() {
        return this.zze;
    }
}
