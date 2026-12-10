package com.google.android.gms.internal.ads;

import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class zzecs implements zzgee {
    final /* synthetic */ boolean zza;
    final /* synthetic */ zzect zzb;

    zzecs(zzect zzectVar, boolean z2) {
        this.zza = z2;
        this.zzb = zzectVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgee
    public final void zza(Throwable th) {
        com.google.android.gms.ads.internal.util.client.zzm.zzg("Failed to get signals bundle");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:25:0x006c  */
    /* JADX WARN: Code duplicated, block: B:27:0x0074  */
    /* JADX WARN: Code duplicated, block: B:28:0x0076  */
    /* JADX WARN: Code duplicated, block: B:30:0x007e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0080  */
    /* JADX WARN: Code duplicated, block: B:33:0x0088  */
    /* JADX WARN: Code duplicated, block: B:34:0x008a  */
    /* JADX WARN: Code duplicated, block: B:36:0x0092  */
    /* JADX WARN: Code duplicated, block: B:37:0x0094  */
    /* JADX WARN: Code duplicated, block: B:39:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0099 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x009d  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a9  */
    @Override // com.google.android.gms.internal.ads.zzgee
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        List listEmptyList;
        List listAsList;
        final ArrayList arrayList;
        Iterator it;
        byte b3;
        zzbbs.zzd.zza zzaVar;
        Bundle bundle = (Bundle) obj;
        if (this.zzb.zzf()) {
            return;
        }
        Object obj2 = bundle.get("ad_types");
        if (!(obj2 instanceof List)) {
            if (obj2 instanceof String[]) {
                listAsList = Arrays.asList((String[]) obj2);
            } else {
                listEmptyList = Collections.emptyList();
            }
            arrayList = new ArrayList();
            it = listEmptyList.iterator();
            while (it.hasNext()) {
                switch ((String) it.next()) {
                    case "banner":
                        b3 = 0;
                        break;
                    case "native":
                        b3 = 2;
                        break;
                    case "rewarded":
                        b3 = 3;
                        break;
                    case "interstitial":
                        b3 = 1;
                        break;
                    default:
                        b3 = -1;
                        break;
                }
                if (b3 != 0) {
                    zzaVar = zzbbs.zzd.zza.BANNER;
                } else if (b3 != 1) {
                    zzaVar = zzbbs.zzd.zza.INTERSTITIAL;
                } else if (b3 != 2) {
                    zzaVar = zzbbs.zzd.zza.NATIVE_APP_INSTALL;
                } else if (b3 != 3) {
                    zzaVar = zzbbs.zzd.zza.AD_FORMAT_TYPE_UNSPECIFIED;
                } else {
                    zzaVar = zzbbs.zzd.zza.REWARD_BASED_VIDEO_AD;
                }
                arrayList.add(zzaVar);
            }
            final zzbbs.zzaf.zzd zzdVarZzb = zzect.zzb(this.zzb, bundle);
            final zzbbs.zzab zzabVarZza = zzect.zza(this.zzb, bundle);
            zzect zzectVar = this.zzb;
            zzectVar.zza.zza(new zzfiv() { // from class: com.google.android.gms.internal.ads.zzecr
                @Override // com.google.android.gms.internal.ads.zzfiv
                public final Object zza(Object obj3) {
                    zzecs zzecsVar = this.zza;
                    SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj3;
                    if (zzecsVar.zzb.zzf()) {
                        return null;
                    }
                    zzbbs.zzaf.zzd zzdVar = zzdVarZzb;
                    zzbbs.zzab zzabVar = zzabVarZza;
                    ArrayList arrayList2 = arrayList;
                    zzect zzectVar2 = zzecsVar.zzb;
                    boolean z2 = zzecsVar.zza;
                    byte[] bArrZze = zzect.zze(zzectVar2, z2, arrayList2, zzabVar, zzdVar);
                    zzecw.zzf(sQLiteDatabase, z2, true);
                    zzecw.zzc(sQLiteDatabase, zzecsVar.zzb.zzf.zzd(), bArrZze);
                    return null;
                }
            });
        }
        listAsList = (List) obj2;
        ArrayList arrayList2 = new ArrayList(listAsList.size());
        for (Object obj3 : listAsList) {
            if (obj3 instanceof String) {
                arrayList2.add((String) obj3);
            }
        }
        listEmptyList = Collections.unmodifiableList(arrayList2);
        arrayList = new ArrayList();
        it = listEmptyList.iterator();
        while (it.hasNext()) {
            switch ((String) it.next()) {
                case -1396342996:
                    if (!r2.equals("banner")) {
                        b3 = 0;
                    } else {
                        b3 = -1;
                    }
                    break;
                case -1052618729:
                    if (!r2.equals("native")) {
                        b3 = 2;
                    } else {
                        b3 = -1;
                    }
                    break;
                case -239580146:
                    if (!r2.equals("rewarded")) {
                        b3 = 3;
                    } else {
                        b3 = -1;
                    }
                    break;
                case 604727084:
                    if (!r2.equals("interstitial")) {
                        b3 = 1;
                    } else {
                        b3 = -1;
                    }
                    break;
                default:
                    b3 = -1;
                    break;
            }
            if (b3 != 0) {
                zzaVar = zzbbs.zzd.zza.BANNER;
            } else if (b3 != 1) {
                zzaVar = zzbbs.zzd.zza.INTERSTITIAL;
            } else if (b3 != 2) {
                zzaVar = zzbbs.zzd.zza.NATIVE_APP_INSTALL;
            } else if (b3 != 3) {
                zzaVar = zzbbs.zzd.zza.AD_FORMAT_TYPE_UNSPECIFIED;
            } else {
                zzaVar = zzbbs.zzd.zza.REWARD_BASED_VIDEO_AD;
            }
            arrayList.add(zzaVar);
        }
        final zzbbs.zzaf.zzd zzdVarZzb2 = zzect.zzb(this.zzb, bundle);
        final zzbbs.zzab zzabVarZza2 = zzect.zza(this.zzb, bundle);
        zzect zzectVar2 = this.zzb;
        zzectVar2.zza.zza(new zzfiv() { // from class: com.google.android.gms.internal.ads.zzecr
            @Override // com.google.android.gms.internal.ads.zzfiv
            public final Object zza(Object obj4) {
                zzecs zzecsVar = this.zza;
                SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj4;
                if (zzecsVar.zzb.zzf()) {
                    return null;
                }
                zzbbs.zzaf.zzd zzdVar = zzdVarZzb2;
                zzbbs.zzab zzabVar = zzabVarZza2;
                ArrayList arrayList3 = arrayList;
                zzect zzectVar3 = zzecsVar.zzb;
                boolean z2 = zzecsVar.zza;
                byte[] bArrZze = zzect.zze(zzectVar3, z2, arrayList3, zzabVar, zzdVar);
                zzecw.zzf(sQLiteDatabase, z2, true);
                zzecw.zzc(sQLiteDatabase, zzecsVar.zzb.zzf.zzd(), bArrZze);
                return null;
            }
        });
    }
}
