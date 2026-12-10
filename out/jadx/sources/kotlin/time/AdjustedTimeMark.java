package kotlin.time;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001J\u0012\u0010\u0003\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004R\u0017\u0010\t\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\r\u001a\u00020\u00028\u0006ø\u0001\u0000¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\u0004\u0082\u0002\u0004\n\u0002\b!¨\u0006\u000e"}, m150671d2 = {"Lkotlin/time/AdjustedTimeMark;", "Lkotlin/time/TimeMark;", "Lkotlin/time/Duration;", "a", "()J", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/time/TimeMark;", "getMark", "()Lkotlin/time/TimeMark;", "mark", "c", "J", "getAdjustment-UwyO8pc", "adjustment", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class AdjustedTimeMark implements TimeMark {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final TimeMark mark;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final long adjustment;

    @Override // kotlin.time.TimeMark
    /* JADX INFO: renamed from: a */
    public long mo158105a() {
        return Duration.m158124I(this.mark.mo158105a(), this.adjustment);
    }
}
