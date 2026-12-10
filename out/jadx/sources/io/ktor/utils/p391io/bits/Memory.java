package io.ktor.utils.p391io.bits;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.core.internal.NumbersKt;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087@\u0018\u0000 \"2\u00020\u0001:\u0001#B\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\t\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006ø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ&\u0010\f\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u000bø\u0001\u0001ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ3\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u0006ø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bø\u0001\u0002ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\u0088\u0001\u0003\u0092\u0001\u00020\u0002ø\u0001\u0000\u0082\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006$"}, m150671d2 = {"Lio/ktor/utils/io/bits/Memory;", "", "Ljava/nio/ByteBuffer;", "buffer", "c", "(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;", "", "offset", "length", "h", "(Ljava/nio/ByteBuffer;II)Ljava/nio/ByteBuffer;", "", "i", "(Ljava/nio/ByteBuffer;JJ)Ljava/nio/ByteBuffer;", "destination", "destinationOffset", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;III)V", "e", "(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;JJJ)V", "", "j", "(Ljava/nio/ByteBuffer;)Ljava/lang/String;", "g", "(Ljava/nio/ByteBuffer;)I", "other", "", "f", "(Ljava/nio/ByteBuffer;Ljava/lang/Object;)Z", "a", "Ljava/nio/ByteBuffer;", "getBuffer", "()Ljava/nio/ByteBuffer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@JvmInline
public final class Memory {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final ByteBuffer f170093c;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ByteBuffer buffer;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\t"}, m150671d2 = {"Lio/ktor/utils/io/bits/Memory$Companion;", "", "<init>", "()V", "Lio/ktor/utils/io/bits/Memory;", "Empty", "Ljava/nio/ByteBuffer;", "a", "()Ljava/nio/ByteBuffer;", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final ByteBuffer m148720a() {
            return Memory.f170093c;
        }
    }

    static {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(0).order(ByteOrder.BIG_ENDIAN);
        Intrinsics.m151743i(byteBufferOrder, "allocate(0).order(ByteOrder.BIG_ENDIAN)");
        f170093c = m148711c(byteBufferOrder);
    }

    private /* synthetic */ Memory(ByteBuffer byteBuffer) {
        this.buffer = byteBuffer;
    }

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ Memory m148710b(ByteBuffer byteBuffer) {
        return new Memory(byteBuffer);
    }

    /* JADX INFO: renamed from: c */
    public static ByteBuffer m148711c(ByteBuffer buffer) {
        Intrinsics.m151744j(buffer, "buffer");
        return buffer;
    }

    /* JADX INFO: renamed from: d */
    public static final void m148712d(ByteBuffer byteBuffer, ByteBuffer destination, int i3, int i4, int i5) {
        Intrinsics.m151744j(destination, "destination");
        if (byteBuffer.hasArray() && destination.hasArray() && !byteBuffer.isReadOnly() && !destination.isReadOnly()) {
            System.arraycopy(byteBuffer.array(), byteBuffer.arrayOffset() + i3, destination.array(), destination.arrayOffset() + i5, i4);
            return;
        }
        ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
        byteBufferDuplicate.position(i3);
        byteBufferDuplicate.limit(i3 + i4);
        ByteBuffer byteBufferDuplicate2 = destination.duplicate();
        byteBufferDuplicate2.position(i5);
        byteBufferDuplicate2.put(byteBufferDuplicate);
    }

    /* JADX INFO: renamed from: e */
    public static final void m148713e(ByteBuffer byteBuffer, ByteBuffer destination, long j3, long j4, long j5) {
        Intrinsics.m151744j(destination, "destination");
        if (j3 >= 2147483647L) {
            NumbersKt.m149016a(j3, "offset");
            throw new KotlinNothingValueException();
        }
        int i3 = (int) j3;
        if (j4 >= 2147483647L) {
            NumbersKt.m149016a(j4, "length");
            throw new KotlinNothingValueException();
        }
        int i4 = (int) j4;
        if (j5 < 2147483647L) {
            m148712d(byteBuffer, destination, i3, i4, (int) j5);
        } else {
            NumbersKt.m149016a(j5, "destinationOffset");
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m148714f(ByteBuffer byteBuffer, Object obj) {
        return (obj instanceof Memory) && Intrinsics.m151739e(byteBuffer, ((Memory) obj).getBuffer());
    }

    /* JADX INFO: renamed from: g */
    public static int m148715g(ByteBuffer byteBuffer) {
        return byteBuffer.hashCode();
    }

    /* JADX INFO: renamed from: h */
    public static final ByteBuffer m148716h(ByteBuffer byteBuffer, int i3, int i4) {
        return m148711c(MemoryJvmKt.m148724d(byteBuffer, i3, i4));
    }

    /* JADX INFO: renamed from: i */
    public static final ByteBuffer m148717i(ByteBuffer byteBuffer, long j3, long j4) {
        if (j3 >= 2147483647L) {
            NumbersKt.m149016a(j3, "offset");
            throw new KotlinNothingValueException();
        }
        int i3 = (int) j3;
        if (j4 < 2147483647L) {
            return m148716h(byteBuffer, i3, (int) j4);
        }
        NumbersKt.m149016a(j4, "length");
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: j */
    public static String m148718j(ByteBuffer byteBuffer) {
        return "Memory(buffer=" + byteBuffer + ')';
    }

    public boolean equals(Object obj) {
        return m148714f(this.buffer, obj);
    }

    public int hashCode() {
        return m148715g(this.buffer);
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final /* synthetic */ ByteBuffer getBuffer() {
        return this.buffer;
    }

    public String toString() {
        return m148718j(this.buffer);
    }
}
