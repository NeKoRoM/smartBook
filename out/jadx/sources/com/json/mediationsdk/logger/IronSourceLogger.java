package com.json.mediationsdk.logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class IronSourceLogger {

    /* JADX INFO: renamed from: a */
    int f101763a;

    /* JADX INFO: renamed from: b */
    private String f101764b;

    /* JADX INFO: loaded from: classes10.dex */
    public class IronSourceLogLevel {
        public static final int ERROR = 3;
        public static final int INFO = 1;
        public static final int VERBOSE = 0;
        public static final int WARNING = 2;

        public IronSourceLogLevel() {
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public enum IronSourceTag {
        API,
        ADAPTER_API,
        CALLBACK,
        ADAPTER_CALLBACK,
        NETWORK,
        INTERNAL,
        NATIVE,
        EVENT
    }

    IronSourceLogger(String str) {
        this.f101764b = str;
        this.f101763a = 0;
    }

    IronSourceLogger(String str, int i3) {
        this.f101764b = str;
        this.f101763a = i3;
    }

    /* JADX INFO: renamed from: a */
    int m96485a() {
        return this.f101763a;
    }

    /* JADX INFO: renamed from: b */
    String m96486b() {
        return this.f101764b;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof IronSourceLogger)) {
            return false;
        }
        IronSourceLogger ironSourceLogger = (IronSourceLogger) obj;
        String str = this.f101764b;
        return str != null && str.equals(ironSourceLogger.f101764b);
    }

    public abstract void log(IronSourceTag ironSourceTag, String str, int i3);

    public abstract void logException(IronSourceTag ironSourceTag, String str, Throwable th);

    public void setDebugLevel(int i3) {
        this.f101763a = i3;
    }
}
