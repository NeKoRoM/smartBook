package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.p005ui.layout.AbstractC1626d;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.unit.Constraints;
import androidx.compose.p005ui.unit.DensityKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.saveable.RememberSaveableKt;
import androidx.compose.runtime.saveable.Saver;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\n"}, m150671d2 = {"", "initialFirstVisibleItemIndex", "initialFirstVisibleItemScrollOffset", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(IILandroidx/compose/runtime/Composer;II)Landroidx/compose/foundation/lazy/grid/LazyGridState;", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasureResult;", "a", "Landroidx/compose/foundation/lazy/grid/LazyGridMeasureResult;", "EmptyLazyGridLayoutInfo", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyGridStateKt {

    /* JADX INFO: renamed from: a */
    private static final LazyGridMeasureResult f8506a;

    static {
        MeasureResult measureResult = new MeasureResult() { // from class: androidx.compose.foundation.lazy.grid.LazyGridStateKt$EmptyLazyGridLayoutInfo$1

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
        };
        List listN = CollectionsKt.m151042n();
        Orientation orientation = Orientation.Vertical;
        f8506a = new LazyGridMeasureResult(null, 0, false, 0.0f, measureResult, false, CoroutineScopeKt.m158407a(EmptyCoroutineContext.f175698b), DensityKt.m23547b(1.0f, 0.0f, 2, null), 0, new Function1<Integer, List<? extends Pair<? extends Integer, ? extends Constraints>>>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridStateKt$EmptyLazyGridLayoutInfo$2
            /* JADX INFO: renamed from: b */
            public final List m6101b(int i3) {
                return CollectionsKt.m151042n();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m6101b(((Number) obj).intValue());
            }
        }, listN, 0, 0, 0, false, orientation, 0, 0);
    }

    /* JADX INFO: renamed from: b */
    public static final LazyGridState m6100b(final int i3, final int i4, Composer composer, int i5, int i6) {
        if ((i6 & 1) != 0) {
            i3 = 0;
        }
        if ((i6 & 2) != 0) {
            i4 = 0;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(29186956, i5, -1, "androidx.compose.foundation.lazy.grid.rememberLazyGridState (LazyGridState.kt:71)");
        }
        Object[] objArr = new Object[0];
        Saver saverM6091a = LazyGridState.INSTANCE.m6091a();
        boolean z2 = ((((i5 & 14) ^ 6) > 4 && composer.mo14940u(i3)) || (i5 & 6) == 4) | ((((i5 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14940u(i4)) || (i5 & 48) == 32);
        Object objMo14909L = composer.mo14909L();
        if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Function0<LazyGridState>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridStateKt$rememberLazyGridState$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final LazyGridState invoke() {
                    return new LazyGridState(i3, i4);
                }
            };
            composer.mo14902E(objMo14909L);
        }
        LazyGridState lazyGridState = (LazyGridState) RememberSaveableKt.m16555e(objArr, saverM6091a, null, (Function0) objMo14909L, composer, 0, 4);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return lazyGridState;
    }
}
