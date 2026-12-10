package kotlin.text;

import com.fasterxml.jackson.module.kotlin.AbstractC9537c;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Settings;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u001b\u0010\f\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\u0000H\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0004*\u00020\u0000H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001d\u0010\u0017\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0015\u0010\u0019\u001a\u0004\u0018\u00010\u0007*\u00020\u0000H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001d\u0010\u001b\u001a\u0004\u0018\u00010\u0007*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0015\u0010\u001d\u001a\u0004\u0018\u00010\u000e*\u00020\u0000H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001d\u0010\u001f\u001a\u0004\u0018\u00010\u000e*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m150671d2 = {"", "Lkotlin/UByte;", "a", "(Ljava/lang/String;)B", "Lkotlin/UShort;", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/String;)S", "Lkotlin/UInt;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)I", "", "radix", "e", "(Ljava/lang/String;I)I", "Lkotlin/ULong;", "h", "(Ljava/lang/String;)J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Lkotlin/UByte;", "c", "(Ljava/lang/String;I)Lkotlin/UByte;", "l", "(Ljava/lang/String;)Lkotlin/UShort;", "m", "(Ljava/lang/String;I)Lkotlin/UShort;", "f", "(Ljava/lang/String;)Lkotlin/UInt;", "g", "(Ljava/lang/String;I)Lkotlin/UInt;", "i", "(Ljava/lang/String;)Lkotlin/ULong;", "j", "(Ljava/lang/String;I)Lkotlin/ULong;", "kotlin-stdlib"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@JvmName
public final class UStringsKt {
    /* JADX INFO: renamed from: a */
    public static final byte m158088a(String str) {
        Intrinsics.m151744j(str, "<this>");
        UByte uByteM158089b = m158089b(str);
        if (uByteM158089b != null) {
            return uByteM158089b.getData();
        }
        StringsKt__StringNumberConversionsKt.m157949m(str);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: b */
    public static final UByte m158089b(String str) {
        Intrinsics.m151744j(str, "<this>");
        return m158090c(str, 10);
    }

    /* JADX INFO: renamed from: c */
    public static final UByte m158090c(String str, int i3) {
        Intrinsics.m151744j(str, "<this>");
        UInt uIntM158094g = m158094g(str, i3);
        if (uIntM158094g == null) {
            return null;
        }
        int data = uIntM158094g.getData();
        if (Integer.compare(data ^ Integer.MIN_VALUE, UInt.m150729b(255) ^ Integer.MIN_VALUE) > 0) {
            return null;
        }
        return UByte.m150705a(UByte.m150706b((byte) data));
    }

    /* JADX INFO: renamed from: d */
    public static final int m158091d(String str) {
        Intrinsics.m151744j(str, "<this>");
        UInt uIntM158093f = m158093f(str);
        if (uIntM158093f != null) {
            return uIntM158093f.getData();
        }
        StringsKt__StringNumberConversionsKt.m157949m(str);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: e */
    public static final int m158092e(String str, int i3) {
        Intrinsics.m151744j(str, "<this>");
        UInt uIntM158094g = m158094g(str, i3);
        if (uIntM158094g != null) {
            return uIntM158094g.getData();
        }
        StringsKt__StringNumberConversionsKt.m157949m(str);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: f */
    public static final UInt m158093f(String str) {
        Intrinsics.m151744j(str, "<this>");
        return m158094g(str, 10);
    }

    /* JADX INFO: renamed from: g */
    public static final UInt m158094g(String str, int i3) {
        int i4;
        Intrinsics.m151744j(str, "<this>");
        CharsKt.m157860a(i3);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i5 = 0;
        char cCharAt = str.charAt(0);
        if (Intrinsics.m151746l(cCharAt, 48) < 0) {
            i4 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        } else {
            i4 = 0;
        }
        int iM150729b = UInt.m150729b(i3);
        int iM158102a = 119304647;
        while (i4 < length) {
            int iM157861b = CharsKt__CharJVMKt.m157861b(str.charAt(i4), i3);
            if (iM157861b < 0) {
                return null;
            }
            if (Integer.compare(i5 ^ Integer.MIN_VALUE, iM158102a ^ Integer.MIN_VALUE) > 0) {
                if (iM158102a == 119304647) {
                    iM158102a = AbstractC25127a.m158102a(-1, iM150729b);
                    if (Integer.compare(i5 ^ Integer.MIN_VALUE, iM158102a ^ Integer.MIN_VALUE) > 0) {
                    }
                }
                return null;
            }
            int iM150729b2 = UInt.m150729b(i5 * iM150729b);
            int iM150729b3 = UInt.m150729b(UInt.m150729b(iM157861b) + iM150729b2);
            if (Integer.compare(iM150729b3 ^ Integer.MIN_VALUE, iM150729b2 ^ Integer.MIN_VALUE) < 0) {
                return null;
            }
            i4++;
            i5 = iM150729b3;
        }
        return UInt.m150728a(i5);
    }

    /* JADX INFO: renamed from: h */
    public static final long m158095h(String str) {
        Intrinsics.m151744j(str, "<this>");
        ULong uLongM158096i = m158096i(str);
        if (uLongM158096i != null) {
            return uLongM158096i.getData();
        }
        StringsKt__StringNumberConversionsKt.m157949m(str);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: i */
    public static final ULong m158096i(String str) {
        Intrinsics.m151744j(str, "<this>");
        return m158097j(str, 10);
    }

    /* JADX INFO: renamed from: j */
    public static final ULong m158097j(String str, int i3) {
        Intrinsics.m151744j(str, "<this>");
        CharsKt.m157860a(i3);
        int length = str.length();
        if (length == 0) {
            return null;
        }
        int i4 = 0;
        char cCharAt = str.charAt(0);
        if (Intrinsics.m151746l(cCharAt, 48) < 0) {
            i4 = 1;
            if (length == 1 || cCharAt != '+') {
                return null;
            }
        }
        long jM150752b = ULong.m150752b(i3);
        long j3 = 0;
        long jM65819a = 512409557603043100L;
        while (i4 < length) {
            int iM157861b = CharsKt__CharJVMKt.m157861b(str.charAt(i4), i3);
            if (iM157861b < 0) {
                return null;
            }
            if (Long.compare(j3 ^ Long.MIN_VALUE, jM65819a ^ Long.MIN_VALUE) > 0) {
                if (jM65819a == 512409557603043100L) {
                    jM65819a = AbstractC9537c.m65819a(-1L, jM150752b);
                    if (Long.compare(j3 ^ Long.MIN_VALUE, jM65819a ^ Long.MIN_VALUE) > 0) {
                    }
                }
                return null;
            }
            long jM150752b2 = ULong.m150752b(j3 * jM150752b);
            long jM150752b3 = ULong.m150752b(ULong.m150752b(((long) UInt.m150729b(iM157861b)) & 4294967295L) + jM150752b2);
            if (Long.compare(jM150752b3 ^ Long.MIN_VALUE, jM150752b2 ^ Long.MIN_VALUE) < 0) {
                return null;
            }
            i4++;
            j3 = jM150752b3;
        }
        return ULong.m150751a(j3);
    }

    /* JADX INFO: renamed from: k */
    public static final short m158098k(String str) {
        Intrinsics.m151744j(str, "<this>");
        UShort uShortM158099l = m158099l(str);
        if (uShortM158099l != null) {
            return uShortM158099l.getData();
        }
        StringsKt__StringNumberConversionsKt.m157949m(str);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: l */
    public static final UShort m158099l(String str) {
        Intrinsics.m151744j(str, "<this>");
        return m158100m(str, 10);
    }

    /* JADX INFO: renamed from: m */
    public static final UShort m158100m(String str, int i3) {
        Intrinsics.m151744j(str, "<this>");
        UInt uIntM158094g = m158094g(str, i3);
        if (uIntM158094g == null) {
            return null;
        }
        int data = uIntM158094g.getData();
        if (Integer.compare(data ^ Integer.MIN_VALUE, UInt.m150729b(Settings.DEFAULT_INITIAL_WINDOW_SIZE) ^ Integer.MIN_VALUE) > 0) {
            return null;
        }
        return UShort.m150775a(UShort.m150776b((short) data));
    }
}
