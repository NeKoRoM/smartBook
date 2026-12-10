package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes6.dex */
public abstract class zzhfg extends zzhfe implements zzarc {
    private int zzg;

    protected zzhfg(String str) {
        super("mvhd");
    }

    public final int zzg() {
        if (!this.zzb) {
            zzf();
        }
        return this.zzg;
    }

    protected final long zzh(ByteBuffer byteBuffer) {
        this.zzg = zzarb.zzc(byteBuffer.get());
        zzarb.zzd(byteBuffer);
        byteBuffer.get();
        return 4L;
    }
}
