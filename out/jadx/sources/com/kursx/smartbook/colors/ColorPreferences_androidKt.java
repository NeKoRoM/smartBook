package com.kursx.smartbook.colors;

import android.content.Context;
import androidx.compose.p005ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u001a3\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Lcom/kursx/smartbook/prefs/Preferences;", "preferences", "Lcom/kursx/smartbook/prefs/KeyValue;", "", "night", "day", "a", "(Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/prefs/KeyValue;Lcom/kursx/smartbook/prefs/KeyValue;Landroidx/compose/runtime/Composer;I)I", "colors_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ColorPreferences_androidKt {
    /* JADX INFO: renamed from: a */
    public static final int m101013a(Preferences preferences, KeyValue night, KeyValue day, Composer composer, int i3) {
        Intrinsics.m151744j(preferences, "preferences");
        Intrinsics.m151744j(night, "night");
        Intrinsics.m151744j(day, "day");
        composer.mo14936q(1320725586);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1320725586, i3, -1, "com.kursx.smartbook.colors.getNightDependColor (ColorPreferences.android.kt:13)");
        }
        int iM104943d = ContextExtensionsKt.m101029a((Context) composer.mo14900C(AndroidCompositionLocals_androidKt.m21076g())) ? preferences.m104943d(night) : preferences.m104943d(day);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return iM104943d;
    }
}
