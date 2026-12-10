package io.appmetrica.analytics.impl;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.bd */
/* JADX INFO: loaded from: classes14.dex */
public abstract class AbstractC23997bd extends AbstractC24343oe implements InterfaceC24531vk {
    public AbstractC23997bd(@NotNull InterfaceC23440Ea interfaceC23440Ea) {
        this(interfaceC23440Ea, null);
    }

    public AbstractC23997bd(@NotNull InterfaceC23440Ea interfaceC23440Ea, @Nullable String str) {
        super(interfaceC23440Ea, str);
    }

    /* JADX INFO: renamed from: c */
    public final int m144931c(@NotNull String str, int i3) {
        return this.f165477a.getInt(mo144940f(str), i3);
    }

    /* JADX INFO: renamed from: c */
    public final long m144932c(@NotNull String str, long j3) {
        return this.f165477a.getLong(mo144940f(str), j3);
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final String m144933c(@NotNull String str, @Nullable String str2) {
        return this.f165477a.getString(mo144940f(str), str2);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m144934c(@NotNull String str, boolean z2) {
        return this.f165477a.getBoolean(mo144940f(str), z2);
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final InterfaceC24531vk m144935d(@NotNull String str, int i3) {
        return (InterfaceC24531vk) m145625b(mo144940f(str), i3);
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final InterfaceC24531vk m144936d(@NotNull String str, long j3) {
        return (InterfaceC24531vk) m145626b(mo144940f(str), j3);
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final InterfaceC24531vk m144937d(@NotNull String str, @Nullable String str2) {
        return (InterfaceC24531vk) m145627b(mo144940f(str), str2);
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final InterfaceC24531vk m144938d(@NotNull String str, boolean z2) {
        return (InterfaceC24531vk) m145628b(mo144940f(str), z2);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m144939e(@NotNull String str) {
        return this.f165477a.mo144098a(mo144940f(str));
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public abstract String mo144940f(@NotNull String str);

    @NotNull
    /* JADX INFO: renamed from: g */
    public InterfaceC24531vk mo144941g(@NotNull String str) {
        return (InterfaceC24531vk) m145632d(mo144940f(str));
    }
}
