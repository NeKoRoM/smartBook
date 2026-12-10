package androidx.compose.p005ui.graphics;

import androidx.collection.FloatFloatPair;
import androidx.compose.p005ui.util.MathHelpersKt;
import com.json.C13832nb;
import com.json.C14128u3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0015\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\u001a\u001f\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0005\u001a'\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\n\u001a/\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a7\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0013\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0013\u0010\n\u001a\u001f\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0015\u0010\u0005\u001a'\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\n\u001a/\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0017\u0010\u000f\u001a9\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a/\u0010 \u001a\u00020\u001a2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b \u0010!\u001a)\u0010#\u001a\u00020\"2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b#\u0010$\u001aA\u0010'\u001a\u00020\"2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\b\b\u0002\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b'\u0010(\u001a'\u0010*\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b*\u0010+\"\u0018\u0010.\u001a\u00020\u0002*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, m150671d2 = {"Landroidx/compose/ui/graphics/PathSegment;", C14128u3.f103866i, "", "t", "i", "(Landroidx/compose/ui/graphics/PathSegment;F)F", "j", "p0y", "p1y", "g", "(FFF)F", "p0", "p1", "p2", "h", "(FFFF)F", "p3", "f", "(FFFFF)F", "e", "fraction", C13832nb.f102296q, "m", "l", "", "roots", "", "index", "o", "(FFF[FI)I", "", "horizontal", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/ui/graphics/PathSegment;Z[FI)I", "Landroidx/collection/FloatFloatPair;", "c", "(Landroidx/compose/ui/graphics/PathSegment;[FI)J", "p2y", "p3y", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(FFFF[FI)J", "r", CampaignEx.JSON_KEY_AD_Q, "(F[FI)I", TtmlNode.TAG_P, "(Landroidx/compose/ui/graphics/PathSegment;)F", "endX", "ui-graphics_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class BezierKt {

    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f26437a;

        static {
            int[] iArr = new int[PathSegment.Type.values().length];
            try {
                iArr[PathSegment.Type.Move.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PathSegment.Type.Line.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PathSegment.Type.Quadratic.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PathSegment.Type.Conic.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PathSegment.Type.Cubic.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PathSegment.Type.Close.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PathSegment.Type.Done.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f26437a = iArr;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final long m17703b(float f3, float f4, float f5, float f6, float[] fArr, int i3) {
        float f7 = (f4 - f3) * 3.0f;
        float f8 = (f5 - f4) * 3.0f;
        float f9 = (f6 - f5) * 3.0f;
        int iM17716o = m17716o(f7, f8, f9, fArr, i3);
        float f10 = (f8 - f7) * 2.0f;
        int iM17718q = iM17716o + m17718q((-f10) / (((f9 - f8) * 2.0f) - f10), fArr, i3 + iM17716o);
        float fMin = Math.min(f3, f6);
        float fMax = Math.max(f3, f6);
        for (int i4 = 0; i4 < iM17718q; i4++) {
            float fM17707f = m17707f(f3, f4, f5, f6, fArr[i4]);
            fMin = Math.min(fMin, fM17707f);
            fMax = Math.max(fMax, fM17707f);
        }
        return FloatFloatPair.m2211a(fMin, fMax);
    }

    /* JADX INFO: renamed from: c */
    public static final long m17704c(PathSegment pathSegment, float[] fArr, int i3) {
        int iM17712k = m17712k(pathSegment, true, fArr, i3);
        float fMin = Math.min(pathSegment.getPoints()[0], m17717p(pathSegment));
        float fMax = Math.max(pathSegment.getPoints()[0], m17717p(pathSegment));
        for (int i4 = 0; i4 < iM17712k; i4++) {
            float fM17710i = m17710i(pathSegment, fArr[i4]);
            fMin = Math.min(fMin, fM17710i);
            fMax = Math.max(fMax, fM17710i);
        }
        return FloatFloatPair.m2211a(fMin, fMax);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ long m17705d(PathSegment pathSegment, float[] fArr, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i3 = 0;
        }
        return m17704c(pathSegment, fArr, i3);
    }

    /* JADX INFO: renamed from: e */
    public static final float m17706e(float f3, float f4, float f5) {
        return ((((((f3 - f4) + 0.33333334f) * f5) + (f4 - (2.0f * f3))) * f5) + f3) * 3.0f * f5;
    }

    /* JADX INFO: renamed from: f */
    private static final float m17707f(float f3, float f4, float f5, float f6, float f7) {
        float f8 = (f6 + ((f4 - f5) * 3.0f)) - f3;
        return (((((f8 * f7) + (((f5 - (2.0f * f4)) + f3) * 3.0f)) * f7) + ((f4 - f3) * 3.0f)) * f7) + f3;
    }

    /* JADX INFO: renamed from: g */
    private static final float m17708g(float f3, float f4, float f5) {
        return ((f4 - f3) * f5) + f3;
    }

    /* JADX INFO: renamed from: h */
    private static final float m17709h(float f3, float f4, float f5, float f6) {
        return (((((f5 - (f4 * 2.0f)) + f3) * f6) + ((f4 - f3) * 2.0f)) * f6) + f3;
    }

    /* JADX INFO: renamed from: i */
    private static final float m17710i(PathSegment pathSegment, float f3) {
        float[] points = pathSegment.getPoints();
        switch (WhenMappings.f26437a[pathSegment.getType().ordinal()]) {
            case 1:
                return points[0];
            case 2:
                return m17708g(points[0], points[2], f3);
            case 3:
                return m17709h(points[0], points[2], points[4], f3);
            case 4:
            case 6:
            case 7:
                return Float.NaN;
            case 5:
                return m17707f(points[0], points[2], points[4], points[6], f3);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: j */
    public static final float m17711j(PathSegment pathSegment, float f3) {
        float[] points = pathSegment.getPoints();
        switch (WhenMappings.f26437a[pathSegment.getType().ordinal()]) {
            case 1:
                return points[1];
            case 2:
                return m17708g(points[1], points[3], f3);
            case 3:
                return m17709h(points[1], points[3], points[5], f3);
            case 4:
            case 6:
            case 7:
                return Float.NaN;
            case 5:
                return m17707f(points[1], points[3], points[5], points[7], f3);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: k */
    private static final int m17712k(PathSegment pathSegment, boolean z2, float[] fArr, int i3) {
        int i4 = !z2 ? 1 : 0;
        float[] points = pathSegment.getPoints();
        switch (WhenMappings.f26437a[pathSegment.getType().ordinal()]) {
            case 1:
            case 2:
            case 4:
            case 6:
            case 7:
                return 0;
            case 3:
                float f3 = 2;
                float f4 = points[i4 + 2];
                float f5 = (f4 - points[i4]) * f3;
                return m17718q((-f5) / ((f3 * (points[i4 + 4] - f4)) - f5), fArr, i3);
            case 5:
                float f6 = points[i4 + 2];
                float f7 = (f6 - points[i4]) * 3.0f;
                float f8 = points[i4 + 4];
                float f9 = (f8 - f6) * 3.0f;
                float f10 = (points[i4 + 6] - f8) * 3.0f;
                int iM17716o = m17716o(f7, f9, f10, fArr, i3);
                float f11 = (f9 - f7) * 2.0f;
                return iM17716o + m17718q((-f11) / (((f10 - f9) * 2.0f) - f11), fArr, i3 + iM17716o);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:27:0x0090  */
    /* JADX WARN: Code duplicated, block: B:62:0x0123  */
    /* JADX WARN: Code duplicated, block: B:76:0x0150  */
    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1096)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1050)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:117)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
     */
    /* JADX INFO: renamed from: l */
    public static final float m17713l(float f3, float f4, float f5, float f6) {
        double d3 = f3;
        double d4 = ((d3 - (((double) f4) * 2.0d)) + ((double) f5)) * 3.0d;
        double d5 = ((double) (f4 - f3)) * 3.0d;
        double d6 = ((double) (-f3)) + (((double) (f4 - f5)) * 3.0d) + ((double) f6);
        if (Math.abs(d6 - 0.0d) < 1.0E-7d) {
            if (Math.abs(d4 - 0.0d) < 1.0E-7d) {
                if (Math.abs(d5 - 0.0d) < 1.0E-7d) {
                    return Float.NaN;
                }
                float f7 = (float) ((-d3) / d5);
                if (f7 < 0.0f) {
                    if (f7 >= -8.34465E-7f) {
                        return 0.0f;
                    }
                } else {
                    if (f7 <= 1.0f) {
                        return f7;
                    }
                    if (f7 <= 1.0000008f) {
                        return 1.0f;
                    }
                }
                return Float.NaN;
            }
            double dSqrt = Math.sqrt((d5 * d5) - ((4.0d * d4) * d3));
            double d7 = d4 * 2.0d;
            float f8 = (float) ((dSqrt - d5) / d7);
            if (f8 < 0.0f) {
                if (f8 >= -8.34465E-7f) {
                    f8 = 0.0f;
                } else {
                    f8 = Float.NaN;
                }
            } else if (f8 > 1.0f) {
                if (f8 <= 1.0000008f) {
                    f8 = 1.0f;
                } else {
                    f8 = Float.NaN;
                }
            }
            if (!Float.isNaN(f8)) {
                return f8;
            }
            float f9 = (float) (((-d5) - dSqrt) / d7);
            if (f9 < 0.0f) {
                if (f9 >= -8.34465E-7f) {
                    return 0.0f;
                }
            } else {
                if (f9 <= 1.0f) {
                    return f9;
                }
                if (f9 <= 1.0000008f) {
                    return 1.0f;
                }
            }
            return Float.NaN;
        }
        double d8 = d4 / d6;
        double d9 = d5 / d6;
        double d10 = d3 / d6;
        double d11 = ((d9 * 3.0d) - (d8 * d8)) / 9.0d;
        double d12 = (((((2.0d * d8) * d8) * d8) - ((9.0d * d8) * d9)) + (d10 * 27.0d)) / 54.0d;
        double d13 = d11 * d11 * d11;
        double d14 = (d12 * d12) + d13;
        double d15 = d8 / 3.0d;
        if (d14 >= 0.0d) {
            if (d14 != 0.0d) {
                double dSqrt2 = Math.sqrt(d14);
                float fM23730a = (float) (((double) (MathHelpersKt.m23730a((float) ((-d12) + dSqrt2)) - MathHelpersKt.m23730a((float) (d12 + dSqrt2)))) - d15);
                if (fM23730a < 0.0f) {
                    if (fM23730a >= -8.34465E-7f) {
                        return 0.0f;
                    }
                } else {
                    if (fM23730a <= 1.0f) {
                        return fM23730a;
                    }
                    if (fM23730a <= 1.0000008f) {
                        return 1.0f;
                    }
                }
                return Float.NaN;
            }
            float f10 = -MathHelpersKt.m23730a((float) d12);
            float f11 = (float) d15;
            float f12 = (2.0f * f10) - f11;
            if (f12 < 0.0f) {
                if (f12 >= -8.34465E-7f) {
                    f12 = 0.0f;
                } else {
                    f12 = Float.NaN;
                }
            } else if (f12 > 1.0f) {
                if (f12 <= 1.0000008f) {
                    f12 = 1.0f;
                } else {
                    f12 = Float.NaN;
                }
            }
            if (!Float.isNaN(f12)) {
                return f12;
            }
            float f13 = (-f10) - f11;
            if (f13 < 0.0f) {
                if (f13 >= -8.34465E-7f) {
                    return 0.0f;
                }
            } else {
                if (f13 <= 1.0f) {
                    return f13;
                }
                if (f13 <= 1.0000008f) {
                    return 1.0f;
                }
            }
            return Float.NaN;
        }
        double dSqrt3 = Math.sqrt(-d13);
        double d16 = (-d12) / dSqrt3;
        if (d16 < -1.0d) {
            d16 = -1.0d;
        }
        if (d16 > 1.0d) {
            d16 = 1.0d;
        }
        double dAcos = Math.acos(d16);
        double dM23730a = MathHelpersKt.m23730a((float) dSqrt3) * 2.0f;
        float fCos = (float) ((Math.cos(dAcos / 3.0d) * dM23730a) - d15);
        if (fCos < 0.0f) {
            if (fCos >= -8.34465E-7f) {
                fCos = 0.0f;
            } else {
                fCos = Float.NaN;
            }
        } else if (fCos > 1.0f) {
            if (fCos <= 1.0000008f) {
                fCos = 1.0f;
            } else {
                fCos = Float.NaN;
            }
        }
        if (!Float.isNaN(fCos)) {
            return fCos;
        }
        float fCos2 = (float) ((Math.cos((6.283185307179586d + dAcos) / 3.0d) * dM23730a) - d15);
        if (fCos2 < 0.0f) {
            if (fCos2 >= -8.34465E-7f) {
                fCos2 = 0.0f;
            } else {
                fCos2 = Float.NaN;
            }
        } else if (fCos2 > 1.0f) {
            if (fCos2 <= 1.0000008f) {
                fCos2 = 1.0f;
            } else {
                fCos2 = Float.NaN;
            }
        }
        if (!Float.isNaN(fCos2)) {
            return fCos2;
        }
        float fCos3 = (float) ((dM23730a * Math.cos((dAcos + 12.566370614359172d) / 3.0d)) - d15);
        if (fCos3 < 0.0f) {
            if (fCos3 >= -8.34465E-7f) {
                return 0.0f;
            }
        } else {
            if (fCos3 <= 1.0f) {
                return fCos3;
            }
            if (fCos3 <= 1.0000008f) {
                return 1.0f;
            }
        }
        return Float.NaN;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0062  */
    /* JADX INFO: renamed from: m */
    private static final float m17714m(float f3, float f4, float f5) {
        double d3 = f3;
        double d4 = f4;
        double d5 = f5;
        double d6 = d4 * 2.0d;
        double d7 = (d3 - d6) + d5;
        if (d7 == 0.0d) {
            if (d4 == d5) {
                return Float.NaN;
            }
            float f6 = (float) ((d6 - d5) / (d6 - (d5 * 2.0d)));
            if (f6 < 0.0f) {
                if (f6 >= -8.34465E-7f) {
                    return 0.0f;
                }
            } else {
                if (f6 <= 1.0f) {
                    return f6;
                }
                if (f6 <= 1.0000008f) {
                    return 1.0f;
                }
            }
            return Float.NaN;
        }
        double d8 = -Math.sqrt((d4 * d4) - (d5 * d3));
        double d9 = (-d3) + d4;
        float f7 = (float) ((-(d8 + d9)) / d7);
        if (f7 < 0.0f) {
            if (f7 >= -8.34465E-7f) {
                f7 = 0.0f;
            } else {
                f7 = Float.NaN;
            }
        } else if (f7 > 1.0f) {
            if (f7 <= 1.0000008f) {
                f7 = 1.0f;
            } else {
                f7 = Float.NaN;
            }
        }
        if (!Float.isNaN(f7)) {
            return f7;
        }
        float f8 = (float) ((d8 - d9) / d7);
        if (f8 < 0.0f) {
            if (f8 >= -8.34465E-7f) {
                return 0.0f;
            }
        } else {
            if (f8 <= 1.0f) {
                return f8;
            }
            if (f8 <= 1.0000008f) {
                return 1.0f;
            }
        }
        return Float.NaN;
    }

    /* JADX INFO: renamed from: n */
    public static final float m17715n(PathSegment pathSegment, float f3) {
        float[] points = pathSegment.getPoints();
        switch (WhenMappings.f26437a[pathSegment.getType().ordinal()]) {
            case 1:
            case 4:
            case 6:
            case 7:
                return Float.NaN;
            case 2:
                float f4 = points[0] - f3;
                float f5 = (-f4) / ((points[2] - f3) - f4);
                if (f5 < 0.0f) {
                    return f5 >= -8.34465E-7f ? 0.0f : Float.NaN;
                }
                if (f5 > 1.0f) {
                    return f5 <= 1.0000008f ? 1.0f : Float.NaN;
                }
                return f5;
            case 3:
                return m17714m(points[0] - f3, points[2] - f3, points[4] - f3);
            case 5:
                return m17713l(points[0] - f3, points[2] - f3, points[4] - f3, points[6] - f3);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: o */
    private static final int m17716o(float f3, float f4, float f5, float[] fArr, int i3) {
        double d3 = f3;
        double d4 = f4;
        double d5 = f5;
        double d6 = d4 * 2.0d;
        double d7 = (d3 - d6) + d5;
        if (d7 == 0.0d) {
            if (d4 == d5) {
                return 0;
            }
            return m17718q((float) ((d6 - d5) / (d6 - (d5 * 2.0d))), fArr, i3);
        }
        double d8 = -Math.sqrt((d4 * d4) - (d5 * d3));
        double d9 = (-d3) + d4;
        int iM17718q = m17718q((float) ((-(d8 + d9)) / d7), fArr, i3);
        int iM17718q2 = iM17718q + m17718q((float) ((d8 - d9) / d7), fArr, i3 + iM17718q);
        if (iM17718q2 > 1) {
            float f6 = fArr[i3];
            int i4 = i3 + 1;
            float f7 = fArr[i4];
            if (f6 > f7) {
                fArr[i3] = f7;
                fArr[i4] = f6;
            } else if (f6 == f7) {
                return iM17718q2 - 1;
            }
        }
        return iM17718q2;
    }

    /* JADX INFO: renamed from: p */
    private static final float m17717p(PathSegment pathSegment) {
        float[] points = pathSegment.getPoints();
        char c3 = 4;
        switch (WhenMappings.f26437a[pathSegment.getType().ordinal()]) {
            case 1:
            case 6:
            case 7:
                c3 = 0;
                break;
            case 2:
                c3 = 2;
                break;
            case 3:
            case 4:
                break;
            case 5:
                c3 = 6;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return points[c3];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    /* JADX INFO: renamed from: q */
    public static final int m17718q(float f3, float[] fArr, int i3) {
        if (f3 < 0.0f) {
            if (f3 >= -8.34465E-7f) {
                f3 = 0.0f;
            } else {
                f3 = Float.NaN;
            }
        } else if (f3 > 1.0f) {
            if (f3 <= 1.0000008f) {
                f3 = 1.0f;
            } else {
                f3 = Float.NaN;
            }
        }
        fArr[i3] = f3;
        return !Float.isNaN(f3) ? 1 : 0;
    }
}
