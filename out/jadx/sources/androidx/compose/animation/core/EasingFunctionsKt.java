package androidx.compose.animation.core;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\bi\"\u0017\u0010\u0005\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\b\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0007\u0010\u0004\"\u0017\u0010\u000b\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u0004\"\u0017\u0010\u000e\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\f\u0010\u0002\u001a\u0004\b\r\u0010\u0004\"\u0017\u0010\u0011\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0002\u001a\u0004\b\u0010\u0010\u0004\"\u0017\u0010\u0014\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0002\u001a\u0004\b\u0013\u0010\u0004\"\u0017\u0010\u0017\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0002\u001a\u0004\b\u0016\u0010\u0004\"\u0017\u0010\u001a\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0002\u001a\u0004\b\u0019\u0010\u0004\"\u0017\u0010\u001d\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0002\u001a\u0004\b\u001c\u0010\u0004\"\u0017\u0010 \u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0002\u001a\u0004\b\u001f\u0010\u0004\"\u0017\u0010#\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b!\u0010\u0002\u001a\u0004\b\"\u0010\u0004\"\u0017\u0010&\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b$\u0010\u0002\u001a\u0004\b%\u0010\u0004\"\u0017\u0010)\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b'\u0010\u0002\u001a\u0004\b(\u0010\u0004\"\u0017\u0010,\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b*\u0010\u0002\u001a\u0004\b+\u0010\u0004\"\u0017\u0010/\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b-\u0010\u0002\u001a\u0004\b.\u0010\u0004\"\u0017\u00102\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b0\u0010\u0002\u001a\u0004\b1\u0010\u0004\"\u0017\u00105\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b3\u0010\u0002\u001a\u0004\b4\u0010\u0004\"\u0017\u00108\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b6\u0010\u0002\u001a\u0004\b7\u0010\u0004\"\u0017\u0010;\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b9\u0010\u0002\u001a\u0004\b:\u0010\u0004\"\u0017\u0010>\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b<\u0010\u0002\u001a\u0004\b=\u0010\u0004\"\u0017\u0010A\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b?\u0010\u0002\u001a\u0004\b@\u0010\u0004\"\u0017\u0010D\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bB\u0010\u0002\u001a\u0004\bC\u0010\u0004\"\u0017\u0010G\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bE\u0010\u0002\u001a\u0004\bF\u0010\u0004\"\u0017\u0010J\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bH\u0010\u0002\u001a\u0004\bI\u0010\u0004\"\u0017\u0010M\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bK\u0010\u0002\u001a\u0004\bL\u0010\u0004\"\u0017\u0010P\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bN\u0010\u0002\u001a\u0004\bO\u0010\u0004\"\u0017\u0010S\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bQ\u0010\u0002\u001a\u0004\bR\u0010\u0004\"\u0017\u0010V\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bT\u0010\u0002\u001a\u0004\bU\u0010\u0004\"\u0017\u0010Y\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bW\u0010\u0002\u001a\u0004\bX\u0010\u0004\"\u0017\u0010\\\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bZ\u0010\u0002\u001a\u0004\b[\u0010\u0004\"\u0017\u0010_\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b]\u0010\u0002\u001a\u0004\b^\u0010\u0004\"\u0017\u0010b\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b`\u0010\u0002\u001a\u0004\ba\u0010\u0004\"\u0017\u0010e\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bc\u0010\u0002\u001a\u0004\bd\u0010\u0004\"\u0017\u0010h\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\bf\u0010\u0002\u001a\u0004\bg\u0010\u0004¨\u0006i"}, m150671d2 = {"Landroidx/compose/animation/core/Easing;", "a", "Landroidx/compose/animation/core/Easing;", "getEase", "()Landroidx/compose/animation/core/Easing;", "Ease", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getEaseOut", "EaseOut", "c", "getEaseIn", "EaseIn", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getEaseInOut", "EaseInOut", "e", "getEaseInSine", "EaseInSine", "f", "getEaseOutSine", "EaseOutSine", "g", "getEaseInOutSine", "EaseInOutSine", "h", "getEaseInCubic", "EaseInCubic", "i", "getEaseOutCubic", "EaseOutCubic", "j", "getEaseInOutCubic", "EaseInOutCubic", CampaignEx.JSON_KEY_AD_K, "getEaseInQuint", "EaseInQuint", "l", "getEaseOutQuint", "EaseOutQuint", "m", "getEaseInOutQuint", "EaseInOutQuint", C13832nb.f102296q, "getEaseInCirc", "EaseInCirc", "o", "getEaseOutCirc", "EaseOutCirc", TtmlNode.TAG_P, "getEaseInOutCirc", "EaseInOutCirc", CampaignEx.JSON_KEY_AD_Q, "getEaseInQuad", "EaseInQuad", "r", "getEaseOutQuad", "EaseOutQuad", "s", "getEaseInOutQuad", "EaseInOutQuad", "t", "getEaseInQuart", "EaseInQuart", "u", "getEaseOutQuart", "EaseOutQuart", "v", "getEaseInOutQuart", "EaseInOutQuart", "w", "getEaseInExpo", "EaseInExpo", "x", "getEaseOutExpo", "EaseOutExpo", "y", "getEaseInOutExpo", "EaseInOutExpo", "z", "getEaseInBack", "EaseInBack", "A", "getEaseOutBack", "EaseOutBack", "B", "getEaseInOutBack", "EaseInOutBack", "C", "getEaseInElastic", "EaseInElastic", "D", "getEaseOutElastic", "EaseOutElastic", "E", "getEaseInOutElastic", "EaseInOutElastic", "F", "getEaseOutBounce", "EaseOutBounce", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "getEaseInBounce", "EaseInBounce", "H", "getEaseInOutBounce", "EaseInOutBounce", "animation-core_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class EasingFunctionsKt {

    /* JADX INFO: renamed from: a */
    private static final Easing f4928a = new CubicBezierEasing(0.25f, 0.1f, 0.25f, 1.0f);

    /* JADX INFO: renamed from: b */
    private static final Easing f4929b = new CubicBezierEasing(0.0f, 0.0f, 0.58f, 1.0f);

    /* JADX INFO: renamed from: c */
    private static final Easing f4930c = new CubicBezierEasing(0.42f, 0.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: d */
    private static final Easing f4931d = new CubicBezierEasing(0.42f, 0.0f, 0.58f, 1.0f);

    /* JADX INFO: renamed from: e */
    private static final Easing f4932e = new CubicBezierEasing(0.12f, 0.0f, 0.39f, 0.0f);

    /* JADX INFO: renamed from: f */
    private static final Easing f4933f = new CubicBezierEasing(0.61f, 1.0f, 0.88f, 1.0f);

    /* JADX INFO: renamed from: g */
    private static final Easing f4934g = new CubicBezierEasing(0.37f, 0.0f, 0.63f, 1.0f);

    /* JADX INFO: renamed from: h */
    private static final Easing f4935h = new CubicBezierEasing(0.32f, 0.0f, 0.67f, 0.0f);

    /* JADX INFO: renamed from: i */
    private static final Easing f4936i = new CubicBezierEasing(0.33f, 1.0f, 0.68f, 1.0f);

    /* JADX INFO: renamed from: j */
    private static final Easing f4937j = new CubicBezierEasing(0.65f, 0.0f, 0.35f, 1.0f);

    /* JADX INFO: renamed from: k */
    private static final Easing f4938k = new CubicBezierEasing(0.64f, 0.0f, 0.78f, 0.0f);

    /* JADX INFO: renamed from: l */
    private static final Easing f4939l = new CubicBezierEasing(0.22f, 1.0f, 0.36f, 1.0f);

    /* JADX INFO: renamed from: m */
    private static final Easing f4940m = new CubicBezierEasing(0.83f, 0.0f, 0.17f, 1.0f);

    /* JADX INFO: renamed from: n */
    private static final Easing f4941n = new CubicBezierEasing(0.55f, 0.0f, 1.0f, 0.45f);

    /* JADX INFO: renamed from: o */
    private static final Easing f4942o = new CubicBezierEasing(0.0f, 0.55f, 0.45f, 1.0f);

    /* JADX INFO: renamed from: p */
    private static final Easing f4943p = new CubicBezierEasing(0.85f, 0.0f, 0.15f, 1.0f);

    /* JADX INFO: renamed from: q */
    private static final Easing f4944q = new CubicBezierEasing(0.11f, 0.0f, 0.5f, 0.0f);

    /* JADX INFO: renamed from: r */
    private static final Easing f4945r = new CubicBezierEasing(0.5f, 1.0f, 0.89f, 1.0f);

    /* JADX INFO: renamed from: s */
    private static final Easing f4946s = new CubicBezierEasing(0.45f, 0.0f, 0.55f, 1.0f);

    /* JADX INFO: renamed from: t */
    private static final Easing f4947t = new CubicBezierEasing(0.5f, 0.0f, 0.75f, 0.0f);

    /* JADX INFO: renamed from: u */
    private static final Easing f4948u = new CubicBezierEasing(0.25f, 1.0f, 0.5f, 1.0f);

    /* JADX INFO: renamed from: v */
    private static final Easing f4949v = new CubicBezierEasing(0.76f, 0.0f, 0.24f, 1.0f);

    /* JADX INFO: renamed from: w */
    private static final Easing f4950w = new CubicBezierEasing(0.7f, 0.0f, 0.84f, 0.0f);

    /* JADX INFO: renamed from: x */
    private static final Easing f4951x = new CubicBezierEasing(0.16f, 1.0f, 0.3f, 1.0f);

    /* JADX INFO: renamed from: y */
    private static final Easing f4952y = new CubicBezierEasing(0.87f, 0.0f, 0.13f, 1.0f);

    /* JADX INFO: renamed from: z */
    private static final Easing f4953z = new CubicBezierEasing(0.36f, 0.0f, 0.66f, -0.56f);

    /* JADX INFO: renamed from: A */
    private static final Easing f4920A = new CubicBezierEasing(0.34f, 1.56f, 0.64f, 1.0f);

    /* JADX INFO: renamed from: B */
    private static final Easing f4921B = new CubicBezierEasing(0.68f, -0.6f, 0.32f, 1.6f);

    /* JADX INFO: renamed from: C */
    private static final Easing f4922C = new Easing() { // from class: androidx.compose.animation.core.c
        @Override // androidx.compose.animation.core.Easing
        /* JADX INFO: renamed from: a */
        public final float mo3339a(float f3) {
            return EasingFunctionsKt.m3354h(f3);
        }
    };

    /* JADX INFO: renamed from: D */
    private static final Easing f4923D = new Easing() { // from class: androidx.compose.animation.core.d
        @Override // androidx.compose.animation.core.Easing
        /* JADX INFO: renamed from: a */
        public final float mo3339a(float f3) {
            return EasingFunctionsKt.m3358l(f3);
        }
    };

    /* JADX INFO: renamed from: E */
    private static final Easing f4924E = new Easing() { // from class: androidx.compose.animation.core.e
        @Override // androidx.compose.animation.core.Easing
        /* JADX INFO: renamed from: a */
        public final float mo3339a(float f3) {
            return EasingFunctionsKt.m3356j(f3);
        }
    };

    /* JADX INFO: renamed from: F */
    private static final Easing f4925F = new Easing() { // from class: androidx.compose.animation.core.f
        @Override // androidx.compose.animation.core.Easing
        /* JADX INFO: renamed from: a */
        public final float mo3339a(float f3) {
            return EasingFunctionsKt.m3357k(f3);
        }
    };

    /* JADX INFO: renamed from: G */
    private static final Easing f4926G = new Easing() { // from class: androidx.compose.animation.core.g
        @Override // androidx.compose.animation.core.Easing
        /* JADX INFO: renamed from: a */
        public final float mo3339a(float f3) {
            return EasingFunctionsKt.m3353g(f3);
        }
    };

    /* JADX INFO: renamed from: H */
    private static final Easing f4927H = new Easing() { // from class: androidx.compose.animation.core.h
        @Override // androidx.compose.animation.core.Easing
        /* JADX INFO: renamed from: a */
        public final float mo3339a(float f3) {
            return EasingFunctionsKt.m3355i(f3);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final float m3353g(float f3) {
        return 1 - f4925F.mo3339a(1.0f - f3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final float m3354h(float f3) {
        if (f3 == 0.0f) {
            return 0.0f;
        }
        if (f3 == 1.0f) {
            return 1.0f;
        }
        float f4 = f3 * 10.0f;
        return (float) (((double) (-((float) Math.pow(2.0f, f4 - 10.0f)))) * Math.sin(((double) (f4 - 10.75f)) * 2.0943951023931953d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final float m3355i(float f3) {
        return (((double) f3) < 0.5d ? 1 - f4925F.mo3339a(1.0f - (f3 * 2.0f)) : 1 + f4925F.mo3339a((f3 * 2.0f) - 1.0f)) / 2.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final float m3356j(float f3) {
        if (f3 == 0.0f) {
            return 0.0f;
        }
        if (f3 == 1.0f) {
            return 1.0f;
        }
        if (0.0f > f3 || f3 > 0.5f) {
            double d3 = 2.0f;
            return ((float) ((((double) ((float) Math.pow(d3, ((-20.0f) * f3) + 10.0f))) * Math.sin(((double) ((f3 * 20.0f) - 11.125f)) * 1.3962634015954636d)) / d3)) + 1.0f;
        }
        double d4 = 2.0f;
        float f4 = f3 * 20.0f;
        return (float) ((-(((double) ((float) Math.pow(d4, f4 - 10.0f))) * Math.sin(((double) (f4 - 11.125f)) * 1.3962634015954636d))) / d4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final float m3357k(float f3) {
        float f4;
        float f5;
        if (f3 < 0.36363637f) {
            return 7.5625f * f3 * f3;
        }
        if (f3 < 0.72727275f) {
            float f6 = f3 - 0.54545456f;
            f4 = 7.5625f * f6 * f6;
            f5 = 0.75f;
        } else if (f3 < 0.90909094f) {
            float f7 = f3 - 0.8181818f;
            f4 = 7.5625f * f7 * f7;
            f5 = 0.9375f;
        } else {
            float f8 = f3 - 0.95454544f;
            f4 = 7.5625f * f8 * f8;
            f5 = 0.984375f;
        }
        return f4 + f5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final float m3358l(float f3) {
        if (f3 == 0.0f) {
            return 0.0f;
        }
        if (f3 == 1.0f) {
            return 1.0f;
        }
        return (float) ((((double) ((float) Math.pow(2.0f, (-10.0f) * f3))) * Math.sin(((double) ((f3 * 10.0f) - 0.75f)) * 2.0943951023931953d)) + ((double) 1.0f));
    }
}
