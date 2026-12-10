package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.nio.ByteBuffer;
import java.util.UUID;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public final class PsshAtomUtil {

    /* JADX INFO: loaded from: classes4.dex */
    private static class PsshAtom {

        /* JADX INFO: renamed from: a */
        private final UUID f75794a;

        /* JADX INFO: renamed from: b */
        private final int f75795b;

        /* JADX INFO: renamed from: c */
        private final byte[] f75796c;

        public PsshAtom(UUID uuid, int i3, byte[] bArr) {
            this.f75794a = uuid;
            this.f75795b = i3;
            this.f75796c = bArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m69744a(UUID uuid, byte[] bArr) {
        return m69745b(uuid, null, bArr);
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m69745b(UUID uuid, UUID[] uuidArr, byte[] bArr) {
        int length = (bArr != null ? bArr.length : 0) + 32;
        if (uuidArr != null) {
            length += (uuidArr.length * 16) + 4;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length);
        byteBufferAllocate.putInt(1886614376);
        byteBufferAllocate.putInt(uuidArr != null ? 16777216 : 0);
        byteBufferAllocate.putLong(uuid.getMostSignificantBits());
        byteBufferAllocate.putLong(uuid.getLeastSignificantBits());
        if (uuidArr != null) {
            byteBufferAllocate.putInt(uuidArr.length);
            for (UUID uuid2 : uuidArr) {
                byteBufferAllocate.putLong(uuid2.getMostSignificantBits());
                byteBufferAllocate.putLong(uuid2.getLeastSignificantBits());
            }
        }
        if (bArr != null && bArr.length != 0) {
            byteBufferAllocate.putInt(bArr.length);
            byteBufferAllocate.put(bArr);
        }
        return byteBufferAllocate.array();
    }

    /* JADX INFO: renamed from: c */
    public static boolean m69746c(byte[] bArr) {
        return m69747d(bArr) != null;
    }

    /* JADX INFO: renamed from: d */
    private static PsshAtom m69747d(byte[] bArr) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr);
        if (parsableByteArray.m73860g() < 32) {
            return null;
        }
        parsableByteArray.m73853U(0);
        if (parsableByteArray.m73868q() != parsableByteArray.m73855a() + 4 || parsableByteArray.m73868q() != 1886614376) {
            return null;
        }
        int iM69609c = Atom.m69609c(parsableByteArray.m73868q());
        if (iM69609c > 1) {
            Log.m73742i("PsshAtomUtil", "Unsupported pssh version: " + iM69609c);
            return null;
        }
        UUID uuid = new UUID(parsableByteArray.m73833A(), parsableByteArray.m73833A());
        if (iM69609c == 1) {
            parsableByteArray.m73854V(parsableByteArray.m73844L() * 16);
        }
        int iM73844L = parsableByteArray.m73844L();
        if (iM73844L != parsableByteArray.m73855a()) {
            return null;
        }
        byte[] bArr2 = new byte[iM73844L];
        parsableByteArray.m73864l(bArr2, 0, iM73844L);
        return new PsshAtom(uuid, iM69609c, bArr2);
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m69748e(byte[] bArr, UUID uuid) {
        PsshAtom psshAtomM69747d = m69747d(bArr);
        if (psshAtomM69747d == null) {
            return null;
        }
        if (uuid.equals(psshAtomM69747d.f75794a)) {
            return psshAtomM69747d.f75796c;
        }
        Log.m73742i("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + psshAtomM69747d.f75794a + ".");
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static UUID m69749f(byte[] bArr) {
        PsshAtom psshAtomM69747d = m69747d(bArr);
        if (psshAtomM69747d == null) {
            return null;
        }
        return psshAtomM69747d.f75794a;
    }

    /* JADX INFO: renamed from: g */
    public static int m69750g(byte[] bArr) {
        PsshAtom psshAtomM69747d = m69747d(bArr);
        if (psshAtomM69747d == null) {
            return -1;
        }
        return psshAtomM69747d.f75795b;
    }
}
