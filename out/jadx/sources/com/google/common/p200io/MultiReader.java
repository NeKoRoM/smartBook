package com.google.common.p200io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.Reader;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
class MultiReader extends Reader {

    /* JADX INFO: renamed from: b */
    private final Iterator f87860b;

    /* JADX INFO: renamed from: c */
    private Reader f87861c;

    MultiReader(Iterator it) {
        this.f87860b = it;
        m81561a();
    }

    /* JADX INFO: renamed from: a */
    private void m81561a() {
        close();
        if (this.f87860b.hasNext()) {
            this.f87861c = ((CharSource) this.f87860b.next()).mo81527a();
        }
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Reader reader = this.f87861c;
        if (reader != null) {
            try {
                reader.close();
            } finally {
                this.f87861c = null;
            }
        }
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i3, int i4) throws IOException {
        Preconditions.m79303q(cArr);
        Reader reader = this.f87861c;
        if (reader == null) {
            return -1;
        }
        int i5 = reader.read(cArr, i3, i4);
        if (i5 != -1) {
            return i5;
        }
        m81561a();
        return read(cArr, i3, i4);
    }

    @Override // java.io.Reader
    public boolean ready() {
        Reader reader = this.f87861c;
        return reader != null && reader.ready();
    }

    @Override // java.io.Reader
    public long skip(long j3) throws IOException {
        Preconditions.m79291e(j3 >= 0, "n is negative");
        if (j3 > 0) {
            while (true) {
                Reader reader = this.f87861c;
                if (reader == null) {
                    break;
                }
                long jSkip = reader.skip(j3);
                if (jSkip > 0) {
                    return jSkip;
                }
                m81561a();
            }
        }
        return 0L;
    }
}
