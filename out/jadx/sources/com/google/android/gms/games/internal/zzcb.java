package com.google.android.gms.games.internal;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.common.data.DataHolder;
import com.google.android.gms.drive.Contents;
import com.google.android.gms.games.video.VideoCapabilities;

/* JADX INFO: loaded from: classes11.dex */
public interface zzcb extends IInterface {
    void zzb(int i3, String str) throws RemoteException;

    void zzc(DataHolder dataHolder) throws RemoteException;

    void zzd(int i3) throws RemoteException;

    void zze(int i3, Bundle bundle) throws RemoteException;

    void zzf(DataHolder dataHolder) throws RemoteException;

    void zzg(DataHolder dataHolder) throws RemoteException;

    void zzh(DataHolder dataHolder) throws RemoteException;

    void zzi(DataHolder dataHolder, DataHolder dataHolder2) throws RemoteException;

    void zzj(DataHolder dataHolder) throws RemoteException;

    void zzk(DataHolder dataHolder) throws RemoteException;

    void zzl(DataHolder dataHolder) throws RemoteException;

    void zzm(DataHolder dataHolder) throws RemoteException;

    void zzn(DataHolder dataHolder) throws RemoteException;

    void zzo() throws RemoteException;

    void zzp(DataHolder dataHolder) throws RemoteException;

    void zzq(DataHolder dataHolder, String str, Contents contents, Contents contents2, Contents contents3) throws RemoteException;

    void zzr(int i3, String str) throws RemoteException;

    void zzs(DataHolder dataHolder, Contents contents) throws RemoteException;

    void zzt(DataHolder dataHolder) throws RemoteException;

    void zzu(int i3, boolean z2) throws RemoteException;

    void zzv(int i3, VideoCapabilities videoCapabilities) throws RemoteException;
}
