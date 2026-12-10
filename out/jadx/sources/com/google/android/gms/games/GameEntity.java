package com.google.android.gms.games;

import android.database.CharArrayBuffer;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.apps.common.proguard.UsedByReflection;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.DataUtils;
import com.google.android.gms.common.util.RetainForClient;
import com.google.android.gms.games.internal.GamesDowngradeableSafeParcel;

/* JADX INFO: loaded from: classes2.dex */
@UsedByReflection("GamesGmsClientImpl.java")
@RetainForClient
@SafeParcelable.Class(creator = "GameEntityCreator")
@SafeParcelable.Reserved({1000})
public final class GameEntity extends GamesDowngradeableSafeParcel implements Game {

    @NonNull
    public static final Parcelable.Creator<GameEntity> CREATOR = new zze();

    @SafeParcelable.Field(getter = "getApplicationId", m74627id = 1)
    private final String zza;

    @SafeParcelable.Field(getter = "getDisplayName", m74627id = 2)
    private final String zzb;

    @SafeParcelable.Field(getter = "getPrimaryCategory", m74627id = 3)
    private final String zzc;

    @SafeParcelable.Field(getter = "getSecondaryCategory", m74627id = 4)
    private final String zzd;

    @SafeParcelable.Field(getter = "getDescription", m74627id = 5)
    private final String zze;

    @SafeParcelable.Field(getter = "getDeveloperName", m74627id = 6)
    private final String zzf;

    @SafeParcelable.Field(getter = "getIconImageUri", m74627id = 7)
    private final Uri zzg;

    @SafeParcelable.Field(getter = "getHiResImageUri", m74627id = 8)
    private final Uri zzh;

    @SafeParcelable.Field(getter = "getFeaturedImageUri", m74627id = 9)
    private final Uri zzi;

    @SafeParcelable.Field(getter = "isPlayEnabledGame", m74627id = 10)
    private final boolean zzj;

    @SafeParcelable.Field(getter = "isInstanceInstalled", m74627id = 11)
    private final boolean zzk;

    @SafeParcelable.Field(getter = "getInstancePackageName", m74627id = 12)
    private final String zzl;

    @SafeParcelable.Field(getter = "getGameplayAclStatus", m74627id = 13)
    private final int zzm;

    @SafeParcelable.Field(getter = "getAchievementTotalCount", m74627id = 14)
    private final int zzn;

    @SafeParcelable.Field(getter = "getLeaderboardCount", m74627id = 15)
    private final int zzo;

    @SafeParcelable.Field(getter = "isRealTimeMultiplayerEnabled", m74627id = 16)
    private final boolean zzp;

    @SafeParcelable.Field(getter = "isTurnBasedMultiplayerEnabled", m74627id = 17)
    private final boolean zzq;

    @SafeParcelable.Field(getter = "getIconImageUrl", m74627id = 18)
    private final String zzr;

    @SafeParcelable.Field(getter = "getHiResImageUrl", m74627id = 19)
    private final String zzs;

    @SafeParcelable.Field(getter = "getFeaturedImageUrl", m74627id = 20)
    private final String zzt;

    @SafeParcelable.Field(getter = "isMuted", m74627id = 21)
    private final boolean zzu;

    @SafeParcelable.Field(getter = "isIdentitySharingConfirmed", m74627id = 22)
    private final boolean zzv;

    @SafeParcelable.Field(getter = "areSnapshotsEnabled", m74627id = 23)
    private final boolean zzw;

    @SafeParcelable.Field(getter = "getThemeColor", m74627id = 24)
    private final String zzx;

    @SafeParcelable.Field(getter = "hasGamepadSupport", m74627id = 25)
    private final boolean zzy;

    public GameEntity(@NonNull Game game) {
        this.zza = game.getApplicationId();
        this.zzc = game.getPrimaryCategory();
        this.zzd = game.getSecondaryCategory();
        this.zze = game.getDescription();
        this.zzf = game.getDeveloperName();
        this.zzb = game.getDisplayName();
        this.zzg = game.getIconImageUri();
        this.zzr = game.getIconImageUrl();
        this.zzh = game.getHiResImageUri();
        this.zzs = game.getHiResImageUrl();
        this.zzi = game.getFeaturedImageUri();
        this.zzt = game.getFeaturedImageUrl();
        this.zzj = game.zze();
        this.zzk = game.zzc();
        this.zzl = game.zza();
        this.zzm = 1;
        this.zzn = game.getAchievementTotalCount();
        this.zzo = game.getLeaderboardCount();
        this.zzp = game.zzf();
        this.zzq = game.zzg();
        this.zzu = game.zzd();
        this.zzv = game.zzb();
        this.zzw = game.areSnapshotsEnabled();
        this.zzx = game.getThemeColor();
        this.zzy = game.hasGamepadSupport();
    }

    @SafeParcelable.Constructor
    GameEntity(@SafeParcelable.Param(m74628id = 1) String str, @SafeParcelable.Param(m74628id = 2) String str2, @SafeParcelable.Param(m74628id = 3) String str3, @SafeParcelable.Param(m74628id = 4) String str4, @SafeParcelable.Param(m74628id = 5) String str5, @SafeParcelable.Param(m74628id = 6) String str6, @SafeParcelable.Param(m74628id = 7) Uri uri, @SafeParcelable.Param(m74628id = 8) Uri uri2, @SafeParcelable.Param(m74628id = 9) Uri uri3, @SafeParcelable.Param(m74628id = 10) boolean z2, @SafeParcelable.Param(m74628id = 11) boolean z3, @SafeParcelable.Param(m74628id = 12) String str7, @SafeParcelable.Param(m74628id = 13) int i3, @SafeParcelable.Param(m74628id = 14) int i4, @SafeParcelable.Param(m74628id = 15) int i5, @SafeParcelable.Param(m74628id = 16) boolean z4, @SafeParcelable.Param(m74628id = 17) boolean z5, @SafeParcelable.Param(m74628id = 18) String str8, @SafeParcelable.Param(m74628id = 19) String str9, @SafeParcelable.Param(m74628id = 20) String str10, @SafeParcelable.Param(m74628id = 21) boolean z6, @SafeParcelable.Param(m74628id = 22) boolean z7, @SafeParcelable.Param(m74628id = 23) boolean z8, @SafeParcelable.Param(m74628id = 24) String str11, @SafeParcelable.Param(m74628id = 25) boolean z9) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
        this.zzd = str4;
        this.zze = str5;
        this.zzf = str6;
        this.zzg = uri;
        this.zzr = str8;
        this.zzh = uri2;
        this.zzs = str9;
        this.zzi = uri3;
        this.zzt = str10;
        this.zzj = z2;
        this.zzk = z3;
        this.zzl = str7;
        this.zzm = i3;
        this.zzn = i4;
        this.zzo = i5;
        this.zzp = z4;
        this.zzq = z5;
        this.zzu = z6;
        this.zzv = z7;
        this.zzw = z8;
        this.zzx = str11;
        this.zzy = z9;
    }

    static int zzh(Game game) {
        return Objects.hashCode(game.getApplicationId(), game.getDisplayName(), game.getPrimaryCategory(), game.getSecondaryCategory(), game.getDescription(), game.getDeveloperName(), game.getIconImageUri(), game.getHiResImageUri(), game.getFeaturedImageUri(), Boolean.valueOf(game.zze()), Boolean.valueOf(game.zzc()), game.zza(), Integer.valueOf(game.getAchievementTotalCount()), Integer.valueOf(game.getLeaderboardCount()), Boolean.valueOf(game.zzf()), Boolean.valueOf(game.zzg()), Boolean.valueOf(game.zzd()), Boolean.valueOf(game.zzb()), Boolean.valueOf(game.areSnapshotsEnabled()), game.getThemeColor(), Boolean.valueOf(game.hasGamepadSupport()));
    }

    static String zzj(Game game) {
        return Objects.toStringHelper(game).add("ApplicationId", game.getApplicationId()).add("DisplayName", game.getDisplayName()).add("PrimaryCategory", game.getPrimaryCategory()).add("SecondaryCategory", game.getSecondaryCategory()).add("Description", game.getDescription()).add("DeveloperName", game.getDeveloperName()).add("IconImageUri", game.getIconImageUri()).add("IconImageUrl", game.getIconImageUrl()).add("HiResImageUri", game.getHiResImageUri()).add("HiResImageUrl", game.getHiResImageUrl()).add("FeaturedImageUri", game.getFeaturedImageUri()).add("FeaturedImageUrl", game.getFeaturedImageUrl()).add("PlayEnabledGame", Boolean.valueOf(game.zze())).add("InstanceInstalled", Boolean.valueOf(game.zzc())).add("InstancePackageName", game.zza()).add("AchievementTotalCount", Integer.valueOf(game.getAchievementTotalCount())).add("LeaderboardCount", Integer.valueOf(game.getLeaderboardCount())).add("AreSnapshotsEnabled", Boolean.valueOf(game.areSnapshotsEnabled())).add("ThemeColor", game.getThemeColor()).add("HasGamepadSupport", Boolean.valueOf(game.hasGamepadSupport())).toString();
    }

    static boolean zzm(Game game, Object obj) {
        if (!(obj instanceof Game)) {
            return false;
        }
        if (game == obj) {
            return true;
        }
        Game game2 = (Game) obj;
        return Objects.equal(game2.getApplicationId(), game.getApplicationId()) && Objects.equal(game2.getDisplayName(), game.getDisplayName()) && Objects.equal(game2.getPrimaryCategory(), game.getPrimaryCategory()) && Objects.equal(game2.getSecondaryCategory(), game.getSecondaryCategory()) && Objects.equal(game2.getDescription(), game.getDescription()) && Objects.equal(game2.getDeveloperName(), game.getDeveloperName()) && Objects.equal(game2.getIconImageUri(), game.getIconImageUri()) && Objects.equal(game2.getHiResImageUri(), game.getHiResImageUri()) && Objects.equal(game2.getFeaturedImageUri(), game.getFeaturedImageUri()) && Objects.equal(Boolean.valueOf(game2.zze()), Boolean.valueOf(game.zze())) && Objects.equal(Boolean.valueOf(game2.zzc()), Boolean.valueOf(game.zzc())) && Objects.equal(game2.zza(), game.zza()) && Objects.equal(Integer.valueOf(game2.getAchievementTotalCount()), Integer.valueOf(game.getAchievementTotalCount())) && Objects.equal(Integer.valueOf(game2.getLeaderboardCount()), Integer.valueOf(game.getLeaderboardCount())) && Objects.equal(Boolean.valueOf(game2.zzf()), Boolean.valueOf(game.zzf())) && Objects.equal(Boolean.valueOf(game2.zzg()), Boolean.valueOf(game.zzg())) && Objects.equal(Boolean.valueOf(game2.zzd()), Boolean.valueOf(game.zzd())) && Objects.equal(Boolean.valueOf(game2.zzb()), Boolean.valueOf(game.zzb())) && Objects.equal(Boolean.valueOf(game2.areSnapshotsEnabled()), Boolean.valueOf(game.areSnapshotsEnabled())) && Objects.equal(game2.getThemeColor(), game.getThemeColor()) && Objects.equal(Boolean.valueOf(game2.hasGamepadSupport()), Boolean.valueOf(game.hasGamepadSupport()));
    }

    @Override // com.google.android.gms.games.Game
    public boolean areSnapshotsEnabled() {
        return this.zzw;
    }

    public boolean equals(@Nullable Object obj) {
        return zzm(this, obj);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.gms.common.data.Freezable
    @NonNull
    public Game freeze() {
        return this;
    }

    @Override // com.google.android.gms.common.data.Freezable
    @NonNull
    public final /* bridge */ /* synthetic */ Game freeze() {
        return this;
    }

    @Override // com.google.android.gms.games.Game
    public int getAchievementTotalCount() {
        return this.zzn;
    }

    @Override // com.google.android.gms.games.Game
    @NonNull
    public String getApplicationId() {
        return this.zza;
    }

    @Override // com.google.android.gms.games.Game
    @NonNull
    public String getDescription() {
        return this.zze;
    }

    @Override // com.google.android.gms.games.Game
    public void getDescription(@NonNull CharArrayBuffer charArrayBuffer) {
        DataUtils.copyStringToBuffer(this.zze, charArrayBuffer);
    }

    @Override // com.google.android.gms.games.Game
    @NonNull
    public String getDeveloperName() {
        return this.zzf;
    }

    @Override // com.google.android.gms.games.Game
    public void getDeveloperName(@NonNull CharArrayBuffer charArrayBuffer) {
        DataUtils.copyStringToBuffer(this.zzf, charArrayBuffer);
    }

    @Override // com.google.android.gms.games.Game
    @NonNull
    public String getDisplayName() {
        return this.zzb;
    }

    @Override // com.google.android.gms.games.Game
    public void getDisplayName(@NonNull CharArrayBuffer charArrayBuffer) {
        DataUtils.copyStringToBuffer(this.zzb, charArrayBuffer);
    }

    @Override // com.google.android.gms.games.Game
    @NonNull
    public Uri getFeaturedImageUri() {
        return this.zzi;
    }

    @Override // com.google.android.gms.games.Game
    @NonNull
    public String getFeaturedImageUrl() {
        return this.zzt;
    }

    @Override // com.google.android.gms.games.Game
    @NonNull
    public Uri getHiResImageUri() {
        return this.zzh;
    }

    @Override // com.google.android.gms.games.Game
    @NonNull
    public String getHiResImageUrl() {
        return this.zzs;
    }

    @Override // com.google.android.gms.games.Game
    @NonNull
    public Uri getIconImageUri() {
        return this.zzg;
    }

    @Override // com.google.android.gms.games.Game
    @NonNull
    public String getIconImageUrl() {
        return this.zzr;
    }

    @Override // com.google.android.gms.games.Game
    public int getLeaderboardCount() {
        return this.zzo;
    }

    @Override // com.google.android.gms.games.Game
    @NonNull
    public String getPrimaryCategory() {
        return this.zzc;
    }

    @Override // com.google.android.gms.games.Game
    @NonNull
    public String getSecondaryCategory() {
        return this.zzd;
    }

    @Override // com.google.android.gms.games.Game
    @NonNull
    public String getThemeColor() {
        return this.zzx;
    }

    @Override // com.google.android.gms.games.Game
    public boolean hasGamepadSupport() {
        return this.zzy;
    }

    public int hashCode() {
        return zzh(this);
    }

    @Override // com.google.android.gms.common.data.Freezable
    public boolean isDataValid() {
        return true;
    }

    @NonNull
    public String toString() {
        return zzj(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i3) {
        if (shouldDowngrade()) {
            parcel.writeString(this.zza);
            parcel.writeString(this.zzb);
            parcel.writeString(this.zzc);
            parcel.writeString(this.zzd);
            parcel.writeString(this.zze);
            parcel.writeString(this.zzf);
            Uri uri = this.zzg;
            parcel.writeString(uri == null ? null : uri.toString());
            Uri uri2 = this.zzh;
            parcel.writeString(uri2 == null ? null : uri2.toString());
            Uri uri3 = this.zzi;
            parcel.writeString(uri3 != null ? uri3.toString() : null);
            parcel.writeInt(this.zzj ? 1 : 0);
            parcel.writeInt(this.zzk ? 1 : 0);
            parcel.writeString(this.zzl);
            parcel.writeInt(this.zzm);
            parcel.writeInt(this.zzn);
            parcel.writeInt(this.zzo);
            return;
        }
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeString(parcel, 1, getApplicationId(), false);
        SafeParcelWriter.writeString(parcel, 2, getDisplayName(), false);
        SafeParcelWriter.writeString(parcel, 3, getPrimaryCategory(), false);
        SafeParcelWriter.writeString(parcel, 4, getSecondaryCategory(), false);
        SafeParcelWriter.writeString(parcel, 5, getDescription(), false);
        SafeParcelWriter.writeString(parcel, 6, getDeveloperName(), false);
        SafeParcelWriter.writeParcelable(parcel, 7, getIconImageUri(), i3, false);
        SafeParcelWriter.writeParcelable(parcel, 8, getHiResImageUri(), i3, false);
        SafeParcelWriter.writeParcelable(parcel, 9, getFeaturedImageUri(), i3, false);
        SafeParcelWriter.writeBoolean(parcel, 10, this.zzj);
        SafeParcelWriter.writeBoolean(parcel, 11, this.zzk);
        SafeParcelWriter.writeString(parcel, 12, this.zzl, false);
        SafeParcelWriter.writeInt(parcel, 13, this.zzm);
        SafeParcelWriter.writeInt(parcel, 14, getAchievementTotalCount());
        SafeParcelWriter.writeInt(parcel, 15, getLeaderboardCount());
        SafeParcelWriter.writeBoolean(parcel, 16, this.zzp);
        SafeParcelWriter.writeBoolean(parcel, 17, this.zzq);
        SafeParcelWriter.writeString(parcel, 18, getIconImageUrl(), false);
        SafeParcelWriter.writeString(parcel, 19, getHiResImageUrl(), false);
        SafeParcelWriter.writeString(parcel, 20, getFeaturedImageUrl(), false);
        SafeParcelWriter.writeBoolean(parcel, 21, this.zzu);
        SafeParcelWriter.writeBoolean(parcel, 22, this.zzv);
        SafeParcelWriter.writeBoolean(parcel, 23, areSnapshotsEnabled());
        SafeParcelWriter.writeString(parcel, 24, getThemeColor(), false);
        SafeParcelWriter.writeBoolean(parcel, 25, hasGamepadSupport());
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @Override // com.google.android.gms.games.Game
    @NonNull
    public final String zza() {
        return this.zzl;
    }

    @Override // com.google.android.gms.games.Game
    public final boolean zzb() {
        return this.zzv;
    }

    @Override // com.google.android.gms.games.Game
    public final boolean zzc() {
        return this.zzk;
    }

    @Override // com.google.android.gms.games.Game
    public final boolean zzd() {
        return this.zzu;
    }

    @Override // com.google.android.gms.games.Game
    public final boolean zze() {
        return this.zzj;
    }

    @Override // com.google.android.gms.games.Game
    public final boolean zzf() {
        return this.zzp;
    }

    @Override // com.google.android.gms.games.Game
    public final boolean zzg() {
        return this.zzq;
    }
}
