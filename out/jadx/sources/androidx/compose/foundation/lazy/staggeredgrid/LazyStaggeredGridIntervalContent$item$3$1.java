package androidx.compose.foundation.lazy.staggeredgrid;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m150671d2 = {"", "it", "Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridItemSpan;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Landroidx/compose/foundation/lazy/staggeredgrid/StaggeredGridItemSpan;"}, m150672k = 3, m150673mv = {1, 8, 0})
final class LazyStaggeredGridIntervalContent$item$3$1 extends Lambda implements Function1<Integer, StaggeredGridItemSpan> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ StaggeredGridItemSpan f8911g;

    /* JADX INFO: renamed from: b */
    public final StaggeredGridItemSpan m6440b(int i3) {
        return this.f8911g;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m6440b(((Number) obj).intValue());
    }
}
