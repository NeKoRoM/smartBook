package com.google.android.gms.ads.internal.client;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzayd;
import com.google.android.gms.internal.ads.zzaye;
import com.google.android.gms.internal.ads.zzbah;
import com.google.android.gms.internal.ads.zzbai;
import com.google.android.gms.internal.ads.zzbdh;
import com.google.android.gms.internal.ads.zzbdi;
import com.google.android.gms.internal.ads.zzbto;
import com.google.android.gms.internal.ads.zzbtp;
import com.google.android.gms.internal.ads.zzbtr;
import com.google.android.gms.internal.ads.zzbts;
import com.google.android.gms.internal.ads.zzbwo;
import com.google.android.gms.internal.ads.zzbwp;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import io.appmetrica.analytics.impl.C24020c9;

/* JADX INFO: loaded from: classes7.dex */
public abstract class zzbx extends zzayd implements zzby {
    public zzbx() {
        super("com.google.android.gms.ads.internal.client.IAdManager");
    }

    public static zzby zzad(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
        return iInterfaceQueryLocalInterface instanceof zzby ? (zzby) iInterfaceQueryLocalInterface : new zzbw(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzayd
    protected final boolean zzdF(int i3, Parcel parcel, Parcel parcel2, int i4) throws RemoteException {
        zzbl zzbjVar = null;
        zzct zzcrVar = null;
        zzbo zzbmVar = null;
        zzdr zzdpVar = null;
        zzcc zzcaVar = null;
        zzcq zzcqVar = null;
        zzbi zzbgVar = null;
        zzcm zzckVar = null;
        switch (i3) {
            case 1:
                IObjectWrapper iObjectWrapperZzn = zzn();
                parcel2.writeNoException();
                zzaye.zzf(parcel2, iObjectWrapperZzn);
                return true;
            case 2:
                zzx();
                parcel2.writeNoException();
                return true;
            case 3:
                boolean zZzaa = zzaa();
                parcel2.writeNoException();
                int i5 = zzaye.zza;
                parcel2.writeInt(zZzaa ? 1 : 0);
                return true;
            case 4:
                zzm zzmVar = (zzm) zzaye.zza(parcel, zzm.CREATOR);
                zzaye.zzc(parcel);
                boolean zZzab = zzab(zzmVar);
                parcel2.writeNoException();
                parcel2.writeInt(zZzab ? 1 : 0);
                return true;
            case 5:
                zzz();
                parcel2.writeNoException();
                return true;
            case 6:
                zzB();
                parcel2.writeNoException();
                return true;
            case 7:
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdListener");
                    zzbjVar = iInterfaceQueryLocalInterface instanceof zzbl ? (zzbl) iInterfaceQueryLocalInterface : new zzbj(strongBinder);
                }
                zzaye.zzc(parcel);
                zzD(zzbjVar);
                parcel2.writeNoException();
                return true;
            case 8:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.client.IAppEventListener");
                    zzckVar = iInterfaceQueryLocalInterface2 instanceof zzcm ? (zzcm) iInterfaceQueryLocalInterface2 : new zzck(strongBinder2);
                }
                zzaye.zzc(parcel);
                zzG(zzckVar);
                parcel2.writeNoException();
                return true;
            case 9:
                zzX();
                parcel2.writeNoException();
                return true;
            case 10:
                parcel2.writeNoException();
                return true;
            case 11:
                zzA();
                parcel2.writeNoException();
                return true;
            case 12:
                zzs zzsVarZzg = zzg();
                parcel2.writeNoException();
                zzaye.zze(parcel2, zzsVarZzg);
                return true;
            case 13:
                zzs zzsVar = (zzs) zzaye.zza(parcel, zzs.CREATOR);
                zzaye.zzc(parcel);
                zzF(zzsVar);
                parcel2.writeNoException();
                return true;
            case 14:
                zzbtp zzbtpVarZzb = zzbto.zzb(parcel.readStrongBinder());
                zzaye.zzc(parcel);
                zzM(zzbtpVarZzb);
                parcel2.writeNoException();
                return true;
            case 15:
                zzbts zzbtsVarZzb = zzbtr.zzb(parcel.readStrongBinder());
                String string = parcel.readString();
                zzaye.zzc(parcel);
                zzQ(zzbtsVarZzb, string);
                parcel2.writeNoException();
                return true;
            case 16:
            case 17:
            case 27:
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
            default:
                return false;
            case 18:
                String strZzs = zzs();
                parcel2.writeNoException();
                parcel2.writeString(strZzs);
                return true;
            case 19:
                zzbdi zzbdiVarZzb = zzbdh.zzb(parcel.readStrongBinder());
                zzaye.zzc(parcel);
                zzO(zzbdiVarZzb);
                parcel2.writeNoException();
                return true;
            case 20:
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdClickListener");
                    zzbgVar = iInterfaceQueryLocalInterface3 instanceof zzbi ? (zzbi) iInterfaceQueryLocalInterface3 : new zzbg(strongBinder3);
                }
                zzaye.zzc(parcel);
                zzC(zzbgVar);
                parcel2.writeNoException();
                return true;
            case 21:
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.client.ICorrelationIdProvider");
                    zzcqVar = iInterfaceQueryLocalInterface4 instanceof zzcq ? (zzcq) iInterfaceQueryLocalInterface4 : new zzcq(strongBinder4);
                }
                zzaye.zzc(parcel);
                zzac(zzcqVar);
                parcel2.writeNoException();
                return true;
            case 22:
                boolean zZzg = zzaye.zzg(parcel);
                zzaye.zzc(parcel);
                zzN(zZzg);
                parcel2.writeNoException();
                return true;
            case 23:
                boolean zZzZ = zzZ();
                parcel2.writeNoException();
                int i6 = zzaye.zza;
                parcel2.writeInt(zZzZ ? 1 : 0);
                return true;
            case 24:
                zzbwp zzbwpVarZzb = zzbwo.zzb(parcel.readStrongBinder());
                zzaye.zzc(parcel);
                zzS(zzbwpVarZzb);
                parcel2.writeNoException();
                return true;
            case 25:
                String string2 = parcel.readString();
                zzaye.zzc(parcel);
                zzT(string2);
                parcel2.writeNoException();
                return true;
            case 26:
                zzeb zzebVarZzl = zzl();
                parcel2.writeNoException();
                zzaye.zzf(parcel2, zzebVarZzl);
                return true;
            case 29:
                zzga zzgaVar = (zzga) zzaye.zza(parcel, zzga.CREATOR);
                zzaye.zzc(parcel);
                zzU(zzgaVar);
                parcel2.writeNoException();
                return true;
            case 30:
                zzef zzefVar = (zzef) zzaye.zza(parcel, zzef.CREATOR);
                zzaye.zzc(parcel);
                zzK(zzefVar);
                parcel2.writeNoException();
                return true;
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                String strZzr = zzr();
                parcel2.writeNoException();
                parcel2.writeString(strZzr);
                return true;
            case 32:
                zzcm zzcmVarZzj = zzj();
                parcel2.writeNoException();
                zzaye.zzf(parcel2, zzcmVarZzj);
                return true;
            case 33:
                zzbl zzblVarZzi = zzi();
                parcel2.writeNoException();
                zzaye.zzf(parcel2, zzblVarZzi);
                return true;
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                boolean zZzg2 = zzaye.zzg(parcel);
                zzaye.zzc(parcel);
                zzL(zZzg2);
                parcel2.writeNoException();
                return true;
            case C24020c9.f164483J /* 35 */:
                String strZzt = zzt();
                parcel2.writeNoException();
                parcel2.writeString(strZzt);
                return true;
            case 36:
                IBinder strongBinder5 = parcel.readStrongBinder();
                if (strongBinder5 != null) {
                    IInterface iInterfaceQueryLocalInterface5 = strongBinder5.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdMetadataListener");
                    zzcaVar = iInterfaceQueryLocalInterface5 instanceof zzcc ? (zzcc) iInterfaceQueryLocalInterface5 : new zzca(strongBinder5);
                }
                zzaye.zzc(parcel);
                zzE(zzcaVar);
                parcel2.writeNoException();
                return true;
            case 37:
                Bundle bundleZzd = zzd();
                parcel2.writeNoException();
                zzaye.zze(parcel2, bundleZzd);
                return true;
            case C24020c9.f164484K /* 38 */:
                String string3 = parcel.readString();
                zzaye.zzc(parcel);
                zzR(string3);
                parcel2.writeNoException();
                return true;
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                zzy zzyVar = (zzy) zzaye.zza(parcel, zzy.CREATOR);
                zzaye.zzc(parcel);
                zzI(zzyVar);
                parcel2.writeNoException();
                return true;
            case 40:
                zzbai zzbaiVarZze = zzbah.zze(parcel.readStrongBinder());
                zzaye.zzc(parcel);
                zzH(zzbaiVarZze);
                parcel2.writeNoException();
                return true;
            case 41:
                zzdy zzdyVarZzk = zzk();
                parcel2.writeNoException();
                zzaye.zzf(parcel2, zzdyVarZzk);
                return true;
            case 42:
                IBinder strongBinder6 = parcel.readStrongBinder();
                if (strongBinder6 != null) {
                    IInterface iInterfaceQueryLocalInterface6 = strongBinder6.queryLocalInterface("com.google.android.gms.ads.internal.client.IOnPaidEventListener");
                    zzdpVar = iInterfaceQueryLocalInterface6 instanceof zzdr ? (zzdr) iInterfaceQueryLocalInterface6 : new zzdp(strongBinder6);
                }
                zzaye.zzc(parcel);
                zzP(zzdpVar);
                parcel2.writeNoException();
                return true;
            case 43:
                zzm zzmVar2 = (zzm) zzaye.zza(parcel, zzm.CREATOR);
                IBinder strongBinder7 = parcel.readStrongBinder();
                if (strongBinder7 != null) {
                    IInterface iInterfaceQueryLocalInterface7 = strongBinder7.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoadCallback");
                    zzbmVar = iInterfaceQueryLocalInterface7 instanceof zzbo ? (zzbo) iInterfaceQueryLocalInterface7 : new zzbm(strongBinder7);
                }
                zzaye.zzc(parcel);
                zzy(zzmVar2, zzbmVar);
                parcel2.writeNoException();
                return true;
            case 44:
                IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzaye.zzc(parcel);
                zzW(iObjectWrapperAsInterface);
                parcel2.writeNoException();
                return true;
            case 45:
                IBinder strongBinder8 = parcel.readStrongBinder();
                if (strongBinder8 != null) {
                    IInterface iInterfaceQueryLocalInterface8 = strongBinder8.queryLocalInterface("com.google.android.gms.ads.internal.client.IFullScreenContentCallback");
                    zzcrVar = iInterfaceQueryLocalInterface8 instanceof zzct ? (zzct) iInterfaceQueryLocalInterface8 : new zzcr(strongBinder8);
                }
                zzaye.zzc(parcel);
                zzJ(zzcrVar);
                parcel2.writeNoException();
                return true;
            case 46:
                boolean zZzY = zzY();
                parcel2.writeNoException();
                int i7 = zzaye.zza;
                parcel2.writeInt(zZzY ? 1 : 0);
                return true;
        }
    }
}
