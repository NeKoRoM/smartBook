package com.google.android.gms.internal.drive;

/* JADX INFO: loaded from: classes8.dex */
final class zzjk {
    private final byte[] buffer;
    private final zzjr zznx;

    private zzjk(int i3) {
        byte[] bArr = new byte[i3];
        this.buffer = bArr;
        this.zznx = zzjr.zzb(bArr);
    }

    /* synthetic */ zzjk(int i3, zzjd zzjdVar) {
        this(i3);
    }

    public final zzjc zzbx() {
        this.zznx.zzcb();
        return new zzjm(this.buffer);
    }

    public final zzjr zzby() {
        return this.zznx;
    }
}
