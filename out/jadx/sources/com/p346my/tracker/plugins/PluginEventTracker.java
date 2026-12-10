package com.p346my.tracker.plugins;

import com.p346my.tracker.obfuscated.C18226p;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes12.dex */
public final class PluginEventTracker {

    /* JADX INFO: renamed from: b */
    private static final Executor f130384b = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: a */
    private final C18226p f130385a;

    private PluginEventTracker(C18226p c18226p) {
        this.f130385a = c18226p;
    }

    public static PluginEventTracker newTracker(C18226p c18226p) {
        return new PluginEventTracker(c18226p);
    }

    public static void onBackground(Runnable runnable) {
        f130384b.execute(runnable);
    }

    public void trackPluginEvent(int i3, byte[] bArr, boolean z2, boolean z3, Runnable runnable) {
        this.f130385a.m118820a(i3, bArr, z2, z3, runnable);
    }
}
