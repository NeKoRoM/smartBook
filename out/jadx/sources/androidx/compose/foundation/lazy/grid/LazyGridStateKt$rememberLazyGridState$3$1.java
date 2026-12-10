package androidx.compose.foundation.lazy.grid;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Landroidx/compose/foundation/lazy/grid/LazyGridState;"}, m150672k = 3, m150673mv = {1, 8, 0})
final class LazyGridStateKt$rememberLazyGridState$3$1 extends Lambda implements Function0<LazyGridState> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ int f8513g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ int f8514h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ LazyGridPrefetchStrategy f8515i;

    @Override // kotlin.jvm.functions.Function0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final LazyGridState invoke() {
        return new LazyGridState(this.f8513g, this.f8514h, this.f8515i);
    }
}
