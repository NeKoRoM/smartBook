package com.google.android.exoplayer2.decoder;

import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.Format;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class DecoderInputBuffer extends Buffer {

    /* JADX INFO: renamed from: c */
    public Format f75030c;

    /* JADX INFO: renamed from: d */
    public final CryptoInfo f75031d;

    /* JADX INFO: renamed from: f */
    public ByteBuffer f75032f;

    /* JADX INFO: renamed from: g */
    public boolean f75033g;

    /* JADX INFO: renamed from: h */
    public long f75034h;

    /* JADX INFO: renamed from: i */
    public ByteBuffer f75035i;

    /* JADX INFO: renamed from: j */
    private final int f75036j;

    /* JADX INFO: renamed from: k */
    private final int f75037k;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface BufferReplacementMode {
    }

    public static final class InsufficientCapacityException extends IllegalStateException {

        /* JADX INFO: renamed from: b */
        public final int f75038b;

        /* JADX INFO: renamed from: c */
        public final int f75039c;

        public InsufficientCapacityException(int i3, int i4) {
            super("Buffer too small (" + i3 + " < " + i4 + ")");
            this.f75038b = i3;
            this.f75039c = i4;
        }
    }

    static {
        ExoPlayerLibraryInfo.m67563a("goog.exo.decoder");
    }

    public DecoderInputBuffer(int i3) {
        this(i3, 0);
    }

    public DecoderInputBuffer(int i3, int i4) {
        this.f75031d = new CryptoInfo();
        this.f75036j = i3;
        this.f75037k = i4;
    }

    /* JADX INFO: renamed from: m */
    private ByteBuffer m69061m(int i3) {
        int i4 = this.f75036j;
        if (i4 == 1) {
            return ByteBuffer.allocate(i3);
        }
        if (i4 == 2) {
            return ByteBuffer.allocateDirect(i3);
        }
        ByteBuffer byteBuffer = this.f75032f;
        throw new InsufficientCapacityException(byteBuffer == null ? 0 : byteBuffer.capacity(), i3);
    }

    @Override // com.google.android.exoplayer2.decoder.Buffer
    /* JADX INFO: renamed from: b */
    public void mo69043b() {
        super.mo69043b();
        ByteBuffer byteBuffer = this.f75032f;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f75035i;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f75033g = false;
    }

    /* JADX INFO: renamed from: n */
    public void m69062n(int i3) {
        int i4 = i3 + this.f75037k;
        ByteBuffer byteBuffer = this.f75032f;
        if (byteBuffer == null) {
            this.f75032f = m69061m(i4);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i5 = i4 + iPosition;
        if (iCapacity >= i5) {
            this.f75032f = byteBuffer;
            return;
        }
        ByteBuffer byteBufferM69061m = m69061m(i5);
        byteBufferM69061m.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferM69061m.put(byteBuffer);
        }
        this.f75032f = byteBufferM69061m;
    }

    /* JADX INFO: renamed from: p */
    public final void m69063p() {
        ByteBuffer byteBuffer = this.f75032f;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f75035i;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }

    /* JADX INFO: renamed from: q */
    public final boolean m69064q() {
        return m69045d(1073741824);
    }

    /* JADX INFO: renamed from: r */
    public void m69065r(int i3) {
        ByteBuffer byteBuffer = this.f75035i;
        if (byteBuffer == null || byteBuffer.capacity() < i3) {
            this.f75035i = ByteBuffer.allocate(i3);
        } else {
            this.f75035i.clear();
        }
    }
}
