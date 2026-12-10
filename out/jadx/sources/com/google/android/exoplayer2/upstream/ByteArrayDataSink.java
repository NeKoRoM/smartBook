package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class ByteArrayDataSink implements DataSink {

    /* JADX INFO: renamed from: a */
    private ByteArrayOutputStream f79966a;

    @Override // com.google.android.exoplayer2.upstream.DataSink
    /* JADX INFO: renamed from: b */
    public void mo73217b(DataSpec dataSpec) {
        long j3 = dataSpec.f80042h;
        if (j3 == -1) {
            this.f79966a = new ByteArrayOutputStream();
        } else {
            Assertions.m73582a(j3 <= 2147483647L);
            this.f79966a = new ByteArrayOutputStream((int) dataSpec.f80042h);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    public void close() throws IOException {
        ((ByteArrayOutputStream) Util.m74036j(this.f79966a)).close();
    }

    @Override // com.google.android.exoplayer2.upstream.DataSink
    public void write(byte[] bArr, int i3, int i4) {
        ((ByteArrayOutputStream) Util.m74036j(this.f79966a)).write(bArr, i3, i4);
    }
}
