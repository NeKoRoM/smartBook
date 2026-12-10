package androidx.compose.foundation.lazy.staggeredgrid;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "index", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)Ljava/lang/Object;"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class LazyStaggeredGridDslKt$items$3 extends Lambda implements Function1<Integer, Object> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ Function1 f8866g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ List f8867h;

    /* JADX INFO: renamed from: b */
    public final Object m6415b(int i3) {
        return this.f8866g.invoke(this.f8867h.get(i3));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return m6415b(((Number) obj).intValue());
    }
}
