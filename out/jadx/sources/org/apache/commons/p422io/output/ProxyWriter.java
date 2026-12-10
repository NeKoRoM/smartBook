package org.apache.commons.p422io.output;

import java.io.FilterWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.function.Consumer;
import org.apache.commons.p422io.IOUtils;
import org.apache.commons.p422io.function.AbstractC25560t;
import org.apache.commons.p422io.function.IOConsumer;

/* JADX INFO: loaded from: classes14.dex */
public class ProxyWriter extends FilterWriter {
    public ProxyWriter(Writer writer) {
        super(writer);
    }

    /* JADX INFO: renamed from: a */
    protected void m162932a(int i3) {
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c3) throws IOException {
        try {
            m162933b(1);
            ((FilterWriter) this).out.append(c3);
            m162932a(1);
        } catch (IOException e3) {
            mo162934c(e3);
        }
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) throws IOException {
        try {
            int iM162274x = IOUtils.m162274x(charSequence);
            m162933b(iM162274x);
            ((FilterWriter) this).out.append(charSequence);
            m162932a(iM162274x);
        } catch (IOException e3) {
            mo162934c(e3);
        }
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i3, int i4) throws IOException {
        int i5 = i4 - i3;
        try {
            m162933b(i5);
            ((FilterWriter) this).out.append(charSequence, i3, i4);
            m162932a(i5);
        } catch (IOException e3) {
            mo162934c(e3);
        }
        return this;
    }

    /* JADX INFO: renamed from: b */
    protected void m162933b(int i3) {
    }

    /* JADX INFO: renamed from: c */
    protected void mo162934c(IOException iOException) throws IOException {
        throw iOException;
    }

    @Override // java.io.FilterWriter, java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        IOUtils.m162259i(((FilterWriter) this).out, new IOConsumer() { // from class: org.apache.commons.io.output.s
            @Override // org.apache.commons.p422io.function.IOConsumer
            /* JADX INFO: renamed from: a */
            public /* synthetic */ Consumer mo162527a() {
                return AbstractC25560t.m162600a(this);
            }

            @Override // org.apache.commons.p422io.function.IOConsumer
            public final void accept(Object obj) throws IOException {
                this.f185258b.mo162934c((IOException) obj);
            }
        });
    }

    @Override // java.io.FilterWriter, java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        try {
            ((FilterWriter) this).out.flush();
        } catch (IOException e3) {
            mo162934c(e3);
        }
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(int i3) throws IOException {
        try {
            m162933b(1);
            ((FilterWriter) this).out.write(i3);
            m162932a(1);
        } catch (IOException e3) {
            mo162934c(e3);
        }
    }

    @Override // java.io.Writer
    public void write(String str) throws IOException {
        try {
            int iM162274x = IOUtils.m162274x(str);
            m162933b(iM162274x);
            ((FilterWriter) this).out.write(str);
            m162932a(iM162274x);
        } catch (IOException e3) {
            mo162934c(e3);
        }
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(String str, int i3, int i4) throws IOException {
        try {
            m162933b(i4);
            ((FilterWriter) this).out.write(str, i3, i4);
            m162932a(i4);
        } catch (IOException e3) {
            mo162934c(e3);
        }
    }

    @Override // java.io.Writer
    public void write(char[] cArr) throws IOException {
        try {
            int iM162276z = IOUtils.m162276z(cArr);
            m162933b(iM162276z);
            ((FilterWriter) this).out.write(cArr);
            m162932a(iM162276z);
        } catch (IOException e3) {
            mo162934c(e3);
        }
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(char[] cArr, int i3, int i4) throws IOException {
        try {
            m162933b(i4);
            ((FilterWriter) this).out.write(cArr, i3, i4);
            m162932a(i4);
        } catch (IOException e3) {
            mo162934c(e3);
        }
    }
}
