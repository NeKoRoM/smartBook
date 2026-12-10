package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.p005ui.layout.AbstractC1626d;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.ConstraintsKt;
import androidx.compose.p005ui.unit.DensityKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b\"\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m150671d2 = {"", "initialFirstVisibleItemIndex", "initialFirstVisibleItemScrollOffset", "Landroidx/compose/foundation/lazy/LazyListState;", "c", "(IILandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/lazy/LazyListState;", "Landroidx/compose/ui/unit/Dp;", "a", "F", "DeltaThresholdForScrollAnimation", "Landroidx/compose/foundation/lazy/LazyListMeasureResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "EmptyLazyListMeasureResult", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyListStateKt {

    /* JADX INFO: renamed from: a */
    private static final float f8206a = C1840Dp.m23553h(1);

    /* JADX INFO: renamed from: b */
    private static final LazyListMeasureResult f8207b = new LazyListMeasureResult(null, 0, false, 0.0f, new MeasureResult() { // from class: androidx.compose.foundation.lazy.LazyListStateKt$EmptyLazyListMeasureResult$1

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int width;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int height;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Map alignmentLines = MapsKt.m151206k();

        @Override // androidx.compose.p005ui.layout.MeasureResult
        public int getHeight() {
            return this.height;
        }

        @Override // androidx.compose.p005ui.layout.MeasureResult
        public int getWidth() {
            return this.width;
        }

        @Override // androidx.compose.p005ui.layout.MeasureResult
        /* JADX INFO: renamed from: n, reason: from getter */
        public Map getAlignmentLines() {
            return this.alignmentLines;
        }

        @Override // androidx.compose.p005ui.layout.MeasureResult
        /* JADX INFO: renamed from: o */
        public /* synthetic */ Function1 getRulers() {
            return AbstractC1626d.m19870a(this);
        }

        @Override // androidx.compose.p005ui.layout.MeasureResult
        /* JADX INFO: renamed from: p */
        public void mo5798p() {
        }
    }, 0.0f, false, CoroutineScopeKt.m158407a(EmptyCoroutineContext.f175698b), DensityKt.m23547b(1.0f, 0.0f, 2, null), ConstraintsKt.m23531b(0, 0, 0, 0, 15, null), CollectionsKt.m151042n(), 0, 0, 0, false, Orientation.Vertical, 0, 0, null);

    /* JADX INFO: renamed from: c */
    public static final LazyListState m5895c(final int i3, final int i4, Composer composer, int i5, int i6) {
        if ((i6 & 1) != 0) {
            i3 = 0;
        }
        if ((i6 & 2) != 0) {
            i4 = 0;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1470655220, i5, -1, "androidx.compose.foundation.lazy.rememberLazyListState (LazyListState.kt:80)");
        }
        Object[] objArr = new Object[0];
        Saver saverM5883a = LazyListState.INSTANCE.m5883a();
        boolean z2 = ((((i5 & 14) ^ 6) > 4 && composer.mo14940u(i3)) || (i5 & 6) == 4) | ((((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14940u(i4)) || (i5 & 48) == 32);
        Object objMo14909L = composer.mo14909L();
        if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Function0<LazyListState>() { // from class: androidx.compose.foundation.lazy.LazyListStateKt$rememberLazyListState$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final LazyListState invoke() {
                    return new LazyListState(i3, i4);
                }
            };
            composer.mo14902E(objMo14909L);
        }
        LazyListState lazyListState = (LazyListState) RememberSaveableKt.m16555e(objArr, saverM5883a, null, (Function0) objMo14909L, composer, 0, 4);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return lazyListState;
    }
}
