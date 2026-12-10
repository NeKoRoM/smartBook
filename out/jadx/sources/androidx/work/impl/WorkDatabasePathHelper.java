package androidx.work.impl;

import android.content.Context;
import android.os.Build;
import androidx.annotation.RestrictTo;
import androidx.work.Logger;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u000bJ\u0015\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u000b¨\u0006\u0011"}, m150671d2 = {"Landroidx/work/impl/WorkDatabasePathHelper;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/content/Context;)V", "Ljava/io/File;", "c", "(Landroid/content/Context;)Ljava/io/File;", "", "e", "(Landroid/content/Context;)Ljava/util/Map;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "a", "work-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@RestrictTo
@SourceDebugExtension
public final class WorkDatabasePathHelper {

    /* JADX INFO: renamed from: a */
    public static final WorkDatabasePathHelper f48853a = new WorkDatabasePathHelper();

    private WorkDatabasePathHelper() {
    }

    /* JADX INFO: renamed from: c */
    private final File m42048c(Context context) {
        return new File(Api21Impl.f48809a.m41979a(context), "androidx.work.workdb");
    }

    /* JADX INFO: renamed from: d */
    public static final void m42049d(Context context) {
        Intrinsics.m151744j(context, "context");
        WorkDatabasePathHelper workDatabasePathHelper = f48853a;
        File fileM42051b = workDatabasePathHelper.m42051b(context);
        if (Build.VERSION.SDK_INT < 23 || !fileM42051b.exists()) {
            return;
        }
        Logger.m41904e().mo41907a(WorkDatabasePathHelperKt.f48854a, "Migrating WorkDatabase to the no-backup directory");
        for (Map.Entry entry : workDatabasePathHelper.m42052e(context).entrySet()) {
            File file = (File) entry.getKey();
            File file2 = (File) entry.getValue();
            if (file.exists()) {
                if (file2.exists()) {
                    Logger.m41904e().mo41914k(WorkDatabasePathHelperKt.f48854a, "Over-writing contents of " + file2);
                }
                Logger.m41904e().mo41907a(WorkDatabasePathHelperKt.f48854a, file.renameTo(file2) ? "Migrated " + file + "to " + file2 : "Renaming " + file + " to " + file2 + " failed");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final File m42050a(Context context) {
        Intrinsics.m151744j(context, "context");
        return Build.VERSION.SDK_INT < 23 ? m42051b(context) : m42048c(context);
    }

    /* JADX INFO: renamed from: b */
    public final File m42051b(Context context) {
        Intrinsics.m151744j(context, "context");
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        Intrinsics.m151743i(databasePath, "context.getDatabasePath(WORK_DATABASE_NAME)");
        return databasePath;
    }

    /* JADX INFO: renamed from: e */
    public final Map m42052e(Context context) {
        Intrinsics.m151744j(context, "context");
        if (Build.VERSION.SDK_INT < 23) {
            return MapsKt.m151206k();
        }
        File fileM42051b = m42051b(context);
        File fileM42050a = m42050a(context);
        String[] strArr = WorkDatabasePathHelperKt.f48855b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.m151903d(MapsKt.m151195f(strArr.length), 16));
        for (String str : strArr) {
            Pair pairM150704a = TuplesKt.m150704a(new File(fileM42051b.getPath() + str), new File(fileM42050a.getPath() + str));
            linkedHashMap.put(pairM150704a.m150681e(), pairM150704a.m150682f());
        }
        return MapsKt.m151217v(linkedHashMap, TuplesKt.m150704a(fileM42051b, fileM42050a));
    }
}
