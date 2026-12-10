package com.google.android.gms.internal.fido;

import java.io.IOException;

/* JADX INFO: loaded from: classes13.dex */
final class zzbc extends zzbe {
    final char[] zza;

    zzbc(String str, String str2) {
        zzbb zzbbVar = new zzbb("base16()", "0123456789ABCDEF".toCharArray());
        super(zzbbVar, null);
        this.zza = new char[512];
        zzam.zzc(zzbbVar.zzf.length == 16);
        for (int i3 = 0; i3 < 256; i3++) {
            this.zza[i3] = zzbbVar.zza(i3 >>> 4);
            this.zza[i3 | 256] = zzbbVar.zza(i3 & 15);
        }
    }

    @Override // com.google.android.gms.internal.fido.zzbe, com.google.android.gms.internal.fido.zzbf
    final void zza(Appendable appendable, byte[] bArr, int i3, int i4) throws IOException {
        zzam.zze(0, i4, bArr.length);
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = bArr[i5] & 255;
            appendable.append(this.zza[i6]);
            appendable.append(this.zza[i6 | 256]);
        }
    }
}
