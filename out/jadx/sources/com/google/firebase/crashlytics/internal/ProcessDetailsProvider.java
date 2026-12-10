package com.google.firebase.crashlytics.internal;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ5\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Lcom/google/firebase/crashlytics/internal/ProcessDetailsProvider;", "", "<init>", "()V", "", "f", "()Ljava/lang/String;", "Landroid/content/Context;", "context", "", "Lcom/google/firebase/crashlytics/internal/model/CrashlyticsReport$Session$Event$Application$ProcessDetails;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/content/Context;)Ljava/util/List;", "e", "(Landroid/content/Context;)Lcom/google/firebase/crashlytics/internal/model/CrashlyticsReport$Session$Event$Application$ProcessDetails;", "processName", "", "pid", "importance", "", "isDefaultProcess", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;IIZ)Lcom/google/firebase/crashlytics/internal/model/CrashlyticsReport$Session$Event$Application$ProcessDetails;", "com.google.firebase-firebase-crashlytics"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ProcessDetailsProvider {

    /* JADX INFO: renamed from: a */
    public static final ProcessDetailsProvider f89115a = new ProcessDetailsProvider();

    private ProcessDetailsProvider() {
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ CrashlyticsReport.Session.Event.Application.ProcessDetails m82712c(ProcessDetailsProvider processDetailsProvider, String str, int i3, int i4, boolean z2, int i5, Object obj) {
        if ((i5 & 2) != 0) {
            i3 = 0;
        }
        if ((i5 & 4) != 0) {
            i4 = 0;
        }
        if ((i5 & 8) != 0) {
            z2 = false;
        }
        return processDetailsProvider.m82715b(str, i3, i4, z2);
    }

    /* JADX INFO: renamed from: f */
    private final String m82713f() {
        String processName;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 < 33) {
            return (i3 < 28 || (processName = Application.getProcessName()) == null) ? "" : processName;
        }
        String strMyProcessName = Process.myProcessName();
        Intrinsics.m151743i(strMyProcessName, "{\n      Process.myProcessName()\n    }");
        return strMyProcessName;
    }

    /* JADX INFO: renamed from: a */
    public final CrashlyticsReport.Session.Event.Application.ProcessDetails m82714a(String processName, int i3, int i4) {
        Intrinsics.m151744j(processName, "processName");
        return m82712c(this, processName, i3, i4, false, 8, null);
    }

    /* JADX INFO: renamed from: b */
    public final CrashlyticsReport.Session.Event.Application.ProcessDetails m82715b(String processName, int pid, int importance, boolean isDefaultProcess) {
        Intrinsics.m151744j(processName, "processName");
        CrashlyticsReport.Session.Event.Application.ProcessDetails processDetailsMo83382a = CrashlyticsReport.Session.Event.Application.ProcessDetails.m83485a().mo83386e(processName).mo83385d(pid).mo83384c(importance).mo83383b(isDefaultProcess).mo83382a();
        Intrinsics.m151743i(processDetailsMo83382a, "builder()\n      .setProc…ltProcess)\n      .build()");
        return processDetailsMo83382a;
    }

    /* JADX INFO: renamed from: d */
    public final List m82716d(Context context) {
        Intrinsics.m151744j(context, "context");
        int i3 = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager != null ? activityManager.getRunningAppProcesses() : null;
        if (runningAppProcesses == null) {
            runningAppProcesses = CollectionsKt.m151042n();
        }
        List listR0 = CollectionsKt.m151142r0(runningAppProcesses);
        ArrayList<ActivityManager.RunningAppProcessInfo> arrayList = new ArrayList();
        for (Object obj : listR0) {
            if (((ActivityManager.RunningAppProcessInfo) obj).uid == i3) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : arrayList) {
            arrayList2.add(CrashlyticsReport.Session.Event.Application.ProcessDetails.m83485a().mo83386e(runningAppProcessInfo.processName).mo83385d(runningAppProcessInfo.pid).mo83384c(runningAppProcessInfo.importance).mo83383b(Intrinsics.m151739e(runningAppProcessInfo.processName, str)).mo83382a());
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: e */
    public final CrashlyticsReport.Session.Event.Application.ProcessDetails m82717e(Context context) {
        Object next;
        Intrinsics.m151744j(context, "context");
        int iMyPid = Process.myPid();
        Iterator it = m82716d(context).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((CrashlyticsReport.Session.Event.Application.ProcessDetails) next).mo83379c() != iMyPid);
        CrashlyticsReport.Session.Event.Application.ProcessDetails processDetails = (CrashlyticsReport.Session.Event.Application.ProcessDetails) next;
        return processDetails == null ? m82712c(this, m82713f(), iMyPid, 0, false, 12, null) : processDetails;
    }
}
