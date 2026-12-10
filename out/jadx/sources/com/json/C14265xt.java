package com.json;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import okio.Segment;

/* JADX INFO: renamed from: com.ironsource.xt */
/* JADX INFO: loaded from: classes4.dex */
public class C14265xt {
    /* JADX INFO: renamed from: a */
    public static byte[] m98971a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[Segment.SIZE];
        while (true) {
            int i3 = inputStream.read(bArr, 0, Segment.SIZE);
            if (i3 == -1) {
                byteArrayOutputStream.flush();
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i3);
        }
    }
}
