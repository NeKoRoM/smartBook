package androidx.emoji2.text;

import androidx.annotation.AnyThread;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.emoji2.text.flatbuffer.MetadataList;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes3.dex */
@AnyThread
@RequiresApi
@RestrictTo
class MetadataListReader {

    /* JADX INFO: loaded from: classes10.dex */
    private static class ByteBufferReader implements OpenTypeReader {

        /* JADX INFO: renamed from: a */
        private final ByteBuffer f37399a;

        ByteBufferReader(ByteBuffer byteBuffer) {
            this.f37399a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        /* JADX INFO: renamed from: a */
        public int mo30503a() {
            return this.f37399a.getInt();
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        /* JADX INFO: renamed from: b */
        public long mo30504b() {
            return MetadataListReader.m30501c(this.f37399a.getInt());
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public long getPosition() {
            return this.f37399a.position();
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public int readUnsignedShort() {
            return MetadataListReader.m30502d(this.f37399a.getShort());
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public void skip(int i3) {
            ByteBuffer byteBuffer = this.f37399a;
            byteBuffer.position(byteBuffer.position() + i3);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static class InputStreamOpenTypeReader implements OpenTypeReader {

        /* JADX INFO: renamed from: a */
        private final byte[] f37400a;

        /* JADX INFO: renamed from: b */
        private final ByteBuffer f37401b;

        /* JADX INFO: renamed from: c */
        private final InputStream f37402c;

        /* JADX INFO: renamed from: d */
        private long f37403d;

        /* JADX INFO: renamed from: c */
        private void m30505c(int i3) throws IOException {
            if (this.f37402c.read(this.f37400a, 0, i3) != i3) {
                throw new IOException("read failed");
            }
            this.f37403d += (long) i3;
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        /* JADX INFO: renamed from: a */
        public int mo30503a() throws IOException {
            this.f37401b.position(0);
            m30505c(4);
            return this.f37401b.getInt();
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        /* JADX INFO: renamed from: b */
        public long mo30504b() throws IOException {
            this.f37401b.position(0);
            m30505c(4);
            return MetadataListReader.m30501c(this.f37401b.getInt());
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public long getPosition() {
            return this.f37403d;
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public int readUnsignedShort() throws IOException {
            this.f37401b.position(0);
            m30505c(2);
            return MetadataListReader.m30502d(this.f37401b.getShort());
        }

        @Override // androidx.emoji2.text.MetadataListReader.OpenTypeReader
        public void skip(int i3) throws IOException {
            while (i3 > 0) {
                int iSkip = (int) this.f37402c.skip(i3);
                if (iSkip < 1) {
                    throw new IOException("Skip didn't move at least 1 byte forward");
                }
                i3 -= iSkip;
                this.f37403d += (long) iSkip;
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static class OffsetInfo {

        /* JADX INFO: renamed from: a */
        private final long f37404a;

        /* JADX INFO: renamed from: b */
        private final long f37405b;

        OffsetInfo(long j3, long j4) {
            this.f37404a = j3;
            this.f37405b = j4;
        }

        /* JADX INFO: renamed from: a */
        long m30506a() {
            return this.f37404a;
        }
    }

    private interface OpenTypeReader {
        /* JADX INFO: renamed from: a */
        int mo30503a();

        /* JADX INFO: renamed from: b */
        long mo30504b();

        long getPosition();

        int readUnsignedShort();

        void skip(int i3);
    }

    /* JADX INFO: renamed from: a */
    private static OffsetInfo m30499a(OpenTypeReader openTypeReader) throws IOException {
        long jMo30504b;
        openTypeReader.skip(4);
        int unsignedShort = openTypeReader.readUnsignedShort();
        if (unsignedShort > 100) {
            throw new IOException("Cannot read metadata.");
        }
        openTypeReader.skip(6);
        int i3 = 0;
        while (true) {
            if (i3 >= unsignedShort) {
                jMo30504b = -1;
                break;
            }
            int iMo30503a = openTypeReader.mo30503a();
            openTypeReader.skip(4);
            jMo30504b = openTypeReader.mo30504b();
            openTypeReader.skip(4);
            if (1835365473 == iMo30503a) {
                break;
            }
            i3++;
        }
        if (jMo30504b != -1) {
            openTypeReader.skip((int) (jMo30504b - openTypeReader.getPosition()));
            openTypeReader.skip(12);
            long jMo30504b2 = openTypeReader.mo30504b();
            for (int i4 = 0; i4 < jMo30504b2; i4++) {
                int iMo30503a2 = openTypeReader.mo30503a();
                long jMo30504b3 = openTypeReader.mo30504b();
                long jMo30504b4 = openTypeReader.mo30504b();
                if (1164798569 == iMo30503a2 || 1701669481 == iMo30503a2) {
                    return new OffsetInfo(jMo30504b3 + jMo30504b, jMo30504b4);
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    /* JADX INFO: renamed from: b */
    static MetadataList m30500b(ByteBuffer byteBuffer) {
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.position((int) m30499a(new ByteBufferReader(byteBufferDuplicate)).m30506a());
        return MetadataList.m30611i(byteBufferDuplicate);
    }

    /* JADX INFO: renamed from: c */
    static long m30501c(int i3) {
        return ((long) i3) & 4294967295L;
    }

    /* JADX INFO: renamed from: d */
    static int m30502d(short s2) {
        return s2 & 65535;
    }
}
