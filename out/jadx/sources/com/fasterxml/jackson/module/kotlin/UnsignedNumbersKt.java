package com.fasterxml.jackson.module.kotlin;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.math.BigInteger;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0010\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0016\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\bø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\fø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\"\u0014\u0010\u0011\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, m150671d2 = {"", "Lkotlin/UByte;", "a", "(S)Lkotlin/UByte;", "", "Lkotlin/UShort;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)Lkotlin/UShort;", "", "Lkotlin/UInt;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(J)Lkotlin/UInt;", "Ljava/math/BigInteger;", "Lkotlin/ULong;", "c", "(Ljava/math/BigInteger;)Lkotlin/ULong;", "Ljava/math/BigInteger;", "uLongMaxValue", "jackson-module-kotlin"}, m150672k = 2, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class UnsignedNumbersKt {

    /* JADX INFO: renamed from: a */
    private static final BigInteger f71725a = new BigInteger(AbstractC9539e.m65821a(-1, 10));

    /* JADX INFO: renamed from: a */
    public static final UByte m65808a(short s2) {
        if (s2 < 0 || s2 > ((short) (((short) (-1)) & 255))) {
            return null;
        }
        return UByte.m150705a(UByte.m150706b((byte) s2));
    }

    /* JADX INFO: renamed from: b */
    public static final UInt m65809b(long j3) {
        if (j3 < 0 || j3 > (((long) (-1)) & 4294967295L)) {
            return null;
        }
        return UInt.m150728a(UInt.m150729b((int) j3));
    }

    /* JADX INFO: renamed from: c */
    public static final ULong m65810c(BigInteger bigInteger) {
        Intrinsics.m151744j(bigInteger, "<this>");
        if (bigInteger.compareTo(BigInteger.ZERO) < 0 || bigInteger.compareTo(f71725a) > 0) {
            return null;
        }
        return ULong.m150751a(ULong.m150752b(bigInteger.longValue()));
    }

    /* JADX INFO: renamed from: d */
    public static final UShort m65811d(int i3) {
        if (i3 < 0 || i3 > 65535) {
            return null;
        }
        return UShort.m150775a(UShort.m150776b((short) i3));
    }
}
