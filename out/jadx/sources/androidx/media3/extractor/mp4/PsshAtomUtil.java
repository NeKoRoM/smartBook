package androidx.media3.extractor.mp4;

import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.UnstableApi;
import java.nio.ByteBuffer;
import java.util.UUID;

/* JADX INFO: loaded from: classes13.dex */
@UnstableApi
public final class PsshAtomUtil {

    /* JADX INFO: loaded from: classes14.dex */
    private static class PsshAtom {

        /* JADX INFO: renamed from: a */
        private final UUID f44702a;

        /* JADX INFO: renamed from: b */
        private final int f44703b;

        /* JADX INFO: renamed from: c */
        private final byte[] f44704c;

        public PsshAtom(UUID uuid, int i3, byte[] bArr) {
            this.f44702a = uuid;
            this.f44703b = i3;
            this.f44704c = bArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m37809a(UUID uuid, byte[] bArr) {
        return m37810b(uuid, null, bArr);
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m37810b(UUID uuid, UUID[] uuidArr, byte[] bArr) {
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
    public static boolean m37811c(byte[] bArr) {
        return m37812d(bArr) != null;
    }

    /* JADX INFO: renamed from: d */
    private static PsshAtom m37812d(byte[] bArr) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(bArr);
        if (parsableByteArray.m32859g() < 32) {
            return null;
        }
        parsableByteArray.m32852U(0);
        if (parsableByteArray.m32867q() != parsableByteArray.m32854a() + 4 || parsableByteArray.m32867q() != 1886614376) {
            return null;
        }
        int iM37674c = Atom.m37674c(parsableByteArray.m32867q());
        if (iM37674c > 1) {
            Log.m32767i("PsshAtomUtil", "Unsupported pssh version: " + iM37674c);
            return null;
        }
        UUID uuid = new UUID(parsableByteArray.m32832A(), parsableByteArray.m32832A());
        if (iM37674c == 1) {
            parsableByteArray.m32853V(parsableByteArray.m32843L() * 16);
        }
        int iM32843L = parsableByteArray.m32843L();
        if (iM32843L != parsableByteArray.m32854a()) {
            return null;
        }
        byte[] bArr2 = new byte[iM32843L];
        parsableByteArray.m32863l(bArr2, 0, iM32843L);
        return new PsshAtom(uuid, iM37674c, bArr2);
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m37813e(byte[] bArr, UUID uuid) {
        PsshAtom psshAtomM37812d = m37812d(bArr);
        if (psshAtomM37812d == null) {
            return null;
        }
        if (uuid.equals(psshAtomM37812d.f44702a)) {
            return psshAtomM37812d.f44704c;
        }
        Log.m32767i("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + psshAtomM37812d.f44702a + ".");
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static UUID m37814f(byte[] bArr) {
        PsshAtom psshAtomM37812d = m37812d(bArr);
        if (psshAtomM37812d == null) {
            return null;
        }
        return psshAtomM37812d.f44702a;
    }

    /* JADX INFO: renamed from: g */
    public static int m37815g(byte[] bArr) {
        PsshAtom psshAtomM37812d = m37812d(bArr);
        if (psshAtomM37812d == null) {
            return -1;
        }
        return psshAtomM37812d.f44703b;
    }
}
