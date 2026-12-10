package androidx.compose.material;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.p005ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001a\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0005"}, m150671d2 = {"Landroidx/compose/material/Strings;", "string", "", "a", "(ILandroidx/compose/runtime/Composer;I)Ljava/lang/String;", "material_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Strings_androidKt {
    /* JADX INFO: renamed from: a */
    public static final String m10176a(int i3, Composer composer, int i4) {
        String string;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-726638443, i4, -1, "androidx.compose.material.getString (Strings.android.kt:24)");
        }
        composer.mo14900C(AndroidCompositionLocals_androidKt.m21075f());
        Resources resources = ((Context) composer.mo14900C(AndroidCompositionLocals_androidKt.m21076g())).getResources();
        Strings.Companion companion = Strings.INSTANCE;
        if (Strings.m10165j(i3, companion.m10173e())) {
            string = resources.getString(androidx.compose.p005ui.R.string.f26000h);
        } else if (Strings.m10165j(i3, companion.m10169a())) {
            string = resources.getString(androidx.compose.p005ui.R.string.f25993a);
        } else if (Strings.m10165j(i3, companion.m10170b())) {
            string = resources.getString(androidx.compose.p005ui.R.string.f25994b);
        } else if (Strings.m10165j(i3, companion.m10171c())) {
            string = resources.getString(androidx.compose.p005ui.R.string.f25995c);
        } else if (Strings.m10165j(i3, companion.m10172d())) {
            string = resources.getString(androidx.compose.p005ui.R.string.f25997e);
        } else if (Strings.m10165j(i3, companion.m10175g())) {
            string = resources.getString(androidx.compose.p005ui.R.string.f26003k);
        } else {
            string = Strings.m10165j(i3, companion.m10174f()) ? resources.getString(androidx.compose.p005ui.R.string.f26002j) : "";
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return string;
    }
}
