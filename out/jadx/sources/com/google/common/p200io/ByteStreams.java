package com.google.common.p200io;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public final class ByteStreams {

    /* JADX INFO: renamed from: a */
    private static final OutputStream f87814a = new OutputStream() { // from class: com.google.common.io.ByteStreams.1
        public String toString() {
            return "ByteStreams.nullOutputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i3) {
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) {
            Preconditions.m79303q(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i3, int i4) {
            Preconditions.m79303q(bArr);
            Preconditions.m79308v(i3, i4 + i3, bArr.length);
        }
    };

    /* JADX INFO: loaded from: classes13.dex */
    private static class ByteArrayDataInputStream implements ByteArrayDataInput {

        /* JADX INFO: renamed from: b */
        final DataInput f87815b;

        @Override // java.io.DataInput
        public boolean readBoolean() {
            try {
                return this.f87815b.readBoolean();
            } catch (IOException e3) {
                throw new IllegalStateException(e3);
            }
        }

        @Override // java.io.DataInput
        public byte readByte() {
            try {
                return this.f87815b.readByte();
            } catch (EOFException e3) {
                throw new IllegalStateException(e3);
            } catch (IOException e4) {
                throw new AssertionError(e4);
            }
        }

        @Override // java.io.DataInput
        public char readChar() {
            try {
                return this.f87815b.readChar();
            } catch (IOException e3) {
                throw new IllegalStateException(e3);
            }
        }

        @Override // java.io.DataInput
        public double readDouble() {
            try {
                return this.f87815b.readDouble();
            } catch (IOException e3) {
                throw new IllegalStateException(e3);
            }
        }

        @Override // java.io.DataInput
        public float readFloat() {
            try {
                return this.f87815b.readFloat();
            } catch (IOException e3) {
                throw new IllegalStateException(e3);
            }
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr) {
            try {
                this.f87815b.readFully(bArr);
            } catch (IOException e3) {
                throw new IllegalStateException(e3);
            }
        }

        @Override // java.io.DataInput
        public void readFully(byte[] bArr, int i3, int i4) {
            try {
                this.f87815b.readFully(bArr, i3, i4);
            } catch (IOException e3) {
                throw new IllegalStateException(e3);
            }
        }

        @Override // java.io.DataInput
        public int readInt() {
            try {
                return this.f87815b.readInt();
            } catch (IOException e3) {
                throw new IllegalStateException(e3);
            }
        }

        @Override // java.io.DataInput
        public String readLine() {
            try {
                return this.f87815b.readLine();
            } catch (IOException e3) {
                throw new IllegalStateException(e3);
            }
        }

        @Override // java.io.DataInput
        public long readLong() {
            try {
                return this.f87815b.readLong();
            } catch (IOException e3) {
                throw new IllegalStateException(e3);
            }
        }

        @Override // java.io.DataInput
        public short readShort() {
            try {
                return this.f87815b.readShort();
            } catch (IOException e3) {
                throw new IllegalStateException(e3);
            }
        }

        @Override // java.io.DataInput
        public String readUTF() {
            try {
                return this.f87815b.readUTF();
            } catch (IOException e3) {
                throw new IllegalStateException(e3);
            }
        }

        @Override // java.io.DataInput
        public int readUnsignedByte() {
            try {
                return this.f87815b.readUnsignedByte();
            } catch (IOException e3) {
                throw new IllegalStateException(e3);
            }
        }

        @Override // java.io.DataInput
        public int readUnsignedShort() {
            try {
                return this.f87815b.readUnsignedShort();
            } catch (IOException e3) {
                throw new IllegalStateException(e3);
            }
        }

        @Override // java.io.DataInput
        public int skipBytes(int i3) {
            try {
                return this.f87815b.skipBytes(i3);
            } catch (IOException e3) {
                throw new IllegalStateException(e3);
            }
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static class ByteArrayDataOutputStream implements ByteArrayDataOutput {

        /* JADX INFO: renamed from: b */
        final DataOutput f87816b;

        @Override // java.io.DataOutput
        public void write(int i3) {
            try {
                this.f87816b.write(i3);
            } catch (IOException e3) {
                throw new AssertionError(e3);
            }
        }

        @Override // java.io.DataOutput
        public void write(byte[] bArr) {
            try {
                this.f87816b.write(bArr);
            } catch (IOException e3) {
                throw new AssertionError(e3);
            }
        }

        @Override // java.io.DataOutput
        public void write(byte[] bArr, int i3, int i4) {
            try {
                this.f87816b.write(bArr, i3, i4);
            } catch (IOException e3) {
                throw new AssertionError(e3);
            }
        }

        @Override // java.io.DataOutput
        public void writeBoolean(boolean z2) {
            try {
                this.f87816b.writeBoolean(z2);
            } catch (IOException e3) {
                throw new AssertionError(e3);
            }
        }

        @Override // java.io.DataOutput
        public void writeByte(int i3) {
            try {
                this.f87816b.writeByte(i3);
            } catch (IOException e3) {
                throw new AssertionError(e3);
            }
        }

        @Override // java.io.DataOutput
        public void writeBytes(String str) {
            try {
                this.f87816b.writeBytes(str);
            } catch (IOException e3) {
                throw new AssertionError(e3);
            }
        }

        @Override // java.io.DataOutput
        public void writeChar(int i3) {
            try {
                this.f87816b.writeChar(i3);
            } catch (IOException e3) {
                throw new AssertionError(e3);
            }
        }

        @Override // java.io.DataOutput
        public void writeChars(String str) {
            try {
                this.f87816b.writeChars(str);
            } catch (IOException e3) {
                throw new AssertionError(e3);
            }
        }

        @Override // java.io.DataOutput
        public void writeDouble(double d3) {
            try {
                this.f87816b.writeDouble(d3);
            } catch (IOException e3) {
                throw new AssertionError(e3);
            }
        }

        @Override // java.io.DataOutput
        public void writeFloat(float f3) {
            try {
                this.f87816b.writeFloat(f3);
            } catch (IOException e3) {
                throw new AssertionError(e3);
            }
        }

        @Override // java.io.DataOutput
        public void writeInt(int i3) {
            try {
                this.f87816b.writeInt(i3);
            } catch (IOException e3) {
                throw new AssertionError(e3);
            }
        }

        @Override // java.io.DataOutput
        public void writeLong(long j3) {
            try {
                this.f87816b.writeLong(j3);
            } catch (IOException e3) {
                throw new AssertionError(e3);
            }
        }

        @Override // java.io.DataOutput
        public void writeShort(int i3) {
            try {
                this.f87816b.writeShort(i3);
            } catch (IOException e3) {
                throw new AssertionError(e3);
            }
        }

        @Override // java.io.DataOutput
        public void writeUTF(String str) {
            try {
                this.f87816b.writeUTF(str);
            } catch (IOException e3) {
                throw new AssertionError(e3);
            }
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static final class LimitedInputStream extends FilterInputStream {

        /* JADX INFO: renamed from: b */
        private long f87817b;

        /* JADX INFO: renamed from: c */
        private long f87818c;

        LimitedInputStream(InputStream inputStream, long j3) {
            super(inputStream);
            this.f87818c = -1L;
            Preconditions.m79303q(inputStream);
            Preconditions.m79291e(j3 >= 0, "limit must be non-negative");
            this.f87817b = j3;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int available() {
            return (int) Math.min(((FilterInputStream) this).in.available(), this.f87817b);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public synchronized void mark(int i3) {
            ((FilterInputStream) this).in.mark(i3);
            this.f87818c = this.f87817b;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read() throws IOException {
            if (this.f87817b == 0) {
                return -1;
            }
            int i3 = ((FilterInputStream) this).in.read();
            if (i3 != -1) {
                this.f87817b--;
            }
            return i3;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] bArr, int i3, int i4) throws IOException {
            long j3 = this.f87817b;
            if (j3 == 0) {
                return -1;
            }
            int i5 = ((FilterInputStream) this).in.read(bArr, i3, (int) Math.min(i4, j3));
            if (i5 != -1) {
                this.f87817b -= (long) i5;
            }
            return i5;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public synchronized void reset() {
            if (!((FilterInputStream) this).in.markSupported()) {
                throw new IOException("Mark not supported");
            }
            if (this.f87818c == -1) {
                throw new IOException("Mark not set");
            }
            ((FilterInputStream) this).in.reset();
            this.f87817b = this.f87818c;
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public long skip(long j3) throws IOException {
            long jSkip = ((FilterInputStream) this).in.skip(Math.min(j3, this.f87817b));
            this.f87817b -= jSkip;
            return jSkip;
        }
    }

    /* JADX INFO: renamed from: a */
    public static InputStream m81529a(InputStream inputStream, long j3) {
        return new LimitedInputStream(inputStream, j3);
    }

    /* JADX INFO: renamed from: b */
    public static int m81530b(InputStream inputStream, byte[] bArr, int i3, int i4) throws IOException {
        int i5 = 0;
        Preconditions.m79303q(inputStream);
        Preconditions.m79303q(bArr);
        if (i4 < 0) {
            throw new IndexOutOfBoundsException(String.format("len (%s) cannot be negative", Integer.valueOf(i4)));
        }
        Preconditions.m79308v(i3, i3 + i4, bArr.length);
        while (i5 < i4) {
            int i6 = inputStream.read(bArr, i3 + i5, i4 - i5);
            if (i6 == -1) {
                break;
            }
            i5 += i6;
        }
        return i5;
    }

    /* JADX INFO: renamed from: c */
    public static void m81531c(InputStream inputStream, byte[] bArr) throws IOException {
        m81532d(inputStream, bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: d */
    public static void m81532d(InputStream inputStream, byte[] bArr, int i3, int i4) throws IOException {
        int iM81530b = m81530b(inputStream, bArr, i3, i4);
        if (iM81530b == i4) {
            return;
        }
        StringBuilder sb = new StringBuilder(81);
        sb.append("reached end of stream after reading ");
        sb.append(iM81530b);
        sb.append(" bytes; ");
        sb.append(i4);
        sb.append(" bytes expected");
        throw new EOFException(sb.toString());
    }

    /* JADX INFO: renamed from: e */
    private static long m81533e(InputStream inputStream, long j3) throws IOException {
        int iAvailable = inputStream.available();
        if (iAvailable == 0) {
            return 0L;
        }
        return inputStream.skip(Math.min(iAvailable, j3));
    }

    /* JADX INFO: renamed from: f */
    static long m81534f(InputStream inputStream, long j3) throws IOException {
        byte[] bArr = null;
        long j4 = 0;
        while (j4 < j3) {
            long j5 = j3 - j4;
            long jM81533e = m81533e(inputStream, j5);
            if (jM81533e == 0) {
                int iMin = (int) Math.min(j5, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
                if (bArr == null) {
                    bArr = new byte[iMin];
                }
                jM81533e = inputStream.read(bArr, 0, iMin);
                if (jM81533e == -1) {
                    break;
                }
            }
            j4 += jM81533e;
        }
        return j4;
    }
}
