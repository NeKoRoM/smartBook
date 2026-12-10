package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.toggle.SimpleThreadSafeToggle;
import java.util.WeakHashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.yn */
/* JADX INFO: loaded from: classes14.dex */
public final class C24612yn extends SimpleThreadSafeToggle {

    /* JADX INFO: renamed from: a */
    public final WeakHashMap f166039a;

    public C24612yn() {
        super(false, "[WakelocksToggle]");
        this.f166039a = new WeakHashMap();
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m145983a(@NotNull Object obj) {
        this.f166039a.put(obj, null);
        if (this.f166039a.size() == 1) {
            updateState(true);
        }
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m145984b(@NotNull Object obj) {
        this.f166039a.remove(obj);
        if (this.f166039a.isEmpty()) {
            updateState(false);
        }
    }
}
