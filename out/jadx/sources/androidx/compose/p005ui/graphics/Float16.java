package androidx.compose.p005ui.graphics;

import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Segment;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\n\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0081@\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001eB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u000f\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0000H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00132\b\u0010\u000f\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\u0088\u0001\u0007\u0092\u0001\u00020\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001f"}, m150671d2 = {"Landroidx/compose/ui/graphics/Float16;", "", "", "value", "c", "(F)S", "", "halfValue", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(S)S", "i", "(S)F", "", "j", "(S)Ljava/lang/String;", "other", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(SS)I", "", "h", "(S)Z", "g", "(S)I", "", "e", "(SLjava/lang/Object;)Z", "S", "getHalfValue", "()S", "Companion", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@JvmInline
@SourceDebugExtension
public final class Float16 implements Comparable<Float16> {

    /* JADX INFO: renamed from: d */
    private static final short f26527d = m17898d(5120);

    /* JADX INFO: renamed from: f */
    private static final short f26528f = m17898d(-1025);

    /* JADX INFO: renamed from: g */
    private static final short f26529g = m17898d(31743);

    /* JADX INFO: renamed from: h */
    private static final short f26530h = m17898d(1024);

    /* JADX INFO: renamed from: i */
    private static final short f26531i = m17898d(1);

    /* JADX INFO: renamed from: j */
    private static final short f26532j = m17898d(32256);

    /* JADX INFO: renamed from: k */
    private static final short f26533k = m17898d(-1024);

    /* JADX INFO: renamed from: l */
    private static final short f26534l = m17898d(Short.MIN_VALUE);

    /* JADX INFO: renamed from: m */
    private static final short f26535m = m17898d(31744);

    /* JADX INFO: renamed from: n */
    private static final short f26536n = m17898d(0);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final short halfValue;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static int m17896b(short s2, short s3) {
        if (m17901h(s2)) {
            return !m17901h(s3) ? 1 : 0;
        }
        if (m17901h(s3)) {
            return -1;
        }
        return Intrinsics.m151746l((s2 & Short.MIN_VALUE) != 0 ? 32768 - (s2 & 65535) : s2 & 65535, (s3 & Short.MIN_VALUE) != 0 ? 32768 - (s3 & 65535) : s3 & 65535);
    }

    /* JADX INFO: renamed from: c */
    public static short m17897c(float f3) {
        int i3;
        int iFloatToRawIntBits = Float.floatToRawIntBits(f3);
        int i4 = iFloatToRawIntBits >>> 31;
        int i5 = (iFloatToRawIntBits >>> 23) & 255;
        int i6 = 8388607 & iFloatToRawIntBits;
        int i7 = 31;
        int i8 = 0;
        if (i5 != 255) {
            int i9 = i5 - 112;
            if (i9 >= 31) {
                i7 = 49;
            } else {
                if (i9 > 0) {
                    i8 = i6 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i3 = (((i9 << 10) | i8) + 1) | (i4 << 15);
                    } else {
                        i7 = i9;
                    }
                    return m17898d((short) i3);
                }
                if (i9 >= -10) {
                    int i10 = (8388608 | i6) >> (1 - i9);
                    if ((i10 & 4096) != 0) {
                        i10 += Segment.SIZE;
                    }
                    i8 = i10 >> 13;
                }
                i7 = 0;
            }
        } else if (i6 != 0) {
            i8 = 512;
        }
        i3 = (i4 << 15) | (i7 << 10) | i8;
        return m17898d((short) i3);
    }

    /* JADX INFO: renamed from: d */
    public static short m17898d(short s2) {
        return s2;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m17899e(short s2, Object obj) {
        return (obj instanceof Float16) && s2 == ((Float16) obj).getHalfValue();
    }

    /* JADX INFO: renamed from: g */
    public static int m17900g(short s2) {
        return s2;
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m17901h(short s2) {
        return (s2 & Short.MAX_VALUE) > 31744;
    }

    /* JADX INFO: renamed from: i */
    public static final float m17902i(short s2) {
        int i3;
        int i4;
        int i5 = Short.MIN_VALUE & s2;
        int i6 = ((65535 & s2) >>> 10) & 31;
        int i7 = s2 & 1023;
        if (i6 != 0) {
            int i8 = i7 << 13;
            if (i6 == 31) {
                if (i8 != 0) {
                    i8 |= 4194304;
                }
                i3 = i8;
                i4 = 255;
            } else {
                int i9 = i6 + InterfaceC13347c3.d.b.f99519j;
                i3 = i8;
                i4 = i9;
            }
        } else {
            if (i7 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i7 + 1056964608) - Float16Kt.f26540c;
                return i5 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    /* JADX INFO: renamed from: j */
    public static String m17903j(short s2) {
        return String.valueOf(m17902i(s2));
    }

    /* JADX INFO: renamed from: a */
    public int m17904a(short s2) {
        return m17896b(this.halfValue, s2);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Float16 float16) {
        return m17904a(float16.getHalfValue());
    }

    public boolean equals(Object obj) {
        return m17899e(this.halfValue, obj);
    }

    public int hashCode() {
        return m17900g(this.halfValue);
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final /* synthetic */ short getHalfValue() {
        return this.halfValue;
    }

    public String toString() {
        return m17903j(this.halfValue);
    }
}
