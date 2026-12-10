package com.kursx.smartbook.server;

import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.oxford.OxfordLanguages;
import com.kursx.smartbook.server.reverso.ReversoLanguages;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, m150671d2 = {"Lcom/kursx/smartbook/server/DirectionsController;", "", "<init>", "()V", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/prefs/Preferences;)Z", "a", "c", "server_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class DirectionsController {

    /* JADX INFO: renamed from: a */
    public static final DirectionsController f114471a = new DirectionsController();

    private DirectionsController() {
    }

    /* JADX INFO: renamed from: a */
    public final boolean m106051a(Preferences prefs) {
        Intrinsics.m151744j(prefs, "prefs");
        return OxfordLanguages.INSTANCE.m106370a().contains(prefs.m104959v());
    }

    /* JADX INFO: renamed from: b */
    public final boolean m106052b(Preferences prefs) {
        Intrinsics.m151744j(prefs, "prefs");
        return ReversoLanguages.INSTANCE.m106457a().contains(prefs.m104959v());
    }

    /* JADX INFO: renamed from: c */
    public final boolean m106053c(Preferences prefs) {
        Intrinsics.m151744j(prefs, "prefs");
        return ExtensionsKt.m106055b(WordTranslator.YandexWord).getToLanguages().contains(prefs.m104959v());
    }
}
