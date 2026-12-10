package com.apm.insight;

import android.app.Application;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.apm.insight.p021a.InterfaceC3900b;
import com.apm.insight.p021a.InterfaceC3901c;
import com.apm.insight.p033k.InterfaceC3960h;
import com.apm.insight.p034l.C3966a;
import com.apm.insight.p034l.C3982q;
import com.apm.insight.runtime.C4025o;
import com.apm.insight.runtime.ConfigManager;
import com.apm.insight.runtime.InterfaceC4020j;
import com.json.C14107tj;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
public final class Npth {
    private static boolean sInit;

    public static void addAttachLongUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            C3944i.m44746b().m44419b(attachUserData, crashType);
        }
    }

    public static void addAttachUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            C3944i.m44746b().m44413a(attachUserData, crashType);
        }
    }

    public static void addTags(Map<? extends String, ? extends String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        C3944i.m44746b().m44416a(map);
    }

    public static void checkInnerNpth(boolean z2) {
        C4025o.m45393c(z2);
    }

    public static void dumpHprof(String str) {
        C4025o.m45392c(str);
    }

    public static void enableALogCollector(String str, InterfaceC3900b interfaceC3900b, InterfaceC3901c interfaceC3901c) {
        C4025o.m45378a(str, interfaceC3900b, interfaceC3901c);
    }

    public static void enableAnrInfo(boolean z2) {
        C4025o.m45388b(z2);
    }

    public static void enableLoopMonitor(boolean z2) {
        C4025o.m45383a(z2);
    }

    public static void enableNativeDump(boolean z2) {
        C4025o.m45395d(z2);
    }

    public static void enableThreadsBoost() {
        C3944i.m44738a(1);
    }

    public static ConfigManager getConfigManager() {
        return C3944i.m44758i();
    }

    public static boolean hasCrash() {
        return C4025o.m45407k();
    }

    public static boolean hasCrashWhenJavaCrash() {
        return C4025o.m45408l();
    }

    public static boolean hasCrashWhenNativeCrash() {
        return C4025o.m45409m();
    }

    public static synchronized void init(@NonNull Application application, @NonNull Context context, @NonNull ICommonParams iCommonParams, boolean z2, boolean z3, boolean z4, boolean z5, long j3) {
        if (sInit) {
            return;
        }
        sInit = true;
        C4025o.m45369a(application, context, true, true, true, true, j3);
        C3944i.m44742a(application, context, iCommonParams);
        Map<String, Object> mapM45317a = C3944i.m44736a().m45317a();
        MonitorCrash monitorCrashInit = MonitorCrash.init(context, String.valueOf(C3982q.m45049a(mapM45317a.get(C14107tj.SESSION_HISTORY_KEY_AD_ID), 4444)), C3982q.m45049a(mapM45317a.get("update_version_code"), 0), String.valueOf(mapM45317a.get("app_version")));
        if (monitorCrashInit != null) {
            monitorCrashInit.config().setDeviceId(C3944i.m44736a().m45320d()).setChannel(String.valueOf(mapM45317a.get("channel")));
        }
    }

    public static synchronized void init(@NonNull Context context, @NonNull ICommonParams iCommonParams) {
        init(context, iCommonParams, true, false, false);
    }

    public static synchronized void init(@NonNull Context context, @NonNull ICommonParams iCommonParams, boolean z2, boolean z3, boolean z4) {
        init(context, iCommonParams, z2, z2, z3, z4);
    }

    public static synchronized void init(@NonNull Context context, @NonNull ICommonParams iCommonParams, boolean z2, boolean z3, boolean z4, boolean z5) {
        init(context, iCommonParams, z2, z3, z4, z5, 0L);
    }

    public static synchronized void init(@NonNull Context context, @NonNull ICommonParams iCommonParams, boolean z2, boolean z3, boolean z4, boolean z5, long j3) {
        Application applicationM44757h;
        Context baseContext = context;
        synchronized (Npth.class) {
            try {
                if (C3944i.m44757h() != null) {
                    applicationM44757h = C3944i.m44757h();
                } else if (baseContext instanceof Application) {
                    applicationM44757h = (Application) baseContext;
                    if (applicationM44757h.getBaseContext() == null) {
                        throw new IllegalArgumentException("The Application passed in when init has not been attached, please pass a attachBaseContext as param and call Npth.setApplication(Application) before init.");
                    }
                } else {
                    try {
                        applicationM44757h = (Application) context.getApplicationContext();
                        if (applicationM44757h == null) {
                            throw new IllegalArgumentException("Can not get the Application instance since a baseContext was passed in when init, please call Npth.setApplication(Application) before init.");
                        }
                        if (applicationM44757h.getBaseContext() != null) {
                            baseContext = applicationM44757h.getBaseContext();
                        }
                    } catch (Throwable unused) {
                        throw new IllegalArgumentException("Can not get the Application instance since a baseContext was passed in when init, please call Npth.setApplication(Application) before init.");
                    }
                }
                init(applicationM44757h, baseContext, iCommonParams, z2, z3, z4, z5, j3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized void initMiniApp(@NonNull Context context, @NonNull ICommonParams iCommonParams) {
        C3944i.m44745a(true);
        init(context, iCommonParams, true, false, true, true);
    }

    public static synchronized void initMiniApp(@NonNull Context context, @NonNull ICommonParams iCommonParams, int i3, String str) {
        C3944i.m44745a(true);
        C3944i.m44747b(i3, str);
        init(context, iCommonParams, true, true, true, true);
    }

    public static boolean isANREnable() {
        return C4025o.m45394c();
    }

    public static boolean isInit() {
        return sInit;
    }

    public static boolean isJavaCrashEnable() {
        return C4025o.m45389b();
    }

    public static boolean isNativeCrashEnable() {
        return C4025o.m45396d();
    }

    public static boolean isRunning() {
        return C4025o.m45405i();
    }

    public static boolean isStopUpload() {
        return C4025o.m45410n();
    }

    public static void openANRMonitor() {
        C4025o.m45401g();
    }

    public static void openJavaCrashMonitor() {
        C4025o.m45399f();
    }

    public static boolean openNativeCrashMonitor() {
        return C4025o.m45404h();
    }

    public static void registerCrashCallback(ICrashCallback iCrashCallback, CrashType crashType) {
        C4025o.m45371a(iCrashCallback, crashType);
    }

    public static void registerOOMCallback(IOOMCallback iOOMCallback) {
        C4025o.m45372a(iOOMCallback);
    }

    public static void registerSdk(int i3, String str) {
        C3944i.m44739a(i3, str);
    }

    public static void removeAttachLongUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            C3944i.m44746b().m44420b(crashType, attachUserData);
        }
    }

    public static void removeAttachUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            C3944i.m44746b().m44414a(crashType, attachUserData);
        }
    }

    public static void reportDartError(String str) {
        C4025o.m45377a(str);
    }

    public static void reportDartError(String str, @Nullable Map<? extends String, ? extends String> map, @Nullable Map<String, String> map2, @Nullable InterfaceC3934g interfaceC3934g) {
        C4025o.m45380a(str, map, map2, interfaceC3934g);
    }

    public static void reportDartError(String str, @Nullable Map<? extends String, ? extends String> map, @Nullable Map<String, String> map2, @Nullable Map<String, String> map3, @Nullable InterfaceC3934g interfaceC3934g) {
        C4025o.m45381a(str, map, map2, map3, interfaceC3934g);
    }

    @Deprecated
    public static void reportError(String str) {
        C4025o.m45387b(str);
    }

    @Deprecated
    public static void reportError(@NonNull Throwable th) {
        C4025o.m45382a(th);
    }

    public static void setAlogFlushAddr(long j3) {
        C4025o.m45368a(j3);
    }

    public static void setAlogFlushV2Addr(long j3) {
        C4025o.m45385b(j3);
    }

    public static void setAlogLogDirAddr(long j3) {
        C4025o.m45391c(j3);
    }

    public static void setAlogWriteAddr(long j3) {
    }

    public static void setAnrInfoFileObserver(String str, InterfaceC3931f interfaceC3931f) {
        C4025o.m45379a(str, interfaceC3931f);
    }

    public static void setApplication(Application application) {
        C3944i.m44740a(application);
    }

    @Deprecated
    public static void setAttachUserData(AttachUserData attachUserData, CrashType crashType) {
        if (attachUserData != null) {
            C3944i.m44746b().m44413a(attachUserData, crashType);
        }
    }

    public static void setBusiness(String str) {
        if (str != null) {
            C3944i.m44744a(str);
        }
    }

    public static void setCrashFilter(ICrashFilter iCrashFilter) {
        C3944i.m44746b().m44415a(iCrashFilter);
    }

    public static void setCurProcessName(String str) {
        C3966a.m44896a(str);
    }

    public static void setEncryptImpl(@NonNull InterfaceC3920e interfaceC3920e) {
        C4025o.m45374a(interfaceC3920e);
    }

    public static void setLogcatImpl(InterfaceC4020j interfaceC4020j) {
        C4025o.m45376a(interfaceC4020j);
    }

    public static void setRequestIntercept(InterfaceC3960h interfaceC3960h) {
        C4025o.m45375a(interfaceC3960h);
    }

    public static void stopAnr() {
        C4025o.m45406j();
    }

    public static void stopUpload() {
        C4025o.m45411o();
    }

    public static void unregisterCrashCallback(ICrashCallback iCrashCallback, CrashType crashType) {
        C4025o.m45386b(iCrashCallback, crashType);
    }

    public static void unregisterOOMCallback(IOOMCallback iOOMCallback, CrashType crashType) {
        C4025o.m45373a(iOOMCallback, crashType);
    }
}
