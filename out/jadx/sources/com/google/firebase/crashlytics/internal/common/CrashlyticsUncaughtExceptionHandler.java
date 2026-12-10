package com.google.firebase.crashlytics.internal.common;

import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.settings.SettingsProvider;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes14.dex */
class CrashlyticsUncaughtExceptionHandler implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a */
    private final CrashListener f89237a;

    /* JADX INFO: renamed from: b */
    private final SettingsProvider f89238b;

    /* JADX INFO: renamed from: c */
    private final Thread.UncaughtExceptionHandler f89239c;

    /* JADX INFO: renamed from: d */
    private final CrashlyticsNativeComponent f89240d;

    /* JADX INFO: renamed from: e */
    private final AtomicBoolean f89241e = new AtomicBoolean(false);

    /* JADX INFO: loaded from: classes2.dex */
    interface CrashListener {
        /* JADX INFO: renamed from: a */
        void mo82846a(SettingsProvider settingsProvider, Thread thread, Throwable th);
    }

    public CrashlyticsUncaughtExceptionHandler(CrashListener crashListener, SettingsProvider settingsProvider, Thread.UncaughtExceptionHandler uncaughtExceptionHandler, CrashlyticsNativeComponent crashlyticsNativeComponent) {
        this.f89237a = crashListener;
        this.f89238b = settingsProvider;
        this.f89239c = uncaughtExceptionHandler;
        this.f89240d = crashlyticsNativeComponent;
    }

    /* JADX INFO: renamed from: b */
    private boolean m82913b(Thread thread, Throwable th) {
        if (thread == null) {
            Logger.m82701f().m82704d("Crashlytics will not record uncaught exception; null thread");
            return false;
        }
        if (th == null) {
            Logger.m82701f().m82704d("Crashlytics will not record uncaught exception; null throwable");
            return false;
        }
        if (!this.f89240d.mo82678c()) {
            return true;
        }
        Logger.m82701f().m82702b("Crashlytics will not record uncaught exception; native crash exists for session.");
        return false;
    }

    /* JADX INFO: renamed from: a */
    boolean m82914a() {
        return this.f89241e.get();
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    /* JADX WARN: Undo finally extract visitor
    java.lang.NullPointerException: Cannot invoke "Object.hashCode()" because "this.second" is null
    	at jadx.core.utils.Pair.hashCode(Pair.java:35)
    	at java.base/java.util.HashMap.hash(HashMap.java:338)
    	at java.base/java.util.HashMap.getNode(HashMap.java:577)
    	at java.base/java.util.HashMap.containsKey(HashMap.java:603)
    	at jadx.core.dex.visitors.finaly.traverser.state.TraverserGlobalCommonState.hasBlocksBeenCached(TraverserGlobalCommonState.java:35)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.MergePathActivePathTraverserHandler.handle(MergePathActivePathTraverserHandler.java:174)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.AbstractActivePathTraverserHandler.process(AbstractActivePathTraverserHandler.java:19)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.processHandlerImplementations(TraverserController.java:43)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.advance(TraverserController.java:156)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.process(TraverserController.java:79)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.findCommonInsns(MarkFinallyVisitor.java:404)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.extractFinally(MarkFinallyVisitor.java:284)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.processTryBlock(MarkFinallyVisitor.java:202)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.visit(MarkFinallyVisitor.java:135)
     */
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        this.f89241e.set(true);
        try {
            try {
                if (m82913b(thread, th)) {
                    this.f89237a.mo82846a(this.f89238b, thread, th);
                } else {
                    Logger.m82701f().m82702b("Uncaught exception will not be recorded by Crashlytics.");
                }
                if (this.f89239c != null) {
                    Logger.m82701f().m82702b("Completed exception processing. Invoking default exception handler.");
                    this.f89239c.uncaughtException(thread, th);
                } else {
                    Logger.m82701f().m82702b("Completed exception processing, but no default exception handler.");
                    System.exit(1);
                }
            } catch (Exception e3) {
                Logger.m82701f().m82705e("An error occurred in the uncaught exception handler", e3);
                if (this.f89239c == null) {
                    Logger.m82701f().m82702b("Completed exception processing, but no default exception handler.");
                    System.exit(1);
                }
            }
            this.f89241e.set(false);
        } catch (Throwable th2) {
            if (this.f89239c != null) {
                Logger.m82701f().m82702b("Completed exception processing. Invoking default exception handler.");
                this.f89239c.uncaughtException(thread, th);
            } else {
                Logger.m82701f().m82702b("Completed exception processing, but no default exception handler.");
                System.exit(1);
            }
            this.f89241e.set(false);
            throw th2;
        }
    }
}
