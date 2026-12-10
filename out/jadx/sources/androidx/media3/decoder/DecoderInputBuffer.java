package androidx.media3.decoder;

import androidx.media3.common.Format;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.util.UnstableApi;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
@UnstableApi
public class DecoderInputBuffer extends Buffer {

    /* JADX INFO: renamed from: c */
    public Format f40323c;

    /* JADX INFO: renamed from: d */
    public final CryptoInfo f40324d;

    /* JADX INFO: renamed from: f */
    public ByteBuffer f40325f;

    /* JADX INFO: renamed from: g */
    public boolean f40326g;

    /* JADX INFO: renamed from: h */
    public long f40327h;

    /* JADX INFO: renamed from: i */
    public ByteBuffer f40328i;

    /* JADX INFO: renamed from: j */
    private final int f40329j;

    /* JADX INFO: renamed from: k */
    private final int f40330k;

    /* JADX INFO: loaded from: classes4.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface BufferReplacementMode {
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class InsufficientCapacityException extends IllegalStateException {

        /* JADX INFO: renamed from: b */
        public final int f40331b;

        /* JADX INFO: renamed from: c */
        public final int f40332c;

        public InsufficientCapacityException(int i3, int i4) {
            super("Buffer too small (" + i3 + " < " + i4 + ")");
            this.f40331b = i3;
            this.f40332c = i4;
        }
    }

    static {
        MediaLibraryInfo.m32026a("media3.decoder");
    }

    public DecoderInputBuffer(int i3) {
        this(i3, 0);
    }

    public DecoderInputBuffer(int i3, int i4) {
        this.f40324d = new CryptoInfo();
        this.f40329j = i3;
        this.f40330k = i4;
    }

    /* JADX INFO: renamed from: m */
    private ByteBuffer m33366m(int i3) {
        int i4 = this.f40329j;
        if (i4 == 1) {
            return ByteBuffer.allocate(i3);
        }
        if (i4 == 2) {
            return ByteBuffer.allocateDirect(i3);
        }
        ByteBuffer byteBuffer = this.f40325f;
        throw new InsufficientCapacityException(byteBuffer == null ? 0 : byteBuffer.capacity(), i3);
    }

    /* JADX INFO: renamed from: r */
    public static DecoderInputBuffer m33367r() {
        return new DecoderInputBuffer(0);
    }

    @Override // androidx.media3.decoder.Buffer
    /* JADX INFO: renamed from: b */
    public void mo33350b() {
        super.mo33350b();
        ByteBuffer byteBuffer = this.f40325f;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f40328i;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f40326g = false;
    }

    /* JADX INFO: renamed from: n */
    public void m33368n(int i3) {
        int i4 = i3 + this.f40330k;
        ByteBuffer byteBuffer = this.f40325f;
        if (byteBuffer == null) {
            this.f40325f = m33366m(i4);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i5 = i4 + iPosition;
        if (iCapacity >= i5) {
            this.f40325f = byteBuffer;
            return;
        }
        ByteBuffer byteBufferM33366m = m33366m(i5);
        byteBufferM33366m.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferM33366m.put(byteBuffer);
        }
        this.f40325f = byteBufferM33366m;
    }

    /* JADX INFO: renamed from: p */
    public final void m33369p() {
        ByteBuffer byteBuffer = this.f40325f;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f40328i;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    /* JADX INFO: renamed from: q */
    public final boolean m33370q() {
        return m33352d(1073741824);
    }

    /* JADX INFO: renamed from: s */
    public void m33371s(int i3) {
        ByteBuffer byteBuffer = this.f40328i;
        if (byteBuffer == null || byteBuffer.capacity() < i3) {
            this.f40328i = ByteBuffer.allocate(i3);
        } else {
            this.f40328i.clear();
        }
    }
}
