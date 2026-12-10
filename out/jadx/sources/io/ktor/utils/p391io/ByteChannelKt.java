package io.ktor.utils.p391io;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.pool.ObjectPool;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a/\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0016\u0010\u000f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"", "autoFlush", "Lio/ktor/utils/io/ByteChannel;", "a", "(Z)Lio/ktor/utils/io/ByteChannel;", "", "content", "", "offset", "length", "Lio/ktor/utils/io/ByteReadChannel;", "e", "([BII)Lio/ktor/utils/io/ByteReadChannel;", "Lkotlin/Function1;", "", "exceptionMapper", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ZLkotlin/jvm/functions/Function1;)Lio/ktor/utils/io/ByteChannel;", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ByteChannelKt {
    /* JADX INFO: renamed from: a */
    public static final ByteChannel m148487a(boolean z2) {
        return new ByteBufferChannel(z2, null, 0, 6, null);
    }

    /* JADX INFO: renamed from: b */
    public static final ByteChannel m148488b(final boolean z2, final Function1 exceptionMapper) {
        Intrinsics.m151744j(exceptionMapper, "exceptionMapper");
        return new ByteBufferChannel(z2) { // from class: io.ktor.utils.io.ByteChannelKt$ByteChannel$1
            {
                int i3 = 6;
                DefaultConstructorMarker defaultConstructorMarker = null;
                ObjectPool objectPool = null;
                int i4 = 0;
            }

            @Override // io.ktor.utils.p391io.ByteBufferChannel, io.ktor.utils.p391io.ByteWriteChannel
            /* JADX INFO: renamed from: f */
            public boolean mo148451f(Throwable cause) {
                return super.mo148451f((Throwable) exceptionMapper.invoke(cause));
            }
        };
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ ByteChannel m148489c(boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = false;
        }
        return m148487a(z2);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ ByteChannel m148490d(boolean z2, Function1 function1, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = false;
        }
        return m148488b(z2, function1);
    }

    /* JADX INFO: renamed from: e */
    public static final ByteReadChannel m148491e(byte[] content, int i3, int i4) {
        Intrinsics.m151744j(content, "content");
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(content, i3, i4);
        Intrinsics.m151743i(byteBufferWrap, "wrap(content, offset, length)");
        return new ByteBufferChannel(byteBufferWrap);
    }
}
