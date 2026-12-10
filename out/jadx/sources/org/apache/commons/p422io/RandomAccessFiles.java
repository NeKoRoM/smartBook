package org.apache.commons.p422io;

import java.io.IOException;
import java.io.RandomAccessFile;
import org.apache.commons.p422io.function.IOTriFunction;

/* JADX INFO: loaded from: classes3.dex */
public class RandomAccessFiles {
    /* JADX INFO: renamed from: a */
    public static byte[] m162282a(final RandomAccessFile randomAccessFile, long j3, int i3) throws IOException {
        randomAccessFile.seek(j3);
        return IOUtils.m162249D(new IOTriFunction() { // from class: org.apache.commons.io.m
            @Override // org.apache.commons.p422io.function.IOTriFunction
            /* JADX INFO: renamed from: a */
            public final Object mo162549a(Object obj, Object obj2, Object obj3) {
                return Integer.valueOf(randomAccessFile.read((byte[]) obj, ((Integer) obj2).intValue(), ((Integer) obj3).intValue()));
            }
        }, i3);
    }
}
