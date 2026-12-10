package com.google.firebase.installations;

import android.util.Base64;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class RandomFidGenerator {

    /* JADX INFO: renamed from: a */
    private static final byte f91026a = Byte.parseByte("01110000", 2);

    /* JADX INFO: renamed from: b */
    private static final byte f91027b = Byte.parseByte("00001111", 2);

    /* JADX INFO: renamed from: b */
    private static String m85118b(byte[] bArr) {
        return new String(Base64.encode(bArr, 11), Charset.defaultCharset()).substring(0, 22);
    }

    /* JADX INFO: renamed from: c */
    private static byte[] m85119c(UUID uuid, byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.putLong(uuid.getMostSignificantBits());
        byteBufferWrap.putLong(uuid.getLeastSignificantBits());
        return byteBufferWrap.array();
    }

    /* JADX INFO: renamed from: a */
    public String m85120a() {
        byte[] bArrM85119c = m85119c(UUID.randomUUID(), new byte[17]);
        byte b3 = bArrM85119c[0];
        bArrM85119c[16] = b3;
        bArrM85119c[0] = (byte) ((b3 & f91027b) | f91026a);
        return m85118b(bArrM85119c);
    }
}
