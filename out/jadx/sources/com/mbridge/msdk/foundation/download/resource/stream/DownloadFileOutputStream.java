package com.mbridge.msdk.foundation.download.resource.stream;

import java.io.IOException;

/* JADX INFO: loaded from: classes13.dex */
public interface DownloadFileOutputStream {
    void close() throws IOException;

    void flushAndSync() throws IOException;

    void seek(long j3) throws IllegalAccessException, IOException;

    void setLength(long j3) throws IllegalAccessException, IOException;

    void write(byte[] bArr, int i3, int i4) throws IOException;
}
