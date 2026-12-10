package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
final class zzaop implements zzaoo {
    private final FileChannel zza;
    private final long zzb;
    private final long zzc;

    public zzaop(FileChannel fileChannel, long j3, long j4) {
        this.zza = fileChannel;
        this.zzb = j3;
        this.zzc = j4;
    }

    @Override // com.google.android.gms.internal.ads.zzaoo
    public final long zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzaoo
    public final void zzb(MessageDigest[] messageDigestArr, long j3, int i3) throws IOException {
        MappedByteBuffer map = this.zza.map(FileChannel.MapMode.READ_ONLY, this.zzb + j3, i3);
        map.load();
        for (MessageDigest messageDigest : messageDigestArr) {
            map.position(0);
            messageDigest.update(map);
        }
    }
}
