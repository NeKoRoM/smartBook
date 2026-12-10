package com.yandex.div.core.view2.logging.patch;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.view2.logging.bind.SimpleRebindReporter;
import kotlin.Metadata;
import p487v1.AbstractC28133a;
import p487v1.AbstractC28134b;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001:\u0001\u0002ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0003À\u0006\u0001"}, m150671d2 = {"Lcom/yandex/div/core/view2/logging/patch/PatchEventReporter;", "Lcom/yandex/div/core/view2/logging/bind/SimpleRebindReporter;", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public interface PatchEventReporter extends SimpleRebindReporter {

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m150671d2 = {"Lcom/yandex/div/core/view2/logging/patch/PatchEventReporter$Companion;", "", "<init>", "()V", "Lcom/yandex/div/core/view2/logging/patch/PatchEventReporter;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/core/view2/logging/patch/PatchEventReporter;", "getSTUB", "()Lcom/yandex/div/core/view2/logging/patch/PatchEventReporter;", "STUB", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f134133a = new Companion();

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static final PatchEventReporter STUB = new PatchEventReporter() { // from class: com.yandex.div.core.view2.logging.patch.PatchEventReporter$Companion$STUB$1
            @Override // com.yandex.div.core.view2.logging.bind.ForceRebindReporter
            /* JADX INFO: renamed from: b */
            public /* synthetic */ void mo122488b() {
                AbstractC28133a.m168061a(this);
            }

            @Override // com.yandex.div.core.view2.logging.bind.SimpleRebindReporter
            /* JADX INFO: renamed from: d */
            public /* synthetic */ void mo122489d() {
                AbstractC28134b.m168065b(this);
            }

            @Override // com.yandex.div.core.view2.logging.bind.ForceRebindReporter
            /* JADX INFO: renamed from: h */
            public /* synthetic */ void mo122490h() {
                AbstractC28133a.m168062b(this);
            }

            @Override // com.yandex.div.core.view2.logging.bind.SimpleRebindReporter
            /* JADX INFO: renamed from: j */
            public /* synthetic */ void mo122491j() {
                AbstractC28134b.m168066c(this);
            }

            @Override // com.yandex.div.core.view2.logging.bind.SimpleRebindReporter
            /* JADX INFO: renamed from: m */
            public /* synthetic */ void mo122493m(Exception exc) {
                AbstractC28134b.m168064a(this, exc);
            }

            @Override // com.yandex.div.core.view2.logging.bind.SimpleRebindReporter
            /* JADX INFO: renamed from: n */
            public /* synthetic */ void mo122494n() {
                AbstractC28134b.m168067d(this);
            }

            @Override // com.yandex.div.core.view2.logging.bind.ForceRebindReporter
            /* JADX INFO: renamed from: o */
            public /* synthetic */ void mo122495o() {
                AbstractC28133a.m168063c(this);
            }
        };

        private Companion() {
        }
    }
}
