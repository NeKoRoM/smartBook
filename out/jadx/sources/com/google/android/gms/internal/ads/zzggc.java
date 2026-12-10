package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
public final class zzggc {
    private final List zza = new ArrayList();
    private final zzgnd zzb = zzgnd.zza;
    private boolean zzc = false;

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzd() {
        Iterator it = this.zza.iterator();
        while (it.hasNext()) {
            ((zzgga) it.next()).zza = false;
        }
    }

    public final zzggc zza(zzgga zzggaVar) {
        if (zzggaVar.zzf != null) {
            throw new IllegalStateException("Entry has already been added to a KeysetHandle.Builder");
        }
        if (zzggaVar.zza) {
            zzd();
        }
        zzggaVar.zzf = this;
        this.zza.add(zzggaVar);
        return this;
    }

    public final zzggf zzb() throws GeneralSecurityException {
        int i3;
        int i4;
        if (this.zzc) {
            throw new GeneralSecurityException("KeysetHandle.Builder#build must only be called once");
        }
        char c3 = 1;
        this.zzc = true;
        List list = this.zza;
        zzgui zzguiVarZzc = zzgum.zzc();
        ArrayList arrayList = new ArrayList(list.size());
        List list2 = this.zza;
        char c4 = 0;
        int i5 = 0;
        while (i5 < list2.size() - 1) {
            int i6 = i5 + 1;
            if (((zzgga) list2.get(i5)).zze == zzggb.zza && ((zzgga) list2.get(i6)).zze != zzggb.zza) {
                throw new GeneralSecurityException("Entries with 'withRandomId()' may only be followed by other entries with 'withRandomId()'.");
            }
            i5 = i6;
        }
        HashSet hashSet = new HashSet();
        Integer num = null;
        for (zzgga zzggaVar : this.zza) {
            zzgfy unused = zzggaVar.zzb;
            if (zzggaVar.zze == null) {
                throw new GeneralSecurityException("No ID was set (with withFixedId or withRandomId)");
            }
            int i7 = 4;
            if (zzggaVar.zze == zzggb.zza) {
                i3 = 0;
                while (true) {
                    if (i3 != 0 && !hashSet.contains(Integer.valueOf(i3))) {
                        break;
                    }
                    SecureRandom secureRandom = new SecureRandom();
                    byte[] bArr = new byte[i7];
                    int i8 = 0;
                    while (i8 == 0) {
                        secureRandom.nextBytes(bArr);
                        i8 = ((bArr[2] & 255) << 8) | ((bArr[c4] & 255) << 24) | ((bArr[c3] & 255) << 16) | (bArr[3] & 255);
                        c4 = 0;
                        i7 = 4;
                    }
                    i3 = i8;
                }
            } else {
                zzggb unused2 = zzggaVar.zze;
                i3 = 0;
            }
            Integer numValueOf = Integer.valueOf(i3);
            if (hashSet.contains(numValueOf)) {
                throw new GeneralSecurityException("Id " + i3 + " is used twice in the keyset");
            }
            hashSet.add(numValueOf);
            zzgga.zza(zzggaVar);
            zzgfw zzgfwVarZza = zzgnp.zzb().zza(zzggaVar.zzd, c3 != zzggaVar.zzd.zza() ? null : numValueOf);
            zzggd zzggdVar = new zzggd(zzgfwVarZza, zzggaVar.zzb, i3, zzggaVar.zza, null);
            zzgfy zzgfyVar = zzggaVar.zzb;
            zzgow zzgowVar = (zzgow) zzgnz.zzc().zzd(zzgfwVarZza, zzgow.class, zzggn.zza());
            Integer numZzf = zzgowVar.zzf();
            if (numZzf != null && numZzf.intValue() != i3) {
                throw new GeneralSecurityException("Wrong ID set for key with ID requirement");
            }
            zzgfy zzgfyVar2 = zzgfy.zza;
            if (zzgfyVar2.equals(zzgfyVar)) {
                i4 = 3;
            } else if (zzgfy.zzb.equals(zzgfyVar)) {
                i4 = 4;
            } else {
                if (!zzgfy.zzc.equals(zzgfyVar)) {
                    throw new IllegalStateException("Unknown key status");
                }
                i4 = 5;
            }
            zzguj zzgujVarZzc = zzguk.zzc();
            zzgtx zzgtxVarZza = zzgua.zza();
            zzgtxVarZza.zzb(zzgowVar.zzg());
            zzgtxVarZza.zzc(zzgowVar.zze());
            zzgtxVarZza.zza(zzgowVar.zzb());
            zzgujVarZzc.zza(zzgtxVarZza);
            zzgujVarZzc.zzd(i4);
            zzgujVarZzc.zzb(i3);
            zzgujVarZzc.zzc(zzgowVar.zzc());
            zzguiVarZzc.zza((zzguk) zzgujVarZzc.zzbr());
            if (zzggaVar.zza) {
                if (num != null) {
                    throw new GeneralSecurityException("Two primaries were set");
                }
                if (zzggaVar.zzb != zzgfyVar2) {
                    throw new GeneralSecurityException("Primary key is not enabled");
                }
                num = numValueOf;
            }
            arrayList.add(zzggdVar);
            c3 = 1;
            c4 = 0;
        }
        if (num == null) {
            throw new GeneralSecurityException("No primary was set");
        }
        zzguiVarZzc.zzb(num.intValue());
        zzgum zzgumVar = (zzgum) zzguiVarZzc.zzbr();
        zzggf.zzh(zzgumVar);
        return new zzggf(zzgumVar, arrayList, this.zzb, null);
    }
}
