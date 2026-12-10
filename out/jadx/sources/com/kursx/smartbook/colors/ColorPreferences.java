package com.kursx.smartbook.colors;

import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.kursx.smartbook.p225ui.Colors;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00060\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00188\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0019\u001a\u0004\b\u0011\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001d¨\u0006\u001f"}, m150671d2 = {"Lcom/kursx/smartbook/colors/ColorPreferences;", "", "Lcom/kursx/smartbook/prefs/Preferences;", "preferences", "<init>", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/runtime/Composer;I)I", "", "isNight", "c", "(Z)I", "color", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(ZI)V", "a", "Lcom/kursx/smartbook/prefs/Preferences;", "getPreferences", "()Lcom/kursx/smartbook/prefs/Preferences;", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "_knownWordsColor", "Lkotlinx/coroutines/flow/SharedFlow;", "Lkotlinx/coroutines/flow/SharedFlow;", "()Lkotlinx/coroutines/flow/SharedFlow;", "knownWordsColor", "Lcom/kursx/smartbook/ui/Colors;", "Lcom/kursx/smartbook/ui/Colors;", "colors", "colors_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ColorPreferences {

    /* JADX INFO: renamed from: e */
    public static final int f107054e = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Preferences preferences;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MutableSharedFlow _knownWordsColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final SharedFlow knownWordsColor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Colors colors;

    public ColorPreferences(Preferences preferences) {
        Intrinsics.m151744j(preferences, "preferences");
        this.preferences = preferences;
        MutableSharedFlow mutableSharedFlowM159283b = SharedFlowKt.m159283b(1, 0, null, 6, null);
        this._knownWordsColor = mutableSharedFlowM159283b;
        this.knownWordsColor = FlowKt.m159097b(mutableSharedFlowM159283b);
        this.colors = new Colors(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, -1, 2047, null);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final SharedFlow getKnownWordsColor() {
        return this.knownWordsColor;
    }

    /* JADX INFO: renamed from: b */
    public final int m101010b(Composer composer, int i3) {
        composer.mo14936q(-511891508);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-511891508, i3, -1, "com.kursx.smartbook.colors.ColorPreferences.getLearntColor (ColorPreferences.kt:26)");
        }
        int iM101013a = ColorPreferences_androidKt.m101013a(this.preferences, new KeyValue(SBKey.NIGHT_LEARNT_COLOR.f112627c, Integer.valueOf(ColorKt.m17856j(this.colors.getOrange()))), new KeyValue(SBKey.LEARNT_COLOR.f112615c, Integer.valueOf(ColorKt.m17856j(this.colors.getOrange()))), composer, 0);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return iM101013a;
    }

    /* JADX INFO: renamed from: c */
    public final int m101011c(boolean isNight) {
        return this.preferences.m104943d(isNight ? new KeyValue(SBKey.NIGHT_LEARNT_COLOR.f112627c, Integer.valueOf(ColorKt.m17856j(this.colors.getOrange()))) : new KeyValue(SBKey.LEARNT_COLOR.f112615c, Integer.valueOf(ColorKt.m17856j(this.colors.getOrange()))));
    }

    /* JADX INFO: renamed from: d */
    public final void m101012d(boolean isNight, int color) {
        this.preferences.m104929A(isNight ? SBKey.NIGHT_LEARNT_COLOR.f112627c : SBKey.LEARNT_COLOR.f112615c, color);
        this._knownWordsColor.mo159240c(Integer.valueOf(color));
    }
}
