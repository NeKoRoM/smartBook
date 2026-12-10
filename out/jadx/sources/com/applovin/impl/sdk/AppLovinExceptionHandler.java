package com.applovin.impl.sdk;

import android.os.Process;
import com.applovin.impl.C4540ka;
import com.applovin.impl.C5097sj;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.json.C14170v8;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes14.dex */
public class AppLovinExceptionHandler implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: d */
    private static final AppLovinExceptionHandler f58096d = new AppLovinExceptionHandler();

    /* JADX INFO: renamed from: a */
    private final Set f58097a = new HashSet(2);

    /* JADX INFO: renamed from: b */
    private final AtomicBoolean f58098b = new AtomicBoolean();

    /* JADX INFO: renamed from: c */
    private Thread.UncaughtExceptionHandler f58099c;

    public static AppLovinExceptionHandler shared() {
        return f58096d;
    }

    public void addSdk(C5018j c5018j) {
        if (this.f58097a.contains(c5018j)) {
            return;
        }
        this.f58097a.add(c5018j);
    }

    public void enable() {
        if (this.f58098b.compareAndSet(false, true)) {
            this.f58099c = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(this);
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        long jLongValue = 500;
        for (C5018j c5018j : this.f58097a) {
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52227a("AppLovinExceptionHandler", "Detected unhandled exception");
            }
            c5018j.m51997D().m49512a(C4540ka.f55752T, CollectionUtils.map("top_main_method", th.toString()));
            c5018j.m52096z().trackEventSynchronously(C14170v8.h.f104171e0);
            jLongValue = ((Long) c5018j.m52027a(C5097sj.f59026p3)).longValue();
        }
        try {
            Thread.sleep(jLongValue);
        } catch (InterruptedException unused) {
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f58099c;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        } else {
            Process.killProcess(Process.myPid());
            System.exit(1);
        }
    }
}
