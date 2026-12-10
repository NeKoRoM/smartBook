package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes12.dex */
final class zzrf extends zzcn {
    private static final int zzd = Float.floatToIntBits(Float.NaN);

    zzrf() {
    }

    private static void zzo(int i3, ByteBuffer byteBuffer) {
        int iFloatToIntBits = Float.floatToIntBits((float) (((double) i3) * 4.656612875245797E-10d));
        if (iFloatToIntBits == zzd) {
            iFloatToIntBits = Float.floatToIntBits(0.0f);
        }
        byteBuffer.putInt(iFloatToIntBits);
    }

    @Override // com.google.android.gms.internal.ads.zzcm
    public final void zze(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferZzj;
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i3 = iLimit - iPosition;
        int i4 = this.zzb.zzd;
        if (i4 == 21) {
            byteBufferZzj = zzj((i3 / 3) * 4);
            while (iPosition < iLimit) {
                zzo(((byteBuffer.get(iPosition) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition + 2) & 255) << 24), byteBufferZzj);
                iPosition += 3;
            }
        } else if (i4 == 22) {
            byteBufferZzj = zzj(i3);
            while (iPosition < iLimit) {
                int i5 = byteBuffer.get(iPosition) & 255;
                int i6 = (byteBuffer.get(iPosition + 1) & 255) << 8;
                zzo(i5 | i6 | ((byteBuffer.get(iPosition + 2) & 255) << 16) | ((byteBuffer.get(iPosition + 3) & 255) << 24), byteBufferZzj);
                iPosition += 4;
            }
        } else if (i4 == 1342177280) {
            byteBufferZzj = zzj((i3 / 3) * 4);
            while (iPosition < iLimit) {
                zzo(((byteBuffer.get(iPosition + 2) & 255) << 8) | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition) & 255) << 24), byteBufferZzj);
                iPosition += 3;
            }
        } else {
            if (i4 != 1610612736) {
                throw new IllegalStateException();
            }
            byteBufferZzj = zzj(i3);
            while (iPosition < iLimit) {
                int i7 = byteBuffer.get(iPosition + 3) & 255;
                int i8 = (byteBuffer.get(iPosition + 2) & 255) << 8;
                zzo(i7 | i8 | ((byteBuffer.get(iPosition + 1) & 255) << 16) | ((byteBuffer.get(iPosition) & 255) << 24), byteBufferZzj);
                iPosition += 4;
            }
        }
        byteBuffer.position(byteBuffer.limit());
        byteBufferZzj.flip();
    }

    @Override // com.google.android.gms.internal.ads.zzcn
    public final zzck zzi(zzck zzckVar) throws zzcl {
        int i3 = zzckVar.zzd;
        int i4 = zzen.zza;
        if (i3 == 21 || i3 == 1342177280 || i3 == 22 || i3 == 1610612736) {
            return new zzck(zzckVar.zzb, zzckVar.zzc, 4);
        }
        if (i3 == 4) {
            return zzck.zza;
        }
        throw new zzcl("Unhandled input format:", zzckVar);
    }
}
