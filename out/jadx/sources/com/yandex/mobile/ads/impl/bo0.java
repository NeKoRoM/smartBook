package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ApplySharedPref"})
@SourceDebugExtension
public final class bo0 implements ao0, SharedPreferences.OnSharedPreferenceChangeListener {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f150485a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final hr1 f150486b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final Context f150487c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final Lazy f150488d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final LinkedHashSet f150489e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bo0$a */
    /* JADX INFO: loaded from: classes5.dex */
    static final class C21356a extends Lambda implements Function0<SharedPreferences> {
        C21356a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return hr1.m137089a(bo0.this.f150486b, bo0.this.f150487c, bo0.this.f150485a);
        }
    }

    public bo0(@NotNull Context context, @NotNull String fileName, @NotNull hr1 preferencesFactory) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(fileName, "fileName");
        Intrinsics.m151744j(preferencesFactory, "preferencesFactory");
        this.f150485a = fileName;
        this.f150486b = preferencesFactory;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        this.f150487c = applicationContext;
        this.f150488d = LazyKt.m150666b(new C21356a());
        this.f150489e = new LinkedHashSet();
    }

    @Override // com.yandex.mobile.ads.impl.ao0
    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, ?> mo134045a() {
        Map<String, ?> all = ((SharedPreferences) this.f150488d.getValue()).getAll();
        Intrinsics.m151743i(all, "getAll(...)");
        return all;
    }

    @Override // com.yandex.mobile.ads.impl.ao0
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Set<String> mo134046a(@NotNull String key, @Nullable Set<String> set) {
        Intrinsics.m151744j(key, "key");
        return ((SharedPreferences) this.f150488d.getValue()).getStringSet(key, set);
    }

    @Override // com.yandex.mobile.ads.impl.ao0
    /* JADX INFO: renamed from: a */
    public final void mo134047a(int i3, @NotNull String key) {
        Intrinsics.m151744j(key, "key");
        ((SharedPreferences) this.f150488d.getValue()).edit().putInt(key, i3).apply();
    }

    @Override // com.yandex.mobile.ads.impl.ao0
    /* JADX INFO: renamed from: a */
    public final void mo134048a(@NotNull ao0.InterfaceC21288a listener) {
        Intrinsics.m151744j(listener, "listener");
        if (this.f150489e.isEmpty()) {
            ((SharedPreferences) this.f150488d.getValue()).registerOnSharedPreferenceChangeListener(this);
        }
        this.f150489e.add(new WeakReference(listener));
    }

    @Override // com.yandex.mobile.ads.impl.ao0
    /* JADX INFO: renamed from: a */
    public final void mo134049a(@NotNull String key) {
        Intrinsics.m151744j(key, "key");
        ((SharedPreferences) this.f150488d.getValue()).edit().remove(key).apply();
    }

    @Override // com.yandex.mobile.ads.impl.ao0
    /* JADX INFO: renamed from: a */
    public final void mo134050a(@NotNull String key, long j3) {
        Intrinsics.m151744j(key, "key");
        ((SharedPreferences) this.f150488d.getValue()).edit().putLong(key, j3).apply();
    }

    @Override // com.yandex.mobile.ads.impl.ao0
    /* JADX INFO: renamed from: a */
    public final void mo134051a(@NotNull String key, @Nullable String str) {
        Intrinsics.m151744j(key, "key");
        ((SharedPreferences) this.f150488d.getValue()).edit().putString(key, str).apply();
    }

    @Override // com.yandex.mobile.ads.impl.ao0
    /* JADX INFO: renamed from: a */
    public final void mo134052a(@NotNull String key, @NotNull HashSet value) {
        Intrinsics.m151744j(key, "key");
        Intrinsics.m151744j(value, "value");
        ((SharedPreferences) this.f150488d.getValue()).edit().putStringSet(key, value).apply();
    }

    @Override // com.yandex.mobile.ads.impl.ao0
    /* JADX INFO: renamed from: a */
    public final boolean mo134053a(@NotNull String key, boolean z2) {
        Intrinsics.m151744j(key, "key");
        return ((SharedPreferences) this.f150488d.getValue()).getBoolean(key, z2);
    }

    @Override // com.yandex.mobile.ads.impl.ao0
    /* JADX INFO: renamed from: b */
    public final int mo134054b(int i3, @NotNull String key) {
        Intrinsics.m151744j(key, "key");
        ((SharedPreferences) this.f150488d.getValue()).contains(key);
        return ((SharedPreferences) this.f150488d.getValue()).getInt(key, i3);
    }

    @Override // com.yandex.mobile.ads.impl.ao0
    /* JADX INFO: renamed from: b */
    public final long mo134055b(@NotNull String key) {
        Intrinsics.m151744j(key, "key");
        return ((SharedPreferences) this.f150488d.getValue()).getLong(key, 0L);
    }

    @Override // com.yandex.mobile.ads.impl.ao0
    /* JADX INFO: renamed from: b */
    public final void mo134056b(@NotNull String key, boolean z2) {
        Intrinsics.m151744j(key, "key");
        ((SharedPreferences) this.f150488d.getValue()).edit().putBoolean(key, z2).apply();
    }

    @Override // com.yandex.mobile.ads.impl.ao0
    /* JADX INFO: renamed from: c */
    public final boolean mo134057c(@NotNull String key) {
        Intrinsics.m151744j(key, "key");
        return ((SharedPreferences) this.f150488d.getValue()).contains(key);
    }

    @Override // com.yandex.mobile.ads.impl.ao0
    public final void clear() {
        ((SharedPreferences) this.f150488d.getValue()).edit().clear().apply();
    }

    @Override // com.yandex.mobile.ads.impl.ao0
    @Nullable
    /* JADX INFO: renamed from: d */
    public final String mo134058d(@NotNull String key) {
        Intrinsics.m151744j(key, "key");
        return ((SharedPreferences) this.f150488d.getValue()).getString(key, null);
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(@Nullable SharedPreferences sharedPreferences, @Nullable String str) {
        if (str != null) {
            Iterator it = this.f150489e.iterator();
            while (it.hasNext()) {
                ao0.InterfaceC21288a interfaceC21288a = (ao0.InterfaceC21288a) ((WeakReference) it.next()).get();
                if (interfaceC21288a != null) {
                    interfaceC21288a.mo134039a(this, str);
                }
            }
        }
    }
}
