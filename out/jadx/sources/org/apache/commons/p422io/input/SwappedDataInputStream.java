package org.apache.commons.p422io.input;

import java.io.DataInput;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import org.apache.commons.p422io.EndianUtils;

/* JADX INFO: loaded from: classes14.dex */
public class SwappedDataInputStream extends ProxyInputStream implements DataInput {
    @Override // java.io.DataInput
    public boolean readBoolean() {
        return readByte() != 0;
    }

    @Override // java.io.DataInput
    public byte readByte() {
        return (byte) ((FilterInputStream) this).in.read();
    }

    @Override // java.io.DataInput
    public char readChar() {
        return (char) readShort();
    }

    @Override // java.io.DataInput
    public double readDouble() {
        return EndianUtils.m162182b(((FilterInputStream) this).in);
    }

    @Override // java.io.DataInput
    public float readFloat() {
        return EndianUtils.m162183c(((FilterInputStream) this).in);
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr) throws IOException {
        readFully(bArr, 0, bArr.length);
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr, int i3, int i4) throws IOException {
        int i5 = i4;
        while (i5 > 0) {
            int i6 = read(bArr, (i3 + i4) - i5, i5);
            if (-1 == i6) {
                throw new EOFException();
            }
            i5 -= i6;
        }
    }

    @Override // java.io.DataInput
    public int readInt() {
        return EndianUtils.m162184d(((FilterInputStream) this).in);
    }

    @Override // java.io.DataInput
    public String readLine() {
        throw UnsupportedOperationExceptions.m162794b("readLine");
    }

    @Override // java.io.DataInput
    public long readLong() {
        return EndianUtils.m162186f(((FilterInputStream) this).in);
    }

    @Override // java.io.DataInput
    public short readShort() {
        return EndianUtils.m162188h(((FilterInputStream) this).in);
    }

    @Override // java.io.DataInput
    public String readUTF() {
        throw UnsupportedOperationExceptions.m162794b("readUTF");
    }

    @Override // java.io.DataInput
    public int readUnsignedByte() {
        return ((FilterInputStream) this).in.read();
    }

    @Override // java.io.DataInput
    public int readUnsignedShort() {
        return EndianUtils.m162189i(((FilterInputStream) this).in);
    }

    @Override // java.io.DataInput
    public int skipBytes(int i3) {
        return (int) ((FilterInputStream) this).in.skip(i3);
    }
}
