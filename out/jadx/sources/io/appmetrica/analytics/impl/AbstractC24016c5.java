package io.appmetrica.analytics.impl;

import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.c5 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC24016c5 {

    /* JADX INFO: renamed from: a */
    public final C24123g5 f164462a;

    /* JADX INFO: renamed from: b */
    public final String f164463b = "[ComponentMigrationToV113]";

    public AbstractC24016c5(C24123g5 c24123g5) {
        this.f164462a = c24123g5;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C24123g5 m144962a() {
        return this.f164462a;
    }

    /* JADX INFO: renamed from: a */
    public final void m144963a(int i3) {
        if (mo144965b(i3)) {
            mo144966c();
        }
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m144964b() {
        return this.f164463b;
    }

    /* JADX INFO: renamed from: b */
    public abstract boolean mo144965b(int i3);

    /* JADX INFO: renamed from: c */
    public abstract void mo144966c();
}
