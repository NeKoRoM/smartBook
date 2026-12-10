package androidx.compose.foundation.lazy.layout;

import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Density;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a4\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\bH\u0080@¢\u0006\u0004\b\u000b\u0010\f\"\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\"\u0014\u0010\u0012\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f\"\u0014\u0010\u0014\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u000f¨\u0006\u0015"}, m150671d2 = {"Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateScrollScope;", "", "index", "", "e", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateScrollScope;I)Z", "scrollOffset", "numOfItemsForTeleport", "Landroidx/compose/ui/unit/Density;", "density", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateScrollScope;IIILandroidx/compose/ui/unit/Density;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/unit/Dp;", "a", "F", "TargetDistance", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "BoundDistance", "c", "MinimumDistance", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyAnimateScrollKt {

    /* JADX INFO: renamed from: a */
    private static final float f8542a = C1840Dp.m23553h(2500);

    /* JADX INFO: renamed from: b */
    private static final float f8543b = C1840Dp.m23553h(1500);

    /* JADX INFO: renamed from: c */
    private static final float f8544c = C1840Dp.m23553h(50);

    /* JADX INFO: renamed from: d */
    public static final Object m6128d(LazyLayoutAnimateScrollScope lazyLayoutAnimateScrollScope, int i3, int i4, int i5, Density density, Continuation continuation) {
        Object objMo5740e = lazyLayoutAnimateScrollScope.mo5740e(new LazyAnimateScrollKt$animateScrollToItem$2(i3, density, lazyLayoutAnimateScrollScope, i4, i5, null), continuation);
        return objMo5740e == IntrinsicsKt.m151432f() ? objMo5740e : Unit.f175455a;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m6129e(LazyLayoutAnimateScrollScope lazyLayoutAnimateScrollScope, int i3) {
        return i3 <= lazyLayoutAnimateScrollScope.mo5738c() && lazyLayoutAnimateScrollScope.mo5736a() <= i3;
    }
}
