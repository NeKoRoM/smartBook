package androidx.work.impl.utils;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.WeakHashMap;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R'\u0010\f\u001a\u0012\u0012\b\u0012\u00060\u0005R\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m150671d2 = {"Landroidx/work/impl/utils/WakeLocksHolder;", "", "<init>", "()V", "Ljava/util/WeakHashMap;", "Landroid/os/PowerManager$WakeLock;", "Landroid/os/PowerManager;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/WeakHashMap;", "a", "()Ljava/util/WeakHashMap;", "wakeLocks", "work-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class WakeLocksHolder {

    /* JADX INFO: renamed from: a */
    public static final WakeLocksHolder f49366a = new WakeLocksHolder();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final WeakHashMap wakeLocks = new WeakHashMap();

    private WakeLocksHolder() {
    }

    /* JADX INFO: renamed from: a */
    public final WeakHashMap m42503a() {
        return wakeLocks;
    }
}
