package com.yandex.div.core.view2.logging.patch;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.view2.logging.EventMessageBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import p487v1.AbstractC28133a;
import p487v1.AbstractC28134b;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \f2\u00020\u00012\u00020\u0002:\u0001\rJ\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0006\u0010\u0005J\u001b\u0010\n\u001a\u00020\u00032\n\u0010\t\u001a\u00060\u0007j\u0002`\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e"}, m150671d2 = {"Lcom/yandex/div/core/view2/logging/patch/PatchEventReporterImpl;", "Lcom/yandex/div/core/view2/logging/EventMessageBuilder;", "Lcom/yandex/div/core/view2/logging/patch/PatchEventReporter;", "", "j", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "m", "(Ljava/lang/Exception;)V", "c", "Companion", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class PatchEventReporterImpl extends EventMessageBuilder implements PatchEventReporter {
    @Override // com.yandex.div.core.view2.logging.bind.ForceRebindReporter
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void mo122488b() {
        AbstractC28133a.m168061a(this);
    }

    @Override // com.yandex.div.core.view2.logging.bind.SimpleRebindReporter
    /* JADX INFO: renamed from: d */
    public void mo122489d() {
        m122482y("Simple rebind failed", "Div has no state to bind");
    }

    @Override // com.yandex.div.core.view2.logging.bind.ForceRebindReporter
    /* JADX INFO: renamed from: h */
    public /* synthetic */ void mo122490h() {
        AbstractC28133a.m168062b(this);
    }

    @Override // com.yandex.div.core.view2.logging.bind.SimpleRebindReporter
    /* JADX INFO: renamed from: j */
    public void mo122491j() {
        m122482y("Simple rebind failed", "Div2View has no child to rebind");
    }

    @Override // com.yandex.div.core.view2.logging.bind.SimpleRebindReporter
    /* JADX INFO: renamed from: m */
    public void mo122493m(Exception e3) {
        Intrinsics.m151744j(e3, "e");
        m122482y("Simple rebind failed with exception", Reflection.m151767b(e3.getClass()) + " (" + e3.getMessage() + ')');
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
}
