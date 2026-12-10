package com.json.mediationsdk.logger;

import com.json.C13401dk;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class IronSourceLoggerManager extends IronSourceLogger implements LogListener {

    /* JADX INFO: renamed from: d */
    private static IronSourceLoggerManager f101767d;

    /* JADX INFO: renamed from: c */
    private ArrayList<IronSourceLogger> f101768c;

    private IronSourceLoggerManager(String str) {
        super(str);
        this.f101768c = new ArrayList<>();
        m96490c();
    }

    private IronSourceLoggerManager(String str, int i3) {
        super(str, i3);
        this.f101768c = new ArrayList<>();
        m96490c();
    }

    /* JADX INFO: renamed from: a */
    private IronSourceLogger m96487a(String str) {
        for (IronSourceLogger ironSourceLogger : this.f101768c) {
            if (ironSourceLogger.m96486b().equals(str)) {
                return ironSourceLogger;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private void m96488a(IronSourceLogger.IronSourceTag ironSourceTag, String str, int i3) {
        for (IronSourceLogger ironSourceLogger : this.f101768c) {
            if (ironSourceLogger.m96485a() <= i3) {
                ironSourceLogger.log(ironSourceTag, str, i3);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m96489a(int i3) {
        return i3 < this.f101763a;
    }

    /* JADX INFO: renamed from: c */
    private void m96490c() {
        this.f101768c.add(new C13776a(0));
    }

    public static synchronized IronSourceLoggerManager getLogger() {
        try {
            if (f101767d == null) {
                f101767d = new IronSourceLoggerManager(IronSourceLoggerManager.class.getSimpleName());
            }
        } catch (Throwable th) {
            throw th;
        }
        return f101767d;
    }

    public static synchronized IronSourceLoggerManager getLogger(int i3) {
        try {
            IronSourceLoggerManager ironSourceLoggerManager = f101767d;
            if (ironSourceLoggerManager == null) {
                f101767d = new IronSourceLoggerManager(IronSourceLoggerManager.class.getSimpleName());
            } else {
                ironSourceLoggerManager.f101763a = i3;
            }
        } catch (Throwable th) {
            throw th;
        }
        return f101767d;
    }

    /* JADX INFO: renamed from: a */
    synchronized void m96491a(IronSourceLogger.IronSourceTag ironSourceTag, C13401dk c13401dk) {
        if (m96489a(c13401dk.getLogLevel())) {
            return;
        }
        m96488a(ironSourceTag, c13401dk.m94303c(), c13401dk.getLogLevel());
    }

    public void addLogger(IronSourceLogger ironSourceLogger) {
        this.f101768c.add(ironSourceLogger);
    }

    @Override // com.json.mediationsdk.logger.IronSourceLogger
    @Deprecated(forRemoval = true, since = "8.3.0")
    public synchronized void log(IronSourceLogger.IronSourceTag ironSourceTag, String str, int i3) {
        if (m96489a(i3)) {
            return;
        }
        m96488a(ironSourceTag, str, i3);
    }

    @Override // com.json.mediationsdk.logger.IronSourceLogger
    public synchronized void logException(IronSourceLogger.IronSourceTag ironSourceTag, String str, Throwable th) {
        try {
            if (th == null) {
                Iterator<IronSourceLogger> it = this.f101768c.iterator();
                while (it.hasNext()) {
                    it.next().log(ironSourceTag, str, 3);
                }
            } else {
                Iterator<IronSourceLogger> it2 = this.f101768c.iterator();
                while (it2.hasNext()) {
                    it2.next().logException(ironSourceTag, str, th);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.json.mediationsdk.logger.LogListener
    public synchronized void onLog(IronSourceLogger.IronSourceTag ironSourceTag, String str, int i3) {
        log(ironSourceTag, str, i3);
    }

    public void setLoggerDebugLevel(String str, int i3) {
        if (str == null) {
            return;
        }
        IronSourceLogger ironSourceLoggerM96487a = m96487a(str);
        if (ironSourceLoggerM96487a == null) {
            log(IronSourceLogger.IronSourceTag.NATIVE, "Failed to find logger:setLoggerDebugLevel(loggerName:" + str + " ,debugLevel:" + i3 + ")", 0);
            return;
        }
        if (i3 < 0 || i3 > 3) {
            this.f101768c.remove(ironSourceLoggerM96487a);
            return;
        }
        log(IronSourceLogger.IronSourceTag.NATIVE, "setLoggerDebugLevel(loggerName:" + str + " ,debugLevel:" + i3 + ")", 0);
        ironSourceLoggerM96487a.setDebugLevel(i3);
    }
}
