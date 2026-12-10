package androidx.compose.p005ui.unit;

import com.applovin.sdk.AppLovinMediationProvider;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u000b\u001a\u001f\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0012\u001a7\u0010\u0014\u001a\u00020\u000e2\b\b\u0002\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0014\u0010\u0010\u001a\u001c\u0010\u0016\u001a\u00020\u000e*\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u000eø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001e\u0010\u0019\u001a\u00020\u0018*\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0018H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u0017\u001a\u001e\u0010\u001b\u001a\u00020\u0000*\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001e\u0010\u001e\u001a\u00020\u0000*\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001e\u0010\u001c\u001a\u001e\u0010 \u001a\u00020\u001f*\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0018H\u0007ø\u0001\u0000¢\u0006\u0004\b \u0010!\u001a*\u0010$\u001a\u00020\u000e*\u00020\u000e2\b\b\u0002\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010#\u001a\u00020\u0000H\u0007ø\u0001\u0000¢\u0006\u0004\b$\u0010%\u001a\u001f\u0010(\u001a\u00020\u00002\u0006\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\u0000H\u0002¢\u0006\u0004\b(\u0010)\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006*"}, m150671d2 = {"", "widthVal", "heightVal", "", CampaignEx.JSON_KEY_AD_K, "(II)V", "size", "", "l", "(I)Ljava/lang/Void;", "minWidth", "maxWidth", "minHeight", "maxHeight", "Landroidx/compose/ui/unit/Constraints;", "j", "(IIII)J", "e", "(I)I", C13832nb.f102296q, "a", "otherConstraints", "g", "(JJ)J", "Landroidx/compose/ui/unit/IntSize;", "f", "width", "i", "(JI)I", "height", "h", "", "m", "(JJ)Z", "horizontal", "vertical", "o", "(JII)J", AppLovinMediationProvider.MAX, "value", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(II)I", "ui-unit_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ConstraintsKt {
    /* JADX INFO: renamed from: a */
    public static final long m23530a(int i3, int i4, int i5, int i6) {
        boolean z2 = false;
        if (!(i4 >= i3)) {
            InlineClassHelperKt.m23592a("maxWidth(" + i4 + ") must be >= than minWidth(" + i3 + ')');
        }
        if (!(i6 >= i5)) {
            InlineClassHelperKt.m23592a("maxHeight(" + i6 + ") must be >= than minHeight(" + i5 + ')');
        }
        if (i3 >= 0 && i5 >= 0) {
            z2 = true;
        }
        if (!z2) {
            InlineClassHelperKt.m23592a("minWidth(" + i3 + ") and minHeight(" + i5 + ") must be >= 0");
        }
        return m23539j(i3, i4, i5, i6);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ long m23531b(int i3, int i4, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i3 = 0;
        }
        if ((i7 & 2) != 0) {
            i4 = Integer.MAX_VALUE;
        }
        if ((i7 & 4) != 0) {
            i5 = 0;
        }
        if ((i7 & 8) != 0) {
            i6 = Integer.MAX_VALUE;
        }
        return m23530a(i3, i4, i5, i6);
    }

    /* JADX INFO: renamed from: d */
    private static final int m23533d(int i3, int i4) {
        return i3 == Integer.MAX_VALUE ? i3 : RangesKt.m151903d(i3 + i4, 0);
    }

    /* JADX INFO: renamed from: e */
    private static final int m23534e(int i3) {
        if (i3 < 8191) {
            return 13;
        }
        if (i3 < 32767) {
            return 15;
        }
        if (i3 < 65535) {
            return 16;
        }
        return i3 < 262143 ? 18 : 255;
    }

    /* JADX INFO: renamed from: f */
    public static final long m23535f(long j3, long j4) {
        return IntSizeKt.m23642a(RangesKt.m151912m(IntSize.m23637g(j4), Constraints.m23520n(j3), Constraints.m23518l(j3)), RangesKt.m151912m(IntSize.m23636f(j4), Constraints.m23519m(j3), Constraints.m23517k(j3)));
    }

    /* JADX INFO: renamed from: g */
    public static final long m23536g(long j3, long j4) {
        return m23530a(RangesKt.m151912m(Constraints.m23520n(j4), Constraints.m23520n(j3), Constraints.m23518l(j3)), RangesKt.m151912m(Constraints.m23518l(j4), Constraints.m23520n(j3), Constraints.m23518l(j3)), RangesKt.m151912m(Constraints.m23519m(j4), Constraints.m23519m(j3), Constraints.m23517k(j3)), RangesKt.m151912m(Constraints.m23517k(j4), Constraints.m23519m(j3), Constraints.m23517k(j3)));
    }

    /* JADX INFO: renamed from: h */
    public static final int m23537h(long j3, int i3) {
        return RangesKt.m151912m(i3, Constraints.m23519m(j3), Constraints.m23517k(j3));
    }

    /* JADX INFO: renamed from: i */
    public static final int m23538i(long j3, int i3) {
        return RangesKt.m151912m(i3, Constraints.m23520n(j3), Constraints.m23518l(j3));
    }

    /* JADX INFO: renamed from: j */
    public static final long m23539j(int i3, int i4, int i5, int i6) {
        int i7 = i6 == Integer.MAX_VALUE ? i5 : i6;
        int iM23534e = m23534e(i7);
        int i8 = i4 == Integer.MAX_VALUE ? i3 : i4;
        int iM23534e2 = m23534e(i8);
        if (iM23534e + iM23534e2 > 31) {
            m23540k(i8, i7);
        }
        int i9 = i4 + 1;
        int i10 = i9 & (~(i9 >> 31));
        int i11 = i6 + 1;
        int i12 = i11 & (~(i11 >> 31));
        int i13 = 0;
        if (iM23534e2 != 13) {
            if (iM23534e2 == 18) {
                i13 = 3;
            } else if (iM23534e2 == 15) {
                i13 = 1;
            } else if (iM23534e2 == 16) {
                i13 = 2;
            }
        }
        int i14 = ((i13 & 1) << 1) + (((i13 & 2) >> 1) * 3);
        return Constraints.m23508b((((long) i10) << 33) | ((long) i13) | (((long) i3) << 2) | (((long) i5) << (i14 + 15)) | (((long) i12) << (i14 + 46)));
    }

    /* JADX INFO: renamed from: k */
    private static final void m23540k(int i3, int i4) {
        throw new IllegalArgumentException("Can't represent a width of " + i3 + " and height of " + i4 + " in Constraints");
    }

    /* JADX INFO: renamed from: l */
    private static final Void m23541l(int i3) {
        throw new IllegalArgumentException("Can't represent a size of " + i3 + " in Constraints");
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m23542m(long j3, long j4) {
        int iM23520n = Constraints.m23520n(j3);
        int iM23518l = Constraints.m23518l(j3);
        int iM23637g = IntSize.m23637g(j4);
        if (iM23520n <= iM23637g && iM23637g <= iM23518l) {
            int iM23519m = Constraints.m23519m(j3);
            int iM23517k = Constraints.m23517k(j3);
            int iM23636f = IntSize.m23636f(j4);
            if (iM23519m <= iM23636f && iM23636f <= iM23517k) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final int m23543n(int i3) {
        if (i3 < 8191) {
            return 262142;
        }
        if (i3 < 32767) {
            return 65534;
        }
        if (i3 < 65535) {
            return 32766;
        }
        if (i3 < 262143) {
            return 8190;
        }
        m23541l(i3);
        throw new KotlinNothingValueException();
    }

    /* JADX INFO: renamed from: o */
    public static final long m23544o(long j3, int i3, int i4) {
        return m23530a(RangesKt.m151903d(Constraints.m23520n(j3) + i3, 0), m23533d(Constraints.m23518l(j3), i3), RangesKt.m151903d(Constraints.m23519m(j3) + i4, 0), m23533d(Constraints.m23517k(j3), i4));
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ long m23545p(long j3, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i3 = 0;
        }
        if ((i5 & 2) != 0) {
            i4 = 0;
        }
        return m23544o(j3, i3, i4);
    }
}
