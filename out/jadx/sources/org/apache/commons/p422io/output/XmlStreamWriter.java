package org.apache.commons.p422io.output;

import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Matcher;
import okio.Segment;
import org.apache.commons.p422io.build.AbstractStreamBuilder;
import org.apache.commons.p422io.input.XmlStreamReader;

/* JADX INFO: loaded from: classes10.dex */
public class XmlStreamWriter extends Writer {

    /* JADX INFO: renamed from: b */
    private final OutputStream f185226b;

    /* JADX INFO: renamed from: c */
    private final Charset f185227c;

    /* JADX INFO: renamed from: d */
    private StringWriter f185228d;

    /* JADX INFO: renamed from: f */
    private Writer f185229f;

    /* JADX INFO: renamed from: g */
    private Charset f185230g;

    /* JADX INFO: loaded from: classes.dex */
    public static class Builder extends AbstractStreamBuilder<XmlStreamWriter, Builder> {
        @Override // org.apache.commons.p422io.function.IOSupplier
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public XmlStreamWriter get() {
            return new XmlStreamWriter(m162314o(), m162311l());
        }
    }

    private XmlStreamWriter(OutputStream outputStream, Charset charset) {
        this.f185228d = new StringWriter(Segment.SIZE);
        this.f185226b = outputStream;
        Objects.requireNonNull(charset);
        this.f185227c = charset;
    }

    /* JADX INFO: renamed from: a */
    private void m162982a(char[] cArr, int i3, int i4) throws IOException {
        StringBuffer buffer = this.f185228d.getBuffer();
        int length = buffer.length() + i4 > 8192 ? 8192 - buffer.length() : i4;
        this.f185228d.write(cArr, i3, length);
        if (buffer.length() >= 5) {
            if (buffer.substring(0, 5).equals("<?xml")) {
                int iIndexOf = buffer.indexOf("?>");
                if (iIndexOf > 0) {
                    Matcher matcher = XmlStreamReader.f185070n.matcher(buffer.substring(0, iIndexOf));
                    if (matcher.find()) {
                        String upperCase = matcher.group(1).toUpperCase(Locale.ROOT);
                        this.f185230g = Charset.forName(upperCase.substring(1, upperCase.length() - 1));
                    } else {
                        this.f185230g = this.f185227c;
                    }
                } else if (buffer.length() >= 8192) {
                    this.f185230g = this.f185227c;
                }
            } else {
                this.f185230g = this.f185227c;
            }
            if (this.f185230g != null) {
                this.f185228d = null;
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(this.f185226b, this.f185230g);
                this.f185229f = outputStreamWriter;
                outputStreamWriter.write(buffer.toString());
                if (i4 > length) {
                    this.f185229f.write(cArr, i3 + length, i4 - length);
                }
            }
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f185229f == null) {
            this.f185230g = this.f185227c;
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(this.f185226b, this.f185230g);
            this.f185229f = outputStreamWriter;
            outputStreamWriter.write(this.f185228d.toString());
        }
        this.f185229f.close();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        Writer writer = this.f185229f;
        if (writer != null) {
            writer.flush();
        }
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i3, int i4) throws IOException {
        if (this.f185228d != null) {
            m162982a(cArr, i3, i4);
        } else {
            this.f185229f.write(cArr, i3, i4);
        }
    }
}
