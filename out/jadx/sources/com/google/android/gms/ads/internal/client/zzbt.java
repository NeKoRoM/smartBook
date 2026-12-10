package com.google.android.gms.ads.internal.client;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.ads.formats.AdManagerAdViewOptions;
import com.google.android.gms.ads.formats.PublisherAdViewOptions;
import com.google.android.gms.internal.ads.zzayd;
import com.google.android.gms.internal.ads.zzaye;
import com.google.android.gms.internal.ads.zzbfn;
import com.google.android.gms.internal.ads.zzbgv;
import com.google.android.gms.internal.ads.zzbgw;
import com.google.android.gms.internal.ads.zzbgy;
import com.google.android.gms.internal.ads.zzbgz;
import com.google.android.gms.internal.ads.zzbhb;
import com.google.android.gms.internal.ads.zzbhc;
import com.google.android.gms.internal.ads.zzbhe;
import com.google.android.gms.internal.ads.zzbhf;
import com.google.android.gms.internal.ads.zzbhi;
import com.google.android.gms.internal.ads.zzbhj;
import com.google.android.gms.internal.ads.zzbhl;
import com.google.android.gms.internal.ads.zzbhm;
import com.google.android.gms.internal.ads.zzbmb;
import com.google.android.gms.internal.ads.zzbmj;
import com.google.android.gms.internal.ads.zzbmk;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzbt extends zzayd implements zzbu {
    public zzbt() {
        super("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
    }

    @Override // com.google.android.gms.internal.ads.zzayd
    protected final boolean zzdF(int i3, Parcel parcel, Parcel parcel2, int i4) throws RemoteException {
        zzbl zzbjVar = null;
        zzcq zzcqVar = null;
        switch (i3) {
            case 1:
                zzbr zzbrVarZze = zze();
                parcel2.writeNoException();
                zzaye.zzf(parcel2, zzbrVarZze);
                return true;
            case 2:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
                    zzbjVar = iInterfaceQueryLocalInterface instanceof zzbl ? (zzbl) iInterfaceQueryLocalInterface : new zzbj(strongBinder);
                }
                zzaye.zzc(parcel);
                zzl(zzbjVar);
                parcel2.writeNoException();
                return true;
            case 3:
                zzbgw zzbgwVarZzb = zzbgv.zzb(parcel.readStrongBinder());
                zzaye.zzc(parcel);
                zzf(zzbgwVarZzb);
                parcel2.writeNoException();
                return true;
            case 4:
                zzbgz zzbgzVarZzb = zzbgy.zzb(parcel.readStrongBinder());
                zzaye.zzc(parcel);
                zzg(zzbgzVarZzb);
                parcel2.writeNoException();
                return true;
            case 5:
                String string = parcel.readString();
                zzbhf zzbhfVarZzb = zzbhe.zzb(parcel.readStrongBinder());
                zzbhc zzbhcVarZzb = zzbhb.zzb(parcel.readStrongBinder());
                zzaye.zzc(parcel);
                zzh(string, zzbhfVarZzb, zzbhcVarZzb);
                parcel2.writeNoException();
                return true;
            case 6:
                zzbfn zzbfnVar = (zzbfn) zzaye.zza(parcel, zzbfn.CREATOR);
                zzaye.zzc(parcel);
                zzo(zzbfnVar);
                parcel2.writeNoException();
                return true;
            case 7:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.ICorrelationIdProvider");
                    zzcqVar = iInterfaceQueryLocalInterface2 instanceof zzcq ? (zzcq) iInterfaceQueryLocalInterface2 : new zzcq(strongBinder2);
                }
                zzaye.zzc(parcel);
                zzq(zzcqVar);
                parcel2.writeNoException();
                return true;
            case 8:
                zzbhj zzbhjVarZzb = zzbhi.zzb(parcel.readStrongBinder());
                zzs zzsVar = (zzs) zzaye.zza(parcel, zzs.CREATOR);
                zzaye.zzc(parcel);
                zzj(zzbhjVarZzb, zzsVar);
                parcel2.writeNoException();
                return true;
            case 9:
                PublisherAdViewOptions publisherAdViewOptions = (PublisherAdViewOptions) zzaye.zza(parcel, PublisherAdViewOptions.CREATOR);
                zzaye.zzc(parcel);
                zzp(publisherAdViewOptions);
                parcel2.writeNoException();
                return true;
            case 10:
                zzbhm zzbhmVarZzb = zzbhl.zzb(parcel.readStrongBinder());
                zzaye.zzc(parcel);
                zzk(zzbhmVarZzb);
                parcel2.writeNoException();
                return true;
            case 11:
            case 12:
            default:
                return false;
            case 13:
                zzbmb zzbmbVar = (zzbmb) zzaye.zza(parcel, zzbmb.CREATOR);
                zzaye.zzc(parcel);
                zzn(zzbmbVar);
                parcel2.writeNoException();
                return true;
            case 14:
                zzbmk zzbmkVarZzb = zzbmj.zzb(parcel.readStrongBinder());
                zzaye.zzc(parcel);
                zzi(zzbmkVarZzb);
                parcel2.writeNoException();
                return true;
            case 15:
                AdManagerAdViewOptions adManagerAdViewOptions = (AdManagerAdViewOptions) zzaye.zza(parcel, AdManagerAdViewOptions.CREATOR);
                zzaye.zzc(parcel);
                zzm(adManagerAdViewOptions);
                parcel2.writeNoException();
                return true;
        }
    }
}
