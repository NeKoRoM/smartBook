package com.google.firebase.crashlytics.internal.metadata;

import android.support.v4.media.session.PlaybackStateCompat;
import com.json.C14170v8;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes8.dex */
class QueueFile implements Closeable {

    /* JADX INFO: renamed from: i */
    private static final Logger f89352i = Logger.getLogger(QueueFile.class.getName());

    /* JADX INFO: renamed from: b */
    private final RandomAccessFile f89353b;

    /* JADX INFO: renamed from: c */
    int f89354c;

    /* JADX INFO: renamed from: d */
    private int f89355d;

    /* JADX INFO: renamed from: f */
    private Element f89356f;

    /* JADX INFO: renamed from: g */
    private Element f89357g;

    /* JADX INFO: renamed from: h */
    private final byte[] f89358h = new byte[16];

    /* JADX INFO: loaded from: classes11.dex */
    static class Element {

        /* JADX INFO: renamed from: c */
        static final Element f89362c = new Element(0, 0);

        /* JADX INFO: renamed from: a */
        final int f89363a;

        /* JADX INFO: renamed from: b */
        final int f89364b;

        Element(int i3, int i4) {
            this.f89363a = i3;
            this.f89364b = i4;
        }

        public String toString() {
            return getClass().getSimpleName() + "[position = " + this.f89363a + ", length = " + this.f89364b + C14170v8.i.f104248e;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    private final class ElementInputStream extends InputStream {

        /* JADX INFO: renamed from: b */
        private int f89365b;

        /* JADX INFO: renamed from: c */
        private int f89366c;

        private ElementInputStream(Element element) {
            this.f89365b = QueueFile.this.m83077J(element.f89363a + 4);
            this.f89366c = element.f89364b;
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            if (this.f89366c == 0) {
                return -1;
            }
            QueueFile.this.f89353b.seek(this.f89365b);
            int i3 = QueueFile.this.f89353b.read();
            this.f89365b = QueueFile.this.m83077J(this.f89365b + 1);
            this.f89366c--;
            return i3;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i3, int i4) throws IOException {
            QueueFile.m83087m(bArr, "buffer");
            if ((i3 | i4) < 0 || i4 > bArr.length - i3) {
                throw new ArrayIndexOutOfBoundsException();
            }
            int i5 = this.f89366c;
            if (i5 <= 0) {
                return -1;
            }
            if (i4 > i5) {
                i4 = i5;
            }
            QueueFile.this.m83093u(this.f89365b, bArr, i3, i4);
            this.f89365b = QueueFile.this.m83077J(this.f89365b + i4);
            this.f89366c -= i4;
            return i4;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public interface ElementReader {
        /* JADX INFO: renamed from: a */
        void mo83103a(InputStream inputStream, int i3);
    }

    public QueueFile(File file) throws IOException {
        if (!file.exists()) {
            m83086k(file);
        }
        this.f89353b = m83088n(file);
        m83090q();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public int m83077J(int i3) {
        int i4 = this.f89354c;
        return i3 < i4 ? i3 : (i3 + 16) - i4;
    }

    /* JADX INFO: renamed from: K */
    private void m83078K(int i3, int i4, int i5, int i6) throws IOException {
        m83080W(this.f89358h, i3, i4, i5, i6);
        this.f89353b.seek(0L);
        this.f89353b.write(this.f89358h);
    }

    /* JADX INFO: renamed from: Q */
    private static void m83079Q(byte[] bArr, int i3, int i4) {
        bArr[i3] = (byte) (i4 >> 24);
        bArr[i3 + 1] = (byte) (i4 >> 16);
        bArr[i3 + 2] = (byte) (i4 >> 8);
        bArr[i3 + 3] = (byte) i4;
    }

    /* JADX INFO: renamed from: W */
    private static void m83080W(byte[] bArr, int... iArr) {
        int i3 = 0;
        for (int i4 : iArr) {
            m83079Q(bArr, i3, i4);
            i3 += 4;
        }
    }

    /* JADX INFO: renamed from: i */
    private void m83085i(int i3) throws IOException {
        int i4 = i3 + 4;
        int iM83092s = m83092s();
        if (iM83092s >= i4) {
            return;
        }
        int i5 = this.f89354c;
        do {
            iM83092s += i5;
            i5 <<= 1;
        } while (iM83092s < i4);
        m83095w(i5);
        Element element = this.f89357g;
        int iM83077J = m83077J(element.f89363a + 4 + element.f89364b);
        if (iM83077J < this.f89356f.f89363a) {
            FileChannel channel = this.f89353b.getChannel();
            channel.position(this.f89354c);
            long j3 = iM83077J - 4;
            if (channel.transferTo(16L, j3, channel) != j3) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i6 = this.f89357g.f89363a;
        int i7 = this.f89356f.f89363a;
        if (i6 < i7) {
            int i8 = (this.f89354c + i6) - 16;
            m83078K(i5, this.f89355d, i7, i8);
            this.f89357g = new Element(i8, this.f89357g.f89364b);
        } else {
            m83078K(i5, this.f89355d, i7, i6);
        }
        this.f89354c = i5;
    }

    /* JADX INFO: renamed from: k */
    private static void m83086k(File file) throws IOException {
        File file2 = new File(file.getPath() + ".tmp");
        RandomAccessFile randomAccessFileM83088n = m83088n(file2);
        try {
            randomAccessFileM83088n.setLength(PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM);
            randomAccessFileM83088n.seek(0L);
            byte[] bArr = new byte[16];
            m83080W(bArr, 4096, 0, 0, 0);
            randomAccessFileM83088n.write(bArr);
            randomAccessFileM83088n.close();
            if (!file2.renameTo(file)) {
                throw new IOException("Rename failed!");
            }
        } catch (Throwable th) {
            randomAccessFileM83088n.close();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static Object m83087m(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(str);
    }

    /* JADX INFO: renamed from: n */
    private static RandomAccessFile m83088n(File file) {
        return new RandomAccessFile(file, "rwd");
    }

    /* JADX INFO: renamed from: p */
    private Element m83089p(int i3) throws IOException {
        if (i3 == 0) {
            return Element.f89362c;
        }
        this.f89353b.seek(i3);
        return new Element(i3, this.f89353b.readInt());
    }

    /* JADX INFO: renamed from: q */
    private void m83090q() throws IOException {
        this.f89353b.seek(0L);
        this.f89353b.readFully(this.f89358h);
        int iM83091r = m83091r(this.f89358h, 0);
        this.f89354c = iM83091r;
        if (iM83091r <= this.f89353b.length()) {
            this.f89355d = m83091r(this.f89358h, 4);
            int iM83091r2 = m83091r(this.f89358h, 8);
            int iM83091r3 = m83091r(this.f89358h, 12);
            this.f89356f = m83089p(iM83091r2);
            this.f89357g = m83089p(iM83091r3);
            return;
        }
        throw new IOException("File is truncated. Expected length: " + this.f89354c + ", Actual length: " + this.f89353b.length());
    }

    /* JADX INFO: renamed from: r */
    private static int m83091r(byte[] bArr, int i3) {
        return ((bArr[i3] & 255) << 24) + ((bArr[i3 + 1] & 255) << 16) + ((bArr[i3 + 2] & 255) << 8) + (bArr[i3 + 3] & 255);
    }

    /* JADX INFO: renamed from: s */
    private int m83092s() {
        return this.f89354c - m83102x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public void m83093u(int i3, byte[] bArr, int i4, int i5) throws IOException {
        int iM83077J = m83077J(i3);
        int i6 = iM83077J + i5;
        int i7 = this.f89354c;
        if (i6 <= i7) {
            this.f89353b.seek(iM83077J);
            this.f89353b.readFully(bArr, i4, i5);
            return;
        }
        int i8 = i7 - iM83077J;
        this.f89353b.seek(iM83077J);
        this.f89353b.readFully(bArr, i4, i8);
        this.f89353b.seek(16L);
        this.f89353b.readFully(bArr, i4 + i8, i5 - i8);
    }

    /* JADX INFO: renamed from: v */
    private void m83094v(int i3, byte[] bArr, int i4, int i5) throws IOException {
        int iM83077J = m83077J(i3);
        int i6 = iM83077J + i5;
        int i7 = this.f89354c;
        if (i6 <= i7) {
            this.f89353b.seek(iM83077J);
            this.f89353b.write(bArr, i4, i5);
            return;
        }
        int i8 = i7 - iM83077J;
        this.f89353b.seek(iM83077J);
        this.f89353b.write(bArr, i4, i8);
        this.f89353b.seek(16L);
        this.f89353b.write(bArr, i4 + i8, i5 - i8);
    }

    /* JADX INFO: renamed from: w */
    private void m83095w(int i3) throws IOException {
        this.f89353b.setLength(i3);
        this.f89353b.getChannel().force(true);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f89353b.close();
    }

    /* JADX INFO: renamed from: e */
    public void m83096e(byte[] bArr) {
        m83097g(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: g */
    public synchronized void m83097g(byte[] bArr, int i3, int i4) {
        int iM83077J;
        try {
            m83087m(bArr, "buffer");
            if ((i3 | i4) < 0 || i4 > bArr.length - i3) {
                throw new IndexOutOfBoundsException();
            }
            m83085i(i4);
            boolean zM83100l = m83100l();
            if (zM83100l) {
                iM83077J = 16;
            } else {
                Element element = this.f89357g;
                iM83077J = m83077J(element.f89363a + 4 + element.f89364b);
            }
            Element element2 = new Element(iM83077J, i4);
            m83079Q(this.f89358h, 0, i4);
            m83094v(element2.f89363a, this.f89358h, 0, 4);
            m83094v(element2.f89363a + 4, bArr, i3, i4);
            m83078K(this.f89354c, this.f89355d + 1, zM83100l ? element2.f89363a : this.f89356f.f89363a, element2.f89363a);
            this.f89357g = element2;
            this.f89355d++;
            if (zM83100l) {
                this.f89356f = element2;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: h */
    public synchronized void m83098h() {
        try {
            m83078K(4096, 0, 0, 0);
            this.f89355d = 0;
            Element element = Element.f89362c;
            this.f89356f = element;
            this.f89357g = element;
            if (this.f89354c > 4096) {
                m83095w(4096);
            }
            this.f89354c = 4096;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: j */
    public synchronized void m83099j(ElementReader elementReader) {
        int iM83077J = this.f89356f.f89363a;
        for (int i3 = 0; i3 < this.f89355d; i3++) {
            Element elementM83089p = m83089p(iM83077J);
            elementReader.mo83103a(new ElementInputStream(elementM83089p), elementM83089p.f89364b);
            iM83077J = m83077J(elementM83089p.f89363a + 4 + elementM83089p.f89364b);
        }
    }

    /* JADX INFO: renamed from: l */
    public synchronized boolean m83100l() {
        return this.f89355d == 0;
    }

    /* JADX INFO: renamed from: t */
    public synchronized void m83101t() {
        try {
            if (m83100l()) {
                throw new NoSuchElementException();
            }
            if (this.f89355d == 1) {
                m83098h();
            } else {
                Element element = this.f89356f;
                int iM83077J = m83077J(element.f89363a + 4 + element.f89364b);
                m83093u(iM83077J, this.f89358h, 0, 4);
                int iM83091r = m83091r(this.f89358h, 0);
                m83078K(this.f89354c, this.f89355d - 1, iM83077J, this.f89357g.f89363a);
                this.f89355d--;
                this.f89356f = new Element(iM83077J, iM83091r);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('[');
        sb.append("fileLength=");
        sb.append(this.f89354c);
        sb.append(", size=");
        sb.append(this.f89355d);
        sb.append(", first=");
        sb.append(this.f89356f);
        sb.append(", last=");
        sb.append(this.f89357g);
        sb.append(", element lengths=[");
        try {
            m83099j(new ElementReader() { // from class: com.google.firebase.crashlytics.internal.metadata.QueueFile.1

                /* JADX INFO: renamed from: a */
                boolean f89359a = true;

                @Override // com.google.firebase.crashlytics.internal.metadata.QueueFile.ElementReader
                /* JADX INFO: renamed from: a */
                public void mo83103a(InputStream inputStream, int i3) {
                    if (this.f89359a) {
                        this.f89359a = false;
                    } else {
                        sb.append(", ");
                    }
                    sb.append(i3);
                }
            });
        } catch (IOException e3) {
            f89352i.log(Level.WARNING, "read error", (Throwable) e3);
        }
        sb.append("]]");
        return sb.toString();
    }

    /* JADX INFO: renamed from: x */
    public int m83102x() {
        if (this.f89355d == 0) {
            return 16;
        }
        Element element = this.f89357g;
        int i3 = element.f89363a;
        int i4 = this.f89356f.f89363a;
        return i3 >= i4 ? (i3 - i4) + 4 + element.f89364b + 16 : (((i3 + 4) + element.f89364b) + this.f89354c) - i4;
    }
}
