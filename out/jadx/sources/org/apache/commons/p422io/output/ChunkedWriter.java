package org.apache.commons.p422io.output;

import java.io.FilterWriter;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class ChunkedWriter extends FilterWriter {

    /* JADX INFO: renamed from: b */
    private final int f185174b;

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(char[] cArr, int i3, int i4) throws IOException {
        while (i4 > 0) {
            int iMin = Math.min(i4, this.f185174b);
            ((FilterWriter) this).out.write(cArr, i3, iMin);
            i4 -= iMin;
            i3 += iMin;
        }
    }
}
