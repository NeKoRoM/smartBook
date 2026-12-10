package androidx.emoji2.text.flatbuffer;

import com.applovin.exoplayer2.common.base.Ascii;

/* JADX INFO: loaded from: classes3.dex */
public class ArrayReadWriteBuf implements ReadWriteBuf {

    /* JADX INFO: renamed from: a */
    private byte[] f37430a;

    /* JADX INFO: renamed from: b */
    private int f37431b;

    public ArrayReadWriteBuf(byte[] bArr, int i3) {
        this.f37430a = bArr;
        this.f37431b = i3;
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    /* JADX INFO: renamed from: a */
    public String mo30554a(int i3, int i4) {
        return Utf8Safe.m30639b(this.f37430a, i3, i4);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public byte get(int i3) {
        return this.f37430a[i3];
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public double getDouble(int i3) {
        return Double.longBitsToDouble(getLong(i3));
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public float getFloat(int i3) {
        return Float.intBitsToFloat(getInt(i3));
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public int getInt(int i3) {
        byte[] bArr = this.f37430a;
        return (bArr[i3] & 255) | (bArr[i3 + 3] << Ascii.CAN) | ((bArr[i3 + 2] & 255) << 16) | ((bArr[i3 + 1] & 255) << 8);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public long getLong(int i3) {
        byte[] bArr = this.f37430a;
        int i4 = i3 + 6;
        return (((long) bArr[i3]) & 255) | ((((long) bArr[i3 + 1]) & 255) << 8) | ((((long) bArr[i3 + 2]) & 255) << 16) | ((((long) bArr[i3 + 3]) & 255) << 24) | ((((long) bArr[i3 + 4]) & 255) << 32) | ((((long) bArr[i3 + 5]) & 255) << 40) | ((((long) bArr[i4]) & 255) << 48) | (((long) bArr[i3 + 7]) << 56);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public short getShort(int i3) {
        byte[] bArr = this.f37430a;
        return (short) ((bArr[i3] & 255) | (bArr[i3 + 1] << 8));
    }
}
