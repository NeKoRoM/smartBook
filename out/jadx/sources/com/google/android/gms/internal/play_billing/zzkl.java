package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes7.dex */
public final class zzkl extends zzhk implements zzin {
    private static final zzkl zzb;

    static {
        zzkl zzklVar = new zzkl();
        zzb = zzklVar;
        zzhk.zzx(zzkl.class, zzklVar);
    }

    private zzkl() {
    }

    public static zzkl zzB() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.zzhk
    protected final Object zzd(int i3, Object obj, Object obj2) {
        int i4 = i3 - 1;
        if (i4 == 0) {
            return (byte) 1;
        }
        zzkk zzkkVar = null;
        if (i4 == 2) {
            return zzhk.zzu(zzb, "\u0004\u0000", null);
        }
        if (i4 == 3) {
            return new zzkl();
        }
        if (i4 == 4) {
            return new zzkj(zzkkVar);
        }
        if (i4 != 5) {
            return null;
        }
        return zzb;
    }
}
