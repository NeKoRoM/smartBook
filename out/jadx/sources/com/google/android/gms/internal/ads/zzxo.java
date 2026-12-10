package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
public final class zzxo extends zzca {
    private boolean zza;
    private boolean zzb;
    private boolean zzc;
    private boolean zzd;
    private boolean zze;
    private boolean zzf;
    private boolean zzg;
    private final SparseArray zzh;
    private final SparseBooleanArray zzi;

    @Deprecated
    public zzxo() {
        this.zzh = new SparseArray();
        this.zzi = new SparseBooleanArray();
        zzx();
    }

    public zzxo(Context context) {
        super.zze(context);
        Point pointZzw = zzen.zzw(context);
        super.zzf(pointZzw.x, pointZzw.y, true);
        this.zzh = new SparseArray();
        this.zzi = new SparseBooleanArray();
        zzx();
    }

    /* synthetic */ zzxo(zzxp zzxpVar, zzya zzyaVar) {
        super(zzxpVar);
        this.zza = zzxpVar.zzC;
        this.zzb = zzxpVar.zzE;
        this.zzc = zzxpVar.zzG;
        this.zzd = zzxpVar.zzL;
        this.zze = zzxpVar.zzM;
        this.zzf = zzxpVar.zzN;
        this.zzg = zzxpVar.zzP;
        SparseArray sparseArray = zzxpVar.zzR;
        SparseArray sparseArray2 = new SparseArray();
        for (int i3 = 0; i3 < sparseArray.size(); i3++) {
            sparseArray2.put(sparseArray.keyAt(i3), new HashMap((Map) sparseArray.valueAt(i3)));
        }
        this.zzh = sparseArray2;
        this.zzi = zzxpVar.zzS.clone();
    }

    private final void zzx() {
        this.zza = true;
        this.zzb = true;
        this.zzc = true;
        this.zzd = true;
        this.zze = true;
        this.zzf = true;
        this.zzg = true;
    }

    public final zzxo zzp(int i3, boolean z2) {
        if (this.zzi.get(i3) != z2) {
            if (z2) {
                this.zzi.put(i3, true);
            } else {
                this.zzi.delete(i3);
            }
        }
        return this;
    }
}
