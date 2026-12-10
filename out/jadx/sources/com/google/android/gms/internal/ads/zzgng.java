package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class zzgng {

    @Nullable
    private ArrayList zza = new ArrayList();
    private zzgnd zzb = zzgnd.zza;

    @Nullable
    private Integer zzc = null;

    public final zzgng zza(zzgfy zzgfyVar, int i3, String str, String str2) {
        ArrayList arrayList = this.zza;
        if (arrayList == null) {
            throw new IllegalStateException("addEntry cannot be called after build()");
        }
        arrayList.add(new zzgnh(zzgfyVar, i3, str, str2, null));
        return this;
    }

    public final zzgng zzb(zzgnd zzgndVar) {
        if (this.zza == null) {
            throw new IllegalStateException("setAnnotations cannot be called after build()");
        }
        this.zzb = zzgndVar;
        return this;
    }

    public final zzgng zzc(int i3) {
        if (this.zza == null) {
            throw new IllegalStateException("setPrimaryKeyId cannot be called after build()");
        }
        this.zzc = Integer.valueOf(i3);
        return this;
    }

    public final zzgnj zzd() throws GeneralSecurityException {
        if (this.zza == null) {
            throw new IllegalStateException("cannot call build() twice");
        }
        Integer num = this.zzc;
        if (num != null) {
            int iIntValue = num.intValue();
            ArrayList arrayList = this.zza;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                int iZza = ((zzgnh) arrayList.get(i3)).zza();
                i3++;
                if (iZza == iIntValue) {
                }
            }
            throw new GeneralSecurityException("primary key ID is not present in entries");
        }
        zzgnj zzgnjVar = new zzgnj(this.zzb, Collections.unmodifiableList(this.zza), this.zzc, null);
        this.zza = null;
        return zzgnjVar;
    }
}
