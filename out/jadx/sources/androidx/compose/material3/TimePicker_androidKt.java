package androidx.compose.material3;

import android.content.res.Configuration;
import androidx.compose.p005ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0006\"\u001a\u0010\u0005\u001a\u00020\u00008AX\u0080\u0004¢\u0006\f\u0012\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0001\u0010\u0002¨\u0006\u0006"}, m150671d2 = {"Landroidx/compose/material3/TimePickerLayoutType;", "a", "(Landroidx/compose/runtime/Composer;I)I", "getDefaultTimePickerLayoutType$annotations", "()V", "defaultTimePickerLayoutType", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TimePicker_androidKt {
    /* JADX INFO: renamed from: a */
    public static final int m13365a(Composer composer, int i3) {
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1979410629, i3, -1, "androidx.compose.material3.<get-defaultTimePickerLayoutType> (TimePicker.android.kt:27)");
        }
        Configuration configuration = (Configuration) composer.mo14900C(AndroidCompositionLocals_androidKt.m21075f());
        int iM13350a = configuration.screenHeightDp < configuration.screenWidthDp ? TimePickerLayoutType.INSTANCE.m13350a() : TimePickerLayoutType.INSTANCE.m13351b();
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return iM13350a;
    }
}
