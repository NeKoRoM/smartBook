package com.applovin.impl;

import java.nio.ByteBuffer;
import java.util.UUID;

/* JADX INFO: renamed from: com.applovin.impl.ji */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC4511ji {

    /* JADX INFO: renamed from: com.applovin.impl.ji$a */
    private static class a {

        /* JADX INFO: renamed from: a */
        private final UUID f55536a;

        /* JADX INFO: renamed from: b */
        private final int f55537b;

        /* JADX INFO: renamed from: c */
        private final byte[] f55538c;

        public a(UUID uuid, int i3, byte[] bArr) {
            this.f55536a = uuid;
            this.f55537b = i3;
            this.f55538c = bArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m49070a(byte[] bArr) {
        return m49074b(bArr) != null;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m49071a(UUID uuid, byte[] bArr) {
        return m49072a(uuid, null, bArr);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m49072a(UUID uuid, UUID[] uuidArr, byte[] bArr) {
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

    /* JADX INFO: renamed from: a */
    public static byte[] m49073a(byte[] bArr, UUID uuid) {
        a aVarM49074b = m49074b(bArr);
        if (aVarM49074b == null) {
            return null;
        }
        if (uuid.equals(aVarM49074b.f55536a)) {
            return aVarM49074b.f55538c;
        }
        AbstractC4791oc.m50452d("PsshAtomUtil", "UUID mismatch. Expected: " + uuid + ", got: " + aVarM49074b.f55536a + ".");
        return null;
    }

    /* JADX INFO: renamed from: b */
    private static a m49074b(byte[] bArr) {
        C4177ah c4177ah = new C4177ah(bArr);
        if (c4177ah.m46090e() < 32) {
            return null;
        }
        c4177ah.m46093f(0);
        if (c4177ah.m46098j() != c4177ah.m46076a() + 4 || c4177ah.m46098j() != 1886614376) {
            return null;
        }
        int iM48892c = AbstractC4494j1.m48892c(c4177ah.m46098j());
        if (iM48892c > 1) {
            AbstractC4791oc.m50452d("PsshAtomUtil", "Unsupported pssh version: " + iM48892c);
            return null;
        }
        UUID uuid = new UUID(c4177ah.m46107s(), c4177ah.m46107s());
        if (iM48892c == 1) {
            c4177ah.m46095g(c4177ah.m46072A() * 16);
        }
        int iM46072A = c4177ah.m46072A();
        if (iM46072A != c4177ah.m46076a()) {
            return null;
        }
        byte[] bArr2 = new byte[iM46072A];
        c4177ah.m46083a(bArr2, 0, iM46072A);
        return new a(uuid, iM48892c, bArr2);
    }

    /* JADX INFO: renamed from: c */
    public static UUID m49075c(byte[] bArr) {
        a aVarM49074b = m49074b(bArr);
        if (aVarM49074b == null) {
            return null;
        }
        return aVarM49074b.f55536a;
    }

    /* JADX INFO: renamed from: d */
    public static int m49076d(byte[] bArr) {
        a aVarM49074b = m49074b(bArr);
        if (aVarM49074b == null) {
            return -1;
        }
        return aVarM49074b.f55537b;
    }
}
