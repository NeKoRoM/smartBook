package io.ktor.utils.p391io.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.EOFException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\u0005\u001a\u001b\u0010\n\u001a\u00020\u0003*\u00020\b2\u0006\u0010\t\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\f\u001a\u00020\u0003*\u00020\b2\u0006\u0010\t\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\f\u0010\u000b\u001a\u001b\u0010\u000f\u001a\u00020\u000e*\u00020\b2\u0006\u0010\r\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001b\u0010\u0011\u001a\u00020\u000e*\u00020\b2\u0006\u0010\r\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0010\u001a\u001b\u0010\u0012\u001a\u00020\u000e*\u00020\b2\u0006\u0010\r\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0012\u0010\u0010\u001a\u001b\u0010\u0014\u001a\u00020\u000e*\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0014\u0010\u0010¨\u0006\u0015"}, m150671d2 = {"", "count", "readRemaining", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(II)Ljava/lang/Void;", "writeRemaining", "a", "Lio/ktor/utils/io/core/Buffer;", "startGap", "h", "(Lio/ktor/utils/io/core/Buffer;I)Ljava/lang/Void;", "g", "endGap", "", "c", "(Lio/ktor/utils/io/core/Buffer;I)V", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "size", "f", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class BufferKt {
    /* JADX INFO: renamed from: a */
    public static final Void m148782a(int i3, int i4) {
        throw new EOFException("Unable to discard " + i3 + " bytes: only " + i4 + " available for writing");
    }

    /* JADX INFO: renamed from: b */
    public static final Void m148783b(int i3, int i4) {
        throw new EOFException("Unable to discard " + i3 + " bytes: only " + i4 + " available for reading");
    }

    /* JADX INFO: renamed from: c */
    public static final void m148784c(Buffer buffer, int i3) {
        Intrinsics.m151744j(buffer, "<this>");
        throw new IllegalArgumentException("End gap " + i3 + " is too big: capacity is " + buffer.getCapacity());
    }

    /* JADX INFO: renamed from: d */
    public static final void m148785d(Buffer buffer, int i3) {
        Intrinsics.m151744j(buffer, "<this>");
        throw new IllegalArgumentException("Unable to reserve end gap " + i3 + ": there are already " + (buffer.getWritePosition() - buffer.getReadPosition()) + " content bytes at offset " + buffer.getReadPosition());
    }

    /* JADX INFO: renamed from: e */
    public static final void m148786e(Buffer buffer, int i3) {
        Intrinsics.m151744j(buffer, "<this>");
        throw new IllegalArgumentException("End gap " + i3 + " is too big: there are already " + buffer.getStartGap() + " bytes reserved in the beginning");
    }

    /* JADX INFO: renamed from: f */
    public static final void m148787f(Buffer buffer, int i3) {
        Intrinsics.m151744j(buffer, "<this>");
        buffer.m148769o(buffer.getReadPosition() - i3);
    }

    /* JADX INFO: renamed from: g */
    public static final Void m148788g(Buffer buffer, int i3) {
        Intrinsics.m151744j(buffer, "<this>");
        throw new IllegalStateException("Unable to reserve " + i3 + " start gap: there are already " + (buffer.getWritePosition() - buffer.getReadPosition()) + " content bytes starting at offset " + buffer.getReadPosition());
    }

    /* JADX INFO: renamed from: h */
    public static final Void m148789h(Buffer buffer, int i3) {
        Intrinsics.m151744j(buffer, "<this>");
        if (i3 > buffer.getCapacity()) {
            throw new IllegalArgumentException("Start gap " + i3 + " is bigger than the capacity " + buffer.getCapacity());
        }
        throw new IllegalStateException("Unable to reserve " + i3 + " start gap: there are already " + (buffer.getCapacity() - buffer.getLimit()) + " bytes reserved in the end");
    }
}
