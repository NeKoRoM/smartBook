package androidx.compose.material3;

import android.content.res.Configuration;
import android.os.Build;
import androidx.compose.p005ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.core.os.ConfigurationCompat;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001H\u0001¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Ljava/util/Locale;", "Landroidx/compose/material3/CalendarLocale;", "a", "(Landroidx/compose/runtime/Composer;I)Ljava/util/Locale;", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class CalendarLocale_androidKt {
    /* JADX INFO: renamed from: a */
    public static final Locale m10987a(Composer composer, int i3) {
        Locale localeM27442d;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1612326743, i3, -1, "androidx.compose.material3.defaultLocale (CalendarLocale.android.kt:30)");
        }
        if (Build.VERSION.SDK_INT >= 24) {
            composer.mo14936q(-1190822718);
            localeM27442d = Locale24.INSTANCE.m12006a(composer, 6);
            composer.mo14933n();
        } else {
            composer.mo14936q(100135232);
            localeM27442d = ConfigurationCompat.m27427a((Configuration) composer.mo14900C(AndroidCompositionLocals_androidKt.m21075f())).m27442d(0);
            if (localeM27442d == null) {
                localeM27442d = Locale.getDefault();
            }
            composer.mo14933n();
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return localeM27442d;
    }
}
