package com.google.common.p200io;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.primitives.Ints;
import com.google.common.primitives.Longs;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes14.dex */
@ElementTypesAreNonnullByDefault
@Beta
@GwtIncompatible
public final class LittleEndianDataInputStream extends FilterInputStream implements DataInput {
    /* JADX INFO: renamed from: a */
    private byte m81559a() throws IOException {
        int i3 = ((FilterInputStream) this).in.read();
        if (-1 != i3) {
            return (byte) i3;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public boolean readBoolean() {
        return readUnsignedByte() != 0;
    }

    @Override // java.io.DataInput
    public byte readByte() {
        return (byte) readUnsignedByte();
    }

    @Override // java.io.DataInput
    public char readChar() {
        return (char) readUnsignedShort();
    }

    @Override // java.io.DataInput
    public double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr) throws IOException {
        ByteStreams.m81531c(this, bArr);
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr, int i3, int i4) throws IOException {
        ByteStreams.m81532d(this, bArr, i3, i4);
    }

    @Override // java.io.DataInput
    public int readInt() throws IOException {
        byte bM81559a = m81559a();
        byte bM81559a2 = m81559a();
        return Ints.m81713g(m81559a(), m81559a(), bM81559a2, bM81559a);
    }

    @Override // java.io.DataInput
    public String readLine() {
        throw new UnsupportedOperationException("readLine is not supported");
    }

    @Override // java.io.DataInput
    public long readLong() throws IOException {
        byte bM81559a = m81559a();
        byte bM81559a2 = m81559a();
        byte bM81559a3 = m81559a();
        byte bM81559a4 = m81559a();
        byte bM81559a5 = m81559a();
        byte bM81559a6 = m81559a();
        return Longs.m81731d(m81559a(), m81559a(), bM81559a6, bM81559a5, bM81559a4, bM81559a3, bM81559a2, bM81559a);
    }

    @Override // java.io.DataInput
    public short readShort() {
        return (short) readUnsignedShort();
    }

    @Override // java.io.DataInput
    public String readUTF() {
        return new DataInputStream(((FilterInputStream) this).in).readUTF();
    }

    @Override // java.io.DataInput
    public int readUnsignedByte() throws IOException {
        int i3 = ((FilterInputStream) this).in.read();
        if (i3 >= 0) {
            return i3;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public int readUnsignedShort() throws IOException {
        return Ints.m81713g((byte) 0, (byte) 0, m81559a(), m81559a());
    }

    @Override // java.io.DataInput
    public int skipBytes(int i3) {
        return (int) ((FilterInputStream) this).in.skip(i3);
    }
}
