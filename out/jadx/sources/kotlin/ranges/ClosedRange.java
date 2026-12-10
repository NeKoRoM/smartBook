package kotlin.ranges;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.Comparable;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\b\bf\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00028\u00008&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\b¨\u0006\f"}, m150671d2 = {"Lkotlin/ranges/ClosedRange;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "", "isEmpty", "()Z", "getStart", "()Ljava/lang/Comparable;", "start", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "endInclusive", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public interface ClosedRange<T extends Comparable<? super T>> {

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static boolean m151874a(ClosedRange closedRange) {
            return closedRange.getStart().compareTo(closedRange.mo27675d()) > 0;
        }
    }

    /* JADX INFO: renamed from: d */
    Comparable mo27675d();

    Comparable getStart();

    boolean isEmpty();
}
