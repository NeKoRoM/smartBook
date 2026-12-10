package com.kursx.smartbook.prefs;

import com.russhwolf.settings.ObservableSettings;
import com.russhwolf.settings.SharedPreferencesSettings;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.koin.android.ext.koin.ModuleExtKt;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Lorg/koin/core/scope/Scope;", "", "name", "Lcom/russhwolf/settings/ObservableSettings;", "a", "(Lorg/koin/core/scope/Scope;Ljava/lang/String;)Lcom/russhwolf/settings/ObservableSettings;", "prefs_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class Settings_androidKt {
    /* JADX INFO: renamed from: a */
    public static final ObservableSettings m104993a(Scope scope, String name) {
        Intrinsics.m151744j(scope, "<this>");
        Intrinsics.m151744j(name, "name");
        return new SharedPreferencesSettings.Factory(ModuleExtKt.m164809a(scope)).m119400a(name);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ ObservableSettings m104994b(Scope scope, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = "PERSONAL_DATA";
        }
        return m104993a(scope, str);
    }
}
