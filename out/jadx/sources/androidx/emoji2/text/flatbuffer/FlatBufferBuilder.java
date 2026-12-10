package androidx.emoji2.text.flatbuffer;

import java.io.InputStream;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes13.dex */
public class FlatBufferBuilder {

    static class ByteBufferBackedInputStream extends InputStream {

        /* JADX INFO: renamed from: b */
        ByteBuffer f37433b;

        @Override // java.io.InputStream
        public int read() {
            try {
                return this.f37433b.get() & 255;
            } catch (BufferUnderflowException unused) {
                return -1;
            }
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static abstract class ByteBufferFactory {
    }

    /* JADX INFO: loaded from: classes.dex */
    public static final class HeapByteBufferFactory extends ByteBufferFactory {

        /* JADX INFO: renamed from: a */
        public static final HeapByteBufferFactory f37434a = new HeapByteBufferFactory();
    }
}
