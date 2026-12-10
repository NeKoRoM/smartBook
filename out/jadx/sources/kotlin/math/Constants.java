package kotlin.math;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000e\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0006R\u0014\u0010\r\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006¨\u0006\u0012"}, m150671d2 = {"Lkotlin/math/Constants;", "", "<init>", "()V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "D", "LN2", "c", "epsilon", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "taylor_2_bound", "e", "taylor_n_bound", "f", "upper_taylor_2_bound", "g", "upper_taylor_n_bound", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class Constants {

    /* JADX INFO: renamed from: a */
    public static final Constants f175989a = new Constants();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final double LN2 = Math.log(2.0d);

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final double epsilon;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final double taylor_2_bound;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final double taylor_n_bound;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public static final double upper_taylor_2_bound;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final double upper_taylor_n_bound;

    static {
        double dUlp = Math.ulp(1.0d);
        epsilon = dUlp;
        double dSqrt = Math.sqrt(dUlp);
        taylor_2_bound = dSqrt;
        double dSqrt2 = Math.sqrt(dSqrt);
        taylor_n_bound = dSqrt2;
        double d3 = 1;
        upper_taylor_2_bound = d3 / dSqrt;
        upper_taylor_n_bound = d3 / dSqrt2;
    }

    private Constants() {
    }
}
