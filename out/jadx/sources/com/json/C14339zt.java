package com.json;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import okio.Segment;

/* JADX INFO: renamed from: com.ironsource.zt */
/* JADX INFO: loaded from: classes2.dex */
public class C14339zt {
    /* JADX INFO: renamed from: a */
    public static byte[] m99262a(InputStream inputStream) throws IOException {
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
