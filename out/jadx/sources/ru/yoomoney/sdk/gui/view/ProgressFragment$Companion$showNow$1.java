package ru.yoomoney.sdk.gui.view;

import androidx.fragment.app.FragmentManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Lru/yoomoney/sdk/gui/view/ProgressFragment;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lru/yoomoney/sdk/gui/view/ProgressFragment;)V"}, m150672k = 3, m150673mv = {1, 7, 1})
final class ProgressFragment$Companion$showNow$1 extends Lambda implements Function1<ProgressFragment, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ FragmentManager f190299g;

    /* JADX INFO: renamed from: b */
    public final void m166290b(ProgressFragment show) {
        Intrinsics.m151744j(show, "$this$show");
        show.showNow(this.f190299g, ProgressFragment.f190294g);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m166290b((ProgressFragment) obj);
        return Unit.f175455a;
    }
}
