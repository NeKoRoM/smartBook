package com.google.android.gms.games.internal;

import android.app.PendingIntent;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.drive.Contents;
import com.google.android.gms.games.GamesStatusCodes;
import com.google.android.gms.games.PlayerEntity;
import com.google.android.gms.games.snapshot.SnapshotMetadataChangeEntity;
import com.google.android.gms.safetynet.SafetyNetStatusCodes;
import com.json.mediationsdk.utils.IronSourceConstants;

/* JADX INFO: loaded from: classes11.dex */
public final class zzce extends com.google.android.gms.internal.games.zza implements IInterface {
    zzce(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.games.internal.IGamesService");
    }

    public final void zzA(zzcb zzcbVar, String str, String str2, int i3, int i4) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzf(parcelZza, zzcbVar);
        parcelZza.writeString(null);
        parcelZza.writeString(str2);
        parcelZza.writeInt(i3);
        parcelZza.writeInt(i4);
        zzc(GamesStatusCodes.STATUS_MILESTONE_CLAIM_FAILED, parcelZza);
    }

    public final void zzB(zzcb zzcbVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzf(parcelZza, zzcbVar);
        zzc(21007, parcelZza);
    }

    public final void zzC(zzcb zzcbVar, String str, int i3, IBinder iBinder, Bundle bundle) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzf(parcelZza, zzcbVar);
        parcelZza.writeString(str);
        parcelZza.writeInt(i3);
        parcelZza.writeStrongBinder(iBinder);
        com.google.android.gms.internal.games.zzc.zzd(parcelZza, bundle);
        zzc(5025, parcelZza);
    }

    public final void zzD(String str, int i3) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeInt(i3);
        zzc(SafetyNetStatusCodes.REMOVE_HARMFULAPP_ACTION_NOT_RESOLVED, parcelZza);
    }

    public final void zzE(zzcb zzcbVar, int i3) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzf(parcelZza, zzcbVar);
        parcelZza.writeInt(i3);
        zzc(22016, parcelZza);
    }

    public final void zzF(zzcb zzcbVar, boolean z2) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzf(parcelZza, zzcbVar);
        com.google.android.gms.internal.games.zzc.zzc(parcelZza, z2);
        zzc(6001, parcelZza);
    }

    public final void zzG(zzcb zzcbVar, boolean z2) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzf(parcelZza, zzcbVar);
        com.google.android.gms.internal.games.zzc.zzc(parcelZza, z2);
        zzc(8027, parcelZza);
    }

    public final void zzH(zzcb zzcbVar, boolean z2) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzf(parcelZza, zzcbVar);
        com.google.android.gms.internal.games.zzc.zzc(parcelZza, z2);
        zzc(12016, parcelZza);
    }

    public final void zzI(zzcb zzcbVar, boolean z2, String[] strArr) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzf(parcelZza, zzcbVar);
        com.google.android.gms.internal.games.zzc.zzc(parcelZza, z2);
        parcelZza.writeStringArray(strArr);
        zzc(12031, parcelZza);
    }

    public final void zzJ(zzcb zzcbVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzf(parcelZza, zzcbVar);
        zzc(5026, parcelZza);
    }

    public final void zzK(zzcb zzcbVar, int i3, boolean z2, boolean z3) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzf(parcelZza, zzcbVar);
        parcelZza.writeInt(i3);
        com.google.android.gms.internal.games.zzc.zzc(parcelZza, z2);
        com.google.android.gms.internal.games.zzc.zzc(parcelZza, z3);
        zzc(5015, parcelZza);
    }

    public final void zzL(zzcb zzcbVar, String str, boolean z2) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzf(parcelZza, zzcbVar);
        parcelZza.writeString(str);
        com.google.android.gms.internal.games.zzc.zzc(parcelZza, z2);
        zzc(GamesStatusCodes.STATUS_MATCH_ERROR_INVALID_MATCH_RESULTS, parcelZza);
    }

    public final void zzM(zzcb zzcbVar, boolean z2) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzf(parcelZza, zzcbVar);
        com.google.android.gms.internal.games.zzc.zzc(parcelZza, z2);
        zzc(GamesStatusCodes.STATUS_MATCH_ERROR_OUT_OF_DATE_VERSION, parcelZza);
    }

    public final void zzN(zzcb zzcbVar, Bundle bundle, int i3, int i4) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzf(parcelZza, zzcbVar);
        com.google.android.gms.internal.games.zzc.zzd(parcelZza, bundle);
        parcelZza.writeInt(i3);
        parcelZza.writeInt(i4);
        zzc(5021, parcelZza);
    }

    public final void zzO(zzcb zzcbVar, String str, int i3, int i4, int i5, boolean z2) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzf(parcelZza, zzcbVar);
        parcelZza.writeString(str);
        parcelZza.writeInt(i3);
        parcelZza.writeInt(i4);
        parcelZza.writeInt(i5);
        com.google.android.gms.internal.games.zzc.zzc(parcelZza, z2);
        zzc(5020, parcelZza);
    }

    public final void zzP(zzcb zzcbVar, boolean z2) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzf(parcelZza, zzcbVar);
        com.google.android.gms.internal.games.zzc.zzc(parcelZza, z2);
        zzc(17001, parcelZza);
    }

    public final void zzQ(zzcb zzcbVar, String str, boolean z2) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzf(parcelZza, zzcbVar);
        parcelZza.writeString(str);
        com.google.android.gms.internal.games.zzc.zzc(parcelZza, z2);
        zzc(13006, parcelZza);
    }

    public final void zzR(zzcb zzcbVar, String str, int i3, boolean z2, boolean z3) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzf(parcelZza, zzcbVar);
        parcelZza.writeString(str);
        parcelZza.writeInt(i3);
        com.google.android.gms.internal.games.zzc.zzc(parcelZza, z2);
        com.google.android.gms.internal.games.zzc.zzc(parcelZza, z3);
        zzc(9020, parcelZza);
    }

    public final void zzS(zzcb zzcbVar, boolean z2) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzf(parcelZza, zzcbVar);
        com.google.android.gms.internal.games.zzc.zzc(parcelZza, z2);
        zzc(SafetyNetStatusCodes.SAFE_BROWSING_API_NOT_AVAILABLE, parcelZza);
    }

    public final void zzT(zzcb zzcbVar, String str, int i3, int i4, int i5, boolean z2) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzf(parcelZza, zzcbVar);
        parcelZza.writeString(str);
        parcelZza.writeInt(i3);
        parcelZza.writeInt(i4);
        parcelZza.writeInt(i5);
        com.google.android.gms.internal.games.zzc.zzc(parcelZza, z2);
        zzc(5019, parcelZza);
    }

    public final void zzU(zzcb zzcbVar, String str, boolean z2, int i3) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzf(parcelZza, zzcbVar);
        parcelZza.writeString(str);
        com.google.android.gms.internal.games.zzc.zzc(parcelZza, z2);
        parcelZza.writeInt(i3);
        zzc(15001, parcelZza);
    }

    public final void zzV(zzcb zzcbVar, long j3) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzf(parcelZza, zzcbVar);
        parcelZza.writeLong(j3);
        zzc(22026, parcelZza);
    }

    public final void zzW(zzcd zzcdVar, long j3) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzf(parcelZza, zzcdVar);
        parcelZza.writeLong(j3);
        zzc(15501, parcelZza);
    }

    public final void zzX(zzcb zzcbVar, String str, String str2, SnapshotMetadataChangeEntity snapshotMetadataChangeEntity, Contents contents) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzf(parcelZza, zzcbVar);
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        com.google.android.gms.internal.games.zzc.zzd(parcelZza, snapshotMetadataChangeEntity);
        com.google.android.gms.internal.games.zzc.zzd(parcelZza, contents);
        zzc(12033, parcelZza);
    }

    public final void zzY(zzcb zzcbVar, String str, IBinder iBinder, Bundle bundle) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzf(parcelZza, zzcbVar);
        parcelZza.writeString(str);
        parcelZza.writeStrongBinder(iBinder);
        com.google.android.gms.internal.games.zzc.zzd(parcelZza, bundle);
        zzc(5023, parcelZza);
    }

    public final void zzZ(zzcb zzcbVar, String str, int i3, IBinder iBinder, Bundle bundle) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzf(parcelZza, zzcbVar);
        parcelZza.writeString(str);
        parcelZza.writeInt(i3);
        parcelZza.writeStrongBinder(iBinder);
        com.google.android.gms.internal.games.zzc.zzd(parcelZza, bundle);
        zzc(7003, parcelZza);
    }

    public final void zzaa(IBinder iBinder, Bundle bundle) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeStrongBinder(iBinder);
        com.google.android.gms.internal.games.zzc.zzd(parcelZza, bundle);
        zzc(IronSourceConstants.errorCode_loadException, parcelZza);
    }

    public final void zzab(zzcb zzcbVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzf(parcelZza, zzcbVar);
        zzc(IronSourceConstants.errorCode_isReadyException, parcelZza);
    }

    public final void zzac(zzcb zzcbVar, String str, long j3, String str2) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzf(parcelZza, zzcbVar);
        parcelZza.writeString(str);
        parcelZza.writeLong(j3);
        parcelZza.writeString(str2);
        zzc(7002, parcelZza);
    }

    public final void zzad(zzcb zzcbVar, String str, IBinder iBinder, Bundle bundle) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzf(parcelZza, zzcbVar);
        parcelZza.writeString(str);
        parcelZza.writeStrongBinder(iBinder);
        com.google.android.gms.internal.games.zzc.zzd(parcelZza, bundle);
        zzc(5024, parcelZza);
    }

    public final void zzae(long j3) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeLong(j3);
        zzc(22027, parcelZza);
    }

    public final boolean zzaf() throws RemoteException {
        Parcel parcelZzb = zzb(22030, zza());
        boolean zZzg = com.google.android.gms.internal.games.zzc.zzg(parcelZzb);
        parcelZzb.recycle();
        return zZzg;
    }

    public final int zzd() throws RemoteException {
        Parcel parcelZzb = zzb(12036, zza());
        int i3 = parcelZzb.readInt();
        parcelZzb.recycle();
        return i3;
    }

    public final int zze() throws RemoteException {
        Parcel parcelZzb = zzb(12035, zza());
        int i3 = parcelZzb.readInt();
        parcelZzb.recycle();
        return i3;
    }

    public final PendingIntent zzf() throws RemoteException {
        Parcel parcelZzb = zzb(25015, zza());
        PendingIntent pendingIntent = (PendingIntent) com.google.android.gms.internal.games.zzc.zza(parcelZzb, PendingIntent.CREATOR);
        parcelZzb.recycle();
        return pendingIntent;
    }

    public final Intent zzg() throws RemoteException {
        Parcel parcelZzb = zzb(9005, zza());
        Intent intent = (Intent) com.google.android.gms.internal.games.zzc.zza(parcelZzb, Intent.CREATOR);
        parcelZzb.recycle();
        return intent;
    }

    public final Intent zzh() throws RemoteException {
        Parcel parcelZzb = zzb(GamesStatusCodes.STATUS_VIDEO_STORAGE_ERROR, zza());
        Intent intent = (Intent) com.google.android.gms.internal.games.zzc.zza(parcelZzb, Intent.CREATOR);
        parcelZzb.recycle();
        return intent;
    }

    public final Intent zzi(PlayerEntity playerEntity) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzd(parcelZza, playerEntity);
        Parcel parcelZzb = zzb(15503, parcelZza);
        Intent intent = (Intent) com.google.android.gms.internal.games.zzc.zza(parcelZzb, Intent.CREATOR);
        parcelZzb.recycle();
        return intent;
    }

    public final Intent zzj(String str, String str2, String str3) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        parcelZza.writeString(str3);
        Parcel parcelZzb = zzb(25016, parcelZza);
        Intent intent = (Intent) com.google.android.gms.internal.games.zzc.zza(parcelZzb, Intent.CREATOR);
        parcelZzb.recycle();
        return intent;
    }

    public final Intent zzk(String str, int i3, int i4) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeInt(i3);
        parcelZza.writeInt(i4);
        Parcel parcelZzb = zzb(18001, parcelZza);
        Intent intent = (Intent) com.google.android.gms.internal.games.zzc.zza(parcelZzb, Intent.CREATOR);
        parcelZzb.recycle();
        return intent;
    }

    public final Intent zzl() throws RemoteException {
        Parcel parcelZzb = zzb(9010, zza());
        Intent intent = (Intent) com.google.android.gms.internal.games.zzc.zza(parcelZzb, Intent.CREATOR);
        parcelZzb.recycle();
        return intent;
    }

    public final Intent zzm(String str, boolean z2, boolean z3, int i3) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        com.google.android.gms.internal.games.zzc.zzc(parcelZza, z2);
        com.google.android.gms.internal.games.zzc.zzc(parcelZza, z3);
        parcelZza.writeInt(i3);
        Parcel parcelZzb = zzb(SafetyNetStatusCodes.SAFE_BROWSING_MISSING_API_KEY, parcelZza);
        Intent intent = (Intent) com.google.android.gms.internal.games.zzc.zza(parcelZzb, Intent.CREATOR);
        parcelZzb.recycle();
        return intent;
    }

    public final Intent zzn() throws RemoteException {
        Parcel parcelZzb = zzb(9012, zza());
        Intent intent = (Intent) com.google.android.gms.internal.games.zzc.zza(parcelZzb, Intent.CREATOR);
        parcelZzb.recycle();
        return intent;
    }

    public final Intent zzo() throws RemoteException {
        Parcel parcelZzb = zzb(19002, zza());
        Intent intent = (Intent) com.google.android.gms.internal.games.zzc.zza(parcelZzb, Intent.CREATOR);
        parcelZzb.recycle();
        return intent;
    }

    public final DataHolder zzp() throws RemoteException {
        Parcel parcelZzb = zzb(5502, zza());
        DataHolder dataHolder = (DataHolder) com.google.android.gms.internal.games.zzc.zza(parcelZzb, DataHolder.CREATOR);
        parcelZzb.recycle();
        return dataHolder;
    }

    public final DataHolder zzq() throws RemoteException {
        Parcel parcelZzb = zzb(5013, zza());
        DataHolder dataHolder = (DataHolder) com.google.android.gms.internal.games.zzc.zza(parcelZzb, DataHolder.CREATOR);
        parcelZzb.recycle();
        return dataHolder;
    }

    public final String zzr() throws RemoteException {
        Parcel parcelZzb = zzb(IronSourceConstants.errorCode_loadInProgress, zza());
        String string = parcelZzb.readString();
        parcelZzb.recycle();
        return string;
    }

    public final String zzs() throws RemoteException {
        Parcel parcelZzb = zzb(IronSourceConstants.errorCode_initSuccess, zza());
        String string = parcelZzb.readString();
        parcelZzb.recycle();
        return string;
    }

    public final String zzt() throws RemoteException {
        Parcel parcelZzb = zzb(5012, zza());
        String string = parcelZzb.readString();
        parcelZzb.recycle();
        return string;
    }

    public final void zzu() throws RemoteException {
        zzc(IronSourceConstants.errorCode_showFailed, zza());
    }

    public final void zzv(long j3) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeLong(j3);
        zzc(5001, parcelZza);
    }

    public final void zzw(zzcb zzcbVar, String str, SnapshotMetadataChangeEntity snapshotMetadataChangeEntity, Contents contents) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzf(parcelZza, zzcbVar);
        parcelZza.writeString(str);
        com.google.android.gms.internal.games.zzc.zzd(parcelZza, snapshotMetadataChangeEntity);
        com.google.android.gms.internal.games.zzc.zzd(parcelZza, contents);
        zzc(SafetyNetStatusCodes.RECAPTCHA_INVALID_SITEKEY, parcelZza);
    }

    public final void zzx(zzcb zzcbVar, String str) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzf(parcelZza, zzcbVar);
        parcelZza.writeString(str);
        zzc(12020, parcelZza);
    }

    public final void zzy(Contents contents) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzd(parcelZza, contents);
        zzc(SafetyNetStatusCodes.SAFE_BROWSING_CONNECTION_ERROR, parcelZza);
    }

    public final void zzz(zzcb zzcbVar) throws RemoteException {
        Parcel parcelZza = zza();
        com.google.android.gms.internal.games.zzc.zzf(parcelZza, zzcbVar);
        zzc(22028, parcelZza);
    }
}
