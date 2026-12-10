package io.ktor.utils.p391io.bits;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a7\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\b\u0010\t\u001a'\u0010\u000b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\r\u001a\u00020\u0007*\u00020\n2\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\r\u0010\f\u001a#\u0010\u000e\u001a\u00020\n*\u00020\n2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0010"}, m150671d2 = {"Lio/ktor/utils/io/bits/Memory;", "", "destination", "", "offset", "length", "destinationOffset", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/nio/ByteBuffer;[BIII)V", "Ljava/nio/ByteBuffer;", "a", "(Ljava/nio/ByteBuffer;Ljava/nio/ByteBuffer;I)V", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/nio/ByteBuffer;II)Ljava/nio/ByteBuffer;", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class MemoryJvmKt {
    /* JADX INFO: renamed from: a */
    public static final void m148721a(ByteBuffer copyTo, ByteBuffer destination, int i3) {
        Intrinsics.m151744j(copyTo, "$this$copyTo");
        Intrinsics.m151744j(destination, "destination");
        int iRemaining = destination.remaining();
        if (copyTo.hasArray() && !copyTo.isReadOnly() && destination.hasArray() && !destination.isReadOnly()) {
            int iPosition = destination.position();
            System.arraycopy(copyTo.array(), copyTo.arrayOffset() + i3, destination.array(), destination.arrayOffset() + iPosition, iRemaining);
            destination.position(iPosition + iRemaining);
        } else {
            ByteBuffer byteBufferDuplicate = copyTo.duplicate();
            byteBufferDuplicate.limit(iRemaining + i3);
            byteBufferDuplicate.position(i3);
            destination.put(byteBufferDuplicate);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m148722b(ByteBuffer copyTo, byte[] destination, int i3, int i4, int i5) {
        Intrinsics.m151744j(copyTo, "$this$copyTo");
        Intrinsics.m151744j(destination, "destination");
        if (!copyTo.hasArray() || copyTo.isReadOnly()) {
            copyTo.duplicate().get(destination, i5, i4);
        } else {
            System.arraycopy(copyTo.array(), copyTo.arrayOffset() + i3, destination, i5, i4);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m148723c(ByteBuffer copyTo, ByteBuffer destination, int i3) {
        Intrinsics.m151744j(copyTo, "$this$copyTo");
        Intrinsics.m151744j(destination, "destination");
        if (!copyTo.hasArray() || copyTo.isReadOnly()) {
            m148724d(destination, i3, copyTo.remaining()).put(copyTo);
            return;
        }
        byte[] bArrArray = copyTo.array();
        Intrinsics.m151743i(bArrArray, "array()");
        int iArrayOffset = copyTo.arrayOffset() + copyTo.position();
        int iRemaining = copyTo.remaining();
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArrArray, iArrayOffset, iRemaining).slice().order(ByteOrder.BIG_ENDIAN);
        Intrinsics.m151743i(byteBufferOrder, "wrap(this, offset, lengt…der(ByteOrder.BIG_ENDIAN)");
        Memory.m148712d(Memory.m148711c(byteBufferOrder), destination, 0, iRemaining, i3);
        copyTo.position(copyTo.limit());
    }

    /* JADX INFO: renamed from: d */
    public static final ByteBuffer m148724d(ByteBuffer byteBuffer, int i3, int i4) {
        Intrinsics.m151744j(byteBuffer, "<this>");
        ByteBuffer myDuplicate$lambda$1 = byteBuffer.duplicate();
        Intrinsics.m151743i(myDuplicate$lambda$1, "myDuplicate$lambda$1");
        myDuplicate$lambda$1.position(i3);
        myDuplicate$lambda$1.limit(i3 + i4);
        ByteBuffer mySlice$lambda$2 = myDuplicate$lambda$1.slice();
        Intrinsics.m151743i(mySlice$lambda$2, "mySlice$lambda$2");
        return mySlice$lambda$2;
    }
}
