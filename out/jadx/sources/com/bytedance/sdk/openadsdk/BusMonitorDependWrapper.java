package com.bytedance.sdk.openadsdk;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import com.bytedance.sdk.openadsdk.rkt.InterfaceC6925Sg;
import com.bytedance.sdk.openadsdk.rkt.p186Sg.YFl;
import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public class BusMonitorDependWrapper implements InterfaceC6925Sg {

    /* JADX INFO: renamed from: Sg */
    private Handler f65201Sg;
    private InterfaceC6925Sg YFl;

    public BusMonitorDependWrapper(InterfaceC6925Sg interfaceC6925Sg) {
        this.YFl = interfaceC6925Sg;
    }

    public static Context getReflectContext() {
        try {
            Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", null);
            method.setAccessible(true);
            Object objInvoke = method.invoke(null, null);
            return (Application) objInvoke.getClass().getMethod("getApplication", null).invoke(objInvoke, null);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.rkt.InterfaceC6925Sg
    public Context getContext() {
        InterfaceC6925Sg interfaceC6925Sg = this.YFl;
        return (interfaceC6925Sg == null || interfaceC6925Sg.getContext() == null) ? getReflectContext() : this.YFl.getContext();
    }

    @Override // com.bytedance.sdk.openadsdk.rkt.InterfaceC6925Sg
    public ExecutorService getExecutorService() {
        InterfaceC6925Sg interfaceC6925Sg = this.YFl;
        return (interfaceC6925Sg == null || interfaceC6925Sg.getExecutorService() == null) ? Executors.newFixedThreadPool(2) : this.YFl.getExecutorService();
    }

    @Override // com.bytedance.sdk.openadsdk.rkt.InterfaceC6925Sg
    public Handler getHandler() {
        InterfaceC6925Sg interfaceC6925Sg = this.YFl;
        if (interfaceC6925Sg != null && interfaceC6925Sg.getHandler() != null) {
            return this.YFl.getHandler();
        }
        if (this.f65201Sg == null) {
            HandlerThread handlerThread = new HandlerThread("pag_monitor");
            handlerThread.start();
            this.f65201Sg = new Handler(handlerThread.getLooper());
        }
        return this.f65201Sg;
    }

    @Override // com.bytedance.sdk.openadsdk.rkt.InterfaceC6925Sg
    public int getOnceLogCount() {
        InterfaceC6925Sg interfaceC6925Sg = this.YFl;
        if (interfaceC6925Sg != null) {
            return interfaceC6925Sg.getOnceLogCount();
        }
        return 20;
    }

    @Override // com.bytedance.sdk.openadsdk.rkt.InterfaceC6925Sg
    public int getOnceLogInterval() {
        InterfaceC6925Sg interfaceC6925Sg = this.YFl;
        if (interfaceC6925Sg != null) {
            return interfaceC6925Sg.getOnceLogInterval();
        }
        return 1000;
    }

    @Override // com.bytedance.sdk.openadsdk.rkt.InterfaceC6925Sg
    public int getUploadIntervalTime() {
        int uploadIntervalTime;
        InterfaceC6925Sg interfaceC6925Sg = this.YFl;
        if (interfaceC6925Sg == null || (uploadIntervalTime = interfaceC6925Sg.getUploadIntervalTime()) < 1800000) {
            return 1800000;
        }
        return uploadIntervalTime;
    }

    @Override // com.bytedance.sdk.openadsdk.rkt.InterfaceC6925Sg
    public boolean isMonitorOpen() {
        InterfaceC6925Sg interfaceC6925Sg = this.YFl;
        if (interfaceC6925Sg != null) {
            return interfaceC6925Sg.isMonitorOpen();
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.rkt.InterfaceC6925Sg
    public void onMonitorUpload(List<YFl> list) {
        InterfaceC6925Sg interfaceC6925Sg = this.YFl;
        if (interfaceC6925Sg != null) {
            interfaceC6925Sg.onMonitorUpload(list);
        }
    }
}
