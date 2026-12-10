package androidx.compose.animation.core;

import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0001\u0018\u0000 \u00172\u00020\u0001:\u0002\u0018\u0019B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u000fR \u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015¨\u0006\u001a"}, m150671d2 = {"Landroidx/compose/animation/core/ArcSpline;", "", "", "arcModes", "", "timePoints", "", "y", "<init>", "([I[F[[F)V", "", "time", "v", "", "a", "(F[F)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/animation/core/ArcSpline$Arc;", "[[Landroidx/compose/animation/core/ArcSpline$Arc;", "arcs", "", "Z", "isExtrapolate", "c", "Arc", "Companion", "animation-core_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@ExperimentalAnimationSpecApi
public final class ArcSpline {

    /* JADX INFO: renamed from: d */
    public static final int f4872d = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Arc[][] arcs;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final boolean isExtrapolate = true;

    /* JADX INFO: loaded from: classes3.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0010\u0014\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\b\u0007\u0018\u0000 82\u00020\u0001:\u00019BA\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u0017J\r\u0010\u001a\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u0017J\u0015\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u000fJ\u0015\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u000fJ\r\u0010\u001d\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\u0017J\r\u0010\u001e\u001a\u00020\u0004¢\u0006\u0004\b\u001e\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b#\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010 R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010 R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010 R\u0014\u0010\n\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010 R\u0016\u0010$\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010 R\u0016\u0010%\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010 R\u0016\u0010&\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010 R\u0014\u0010)\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010(R\u0014\u0010*\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010 R\u0014\u0010+\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010,\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010 R\u0014\u0010.\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010 R\u0014\u0010/\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010 R\u0014\u00100\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010 R\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0017\u00107\u001a\u0002018\u0006¢\u0006\f\n\u0004\b5\u00103\u001a\u0004\b-\u00106¨\u0006:"}, m150671d2 = {"Landroidx/compose/animation/core/ArcSpline$Arc;", "", "", C14170v8.a.f104004s, "", "time1", "time2", "x1", "y1", "x2", "y2", "<init>", "(IFFFFFF)V", "v", "o", "(F)F", "", "c", "(FFFF)V", "time", TtmlNode.TAG_P, "(F)V", "f", "()F", "g", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e", "j", CampaignEx.JSON_KEY_AD_K, "h", "i", "a", "F", "l", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "m", "arcDistance", "tmpSinAngle", "tmpCosAngle", "", "[F", "lut", "oneOverDeltaTime", "ellipseA", "ellipseB", C13832nb.f102296q, "ellipseCenterX", "ellipseCenterY", "arcVelocity", "", CampaignEx.JSON_KEY_AD_Q, "Z", "isVertical", "r", "()Z", "isLinear", "s", "Companion", "animation-core_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Arc {

        /* JADX INFO: renamed from: s, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: t */
        public static final int f4876t = 8;

        /* JADX INFO: renamed from: u */
        private static float[] f4877u;

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final float time1;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final float time2;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final float x1;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final float y1;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        private final float x2;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final float y2;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private float arcDistance;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private float tmpSinAngle;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        private float tmpCosAngle;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        private final float[] lut;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        private final float oneOverDeltaTime;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        private final float ellipseA;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        private final float ellipseB;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        private final float ellipseCenterX;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        private final float ellipseCenterY;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata */
        private final float arcVelocity;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        private final boolean isVertical;

        /* JADX INFO: renamed from: r, reason: from kotlin metadata */
        private final boolean isLinear;

        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Landroidx/compose/animation/core/ArcSpline$Arc$Companion;", "", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()[F", "ourPercent", "", "Epsilon", "F", "_ourPercent", "[F", "animation-core_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: b */
            public final float[] m3330b() {
                if (Arc.f4877u != null) {
                    float[] fArr = Arc.f4877u;
                    Intrinsics.m151741g(fArr);
                    return fArr;
                }
                Arc.f4877u = new float[91];
                float[] fArr2 = Arc.f4877u;
                Intrinsics.m151741g(fArr2);
                return fArr2;
            }
        }

        public Arc(int i3, float f3, float f4, float f5, float f6, float f7, float f8) {
            this.time1 = f3;
            this.time2 = f4;
            this.x1 = f5;
            this.y1 = f6;
            this.x2 = f7;
            this.y2 = f8;
            float f9 = f7 - f5;
            float f10 = f8 - f6;
            boolean z2 = true;
            boolean z3 = i3 == 1 || (i3 == 4 ? f10 > 0.0f : !(i3 != 5 || f10 >= 0.0f));
            this.isVertical = z3;
            float f11 = 1 / (f4 - f3);
            this.oneOverDeltaTime = f11;
            boolean z4 = 3 == i3;
            if (z4 || Math.abs(f9) < 0.001f || Math.abs(f10) < 0.001f) {
                float fHypot = (float) Math.hypot(f10, f9);
                this.arcDistance = fHypot;
                this.arcVelocity = fHypot * f11;
                this.ellipseCenterX = f9 / (f4 - f3);
                this.ellipseCenterY = f10 / (f4 - f3);
                this.lut = new float[101];
                this.ellipseA = Float.NaN;
                this.ellipseB = Float.NaN;
            } else {
                this.lut = new float[101];
                this.ellipseA = f9 * (z3 ? -1 : 1);
                this.ellipseB = f10 * (z3 ? 1 : -1);
                this.ellipseCenterX = z3 ? f7 : f5;
                this.ellipseCenterY = z3 ? f6 : f8;
                m3315c(f5, f6, f7, f8);
                this.arcVelocity = this.arcDistance * f11;
                z2 = z4;
            }
            this.isLinear = z2;
        }

        /* JADX INFO: renamed from: c */
        private final void m3315c(float x2, float y2, float x3, float y3) {
            float f3 = x3 - x2;
            float f4 = y2 - y3;
            int length = INSTANCE.m3330b().length;
            int i3 = 0;
            float fHypot = 0.0f;
            float f5 = 0.0f;
            float f6 = 0.0f;
            while (i3 < length) {
                Companion companion = INSTANCE;
                double radians = (float) Math.toRadians((((double) i3) * 90.0d) / ((double) (companion.m3330b().length - 1)));
                float fSin = ((float) Math.sin(radians)) * f3;
                float fCos = ((float) Math.cos(radians)) * f4;
                if (i3 > 0) {
                    fHypot += (float) Math.hypot(fSin - f5, fCos - f6);
                    companion.m3330b()[i3] = fHypot;
                }
                i3++;
                f6 = fCos;
                f5 = fSin;
            }
            this.arcDistance = fHypot;
            int length2 = INSTANCE.m3330b().length;
            for (int i4 = 0; i4 < length2; i4++) {
                float[] fArrM3330b = INSTANCE.m3330b();
                fArrM3330b[i4] = fArrM3330b[i4] / fHypot;
            }
            int length3 = this.lut.length;
            for (int i5 = 0; i5 < length3; i5++) {
                float length4 = i5 / (this.lut.length - 1);
                Companion companion2 = INSTANCE;
                int i6 = ArraysKt.m150872i(companion2.m3330b(), length4, 0, 0, 6, null);
                if (i6 >= 0) {
                    this.lut[i5] = i6 / (companion2.m3330b().length - 1);
                } else if (i6 == -1) {
                    this.lut[i5] = 0.0f;
                } else {
                    int i7 = -i6;
                    int i8 = i7 - 2;
                    this.lut[i5] = (i8 + ((length4 - companion2.m3330b()[i8]) / (companion2.m3330b()[i7 - 1] - companion2.m3330b()[i8]))) / (companion2.m3330b().length - 1);
                }
            }
        }

        /* JADX INFO: renamed from: o */
        private final float m3316o(float v2) {
            if (v2 <= 0.0f) {
                return 0.0f;
            }
            if (v2 >= 1.0f) {
                return 1.0f;
            }
            float[] fArr = this.lut;
            float length = v2 * (fArr.length - 1);
            int i3 = (int) length;
            float f3 = length - i3;
            float f4 = fArr[i3];
            return f4 + (f3 * (fArr[i3 + 1] - f4));
        }

        /* JADX INFO: renamed from: d */
        public final float m3317d() {
            float f3 = this.ellipseA * this.tmpCosAngle;
            float fHypot = this.arcVelocity / ((float) Math.hypot(f3, (-this.ellipseB) * this.tmpSinAngle));
            if (this.isVertical) {
                f3 = -f3;
            }
            return f3 * fHypot;
        }

        /* JADX INFO: renamed from: e */
        public final float m3318e() {
            float f3 = this.ellipseA * this.tmpCosAngle;
            float f4 = (-this.ellipseB) * this.tmpSinAngle;
            float fHypot = this.arcVelocity / ((float) Math.hypot(f3, f4));
            return this.isVertical ? (-f4) * fHypot : f4 * fHypot;
        }

        /* JADX INFO: renamed from: f */
        public final float m3319f() {
            return this.ellipseCenterX + (this.ellipseA * this.tmpSinAngle);
        }

        /* JADX INFO: renamed from: g */
        public final float m3320g() {
            return this.ellipseCenterY + (this.ellipseB * this.tmpCosAngle);
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final float getEllipseCenterX() {
            return this.ellipseCenterX;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final float getEllipseCenterY() {
            return this.ellipseCenterY;
        }

        /* JADX INFO: renamed from: j */
        public final float m3323j(float time) {
            float f3 = (time - this.time1) * this.oneOverDeltaTime;
            float f4 = this.x1;
            return f4 + (f3 * (this.x2 - f4));
        }

        /* JADX INFO: renamed from: k */
        public final float m3324k(float time) {
            float f3 = (time - this.time1) * this.oneOverDeltaTime;
            float f4 = this.y1;
            return f4 + (f3 * (this.y2 - f4));
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final float getTime1() {
            return this.time1;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final float getTime2() {
            return this.time2;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final boolean getIsLinear() {
            return this.isLinear;
        }

        /* JADX INFO: renamed from: p */
        public final void m3328p(float time) {
            double dM3316o = m3316o((this.isVertical ? this.time2 - time : time - this.time1) * this.oneOverDeltaTime) * 1.5707964f;
            this.tmpSinAngle = (float) Math.sin(dM3316o);
            this.tmpCosAngle = (float) Math.cos(dM3316o);
        }
    }

    public ArcSpline(int[] iArr, float[] fArr, float[][] fArr2) {
        int length = fArr.length - 1;
        Arc[][] arcArr = new Arc[length][];
        int i3 = 1;
        int i4 = 1;
        for (int i5 = 0; i5 < length; i5++) {
            int i6 = iArr[i5];
            if (i6 == 0) {
                i4 = 3;
            } else if (i6 == 1) {
                i3 = 1;
                i4 = 1;
            } else if (i6 == 2) {
                i3 = 2;
                i4 = 2;
            } else if (i6 == 3) {
                i3 = i3 == 1 ? 2 : 1;
                i4 = i3;
            } else if (i6 == 4) {
                i4 = 4;
            } else if (i6 == 5) {
                i4 = 5;
            }
            float[] fArr3 = fArr2[i5];
            int length2 = (fArr3.length / 2) + (fArr3.length % 2);
            Arc[] arcArr2 = new Arc[length2];
            for (int i7 = 0; i7 < length2; i7++) {
                int i8 = i7 * 2;
                float f3 = fArr[i5];
                int i9 = i5 + 1;
                float f4 = fArr[i9];
                float[] fArr4 = fArr2[i5];
                float f5 = fArr4[i8];
                int i10 = i8 + 1;
                float f6 = fArr4[i10];
                float[] fArr5 = fArr2[i9];
                arcArr2[i7] = new Arc(i4, f3, f4, f5, f6, fArr5[i8], fArr5[i10]);
            }
            arcArr[i5] = arcArr2;
        }
        this.arcs = arcArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0022, code lost:
    
        if (r9 > r0[r0.length - 1][0].getTime2()) goto L8;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3311a(float time, float[] v2) {
        float time1;
        int length;
        int i3 = 0;
        if (this.isExtrapolate) {
            if (time >= this.arcs[0][0].getTime1()) {
                Arc[][] arcArr = this.arcs;
            }
            Arc[][] arcArr2 = this.arcs;
            if (time > arcArr2[arcArr2.length - 1][0].getTime2()) {
                Arc[][] arcArr3 = this.arcs;
                length = arcArr3.length - 1;
                time1 = arcArr3[arcArr3.length - 1][0].getTime2();
            } else {
                time1 = this.arcs[0][0].getTime1();
                length = 0;
            }
            float f3 = time - time1;
            int i4 = 0;
            while (i3 < v2.length) {
                if (this.arcs[length][i4].getIsLinear()) {
                    v2[i3] = this.arcs[length][i4].m3323j(time1) + (this.arcs[length][i4].getEllipseCenterX() * f3);
                    v2[i3 + 1] = this.arcs[length][i4].m3324k(time1) + (this.arcs[length][i4].getEllipseCenterY() * f3);
                } else {
                    this.arcs[length][i4].m3328p(time1);
                    v2[i3] = this.arcs[length][i4].m3319f() + (this.arcs[length][i4].m3317d() * f3);
                    v2[i3 + 1] = this.arcs[length][i4].m3320g() + (this.arcs[length][i4].m3318e() * f3);
                }
                i3 += 2;
                i4++;
            }
            return;
        }
        if (time < this.arcs[0][0].getTime1()) {
            time = this.arcs[0][0].getTime1();
        }
        Arc[][] arcArr4 = this.arcs;
        if (time > arcArr4[arcArr4.length - 1][0].getTime2()) {
            Arc[][] arcArr5 = this.arcs;
            time = arcArr5[arcArr5.length - 1][0].getTime2();
        }
        int length2 = this.arcs.length;
        boolean z2 = false;
        for (int i5 = 0; i5 < length2; i5++) {
            int i6 = 0;
            int i7 = 0;
            while (i6 < v2.length) {
                if (time <= this.arcs[i5][i7].getTime2()) {
                    if (this.arcs[i5][i7].getIsLinear()) {
                        v2[i6] = this.arcs[i5][i7].m3323j(time);
                        v2[i6 + 1] = this.arcs[i5][i7].m3324k(time);
                    } else {
                        this.arcs[i5][i7].m3328p(time);
                        v2[i6] = this.arcs[i5][i7].m3319f();
                        v2[i6 + 1] = this.arcs[i5][i7].m3320g();
                    }
                    z2 = true;
                }
                i6 += 2;
                i7++;
            }
            if (z2) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m3312b(float time, float[] v2) {
        if (time < this.arcs[0][0].getTime1()) {
            time = this.arcs[0][0].getTime1();
        } else {
            Arc[][] arcArr = this.arcs;
            if (time > arcArr[arcArr.length - 1][0].getTime2()) {
                Arc[][] arcArr2 = this.arcs;
                time = arcArr2[arcArr2.length - 1][0].getTime2();
            }
        }
        int length = this.arcs.length;
        boolean z2 = false;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = 0;
            int i5 = 0;
            while (i4 < v2.length) {
                if (time <= this.arcs[i3][i5].getTime2()) {
                    if (this.arcs[i3][i5].getIsLinear()) {
                        v2[i4] = this.arcs[i3][i5].getEllipseCenterX();
                        v2[i4 + 1] = this.arcs[i3][i5].getEllipseCenterY();
                    } else {
                        this.arcs[i3][i5].m3328p(time);
                        v2[i4] = this.arcs[i3][i5].m3317d();
                        v2[i4 + 1] = this.arcs[i3][i5].m3318e();
                    }
                    z2 = true;
                }
                i4 += 2;
                i5++;
            }
            if (z2) {
                return;
            }
        }
    }
}
