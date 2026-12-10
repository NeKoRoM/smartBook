package androidx.media3.datasource;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
@UnstableApi
public final class ByteArrayDataSink implements DataSink {

    /* JADX INFO: renamed from: a */
    private ByteArrayOutputStream f40050a;

    @Override // androidx.media3.datasource.DataSink
    /* JADX INFO: renamed from: b */
    public void mo33105b(DataSpec dataSpec) {
        long j3 = dataSpec.f40081h;
        if (j3 == -1) {
            this.f40050a = new ByteArrayOutputStream();
        } else {
            Assertions.m32640a(j3 <= 2147483647L);
            this.f40050a = new ByteArrayOutputStream((int) dataSpec.f40081h);
        }
    }

    @Override // androidx.media3.datasource.DataSink
    public void close() throws IOException {
        ((ByteArrayOutputStream) Util.m32999i(this.f40050a)).close();
    }

    @Override // androidx.media3.datasource.DataSink
    public void write(byte[] bArr, int i3, int i4) {
        ((ByteArrayOutputStream) Util.m32999i(this.f40050a)).write(bArr, i3, i4);
    }
}
