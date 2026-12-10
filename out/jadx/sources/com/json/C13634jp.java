package com.json;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.ironsource.jp */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¨\u0006\u0006"}, m150671d2 = {"Lcom/ironsource/pp;", C13588if.f100694p, "", "isManual", "Lcom/ironsource/g2;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "mediationsdk_release"}, m150672k = 2, m150673mv = {1, 8, 0})
public final class C13634jp {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final C13501g2 m95555b(C13920pp c13920pp, boolean z2) {
        C13501g2.a aVar;
        if (z2) {
            aVar = C13501g2.a.MANUAL;
        } else {
            aVar = c13920pp.m97502k().m94984e() ? C13501g2.a.AUTOMATIC_LOAD_WHILE_SHOW : C13501g2.a.AUTOMATIC_LOAD_AFTER_CLOSE;
        }
        return new C13501g2(aVar, c13920pp.m97502k().m94989j(), c13920pp.m97502k().m94981b(), -1L);
    }
}
