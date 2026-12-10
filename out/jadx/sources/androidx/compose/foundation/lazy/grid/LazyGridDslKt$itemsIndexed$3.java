package androidx.compose.foundation.lazy.grid;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/foundation/lazy/grid/LazyGridItemSpanScope;", "", "it", "Landroidx/compose/foundation/lazy/grid/GridItemSpan;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/foundation/lazy/grid/LazyGridItemSpanScope;I)J"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class LazyGridDslKt$itemsIndexed$3 extends Lambda implements Function2<LazyGridItemSpanScope, Integer, GridItemSpan> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function3 f8287g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ List f8288h;

    /* JADX INFO: renamed from: b */
    public final long m5943b(LazyGridItemSpanScope lazyGridItemSpanScope, int i3) {
        return ((GridItemSpan) this.f8287g.invoke(lazyGridItemSpanScope, Integer.valueOf(i3), this.f8288h.get(i3))).getPackedValue();
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return GridItemSpan.m5911a(m5943b((LazyGridItemSpanScope) obj, ((Number) obj2).intValue()));
    }
}
