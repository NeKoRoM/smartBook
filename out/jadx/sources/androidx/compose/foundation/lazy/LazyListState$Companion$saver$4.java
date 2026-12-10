package androidx.compose.foundation.lazy;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m150671d2 = {"", "", "it", "Landroidx/compose/foundation/lazy/LazyListState;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;)Landroidx/compose/foundation/lazy/LazyListState;"}, m150672k = 3, m150673mv = {1, 8, 0})
final class LazyListState$Companion$saver$4 extends Lambda implements Function1<List<? extends Integer>, LazyListState> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ LazyListPrefetchStrategy f8183g;

    @Override // kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final LazyListState invoke(List list) {
        return new LazyListState(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue(), this.f8183g);
    }
}
