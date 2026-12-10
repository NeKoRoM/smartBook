package org.apache.commons.p422io;

import java.io.BufferedReader;
import java.io.Closeable;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes14.dex */
public class LineIterator implements Iterator<String>, Closeable {

    /* JADX INFO: renamed from: b */
    private final BufferedReader f184642b;

    /* JADX INFO: renamed from: c */
    private String f184643c;

    /* JADX INFO: renamed from: d */
    private boolean f184644d;

    /* JADX INFO: renamed from: a */
    protected boolean m162277a(String str) {
        return true;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String next() {
        return m162279c();
    }

    /* JADX INFO: renamed from: c */
    public String m162279c() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more lines");
        }
        String str = this.f184643c;
        this.f184643c = null;
        return str;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f184644d = true;
        this.f184643c = null;
        IOUtils.m162258h(this.f184642b);
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        String line;
        if (this.f184643c != null) {
            return true;
        }
        if (this.f184644d) {
            return false;
        }
        do {
            try {
                line = this.f184642b.readLine();
                if (line == null) {
                    this.f184644d = true;
                    return false;
                }
            } catch (IOException e3) {
                IOUtils.m162261k(this, new Consumer() { // from class: org.apache.commons.io.l
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        e3.addSuppressed((IOException) obj);
                    }
                });
                throw new IllegalStateException(e3);
            }
        } while (!m162277a(line));
        this.f184643c = line;
        return true;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("remove not supported");
    }
}
