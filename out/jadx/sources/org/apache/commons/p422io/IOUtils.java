package org.apache.commons.p422io;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Supplier;
import okio.Segment;
import org.apache.commons.p422io.function.AbstractC25560t;
import org.apache.commons.p422io.function.IOConsumer;
import org.apache.commons.p422io.function.IOFunction;
import org.apache.commons.p422io.function.IOTriFunction;
import org.apache.commons.p422io.output.ByteArrayOutputStream;
import org.apache.commons.p422io.output.StringBuilderWriter;
import org.apache.commons.p422io.output.ThresholdingOutputStream;
import org.apache.commons.p422io.output.UnsynchronizedByteArrayOutputStream;

/* JADX INFO: loaded from: classes2.dex */
public class IOUtils {

    /* JADX INFO: renamed from: a */
    public static final char f184633a = File.separatorChar;

    /* JADX INFO: renamed from: b */
    public static final byte[] f184634b = new byte[0];

    /* JADX INFO: renamed from: c */
    public static final String f184635c = System.lineSeparator();

    /* JADX INFO: renamed from: d */
    public static final String f184636d = StandardLineSeparator.LF.m162285c();

    /* JADX INFO: renamed from: e */
    public static final String f184637e = StandardLineSeparator.CRLF.m162285c();

    /* JADX INFO: renamed from: f */
    private static final ThreadLocal f184638f = ThreadLocal.withInitial(new Supplier() { // from class: org.apache.commons.io.h
        @Override // java.util.function.Supplier
        public final Object get() {
            return IOUtils.m162254d();
        }
    });

    /* JADX INFO: renamed from: g */
    private static final byte[] f184639g = m162254d();

    /* JADX INFO: renamed from: h */
    private static final ThreadLocal f184640h = ThreadLocal.withInitial(new Supplier() { // from class: org.apache.commons.io.i
        @Override // java.util.function.Supplier
        public final Object get() {
            return IOUtils.m162256f();
        }
    });

    /* JADX INFO: renamed from: i */
    private static final char[] f184641i = m162256f();

    /* JADX INFO: renamed from: A */
    public static int m162246A(Object[] objArr) {
        if (objArr == null) {
            return 0;
        }
        return objArr.length;
    }

    /* JADX INFO: renamed from: B */
    public static byte[] m162247B(InputStream inputStream) {
        final UnsynchronizedByteArrayOutputStream unsynchronizedByteArrayOutputStreamM162975u = UnsynchronizedByteArrayOutputStream.m162974h().get();
        try {
            ThresholdingOutputStream thresholdingOutputStream = new ThresholdingOutputStream(Integer.MAX_VALUE, new IOConsumer() { // from class: org.apache.commons.io.j
                @Override // org.apache.commons.p422io.function.IOConsumer
                /* JADX INFO: renamed from: a */
                public /* synthetic */ Consumer mo162527a() {
                    return AbstractC25560t.m162600a(this);
                }

                @Override // org.apache.commons.p422io.function.IOConsumer
                public final void accept(Object obj) {
                    IOUtils.m162272v((ThresholdingOutputStream) obj);
                }
            }, new IOFunction() { // from class: org.apache.commons.io.k
                @Override // org.apache.commons.p422io.function.IOFunction
                public final Object apply(Object obj) {
                    return IOUtils.m162273w(unsynchronizedByteArrayOutputStreamM162975u, (ThresholdingOutputStream) obj);
                }
            });
            try {
                m162262l(inputStream, thresholdingOutputStream);
                byte[] bArrMo162885b = unsynchronizedByteArrayOutputStreamM162975u.mo162885b();
                thresholdingOutputStream.close();
                unsynchronizedByteArrayOutputStreamM162975u.close();
                return bArrMo162885b;
            } catch (Throwable th) {
                try {
                    thresholdingOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            if (unsynchronizedByteArrayOutputStreamM162975u != null) {
                try {
                    unsynchronizedByteArrayOutputStreamM162975u.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
            }
            throw th3;
        }
    }

    /* JADX INFO: renamed from: C */
    public static byte[] m162248C(Reader reader, Charset charset) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            m162265o(reader, byteArrayOutputStream, charset);
            byte[] bArrMo162885b = byteArrayOutputStream.mo162885b();
            byteArrayOutputStream.close();
            return bArrMo162885b;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: D */
    static byte[] m162249D(IOTriFunction iOTriFunction, int i3) throws IOException {
        if (i3 < 0) {
            throw new IllegalArgumentException("Size must be equal or greater than zero: " + i3);
        }
        if (i3 == 0) {
            return f184634b;
        }
        byte[] bArrM162255e = m162255e(i3);
        int i4 = 0;
        while (i4 < i3) {
            int iIntValue = ((Integer) iOTriFunction.mo162549a(bArrM162255e, Integer.valueOf(i4), Integer.valueOf(i3 - i4))).intValue();
            if (iIntValue == -1) {
                break;
            }
            i4 += iIntValue;
        }
        if (i4 == i3) {
            return bArrM162255e;
        }
        throw new IOException("Unexpected read size, current: " + i4 + ", expected: " + i3);
    }

    /* JADX INFO: renamed from: E */
    public static String m162250E(Reader reader) {
        StringBuilderWriter stringBuilderWriter = new StringBuilderWriter();
        try {
            m162263m(reader, stringBuilderWriter);
            String string = stringBuilderWriter.toString();
            stringBuilderWriter.close();
            return string;
        } catch (Throwable th) {
            try {
                stringBuilderWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m162254d() {
        return m162255e(Segment.SIZE);
    }

    /* JADX INFO: renamed from: e */
    public static byte[] m162255e(int i3) {
        return new byte[i3];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static char[] m162256f() {
        return m162257g(Segment.SIZE);
    }

    /* JADX INFO: renamed from: g */
    private static char[] m162257g(int i3) {
        return new char[i3];
    }

    /* JADX INFO: renamed from: h */
    public static void m162258h(Closeable closeable) throws IOException {
        if (closeable != null) {
            closeable.close();
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m162259i(Closeable closeable, IOConsumer iOConsumer) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e3) {
                if (iOConsumer != null) {
                    iOConsumer.accept(e3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m162260j(URLConnection uRLConnection) {
        if (uRLConnection instanceof HttpURLConnection) {
            ((HttpURLConnection) uRLConnection).disconnect();
        }
    }

    /* JADX INFO: renamed from: k */
    public static void m162261k(Closeable closeable, Consumer consumer) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e3) {
                if (consumer != null) {
                    consumer.accept(e3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public static int m162262l(InputStream inputStream, OutputStream outputStream) {
        long jM162266p = m162266p(inputStream, outputStream);
        if (jM162266p > 2147483647L) {
            return -1;
        }
        return (int) jM162266p;
    }

    /* JADX INFO: renamed from: m */
    public static int m162263m(Reader reader, Writer writer) {
        long jM162268r = m162268r(reader, writer);
        if (jM162268r > 2147483647L) {
            return -1;
        }
        return (int) jM162268r;
    }

    /* JADX INFO: renamed from: n */
    public static long m162264n(InputStream inputStream, OutputStream outputStream, int i3) {
        return m162267q(inputStream, outputStream, m162255e(i3));
    }

    /* JADX INFO: renamed from: o */
    public static void m162265o(Reader reader, OutputStream outputStream, Charset charset) throws IOException {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream, Charsets.m162179a(charset));
        m162263m(reader, outputStreamWriter);
        outputStreamWriter.flush();
    }

    /* JADX INFO: renamed from: p */
    public static long m162266p(InputStream inputStream, OutputStream outputStream) {
        return m162264n(inputStream, outputStream, Segment.SIZE);
    }

    /* JADX INFO: renamed from: q */
    public static long m162267q(InputStream inputStream, OutputStream outputStream, byte[] bArr) throws IOException {
        Objects.requireNonNull(inputStream, "inputStream");
        Objects.requireNonNull(outputStream, "outputStream");
        long j3 = 0;
        while (true) {
            int i3 = inputStream.read(bArr);
            if (-1 == i3) {
                return j3;
            }
            outputStream.write(bArr, 0, i3);
            j3 += (long) i3;
        }
    }

    /* JADX INFO: renamed from: r */
    public static long m162268r(Reader reader, Writer writer) {
        return m162269s(reader, writer, m162271u());
    }

    /* JADX INFO: renamed from: s */
    public static long m162269s(Reader reader, Writer writer, char[] cArr) throws IOException {
        long j3 = 0;
        while (true) {
            int i3 = reader.read(cArr);
            if (-1 == i3) {
                return j3;
            }
            writer.write(cArr, 0, i3);
            j3 += (long) i3;
        }
    }

    /* JADX INFO: renamed from: t */
    private static char[] m162270t(char[] cArr) {
        Arrays.fill(cArr, (char) 0);
        return cArr;
    }

    /* JADX INFO: renamed from: u */
    static char[] m162271u() {
        return m162270t((char[]) f184640h.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static /* synthetic */ void m162272v(ThresholdingOutputStream thresholdingOutputStream) {
        throw new IllegalArgumentException(String.format("Cannot read more than %,d into a byte array", Integer.MAX_VALUE));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static /* synthetic */ OutputStream m162273w(UnsynchronizedByteArrayOutputStream unsynchronizedByteArrayOutputStream, ThresholdingOutputStream thresholdingOutputStream) {
        return unsynchronizedByteArrayOutputStream;
    }

    /* JADX INFO: renamed from: x */
    public static int m162274x(CharSequence charSequence) {
        if (charSequence == null) {
            return 0;
        }
        return charSequence.length();
    }

    /* JADX INFO: renamed from: y */
    public static int m162275y(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        return bArr.length;
    }

    /* JADX INFO: renamed from: z */
    public static int m162276z(char[] cArr) {
        if (cArr == null) {
            return 0;
        }
        return cArr.length;
    }
}
