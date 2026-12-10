package com.json.mediationsdk.logger;

import com.json.C13401dk;

/* JADX INFO: loaded from: classes13.dex */
public enum IronLog {
    API(IronSourceLogger.IronSourceTag.API),
    CALLBACK(IronSourceLogger.IronSourceTag.CALLBACK),
    ADAPTER_API(IronSourceLogger.IronSourceTag.ADAPTER_API),
    ADAPTER_CALLBACK(IronSourceLogger.IronSourceTag.ADAPTER_CALLBACK),
    NETWORK(IronSourceLogger.IronSourceTag.NETWORK),
    INTERNAL(IronSourceLogger.IronSourceTag.INTERNAL),
    NATIVE(IronSourceLogger.IronSourceTag.NATIVE),
    EVENT(IronSourceLogger.IronSourceTag.EVENT);


    /* JADX INFO: renamed from: a */
    IronSourceLogger.IronSourceTag f101760a;

    IronLog(IronSourceLogger.IronSourceTag ironSourceTag) {
        this.f101760a = ironSourceTag;
    }

    public void error() {
        IronSourceLoggerManager.getLogger().m96491a(this.f101760a, new C13401dk("", 3));
    }

    public void error(String str) {
        IronSourceLoggerManager.getLogger().m96491a(this.f101760a, new C13401dk(str, 3));
    }

    public void info() {
        IronSourceLoggerManager.getLogger().m96491a(this.f101760a, new C13401dk("", 1));
    }

    public void info(String str) {
        IronSourceLoggerManager.getLogger().m96491a(this.f101760a, new C13401dk(str, 1));
    }

    public void verbose() {
        IronSourceLoggerManager.getLogger().m96491a(this.f101760a, new C13401dk("", 0));
    }

    public void verbose(String str) {
        IronSourceLoggerManager.getLogger().m96491a(this.f101760a, new C13401dk(str, 0));
    }

    public void warning() {
        IronSourceLoggerManager.getLogger().m96491a(this.f101760a, new C13401dk("", 2));
    }

    public void warning(String str) {
        IronSourceLoggerManager.getLogger().m96491a(this.f101760a, new C13401dk(str, 2));
    }
}
