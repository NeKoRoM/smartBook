package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes14.dex */
final class zzgf extends zzgi {
    private final int zzc;

    zzgf(byte[] bArr, int i3, int i4) {
        super(bArr);
        zzgk.zzh(0, i4, bArr.length);
        this.zzc = i4;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgi, com.google.android.gms.internal.play_billing.zzgk
    public final byte zza(int i3) {
        int i4 = this.zzc;
        if (((i4 - (i3 + 1)) | i3) >= 0) {
            return ((zzgi) this).zza[i3];
        }
        if (i3 < 0) {
            throw new ArrayIndexOutOfBoundsException("Index < 0: " + i3);
        }
        throw new ArrayIndexOutOfBoundsException("Index > length: " + i3 + ", " + i4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgi, com.google.android.gms.internal.play_billing.zzgk
    final byte zzb(int i3) {
        return ((zzgi) this).zza[i3];
    }

    @Override // com.google.android.gms.internal.play_billing.zzgi
    protected final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.play_billing.zzgi, com.google.android.gms.internal.play_billing.zzgk
    public final int zzd() {
        return this.zzc;
    }
}
