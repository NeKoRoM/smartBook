package androidx.compose.p005ui.graphics;

import androidx.compose.p005ui.graphics.colorspace.ColorSpace;
import androidx.compose.p005ui.graphics.colorspace.ColorSpaceKt;
import androidx.compose.p005ui.graphics.colorspace.ColorSpaces;
import androidx.compose.runtime.Immutable;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.ULong;
import kotlin.UnsignedKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087@\u0018\u0000 ,2\u00020\u0001:\u0001-B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\b\u0010\tJ=\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\nH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0007\u001a\u00020\u00068FX\u0087\u0004¢\u0006\f\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 R\u001a\u0010\f\u001a\u00020\n8FX\u0087\u0004¢\u0006\f\u0012\u0004\b%\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\r\u001a\u00020\n8FX\u0087\u0004¢\u0006\f\u0012\u0004\b'\u0010\"\u001a\u0004\b&\u0010$R\u001a\u0010\u000e\u001a\u00020\n8FX\u0087\u0004¢\u0006\f\u0012\u0004\b)\u0010\"\u001a\u0004\b(\u0010$R\u001a\u0010\u000b\u001a\u00020\n8FX\u0087\u0004¢\u0006\f\u0012\u0004\b+\u0010\"\u001a\u0004\b*\u0010$\u0088\u0001\u0003\u0092\u0001\u00020\u0002\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006."}, m150671d2 = {"Landroidx/compose/ui/graphics/Color;", "", "Lkotlin/ULong;", "value", "i", "(J)J", "Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "colorSpace", "j", "(JLandroidx/compose/ui/graphics/colorspace/ColorSpace;)J", "", "alpha", "red", "green", "blue", CampaignEx.JSON_KEY_AD_K, "(JFFFF)J", "", "u", "(J)Ljava/lang/String;", "", "t", "(J)I", "other", "", "m", "(JLjava/lang/Object;)Z", "a", "J", "getValue-s-VKNKU", "()J", CampaignEx.JSON_KEY_AD_Q, "(J)Landroidx/compose/ui/graphics/colorspace/ColorSpace;", "getColorSpace$annotations", "()V", "s", "(J)F", "getRed$annotations", "r", "getGreen$annotations", TtmlNode.TAG_P, "getBlue$annotations", "o", "getAlpha$annotations", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Immutable
@JvmInline
@SourceDebugExtension
public final class Color {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final long f26494c = ColorKt.m17850d(4278190080L);

    /* JADX INFO: renamed from: d */
    private static final long f26495d = ColorKt.m17850d(4282664004L);

    /* JADX INFO: renamed from: e */
    private static final long f26496e = ColorKt.m17850d(4287137928L);

    /* JADX INFO: renamed from: f */
    private static final long f26497f = ColorKt.m17850d(4291611852L);

    /* JADX INFO: renamed from: g */
    private static final long f26498g = ColorKt.m17850d(4294967295L);

    /* JADX INFO: renamed from: h */
    private static final long f26499h = ColorKt.m17850d(4294901760L);

    /* JADX INFO: renamed from: i */
    private static final long f26500i = ColorKt.m17850d(4278255360L);

    /* JADX INFO: renamed from: j */
    private static final long f26501j = ColorKt.m17850d(4278190335L);

    /* JADX INFO: renamed from: k */
    private static final long f26502k = ColorKt.m17850d(4294967040L);

    /* JADX INFO: renamed from: l */
    private static final long f26503l = ColorKt.m17850d(4278255615L);

    /* JADX INFO: renamed from: m */
    private static final long f26504m = ColorKt.m17850d(4294902015L);

    /* JADX INFO: renamed from: n */
    private static final long f26505n = ColorKt.m17848b(0);

    /* JADX INFO: renamed from: o */
    private static final long f26506o = ColorKt.m17847a(0.0f, 0.0f, 0.0f, 0.0f, ColorSpaces.f26761a.m18312y());

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long value;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R&\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR&\u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\n\u0010\u0006\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\u000b\u0010\bR&\u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\r\u0010\u0006\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u000e\u0010\bR&\u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0010\u0010\u0006\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0011\u0010\bR&\u0010\u0013\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0013\u0010\u0006\u0012\u0004\b\u0015\u0010\u0003\u001a\u0004\b\u0014\u0010\bR&\u0010\u0016\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0016\u0010\u0006\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0017\u0010\bR&\u0010\u0019\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0019\u0010\u0006\u0012\u0004\b\u001b\u0010\u0003\u001a\u0004\b\u001a\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001c"}, m150671d2 = {"Landroidx/compose/ui/graphics/Color$Companion;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "Black", "J", "a", "()J", "getBlack-0d7_KjU$annotations", "LightGray", "c", "getLightGray-0d7_KjU$annotations", "White", "g", "getWhite-0d7_KjU$annotations", "Red", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getRed-0d7_KjU$annotations", "Blue", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getBlue-0d7_KjU$annotations", "Transparent", "e", "getTransparent-0d7_KjU$annotations", "Unspecified", "f", "getUnspecified-0d7_KjU$annotations", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final long m17837a() {
            return Color.f26494c;
        }

        /* JADX INFO: renamed from: b */
        public final long m17838b() {
            return Color.f26501j;
        }

        /* JADX INFO: renamed from: c */
        public final long m17839c() {
            return Color.f26497f;
        }

        /* JADX INFO: renamed from: d */
        public final long m17840d() {
            return Color.f26499h;
        }

        /* JADX INFO: renamed from: e */
        public final long m17841e() {
            return Color.f26505n;
        }

        /* JADX INFO: renamed from: f */
        public final long m17842f() {
            return Color.f26506o;
        }

        /* JADX INFO: renamed from: g */
        public final long m17843g() {
            return Color.f26498g;
        }
    }

    private /* synthetic */ Color(long j3) {
        this.value = j3;
    }

    /* JADX INFO: renamed from: h */
    public static final /* synthetic */ Color m17822h(long j3) {
        return new Color(j3);
    }

    /* JADX INFO: renamed from: i */
    public static long m17823i(long j3) {
        return j3;
    }

    /* JADX INFO: renamed from: j */
    public static final long m17824j(long j3, ColorSpace colorSpace) {
        return ColorSpaceKt.m18278i(m17831q(j3), colorSpace, 0, 2, null).mo18313a(j3);
    }

    /* JADX INFO: renamed from: k */
    public static final long m17825k(long j3, float f3, float f4, float f5, float f6) {
        return ColorKt.m17847a(f4, f5, f6, f3, m17831q(j3));
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ long m17826l(long j3, float f3, float f4, float f5, float f6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f3 = m17829o(j3);
        }
        float f7 = f3;
        if ((i3 & 2) != 0) {
            f4 = m17833s(j3);
        }
        float f8 = f4;
        if ((i3 & 4) != 0) {
            f5 = m17832r(j3);
        }
        float f9 = f5;
        if ((i3 & 8) != 0) {
            f6 = m17830p(j3);
        }
        return m17825k(j3, f7, f8, f9, f6);
    }

    /* JADX INFO: renamed from: m */
    public static boolean m17827m(long j3, Object obj) {
        return (obj instanceof Color) && j3 == ((Color) obj).getValue();
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m17828n(long j3, long j4) {
        return ULong.m150754d(j3, j4);
    }

    /* JADX INFO: renamed from: o */
    public static final float m17829o(long j3) {
        float fM150800c;
        float f3;
        if (ULong.m150752b(63 & j3) == 0) {
            fM150800c = (float) UnsignedKt.m150800c(ULong.m150752b(ULong.m150752b(j3 >>> 56) & 255));
            f3 = 255.0f;
        } else {
            fM150800c = (float) UnsignedKt.m150800c(ULong.m150752b(ULong.m150752b(j3 >>> 6) & 1023));
            f3 = 1023.0f;
        }
        return fM150800c / f3;
    }

    /* JADX INFO: renamed from: p */
    public static final float m17830p(long j3) {
        int i3;
        int i4;
        if (ULong.m150752b(63 & j3) == 0) {
            return ((float) UnsignedKt.m150800c(ULong.m150752b(ULong.m150752b(j3 >>> 32) & 255))) / 255.0f;
        }
        short sM150752b = (short) ULong.m150752b(ULong.m150752b(j3 >>> 16) & WebSocketProtocol.PAYLOAD_SHORT_MAX);
        int i5 = Short.MIN_VALUE & sM150752b;
        int i6 = ((65535 & sM150752b) >>> 10) & 31;
        int i7 = sM150752b & 1023;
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

    /* JADX INFO: renamed from: q */
    public static final ColorSpace m17831q(long j3) {
        ColorSpaces colorSpaces = ColorSpaces.f26761a;
        return colorSpaces.m18299l()[(int) ULong.m150752b(j3 & 63)];
    }

    /* JADX INFO: renamed from: r */
    public static final float m17832r(long j3) {
        int i3;
        int i4;
        if (ULong.m150752b(63 & j3) == 0) {
            return ((float) UnsignedKt.m150800c(ULong.m150752b(ULong.m150752b(j3 >>> 40) & 255))) / 255.0f;
        }
        short sM150752b = (short) ULong.m150752b(ULong.m150752b(j3 >>> 32) & WebSocketProtocol.PAYLOAD_SHORT_MAX);
        int i5 = Short.MIN_VALUE & sM150752b;
        int i6 = ((65535 & sM150752b) >>> 10) & 31;
        int i7 = sM150752b & 1023;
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

    /* JADX INFO: renamed from: s */
    public static final float m17833s(long j3) {
        int i3;
        int i4;
        if (ULong.m150752b(63 & j3) == 0) {
            return ((float) UnsignedKt.m150800c(ULong.m150752b(ULong.m150752b(j3 >>> 48) & 255))) / 255.0f;
        }
        short sM150752b = (short) ULong.m150752b(ULong.m150752b(j3 >>> 48) & WebSocketProtocol.PAYLOAD_SHORT_MAX);
        int i5 = Short.MIN_VALUE & sM150752b;
        int i6 = ((65535 & sM150752b) >>> 10) & 31;
        int i7 = sM150752b & 1023;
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

    /* JADX INFO: renamed from: t */
    public static int m17834t(long j3) {
        return ULong.m150755e(j3);
    }

    /* JADX INFO: renamed from: u */
    public static String m17835u(long j3) {
        return "Color(" + m17833s(j3) + ", " + m17832r(j3) + ", " + m17830p(j3) + ", " + m17829o(j3) + ", " + m17831q(j3).getName() + ')';
    }

    public boolean equals(Object obj) {
        return m17827m(this.value, obj);
    }

    public int hashCode() {
        return m17834t(this.value);
    }

    public String toString() {
        return m17835u(this.value);
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final /* synthetic */ long getValue() {
        return this.value;
    }
}
