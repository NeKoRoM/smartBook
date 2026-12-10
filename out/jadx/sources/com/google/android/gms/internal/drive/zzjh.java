package com.google.android.gms.internal.drive;

/* JADX INFO: loaded from: classes7.dex */
final class zzjh extends zzjm {
    private final int zznv;
    private final int zznw;

    zzjh(byte[] bArr, int i3, int i4) {
        super(bArr);
        zzjc.zzb(i3, i3 + i4, bArr.length);
        this.zznv = i3;
        this.zznw = i4;
    }

    @Override // com.google.android.gms.internal.drive.zzjm, com.google.android.gms.internal.drive.zzjc
    public final int size() {
        return this.zznw;
    }

    @Override // com.google.android.gms.internal.drive.zzjm
    protected final int zzbw() {
        return this.zznv;
    }

    @Override // com.google.android.gms.internal.drive.zzjm, com.google.android.gms.internal.drive.zzjc
    public final byte zzs(int i3) {
        int size = size();
        if (((size - (i3 + 1)) | i3) >= 0) {
            return this.zzny[this.zznv + i3];
        }
        if (i3 < 0) {
            StringBuilder sb = new StringBuilder(22);
            sb.append("Index < 0: ");
            sb.append(i3);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("Index > length: ");
        sb2.append(i3);
        sb2.append(", ");
        sb2.append(size);
        throw new ArrayIndexOutOfBoundsException(sb2.toString());
    }

    @Override // com.google.android.gms.internal.drive.zzjm, com.google.android.gms.internal.drive.zzjc
    final byte zzt(int i3) {
        return this.zzny[this.zznv + i3];
    }
}
