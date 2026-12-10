package io.ktor.utils.p391io.bits;

import com.json.C13467f5;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.core.internal.NumbersKt;
import java.nio.ByteBuffer;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u0007\u0010\bJ \u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\tH\u0016ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u0006H\u0016ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u000f\n\u0002\b!\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0010"}, m150671d2 = {"Lio/ktor/utils/io/bits/DefaultAllocator;", "Lio/ktor/utils/io/bits/Allocator;", "<init>", "()V", "", "size", "Lio/ktor/utils/io/bits/Memory;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Ljava/nio/ByteBuffer;", "", "c", "(J)Ljava/nio/ByteBuffer;", C13467f5.f100128o, "", "a", "(Ljava/nio/ByteBuffer;)V", "ktor-io"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
@PublishedApi
public final class DefaultAllocator implements Allocator {

    /* JADX INFO: renamed from: a */
    public static final DefaultAllocator f170091a = new DefaultAllocator();

    private DefaultAllocator() {
    }

    @Override // io.ktor.utils.p391io.bits.Allocator
    /* JADX INFO: renamed from: a */
    public void mo148706a(ByteBuffer instance) {
        Intrinsics.m151744j(instance, "instance");
    }

    @Override // io.ktor.utils.p391io.bits.Allocator
    /* JADX INFO: renamed from: b */
    public ByteBuffer mo148707b(int size) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(size);
        Intrinsics.m151743i(byteBufferAllocate, "allocate(size)");
        return Memory.m148711c(byteBufferAllocate);
    }

    /* JADX INFO: renamed from: c */
    public ByteBuffer m148708c(long size) {
        if (size < 2147483647L) {
            return mo148707b((int) size);
        }
        NumbersKt.m149016a(size, "size");
        throw new KotlinNothingValueException();
    }
}
