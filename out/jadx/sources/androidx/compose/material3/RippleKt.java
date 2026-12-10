package androidx.compose.material3;

import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a0\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a0\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\"&\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00000\f8GX\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010\"(\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\f8GX\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010\u000e\u0012\u0004\b\u0015\u0010\u0012\u001a\u0004\b\r\u0010\u0010\"\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001b\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0019\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c"}, m150671d2 = {"", "bounded", "Landroidx/compose/ui/unit/Dp;", "radius", "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/foundation/IndicationNodeFactory;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(ZFJ)Landroidx/compose/foundation/IndicationNodeFactory;", "Landroidx/compose/foundation/Indication;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(ZFJLandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/Indication;", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "a", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "getLocalUseFallbackRippleImplementation", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "getLocalUseFallbackRippleImplementation$annotations", "()V", "LocalUseFallbackRippleImplementation", "Landroidx/compose/material3/RippleConfiguration;", "getLocalRippleConfiguration$annotations", "LocalRippleConfiguration", "Landroidx/compose/material3/RippleNodeFactory;", "c", "Landroidx/compose/material3/RippleNodeFactory;", "DefaultBoundedRipple", "DefaultUnboundedRipple", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RippleKt {

    /* JADX INFO: renamed from: a */
    private static final ProvidableCompositionLocal f19708a = CompositionLocalKt.m15174g(new Function0<Boolean>() { // from class: androidx.compose.material3.RippleKt$LocalUseFallbackRippleImplementation$1
        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    });

    /* JADX INFO: renamed from: b */
    private static final ProvidableCompositionLocal f19709b = CompositionLocalKt.m15172e(null, new Function0<RippleConfiguration>() { // from class: androidx.compose.material3.RippleKt$LocalRippleConfiguration$1
        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final RippleConfiguration invoke() {
            return new RippleConfiguration(0L, null, 3, null);
        }
    }, 1, null);

    /* JADX INFO: renamed from: c */
    private static final RippleNodeFactory f19710c;

    /* JADX INFO: renamed from: d */
    private static final RippleNodeFactory f19711d;

    static {
        C1840Dp.Companion companion = C1840Dp.INSTANCE;
        float fM23562c = companion.m23562c();
        Color.Companion companion2 = Color.INSTANCE;
        f19710c = new RippleNodeFactory(true, fM23562c, companion2.m17842f(), (DefaultConstructorMarker) null);
        f19711d = new RippleNodeFactory(false, companion.m23562c(), companion2.m17842f(), (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: a */
    public static final ProvidableCompositionLocal m12527a() {
        return f19709b;
    }

    /* JADX INFO: renamed from: b */
    public static final IndicationNodeFactory m12528b(boolean z2, float f3, long j3) {
        if (C1840Dp.m23555j(f3, C1840Dp.INSTANCE.m23562c()) && Color.m17828n(j3, Color.INSTANCE.m17842f())) {
            return z2 ? f19710c : f19711d;
        }
        return new RippleNodeFactory(z2, f3, j3, (DefaultConstructorMarker) null);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ IndicationNodeFactory m12529c(boolean z2, float f3, long j3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z2 = true;
        }
        if ((i3 & 2) != 0) {
            f3 = C1840Dp.INSTANCE.m23562c();
        }
        if ((i3 & 4) != 0) {
            j3 = Color.INSTANCE.m17842f();
        }
        return m12528b(z2, f3, j3);
    }

    /* JADX INFO: renamed from: d */
    public static final Indication m12530d(boolean z2, float f3, long j3, Composer composer, int i3, int i4) {
        boolean z3 = (i4 & 1) != 0 ? true : z2;
        if ((i4 & 2) != 0) {
            f3 = C1840Dp.INSTANCE.m23562c();
        }
        float f4 = f3;
        if ((i4 & 4) != 0) {
            j3 = Color.INSTANCE.m17842f();
        }
        long j4 = j3;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1315814667, i3, -1, "androidx.compose.material3.rippleOrFallbackImplementation (Ripple.kt:230)");
        }
        composer.mo14936q(-1280632857);
        Indication indicationM10659f = ((Boolean) composer.mo14900C(f19708a)).booleanValue() ? androidx.compose.material.ripple.RippleKt.m10659f(z3, f4, j4, composer, i3 & 1022, 0) : m12528b(z3, f4, j4);
        composer.mo14933n();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return indicationM10659f;
    }
}
