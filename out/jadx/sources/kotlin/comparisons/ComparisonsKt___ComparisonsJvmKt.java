package kotlin.comparisons;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0010\u000f\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\u0010\u0014\n\u0002\b\u0005\u001a/\u0010\u0004\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\t\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u00062\n\u0010\b\u001a\u00020\u0007\"\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a#\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u000b2\n\u0010\b\u001a\u00020\f\"\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a/\u0010\u000f\u001a\u00028\u0000\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0002\u001a\u00028\u00002\u0006\u0010\u0003\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\u000f\u0010\u0005\u001a#\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u000b2\n\u0010\b\u001a\u00020\f\"\u00020\u000bH\u0007¢\u0006\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, m150671d2 = {"", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "j", "(Ljava/lang/Comparable;Ljava/lang/Comparable;)Ljava/lang/Comparable;", "", "", "other", "i", "(I[I)I", "", "", "h", "(F[F)F", "l", CampaignEx.JSON_KEY_AD_K, "kotlin-stdlib"}, m150672k = 5, m150673mv = {1, 9, 0}, m150675xi = 49, m150676xs = "kotlin/comparisons/ComparisonsKt")
public class ComparisonsKt___ComparisonsJvmKt extends ComparisonsKt__ComparisonsKt {
    /* JADX INFO: renamed from: h */
    public static float m151398h(float f3, float... other) {
        Intrinsics.m151744j(other, "other");
        for (float f4 : other) {
            f3 = Math.max(f3, f4);
        }
        return f3;
    }

    /* JADX INFO: renamed from: i */
    public static int m151399i(int i3, int... other) {
        Intrinsics.m151744j(other, "other");
        for (int i4 : other) {
            i3 = Math.max(i3, i4);
        }
        return i3;
    }

    /* JADX INFO: renamed from: j */
    public static Comparable m151400j(Comparable a3, Comparable b3) {
        Intrinsics.m151744j(a3, "a");
        Intrinsics.m151744j(b3, "b");
        return a3.compareTo(b3) >= 0 ? a3 : b3;
    }

    /* JADX INFO: renamed from: k */
    public static float m151401k(float f3, float... other) {
        Intrinsics.m151744j(other, "other");
        for (float f4 : other) {
            f3 = Math.min(f3, f4);
        }
        return f3;
    }

    /* JADX INFO: renamed from: l */
    public static Comparable m151402l(Comparable a3, Comparable b3) {
        Intrinsics.m151744j(a3, "a");
        Intrinsics.m151744j(b3, "b");
        return a3.compareTo(b3) <= 0 ? a3 : b3;
    }
}
