package io.ktor.http;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Comparator;
import kotlin.Metadata;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.ktor.http.HttpHeaderValueParserKt$parseAndSortContentTypeHeader$$inlined$thenBy$1 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "a", "kotlin.jvm.PlatformType", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "kotlin/comparisons/ComparisonsKt__ComparisonsKt$thenBy$1"}, m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class C24723x4c544ff8<T> implements Comparator {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Comparator f167788b;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) throws BadContentTypeFormatException {
        int iCompare = this.f167788b.compare(obj, obj2);
        if (iCompare != 0) {
            return iCompare;
        }
        ContentType.Companion companion = ContentType.INSTANCE;
        ContentType contentTypeM146874b = companion.m146874b(((HeaderValue) obj).getValue());
        int i3 = Intrinsics.m151739e(contentTypeM146874b.getContentType(), "*") ? 2 : 0;
        if (Intrinsics.m151739e(contentTypeM146874b.getContentSubtype(), "*")) {
            i3++;
        }
        Integer numValueOf = Integer.valueOf(i3);
        ContentType contentTypeM146874b2 = companion.m146874b(((HeaderValue) obj2).getValue());
        int i4 = Intrinsics.m151739e(contentTypeM146874b2.getContentType(), "*") ? 2 : 0;
        if (Intrinsics.m151739e(contentTypeM146874b2.getContentSubtype(), "*")) {
            i4++;
        }
        return ComparisonsKt.m151394d(numValueOf, Integer.valueOf(i4));
    }
}
