package com.google.android.gms.internal.drive;

/* JADX INFO: loaded from: classes3.dex */
final class zzjq extends zzjo {
    private final byte[] buffer;
    private int limit;
    private int pos;
    private final boolean zzoc;
    private int zzod;
    private int zzoe;
    private int zzof;

    private zzjq(byte[] bArr, int i3, int i4, boolean z2) {
        super();
        this.zzof = Integer.MAX_VALUE;
        this.buffer = bArr;
        this.limit = i4 + i3;
        this.pos = i3;
        this.zzoe = i3;
        this.zzoc = z2;
    }

    @Override // com.google.android.gms.internal.drive.zzjo
    public final int zzbz() {
        return this.pos - this.zzoe;
    }

    @Override // com.google.android.gms.internal.drive.zzjo
    public final int zzv(int i3) throws zzkq {
        if (i3 < 0) {
            throw zzkq.zzdj();
        }
        int iZzbz = i3 + zzbz();
        int i4 = this.zzof;
        if (iZzbz > i4) {
            throw zzkq.zzdi();
        }
        this.zzof = iZzbz;
        int i5 = this.limit + this.zzod;
        this.limit = i5;
        int i6 = i5 - this.zzoe;
        if (i6 > iZzbz) {
            int i7 = i6 - iZzbz;
            this.zzod = i7;
            this.limit = i5 - i7;
        } else {
            this.zzod = 0;
        }
        return i4;
    }
}
