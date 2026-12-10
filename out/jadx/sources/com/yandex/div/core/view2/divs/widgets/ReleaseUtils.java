package com.yandex.div.core.view2.divs.widgets;

import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.view2.Div2View;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\n\u0010\t¨\u0006\u000b"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/widgets/ReleaseUtils;", "", "<init>", "()V", "Landroid/view/ViewGroup;", "Lcom/yandex/div/core/view2/Div2View;", "divView", "", "a", "(Landroid/view/ViewGroup;Lcom/yandex/div/core/view2/Div2View;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class ReleaseUtils {

    /* JADX INFO: renamed from: a */
    public static final ReleaseUtils f134024a = new ReleaseUtils();

    private ReleaseUtils() {
    }

    /* JADX INFO: renamed from: a */
    public final void m122362a(ViewGroup viewGroup, Div2View divView) {
        Intrinsics.m151744j(viewGroup, "<this>");
        Intrinsics.m151744j(divView, "divView");
        m122363b(viewGroup, divView);
        viewGroup.removeAllViews();
    }

    /* JADX INFO: renamed from: b */
    public final void m122363b(ViewGroup viewGroup, Div2View divView) {
        Intrinsics.m151744j(viewGroup, "<this>");
        Intrinsics.m151744j(divView, "divView");
        Iterator f180295a = ViewGroupKt.m28099b(viewGroup).getF180295a();
        while (f180295a.hasNext()) {
            DivViewVisitorKt.m122357a(divView.getReleaseViewVisitor$div_release(), (View) f180295a.next());
        }
    }
}
