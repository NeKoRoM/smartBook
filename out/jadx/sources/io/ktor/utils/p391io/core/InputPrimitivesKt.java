package io.ktor.utils.p391io.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.p391io.core.internal.ChunkBuffer;
import io.ktor.utils.p391io.core.internal.UnsafeKt;
import java.io.EOFException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\b\u001a\u00020\u0005*\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\u0007\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\f\u001a\u00020\t*\u00020\u0000H\u0002¢\u0006\u0004\b\f\u0010\u000b\u001a\u0011\u0010\u000e\u001a\u00020\r*\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0010\u001a\u00020\r*\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u000f\u001a\u0011\u0010\u0012\u001a\u00020\u0011*\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0011\u0010\u0014\u001a\u00020\u0011*\u00020\u0000¢\u0006\u0004\b\u0014\u0010\u0013¨\u0006\u0015"}, m150671d2 = {"Lio/ktor/utils/io/core/Input;", "", "i", "(Lio/ktor/utils/io/core/Input;)S", "j", "", "e", "(Lio/ktor/utils/io/core/Input;)I", "f", "", "g", "(Lio/ktor/utils/io/core/Input;)J", "h", "", "c", "(Lio/ktor/utils/io/core/Input;)F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "a", "(Lio/ktor/utils/io/core/Input;)D", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "ktor-io"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class InputPrimitivesKt {
    /* JADX INFO: renamed from: a */
    public static final double m148904a(Input input) {
        Intrinsics.m151744j(input, "<this>");
        if (input.getHeadEndExclusive() - input.getHeadPosition() <= 8) {
            return m148905b(input);
        }
        int headPosition = input.getHeadPosition();
        input.m148870H0(headPosition + 8);
        return input.getHeadMemory().getDouble(headPosition);
    }

    /* JADX INFO: renamed from: b */
    public static final double m148905b(Input input) throws EOFException {
        Intrinsics.m151744j(input, "<this>");
        ChunkBuffer chunkBufferM149030b = UnsafeKt.m149030b(input, 8);
        if (chunkBufferM149030b == null) {
            StringsKt.m148962a(8);
            throw new KotlinNothingValueException();
        }
        double dM148791a = BufferPrimitivesKt.m148791a(chunkBufferM149030b);
        UnsafeKt.m149029a(input, chunkBufferM149030b);
        return dM148791a;
    }

    /* JADX INFO: renamed from: c */
    public static final float m148906c(Input input) {
        Intrinsics.m151744j(input, "<this>");
        if (input.getHeadEndExclusive() - input.getHeadPosition() <= 4) {
            return m148907d(input);
        }
        int headPosition = input.getHeadPosition();
        input.m148870H0(headPosition + 4);
        return input.getHeadMemory().getFloat(headPosition);
    }

    /* JADX INFO: renamed from: d */
    public static final float m148907d(Input input) throws EOFException {
        Intrinsics.m151744j(input, "<this>");
        ChunkBuffer chunkBufferM149030b = UnsafeKt.m149030b(input, 4);
        if (chunkBufferM149030b == null) {
            StringsKt.m148962a(4);
            throw new KotlinNothingValueException();
        }
        float fM148792b = BufferPrimitivesKt.m148792b(chunkBufferM149030b);
        UnsafeKt.m149029a(input, chunkBufferM149030b);
        return fM148792b;
    }

    /* JADX INFO: renamed from: e */
    public static final int m148908e(Input input) {
        Intrinsics.m151744j(input, "<this>");
        if (input.getHeadEndExclusive() - input.getHeadPosition() <= 4) {
            return m148909f(input);
        }
        int headPosition = input.getHeadPosition();
        input.m148870H0(headPosition + 4);
        return input.getHeadMemory().getInt(headPosition);
    }

    /* JADX INFO: renamed from: f */
    private static final int m148909f(Input input) throws EOFException {
        ChunkBuffer chunkBufferM149030b = UnsafeKt.m149030b(input, 4);
        if (chunkBufferM149030b == null) {
            StringsKt.m148962a(4);
            throw new KotlinNothingValueException();
        }
        int iM148795e = BufferPrimitivesKt.m148795e(chunkBufferM149030b);
        UnsafeKt.m149029a(input, chunkBufferM149030b);
        return iM148795e;
    }

    /* JADX INFO: renamed from: g */
    public static final long m148910g(Input input) {
        Intrinsics.m151744j(input, "<this>");
        if (input.getHeadEndExclusive() - input.getHeadPosition() <= 8) {
            return m148911h(input);
        }
        int headPosition = input.getHeadPosition();
        input.m148870H0(headPosition + 8);
        return input.getHeadMemory().getLong(headPosition);
    }

    /* JADX INFO: renamed from: h */
    private static final long m148911h(Input input) throws EOFException {
        ChunkBuffer chunkBufferM149030b = UnsafeKt.m149030b(input, 8);
        if (chunkBufferM149030b == null) {
            StringsKt.m148962a(8);
            throw new KotlinNothingValueException();
        }
        long jM148796f = BufferPrimitivesKt.m148796f(chunkBufferM149030b);
        UnsafeKt.m149029a(input, chunkBufferM149030b);
        return jM148796f;
    }

    /* JADX INFO: renamed from: i */
    public static final short m148912i(Input input) {
        Intrinsics.m151744j(input, "<this>");
        if (input.getHeadEndExclusive() - input.getHeadPosition() <= 2) {
            return m148913j(input);
        }
        int headPosition = input.getHeadPosition();
        input.m148870H0(headPosition + 2);
        return input.getHeadMemory().getShort(headPosition);
    }

    /* JADX INFO: renamed from: j */
    private static final short m148913j(Input input) throws EOFException {
        ChunkBuffer chunkBufferM149030b = UnsafeKt.m149030b(input, 2);
        if (chunkBufferM149030b == null) {
            StringsKt.m148962a(2);
            throw new KotlinNothingValueException();
        }
        short sM148797g = BufferPrimitivesKt.m148797g(chunkBufferM149030b);
        UnsafeKt.m149029a(input, chunkBufferM149030b);
        return sM148797g;
    }
}
