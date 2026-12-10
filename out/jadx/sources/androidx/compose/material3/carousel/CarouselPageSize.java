package androidx.compose.material3.carousel;

import androidx.compose.foundation.pager.PageSize;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001BO\u00126\u0010\t\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u0002\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0011\u001a\u00020\u000f*\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012RD\u0010\t\u001a2\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\b0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0014\u0010\n\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u000b\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R+\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00178B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0016\u0010\u001b\"\u0004\b\u0019\u0010\u001cR\u0011\u0010\u001e\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u001b¨\u0006\u001f"}, m150671d2 = {"Landroidx/compose/material3/carousel/CarouselPageSize;", "Landroidx/compose/foundation/pager/PageSize;", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "availableSpace", "itemSpacing", "Landroidx/compose/material3/carousel/KeylineList;", "keylineList", "beforeContentPadding", "afterContentPadding", "<init>", "(Lkotlin/jvm/functions/Function2;FF)V", "Landroidx/compose/ui/unit/Density;", "", "pageSpacing", "a", "(Landroidx/compose/ui/unit/Density;II)I", "Lkotlin/jvm/functions/Function2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "c", "Landroidx/compose/material3/carousel/Strategy;", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/compose/runtime/MutableState;", "()Landroidx/compose/material3/carousel/Strategy;", "(Landroidx/compose/material3/carousel/Strategy;)V", "strategyState", "strategy", "material3_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class CarouselPageSize implements PageSize {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Function2 keylineList;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final float beforeContentPadding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final float afterContentPadding;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final MutableState strategyState = SnapshotStateKt__SnapshotStateKt.m15856e(Strategy.INSTANCE.m13600a(), null, 2, null);

    public CarouselPageSize(Function2 function2, float f3, float f4) {
        this.keylineList = function2;
        this.beforeContentPadding = f3;
        this.afterContentPadding = f4;
    }

    /* JADX INFO: renamed from: c */
    private final Strategy m13525c() {
        return (Strategy) this.strategyState.getValue();
    }

    /* JADX INFO: renamed from: d */
    private final void m13526d(Strategy strategy) {
        this.strategyState.setValue(strategy);
    }

    @Override // androidx.compose.foundation.pager.PageSize
    /* JADX INFO: renamed from: a */
    public int mo6648a(Density density, int i3, int i4) {
        float f3 = i3;
        float f4 = i4;
        m13526d(new Strategy((KeylineList) this.keylineList.invoke(Float.valueOf(f3), Float.valueOf(f4)), f3, f4, this.beforeContentPadding, this.afterContentPadding));
        return m13527b().getIsValid() ? MathKt.m151831d(m13527b().m13595e()) : i3;
    }

    /* JADX INFO: renamed from: b */
    public final Strategy m13527b() {
        return m13525c();
    }
}
