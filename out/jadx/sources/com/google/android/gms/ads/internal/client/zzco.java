package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzayd;
import com.google.android.gms.internal.ads.zzaye;
import com.google.android.gms.internal.ads.zzbgc;
import com.google.android.gms.internal.ads.zzbgi;
import com.google.android.gms.internal.ads.zzbkp;
import com.google.android.gms.internal.ads.zzbkq;
import com.google.android.gms.internal.ads.zzbkt;
import com.google.android.gms.internal.ads.zzbpf;
import com.google.android.gms.internal.ads.zzbpg;
import com.google.android.gms.internal.ads.zzbsz;
import com.google.android.gms.internal.ads.zzbtg;
import com.google.android.gms.internal.ads.zzbwm;
import com.google.android.gms.internal.ads.zzbxc;
import com.google.android.gms.internal.ads.zzbzh;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzco extends zzayd implements zzcp {
    public zzco() {
        super("com.google.android.gms.ads.internal.client.IClientApi");
    }

    @Override // com.google.android.gms.internal.ads.zzayd
    protected final boolean zzdF(int i3, Parcel parcel, Parcel parcel2, int i4) throws RemoteException {
        switch (i3) {
            case 1:
                IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzs zzsVar = (zzs) zzaye.zza(parcel, zzs.CREATOR);
                String string = parcel.readString();
                zzbpg zzbpgVarZzf = zzbpf.zzf(parcel.readStrongBinder());
                int i5 = parcel.readInt();
                zzaye.zzc(parcel);
                zzby zzbyVarZzd = zzd(iObjectWrapperAsInterface, zzsVar, string, zzbpgVarZzf, i5);
                parcel2.writeNoException();
                zzaye.zzf(parcel2, zzbyVarZzd);
                return true;
            case 2:
                IObjectWrapper iObjectWrapperAsInterface2 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzs zzsVar2 = (zzs) zzaye.zza(parcel, zzs.CREATOR);
                String string2 = parcel.readString();
                zzbpg zzbpgVarZzf2 = zzbpf.zzf(parcel.readStrongBinder());
                int i6 = parcel.readInt();
                zzaye.zzc(parcel);
                zzby zzbyVarZze = zze(iObjectWrapperAsInterface2, zzsVar2, string2, zzbpgVarZzf2, i6);
                parcel2.writeNoException();
                zzaye.zzf(parcel2, zzbyVarZze);
                return true;
            case 3:
                IObjectWrapper iObjectWrapperAsInterface3 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                String string3 = parcel.readString();
                zzbpg zzbpgVarZzf3 = zzbpf.zzf(parcel.readStrongBinder());
                int i7 = parcel.readInt();
                zzaye.zzc(parcel);
                zzbu zzbuVarZzb = zzb(iObjectWrapperAsInterface3, string3, zzbpgVarZzf3, i7);
                parcel2.writeNoException();
                zzaye.zzf(parcel2, zzbuVarZzb);
                return true;
            case 4:
                IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzaye.zzc(parcel);
                parcel2.writeNoException();
                zzaye.zzf(parcel2, null);
                return true;
            case 5:
                IObjectWrapper iObjectWrapperAsInterface4 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                IObjectWrapper iObjectWrapperAsInterface5 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzaye.zzc(parcel);
                zzbgc zzbgcVarZzj = zzj(iObjectWrapperAsInterface4, iObjectWrapperAsInterface5);
                parcel2.writeNoException();
                zzaye.zzf(parcel2, zzbgcVarZzj);
                return true;
            case 6:
                IObjectWrapper iObjectWrapperAsInterface6 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzbpg zzbpgVarZzf4 = zzbpf.zzf(parcel.readStrongBinder());
                int i8 = parcel.readInt();
                zzaye.zzc(parcel);
                zzbwm zzbwmVarZzo = zzo(iObjectWrapperAsInterface6, zzbpgVarZzf4, i8);
                parcel2.writeNoException();
                zzaye.zzf(parcel2, zzbwmVarZzo);
                return true;
            case 7:
                IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzaye.zzc(parcel);
                parcel2.writeNoException();
                zzaye.zzf(parcel2, null);
                return true;
            case 8:
                IObjectWrapper iObjectWrapperAsInterface7 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzaye.zzc(parcel);
                zzbtg zzbtgVarZzn = zzn(iObjectWrapperAsInterface7);
                parcel2.writeNoException();
                zzaye.zzf(parcel2, zzbtgVarZzn);
                return true;
            case 9:
                IObjectWrapper iObjectWrapperAsInterface8 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                int i9 = parcel.readInt();
                zzaye.zzc(parcel);
                zzcz zzczVarZzh = zzh(iObjectWrapperAsInterface8, i9);
                parcel2.writeNoException();
                zzaye.zzf(parcel2, zzczVarZzh);
                return true;
            case 10:
                IObjectWrapper iObjectWrapperAsInterface9 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzs zzsVar3 = (zzs) zzaye.zza(parcel, zzs.CREATOR);
                String string4 = parcel.readString();
                int i10 = parcel.readInt();
                zzaye.zzc(parcel);
                zzby zzbyVarZzf = zzf(iObjectWrapperAsInterface9, zzsVar3, string4, i10);
                parcel2.writeNoException();
                zzaye.zzf(parcel2, zzbyVarZzf);
                return true;
            case 11:
                IObjectWrapper iObjectWrapperAsInterface10 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                IObjectWrapper iObjectWrapperAsInterface11 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                IObjectWrapper iObjectWrapperAsInterface12 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzaye.zzc(parcel);
                zzbgi zzbgiVarZzk = zzk(iObjectWrapperAsInterface10, iObjectWrapperAsInterface11, iObjectWrapperAsInterface12);
                parcel2.writeNoException();
                zzaye.zzf(parcel2, zzbgiVarZzk);
                return true;
            case 12:
                IObjectWrapper iObjectWrapperAsInterface13 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                String string5 = parcel.readString();
                zzbpg zzbpgVarZzf5 = zzbpf.zzf(parcel.readStrongBinder());
                int i11 = parcel.readInt();
                zzaye.zzc(parcel);
                zzbxc zzbxcVarZzp = zzp(iObjectWrapperAsInterface13, string5, zzbpgVarZzf5, i11);
                parcel2.writeNoException();
                zzaye.zzf(parcel2, zzbxcVarZzp);
                return true;
            case 13:
                IObjectWrapper iObjectWrapperAsInterface14 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzs zzsVar4 = (zzs) zzaye.zza(parcel, zzs.CREATOR);
                String string6 = parcel.readString();
                zzbpg zzbpgVarZzf6 = zzbpf.zzf(parcel.readStrongBinder());
                int i12 = parcel.readInt();
                zzaye.zzc(parcel);
                zzby zzbyVarZzc = zzc(iObjectWrapperAsInterface14, zzsVar4, string6, zzbpgVarZzf6, i12);
                parcel2.writeNoException();
                zzaye.zzf(parcel2, zzbyVarZzc);
                return true;
            case 14:
                IObjectWrapper iObjectWrapperAsInterface15 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzbpg zzbpgVarZzf7 = zzbpf.zzf(parcel.readStrongBinder());
                int i13 = parcel.readInt();
                zzaye.zzc(parcel);
                zzbzh zzbzhVarZzq = zzq(iObjectWrapperAsInterface15, zzbpgVarZzf7, i13);
                parcel2.writeNoException();
                zzaye.zzf(parcel2, zzbzhVarZzq);
                return true;
            case 15:
                IObjectWrapper iObjectWrapperAsInterface16 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzbpg zzbpgVarZzf8 = zzbpf.zzf(parcel.readStrongBinder());
                int i14 = parcel.readInt();
                zzaye.zzc(parcel);
                zzbsz zzbszVarZzm = zzm(iObjectWrapperAsInterface16, zzbpgVarZzf8, i14);
                parcel2.writeNoException();
                zzaye.zzf(parcel2, zzbszVarZzm);
                return true;
            case 16:
                IObjectWrapper iObjectWrapperAsInterface17 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzbpg zzbpgVarZzf9 = zzbpf.zzf(parcel.readStrongBinder());
                int i15 = parcel.readInt();
                zzbkq zzbkqVarZzc = zzbkp.zzc(parcel.readStrongBinder());
                zzaye.zzc(parcel);
                zzbkt zzbktVarZzl = zzl(iObjectWrapperAsInterface17, zzbpgVarZzf9, i15, zzbkqVarZzc);
                parcel2.writeNoException();
                zzaye.zzf(parcel2, zzbktVarZzl);
                return true;
            case 17:
                IObjectWrapper iObjectWrapperAsInterface18 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzbpg zzbpgVarZzf10 = zzbpf.zzf(parcel.readStrongBinder());
                int i16 = parcel.readInt();
                zzaye.zzc(parcel);
                zzdu zzduVarZzi = zzi(iObjectWrapperAsInterface18, zzbpgVarZzf10, i16);
                parcel2.writeNoException();
                zzaye.zzf(parcel2, zzduVarZzi);
                return true;
            case 18:
                IObjectWrapper iObjectWrapperAsInterface19 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzbpg zzbpgVarZzf11 = zzbpf.zzf(parcel.readStrongBinder());
                int i17 = parcel.readInt();
                zzaye.zzc(parcel);
                zzci zzciVarZzg = zzg(iObjectWrapperAsInterface19, zzbpgVarZzf11, i17);
                parcel2.writeNoException();
                zzaye.zzf(parcel2, zzciVarZzg);
                return true;
            default:
                return false;
        }
    }
}
