package kotlin.comparisons;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u000e\u0010\u0004\u001a\n \u0005*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0006\u001a\n \u0005*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0007\u0010\b"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "K", "a", "kotlin.jvm.PlatformType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 176)
public final class ComparisonsKt__ComparisonsKt$thenByDescending$2<T> implements Comparator {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Comparator f175668b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Comparator f175669c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ Function1 f175670d;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iCompare = this.f175668b.compare(obj, obj2);
        if (iCompare != 0) {
            return iCompare;
        }
        Comparator comparator = this.f175669c;
        Function1 function1 = this.f175670d;
        return comparator.compare(function1.invoke(obj2), function1.invoke(obj));
    }
}
