package com.kursx.smartbook.translation;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\r¨\u0006\u000f"}, m150671d2 = {"Lcom/kursx/smartbook/translation/BottomPanelHandle;", "", "<init>", "()V", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/prefs/Preferences;)V", "", "a", "(Lcom/kursx/smartbook/prefs/Preferences;)I", "", "Ljava/lang/Boolean;", "visible", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class BottomPanelHandle {

    /* JADX INFO: renamed from: a */
    public static final BottomPanelHandle f119645a = new BottomPanelHandle();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static Boolean visible;

    private BottomPanelHandle() {
    }

    /* JADX INFO: renamed from: a */
    public final int m109987a(Preferences prefs) {
        Intrinsics.m151744j(prefs, "prefs");
        if (Intrinsics.m151739e(visible, Boolean.TRUE)) {
            return 0;
        }
        if (Intrinsics.m151739e(visible, Boolean.FALSE)) {
            return 8;
        }
        visible = Boolean.valueOf(!prefs.m104950k(SBKey.BOTTOM_PANEL_EXPANDED.f112583c, false));
        return m109987a(prefs);
    }

    /* JADX INFO: renamed from: b */
    public final void m109988b(Preferences prefs) {
        Intrinsics.m151744j(prefs, "prefs");
        if (Intrinsics.m151739e(visible, Boolean.TRUE)) {
            visible = Boolean.FALSE;
            prefs.m104932D(SBKey.BOTTOM_PANEL_EXPANDED.f112583c, true);
        }
    }
}
