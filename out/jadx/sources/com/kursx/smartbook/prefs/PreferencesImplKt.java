package com.kursx.smartbook.prefs;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.koin.core.scope.Scope;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Lorg/koin/core/scope/Scope;", "", "interfaceLanguage", "Lcom/kursx/smartbook/prefs/Preferences;", "a", "(Lorg/koin/core/scope/Scope;Ljava/lang/String;)Lcom/kursx/smartbook/prefs/Preferences;", "prefs_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class PreferencesImplKt {
    /* JADX INFO: renamed from: a */
    public static final Preferences m104966a(Scope scope, String interfaceLanguage) {
        Intrinsics.m151744j(scope, "<this>");
        Intrinsics.m151744j(interfaceLanguage, "interfaceLanguage");
        return new PreferencesImpl(Settings_androidKt.m104994b(scope, null, 1, null), interfaceLanguage);
    }
}
