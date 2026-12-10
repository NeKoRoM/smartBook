package app.cash.sqldelight.p011db;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00078\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u000e"}, m150671d2 = {"Lapp/cash/sqldelight/db/AfterVersion;", "", "", "a", "J", "()J", "afterVersion", "Lkotlin/Function1;", "Lapp/cash/sqldelight/db/SqlDriver;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "block", "runtime"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class AfterVersion {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long afterVersion;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Function1 block;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getAfterVersion() {
        return this.afterVersion;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Function1 getBlock() {
        return this.block;
    }
}
