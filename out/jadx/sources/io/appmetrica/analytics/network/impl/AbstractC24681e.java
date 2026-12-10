package io.appmetrica.analytics.network.impl;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.p400io.CloseableKt;
import okio.Segment;

/* JADX INFO: renamed from: io.appmetrica.analytics.network.impl.e */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractC24681e {
    /* JADX INFO: renamed from: a */
    public static final Map m146044a(Map map) {
        return Collections.unmodifiableMap(new HashMap(map));
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m146045a(int i3, Function0 function0) {
        try {
            InputStream inputStream = (InputStream) function0.invoke();
            if (inputStream != null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        try {
                            byte[] bArr = new byte[Segment.SIZE];
                            int i4 = 0;
                            while (true) {
                                int i5 = inputStream.read(bArr);
                                if (-1 == i5 || i4 > i3) {
                                    break;
                                    break;
                                }
                                if (i5 > 0) {
                                    byteArrayOutputStream.write(bArr, 0, i5);
                                    i4 += i5;
                                }
                            }
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            CloseableKt.m151481a(byteArrayOutputStream, null);
                            CloseableKt.m151481a(inputStream, null);
                            return byteArray;
                        } catch (Throwable unused) {
                            Unit unit = Unit.f175455a;
                            CloseableKt.m151481a(byteArrayOutputStream, null);
                            CloseableKt.m151481a(inputStream, null);
                            return new byte[0];
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            CloseableKt.m151481a(byteArrayOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        CloseableKt.m151481a(inputStream, th3);
                        throw th4;
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        return new byte[0];
    }
}
