package io.ktor.utils.p391io.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.bits.Memory;
import io.ktor.utils.p391io.core.internal.ChunkBuffer;
import io.ktor.utils.p391io.core.internal.UnsafeKt;
import java.nio.ByteBuffer;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u001a-\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\n\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a-\u0010\f\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\r\u001a/\u0010\u0012\u001a\u00020\u0010*\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0010ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0014"}, m150671d2 = {"Lio/ktor/utils/io/core/Input;", "", "dst", "", "offset", "length", "", "e", "(Lio/ktor/utils/io/core/Input;[BII)V", "Lio/ktor/utils/io/core/Buffer;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/utils/io/core/Input;Lio/ktor/utils/io/core/Buffer;I)V", "a", "(Lio/ktor/utils/io/core/Input;[BII)I", "Lio/ktor/utils/io/bits/Memory;", "destination", "", "destinationOffset", "c", "(Lio/ktor/utils/io/core/Input;Ljava/nio/ByteBuffer;JJ)J", "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class InputArraysKt {
    /* JADX INFO: renamed from: a */
    public static final int m148896a(Input input, byte[] dst, int i3, int i4) throws Throwable {
        int i5;
        Intrinsics.m151744j(input, "<this>");
        Intrinsics.m151744j(dst, "dst");
        boolean z2 = true;
        ChunkBuffer chunkBufferM149030b = UnsafeKt.m149030b(input, 1);
        if (chunkBufferM149030b == null) {
            i5 = i4;
        } else {
            i5 = i4;
            do {
                try {
                    int iMin = Math.min(i5, chunkBufferM149030b.getWritePosition() - chunkBufferM149030b.getReadPosition());
                    BufferPrimitivesKt.m148794d(chunkBufferM149030b, dst, i3, iMin);
                    i5 -= iMin;
                    i3 += iMin;
                    if (i5 <= 0) {
                        UnsafeKt.m149029a(input, chunkBufferM149030b);
                        break;
                    }
                    try {
                        chunkBufferM149030b = UnsafeKt.m149031c(input, chunkBufferM149030b);
                    } catch (Throwable th) {
                        th = th;
                        z2 = false;
                        if (z2) {
                            UnsafeKt.m149029a(input, chunkBufferM149030b);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } while (chunkBufferM149030b != null);
        }
        return i4 - i5;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m148897b(Input input, byte[] bArr, int i3, int i4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i3 = 0;
        }
        if ((i5 & 4) != 0) {
            i4 = bArr.length - i3;
        }
        return m148896a(input, bArr, i3, i4);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0074  */
    /* JADX INFO: renamed from: c */
    public static final long m148898c(Input readAvailable, ByteBuffer destination, long j3, long j4) throws Throwable {
        long j5;
        ChunkBuffer chunkBuffer;
        boolean z2;
        Intrinsics.m151744j(readAvailable, "$this$readAvailable");
        Intrinsics.m151744j(destination, "destination");
        ChunkBuffer chunkBufferM149030b = UnsafeKt.m149030b(readAvailable, 1);
        if (chunkBufferM149030b == null) {
            j5 = j4;
        } else {
            long j6 = j3;
            j5 = j4;
            ChunkBuffer chunkBufferM149031c = chunkBufferM149030b;
            do {
                try {
                    int iMin = (int) Math.min(j5, chunkBufferM149031c.getWritePosition() - chunkBufferM149031c.getReadPosition());
                    long j7 = iMin;
                    long j8 = j5;
                    chunkBuffer = chunkBufferM149031c;
                    try {
                        Memory.m148713e(chunkBufferM149031c.getMemory(), destination, chunkBufferM149031c.getReadPosition(), j7, j6);
                        chunkBuffer.m148757c(iMin);
                        j5 = j8 - j7;
                        j6 += j7;
                        if (j5 <= 0) {
                            UnsafeKt.m149029a(readAvailable, chunkBuffer);
                            break;
                        }
                        try {
                            chunkBufferM149031c = UnsafeKt.m149031c(readAvailable, chunkBuffer);
                        } catch (Throwable th) {
                            th = th;
                            z2 = false;
                            if (z2) {
                                UnsafeKt.m149029a(readAvailable, chunkBuffer);
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        z2 = true;
                        if (z2) {
                            UnsafeKt.m149029a(readAvailable, chunkBuffer);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    chunkBuffer = chunkBufferM149031c;
                }
            } while (chunkBufferM149031c != null);
        }
        long j9 = j4 - j5;
        if (j9 == 0 && readAvailable.m148892w()) {
            return -1L;
        }
        return j9;
    }

    /* JADX INFO: renamed from: d */
    public static final void m148899d(Input input, Buffer dst, int i3) throws Throwable {
        Intrinsics.m151744j(input, "<this>");
        Intrinsics.m151744j(dst, "dst");
        boolean z2 = true;
        ChunkBuffer chunkBufferM149030b = UnsafeKt.m149030b(input, 1);
        if (chunkBufferM149030b != null) {
            do {
                try {
                    int iMin = Math.min(i3, chunkBufferM149030b.getWritePosition() - chunkBufferM149030b.getReadPosition());
                    BufferPrimitivesKt.m148793c(chunkBufferM149030b, dst, iMin);
                    i3 -= iMin;
                    if (i3 <= 0) {
                        UnsafeKt.m149029a(input, chunkBufferM149030b);
                        break;
                    }
                    try {
                        chunkBufferM149030b = UnsafeKt.m149031c(input, chunkBufferM149030b);
                    } catch (Throwable th) {
                        th = th;
                        z2 = false;
                        if (z2) {
                            UnsafeKt.m149029a(input, chunkBufferM149030b);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } while (chunkBufferM149030b != null);
        }
        if (i3 <= 0) {
            return;
        }
        StringsKt.m148962a(i3);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: e */
    public static final void m148900e(Input input, byte[] dst, int i3, int i4) {
        Intrinsics.m151744j(input, "<this>");
        Intrinsics.m151744j(dst, "dst");
        boolean z2 = true;
        ChunkBuffer chunkBufferM149030b = UnsafeKt.m149030b(input, 1);
        if (chunkBufferM149030b != null) {
            do {
                try {
                    int iMin = Math.min(i4, chunkBufferM149030b.getWritePosition() - chunkBufferM149030b.getReadPosition());
                    BufferPrimitivesKt.m148794d(chunkBufferM149030b, dst, i3, iMin);
                    i4 -= iMin;
                    i3 += iMin;
                    if (i4 <= 0) {
                        UnsafeKt.m149029a(input, chunkBufferM149030b);
                        break;
                    }
                    try {
                        chunkBufferM149030b = UnsafeKt.m149031c(input, chunkBufferM149030b);
                    } catch (Throwable th) {
                        th = th;
                        z2 = false;
                        if (z2) {
                            UnsafeKt.m149029a(input, chunkBufferM149030b);
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } while (chunkBufferM149030b != null);
        }
        if (i4 <= 0) {
            return;
        }
        StringsKt.m148962a(i4);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m148901f(Input input, byte[] bArr, int i3, int i4, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i3 = 0;
        }
        if ((i5 & 4) != 0) {
            i4 = bArr.length - i3;
        }
        m148900e(input, bArr, i3, i4);
    }
}
