package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes14.dex */
final class zzhcd implements zzgzd {
    static final zzgzd zza = new zzhcd();

    private zzhcd() {
    }

    @Override // com.google.android.gms.internal.ads.zzgzd
    public final boolean zza(int i3) {
        if (i3 != 0 && i3 != 1 && i3 != 2 && i3 != 1999) {
            switch (i3) {
                case 1000:
                case 1001:
                case 1002:
                case 1003:
                case 1004:
                case 1005:
                case 1006:
                case 1007:
                case 1008:
                case 1009:
                case 1010:
                    break;
                default:
                    return false;
            }
        }
        return true;
    }
}
