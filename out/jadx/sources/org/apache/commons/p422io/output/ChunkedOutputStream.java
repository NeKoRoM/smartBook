package org.apache.commons.p422io.output;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.commons.p422io.build.AbstractStreamBuilder;

/* JADX INFO: loaded from: classes14.dex */
public class ChunkedOutputStream extends FilterOutputStream {

    /* JADX INFO: renamed from: b */
    private final int f185173b;

    /* JADX INFO: loaded from: classes5.dex */
    public static class Builder extends AbstractStreamBuilder<ChunkedOutputStream, Builder> {
        @Override // org.apache.commons.p422io.function.IOSupplier
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public ChunkedOutputStream get() {
            return new ChunkedOutputStream(m162314o(), m162309j());
        }
    }

    public ChunkedOutputStream(OutputStream outputStream, int i3) {
        super(outputStream);
        if (i3 <= 0) {
            throw new IllegalArgumentException("chunkSize <= 0");
        }
        this.f185173b = i3;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i3, int i4) throws IOException {
        while (i4 > 0) {
            int iMin = Math.min(i4, this.f185173b);
            ((FilterOutputStream) this).out.write(bArr, i3, iMin);
            i4 -= iMin;
            i3 += iMin;
        }
    }
}
