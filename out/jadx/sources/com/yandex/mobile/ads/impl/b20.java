package com.yandex.mobile.ads.impl;

import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class b20 {

    /* JADX INFO: renamed from: g */
    @NotNull
    private static final Object f150175g = new Object();

    /* JADX INFO: renamed from: a */
    @Nullable
    private String f150176a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private List<? extends xg1> f150177b = CollectionsKt.m151042n();

    /* JADX INFO: renamed from: c */
    @NotNull
    private Map<String, String> f150178c = MapsKt.m151206k();

    /* JADX INFO: renamed from: d */
    @Nullable
    private String f150179d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private String f150180e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private String f150181f;

    @Nullable
    /* JADX INFO: renamed from: a */
    public final String m134157a() {
        return this.f150180e;
    }

    /* JADX INFO: renamed from: a */
    public final void m134158a(@Nullable String str) {
        this.f150180e = str;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final String m134159b() {
        return this.f150176a;
    }

    /* JADX INFO: renamed from: b */
    public final void m134160b(@Nullable String str) {
        this.f150176a = str;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final Map<String, String> m134161c() {
        return this.f150178c;
    }

    /* JADX INFO: renamed from: c */
    public final void m134162c(@Nullable String str) {
        this.f150179d = str;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final String m134163d() {
        return this.f150179d;
    }

    /* JADX INFO: renamed from: d */
    public final void m134164d(@Nullable String str) {
        synchronized (f150175g) {
            if (str != null) {
                try {
                    if (str.length() != 0) {
                        this.f150181f = str;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Unit unit = Unit.f175455a;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final List<xg1> m134165e() {
        return this.f150177b;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final String m134166f() {
        String str;
        synchronized (f150175g) {
            str = this.f150181f;
        }
        return str;
    }
}
