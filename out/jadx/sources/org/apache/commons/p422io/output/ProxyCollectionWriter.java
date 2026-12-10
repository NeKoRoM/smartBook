package org.apache.commons.p422io.output;

import java.io.IOException;
import java.io.Writer;
import org.apache.commons.p422io.IOUtils;

/* JADX INFO: loaded from: classes5.dex */
public class ProxyCollectionWriter extends FilterCollectionWriter {
    @Override // org.apache.commons.p422io.output.FilterCollectionWriter, java.io.Writer, java.lang.Appendable
    public Writer append(char c3) throws IOException {
        try {
            m162928v(1);
            super.append(c3);
            m162927u(1);
        } catch (IOException e3) {
            m162929w(e3);
        }
        return this;
    }

    @Override // org.apache.commons.p422io.output.FilterCollectionWriter, java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) throws IOException {
        try {
            int iM162274x = IOUtils.m162274x(charSequence);
            m162928v(iM162274x);
            super.append(charSequence);
            m162927u(iM162274x);
        } catch (IOException e3) {
            m162929w(e3);
        }
        return this;
    }

    @Override // org.apache.commons.p422io.output.FilterCollectionWriter, java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i3, int i4) throws IOException {
        int i5 = i4 - i3;
        try {
            m162928v(i5);
            super.append(charSequence, i3, i4);
            m162927u(i5);
        } catch (IOException e3) {
            m162929w(e3);
        }
        return this;
    }

    @Override // org.apache.commons.p422io.output.FilterCollectionWriter, java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            super.close();
        } catch (IOException e3) {
            m162929w(e3);
        }
    }

    @Override // org.apache.commons.p422io.output.FilterCollectionWriter, java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        try {
            super.flush();
        } catch (IOException e3) {
            m162929w(e3);
        }
    }

    /* JADX INFO: renamed from: u */
    protected void m162927u(int i3) {
    }

    /* JADX INFO: renamed from: v */
    protected void m162928v(int i3) {
    }

    /* JADX INFO: renamed from: w */
    protected void m162929w(IOException iOException) throws IOException {
        throw iOException;
    }

    @Override // org.apache.commons.p422io.output.FilterCollectionWriter, java.io.Writer
    public void write(int i3) throws IOException {
        try {
            m162928v(1);
            super.write(i3);
            m162927u(1);
        } catch (IOException e3) {
            m162929w(e3);
        }
    }

    @Override // org.apache.commons.p422io.output.FilterCollectionWriter, java.io.Writer
    public void write(String str) throws IOException {
        try {
            int iM162274x = IOUtils.m162274x(str);
            m162928v(iM162274x);
            super.write(str);
            m162927u(iM162274x);
        } catch (IOException e3) {
            m162929w(e3);
        }
    }

    @Override // org.apache.commons.p422io.output.FilterCollectionWriter, java.io.Writer
    public void write(String str, int i3, int i4) throws IOException {
        try {
            m162928v(i4);
            super.write(str, i3, i4);
            m162927u(i4);
        } catch (IOException e3) {
            m162929w(e3);
        }
    }

    @Override // org.apache.commons.p422io.output.FilterCollectionWriter, java.io.Writer
    public void write(char[] cArr) throws IOException {
        try {
            int iM162276z = IOUtils.m162276z(cArr);
            m162928v(iM162276z);
            super.write(cArr);
            m162927u(iM162276z);
        } catch (IOException e3) {
            m162929w(e3);
        }
    }

    @Override // org.apache.commons.p422io.output.FilterCollectionWriter, java.io.Writer
    public void write(char[] cArr, int i3, int i4) throws IOException {
        try {
            m162928v(i4);
            super.write(cArr, i3, i4);
            m162927u(i4);
        } catch (IOException e3) {
            m162929w(e3);
        }
    }
}
