package androidx.compose.animation.core;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\r\"\u0017\u0010\u0005\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0003\u0010\u0004\"\u0017\u0010\b\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0002\u001a\u0004\b\u0007\u0010\u0004\"\u0017\u0010\n\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\t\u0010\u0002\u001a\u0004\b\t\u0010\u0004\"\u0017\u0010\f\u001a\u00020\u00008\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0002\u001a\u0004\b\u000b\u0010\u0004¨\u0006\r"}, m150671d2 = {"Landroidx/compose/animation/core/Easing;", "a", "Landroidx/compose/animation/core/Easing;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Landroidx/compose/animation/core/Easing;", "FastOutSlowInEasing", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "f", "LinearOutSlowInEasing", "c", "FastOutLinearInEasing", "e", "LinearEasing", "animation-core_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class EasingKt {

    /* JADX INFO: renamed from: a */
    private static final Easing f4954a = new CubicBezierEasing(0.4f, 0.0f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: b */
    private static final Easing f4955b = new CubicBezierEasing(0.0f, 0.0f, 0.2f, 1.0f);

    /* JADX INFO: renamed from: c */
    private static final Easing f4956c = new CubicBezierEasing(0.4f, 0.0f, 1.0f, 1.0f);

    /* JADX INFO: renamed from: d */
    private static final Easing f4957d = new Easing() { // from class: androidx.compose.animation.core.i
        @Override // androidx.compose.animation.core.Easing
        /* JADX INFO: renamed from: a */
        public final float mo3339a(float f3) {
            return EasingKt.m3360b(f3);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final float m3360b(float f3) {
        return f3;
    }

    /* JADX INFO: renamed from: c */
    public static final Easing m3361c() {
        return f4956c;
    }

    /* JADX INFO: renamed from: d */
    public static final Easing m3362d() {
        return f4954a;
    }

    /* JADX INFO: renamed from: e */
    public static final Easing m3363e() {
        return f4957d;
    }

    /* JADX INFO: renamed from: f */
    public static final Easing m3364f() {
        return f4955b;
    }
}
