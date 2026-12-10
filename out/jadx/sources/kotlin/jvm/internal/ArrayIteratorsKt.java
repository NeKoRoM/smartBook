package kotlin.jvm.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.collections.BooleanIterator;
import kotlin.collections.ByteIterator;
import kotlin.collections.CharIterator;
import kotlin.collections.DoubleIterator;
import kotlin.collections.FloatIterator;
import kotlin.collections.IntIterator;
import kotlin.collections.LongIterator;
import kotlin.collections.ShortIterator;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000b\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0017\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0001\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0015\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0001\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0015\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0001\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m150671d2 = {"", "array", "Lkotlin/collections/ByteIterator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "([B)Lkotlin/collections/ByteIterator;", "", "Lkotlin/collections/CharIterator;", "c", "([C)Lkotlin/collections/CharIterator;", "", "Lkotlin/collections/ShortIterator;", "h", "([S)Lkotlin/collections/ShortIterator;", "", "Lkotlin/collections/IntIterator;", "f", "([I)Lkotlin/collections/IntIterator;", "", "Lkotlin/collections/LongIterator;", "g", "([J)Lkotlin/collections/LongIterator;", "", "Lkotlin/collections/FloatIterator;", "e", "([F)Lkotlin/collections/FloatIterator;", "", "Lkotlin/collections/DoubleIterator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "([D)Lkotlin/collections/DoubleIterator;", "", "Lkotlin/collections/BooleanIterator;", "a", "([Z)Lkotlin/collections/BooleanIterator;", "kotlin-stdlib"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class ArrayIteratorsKt {
    /* JADX INFO: renamed from: a */
    public static final BooleanIterator m151697a(boolean[] array) {
        Intrinsics.m151744j(array, "array");
        return new ArrayBooleanIterator(array);
    }

    /* JADX INFO: renamed from: b */
    public static final ByteIterator m151698b(byte[] array) {
        Intrinsics.m151744j(array, "array");
        return new ArrayByteIterator(array);
    }

    /* JADX INFO: renamed from: c */
    public static final CharIterator m151699c(char[] array) {
        Intrinsics.m151744j(array, "array");
        return new ArrayCharIterator(array);
    }

    /* JADX INFO: renamed from: d */
    public static final DoubleIterator m151700d(double[] array) {
        Intrinsics.m151744j(array, "array");
        return new ArrayDoubleIterator(array);
    }

    /* JADX INFO: renamed from: e */
    public static final FloatIterator m151701e(float[] array) {
        Intrinsics.m151744j(array, "array");
        return new ArrayFloatIterator(array);
    }

    /* JADX INFO: renamed from: f */
    public static final IntIterator m151702f(int[] array) {
        Intrinsics.m151744j(array, "array");
        return new ArrayIntIterator(array);
    }

    /* JADX INFO: renamed from: g */
    public static final LongIterator m151703g(long[] array) {
        Intrinsics.m151744j(array, "array");
        return new ArrayLongIterator(array);
    }

    /* JADX INFO: renamed from: h */
    public static final ShortIterator m151704h(short[] array) {
        Intrinsics.m151744j(array, "array");
        return new ArrayShortIterator(array);
    }
}
