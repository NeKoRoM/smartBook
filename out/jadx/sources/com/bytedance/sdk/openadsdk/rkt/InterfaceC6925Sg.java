package com.bytedance.sdk.openadsdk.rkt;

import android.content.Context;
import android.os.Handler;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.rkt.Sg */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC6925Sg {
    Context getContext();

    ExecutorService getExecutorService();

    Handler getHandler();

    int getOnceLogCount();

    int getOnceLogInterval();

    int getUploadIntervalTime();

    boolean isMonitorOpen();

    void onMonitorUpload(List<com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl> list);
}
