package androidx.emoji2.text.flatbuffer;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes9.dex */
public class ByteBufferReadWriteBuf implements ReadWriteBuf {

    /* JADX INFO: renamed from: a */
    private final ByteBuffer f37432a;

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    /* JADX INFO: renamed from: a */
    public String mo30554a(int i3, int i4) {
        return Utf8Safe.m30640c(this.f37432a, i3, i4);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public byte get(int i3) {
        return this.f37432a.get(i3);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public double getDouble(int i3) {
        return this.f37432a.getDouble(i3);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public float getFloat(int i3) {
        return this.f37432a.getFloat(i3);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public int getInt(int i3) {
        return this.f37432a.getInt(i3);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public long getLong(int i3) {
        return this.f37432a.getLong(i3);
    }

    @Override // androidx.emoji2.text.flatbuffer.ReadBuf
    public short getShort(int i3) {
        return this.f37432a.getShort(i3);
    }
}
