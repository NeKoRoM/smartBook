package com.mbridge.msdk.newreward.player.iview;

import android.view.ViewGroup;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.newreward.function.command.retention.ReportAnnotation;

/* JADX INFO: loaded from: classes5.dex */
public interface IMetaData {
    @ReportAnnotation.MethodInfo(className = "IMetaData", methodName = "report", methodParameter = "1", reportType = "3")
    void activityReport(String str);

    @ReportAnnotation.MethodInfo(className = "IMetaData", methodName = "report", methodParameter = "1", reportType = "3")
    void activityReport(String str, C16458e c16458e);

    Object getDate();

    ViewGroup getRootViewGroup();

    @ReportAnnotation.MethodInfo(isParameter = true, key = "2000131", reportType = "1")
    void onShowFail(String str, int i3);

    void setDate(Object obj);
}
