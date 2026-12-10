package kotlin.comparisons;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "a", "kotlin.jvm.PlatformType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 176)
public final class ComparisonsKt__ComparisonsKt$thenByDescending$1<T> implements Comparator {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Comparator f175666b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ Function1 f175667c;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iCompare = this.f175666b.compare(obj, obj2);
        if (iCompare != 0) {
            return iCompare;
        }
        Function1 function1 = this.f175667c;
        return ComparisonsKt.m151394d((Comparable) function1.invoke(obj2), (Comparable) function1.invoke(obj));
    }
}
