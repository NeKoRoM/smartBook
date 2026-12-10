package androidx.compose.foundation.gestures;

import android.content.Context;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.CubicBezierEasing;
import androidx.compose.p005ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.CompositionLocalAccessorScope;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\"&\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008GX\u0087\u0004¢\u0006\u0012\n\u0004\b\u0002\u0010\u0003\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0002\u0010\u0004\" \u0010\f\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b\b\u0010\t\u0012\u0004\b\u000b\u0010\u0006\u001a\u0004\b\b\u0010\n¨\u0006\r"}, m150671d2 = {"Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "a", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "getLocalBringIntoViewSpec$annotations", "()V", "LocalBringIntoViewSpec", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "()Landroidx/compose/foundation/gestures/BringIntoViewSpec;", "getPivotBringIntoViewSpec$annotations", "PivotBringIntoViewSpec", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class BringIntoViewSpec_androidKt {

    /* JADX INFO: renamed from: a */
    private static final ProvidableCompositionLocal f6337a = CompositionLocalKt.m15173f(new Function1<CompositionLocalAccessorScope, BringIntoViewSpec>() { // from class: androidx.compose.foundation.gestures.BringIntoViewSpec_androidKt$LocalBringIntoViewSpec$1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final BringIntoViewSpec invoke(CompositionLocalAccessorScope compositionLocalAccessorScope) {
            return !((Context) compositionLocalAccessorScope.mo15166b(AndroidCompositionLocals_androidKt.m21076g())).getPackageManager().hasSystemFeature("android.software.leanback") ? BringIntoViewSpec.INSTANCE.m4509b() : BringIntoViewSpec_androidKt.m4512b();
        }
    });

    /* JADX INFO: renamed from: b */
    private static final BringIntoViewSpec f6338b = new BringIntoViewSpec() { // from class: androidx.compose.foundation.gestures.BringIntoViewSpec_androidKt$PivotBringIntoViewSpec$1

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final float childFraction;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final float parentFraction = 0.3f;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final AnimationSpec scrollAnimationSpec = AnimationSpecKt.m3258n(125, 0, new CubicBezierEasing(0.25f, 0.1f, 0.25f, 1.0f), 2, null);

        @Override // androidx.compose.foundation.gestures.BringIntoViewSpec
        /* JADX INFO: renamed from: a, reason: from getter */
        public AnimationSpec getScrollAnimationSpec() {
            return this.scrollAnimationSpec;
        }

        @Override // androidx.compose.foundation.gestures.BringIntoViewSpec
        /* JADX INFO: renamed from: b */
        public float mo4507b(float offset, float size, float containerSize) {
            float fAbs = Math.abs((size + offset) - offset);
            boolean z2 = fAbs <= containerSize;
            float f3 = (this.parentFraction * containerSize) - (this.childFraction * fAbs);
            float f4 = containerSize - f3;
            if (z2 && f4 < fAbs) {
                f3 = containerSize - fAbs;
            }
            return offset - f3;
        }
    };

    /* JADX INFO: renamed from: a */
    public static final ProvidableCompositionLocal m4511a() {
        return f6337a;
    }

    /* JADX INFO: renamed from: b */
    public static final BringIntoViewSpec m4512b() {
        return f6338b;
    }
}
