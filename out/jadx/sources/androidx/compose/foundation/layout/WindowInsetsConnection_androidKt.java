package androidx.compose.foundation.layout;

import android.os.Build;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.compose.p005ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.p005ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p005ui.platform.CompositionLocalsKt;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0006\u001a\"\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\"\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t\"\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r\"\u0014\u0010\u0010\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\r\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0011"}, m150671d2 = {"Landroidx/compose/foundation/layout/AndroidWindowInsets;", "windowInsets", "Landroidx/compose/foundation/layout/WindowInsetsSides;", "side", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/foundation/layout/AndroidWindowInsets;ILandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "", "a", "F", "PlatformFlingScrollFriction", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "D", "DecelerationRate", "c", "DecelMinusOne", "foundation-layout_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class WindowInsetsConnection_androidKt {

    /* JADX INFO: renamed from: a */
    private static final float f7794a = ViewConfiguration.getScrollFriction();

    /* JADX INFO: renamed from: b */
    private static final double f7795b;

    /* JADX INFO: renamed from: c */
    private static final double f7796c;

    static {
        double dLog = Math.log(0.78d) / Math.log(0.9d);
        f7795b = dLog;
        f7796c = dLog - 1.0d;
    }

    /* JADX INFO: renamed from: d */
    public static final NestedScrollConnection m5520d(AndroidWindowInsets androidWindowInsets, int i3, Composer composer, int i4) {
        composer.mo14936q(-1011341039);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1011341039, i4, -1, "androidx.compose.foundation.layout.rememberWindowInsetsConnection (WindowInsetsConnection.android.kt:108)");
        }
        if (Build.VERSION.SDK_INT < 30) {
            DoNothingNestedScrollConnection doNothingNestedScrollConnection = DoNothingNestedScrollConnection.f7414b;
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
            composer.mo14933n();
            return doNothingNestedScrollConnection;
        }
        SideCalculator sideCalculatorM5445a = SideCalculator.INSTANCE.m5445a(i3, (LayoutDirection) composer.mo14900C(CompositionLocalsKt.m21165k()));
        View view = (View) composer.mo14900C(AndroidCompositionLocals_androidKt.m21080k());
        Density density = (Density) composer.mo14900C(CompositionLocalsKt.m21159e());
        boolean zMo14935p = ((((i4 & 14) ^ 6) > 4 && composer.mo14935p(androidWindowInsets)) || (i4 & 6) == 4) | composer.mo14935p(view) | composer.mo14935p(sideCalculatorM5445a) | composer.mo14935p(density);
        Object objMo14909L = composer.mo14909L();
        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new WindowInsetsNestedScrollConnection(androidWindowInsets, view, sideCalculatorM5445a, density);
            composer.mo14902E(objMo14909L);
        }
        final WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection = (WindowInsetsNestedScrollConnection) objMo14909L;
        boolean zMo14911N = composer.mo14911N(windowInsetsNestedScrollConnection);
        Object objMo14909L2 = composer.mo14909L();
        if (zMo14911N || objMo14909L2 == Composer.INSTANCE.m14946a()) {
            objMo14909L2 = new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: androidx.compose.foundation.layout.WindowInsetsConnection_androidKt$rememberWindowInsetsConnection$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final DisposableEffectResult invoke(DisposableEffectScope disposableEffectScope) {
                    final WindowInsetsNestedScrollConnection windowInsetsNestedScrollConnection2 = windowInsetsNestedScrollConnection;
                    return new DisposableEffectResult() { // from class: androidx.compose.foundation.layout.WindowInsetsConnection_androidKt$rememberWindowInsetsConnection$1$1$invoke$$inlined$onDispose$1
                        @Override // androidx.compose.runtime.DisposableEffectResult
                        public void dispose() {
                            windowInsetsNestedScrollConnection2.m5573j();
                        }
                    };
                }
            };
            composer.mo14902E(objMo14909L2);
        }
        EffectsKt.m15217b(windowInsetsNestedScrollConnection, (Function1) objMo14909L2, composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return windowInsetsNestedScrollConnection;
    }
}
