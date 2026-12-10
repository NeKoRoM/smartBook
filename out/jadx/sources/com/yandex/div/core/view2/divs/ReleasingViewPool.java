package com.yandex.div.core.view2.divs;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.yandex.div.core.view2.divs.widgets.DivViewVisitorKt;
import com.yandex.div.core.view2.divs.widgets.ReleaseViewVisitor;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010#\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/ReleasingViewPool;", "Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;", "Lcom/yandex/div/core/view2/divs/widgets/ReleaseViewVisitor;", "releaseViewVisitor", "<init>", "(Lcom/yandex/div/core/view2/divs/widgets/ReleaseViewVisitor;)V", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "scrap", "", CampaignEx.JSON_KEY_AD_K, "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V", "", "viewType", "h", "(I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "c", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div/core/view2/divs/widgets/ReleaseViewVisitor;", "", "e", "Ljava/util/Set;", "viewsSet", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class ReleasingViewPool extends RecyclerView.RecycledViewPool {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final ReleaseViewVisitor releaseViewVisitor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Set viewsSet;

    public ReleasingViewPool(ReleaseViewVisitor releaseViewVisitor) {
        Intrinsics.m151744j(releaseViewVisitor, "releaseViewVisitor");
        this.releaseViewVisitor = releaseViewVisitor;
        this.viewsSet = new LinkedHashSet();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    /* JADX INFO: renamed from: c */
    public void mo40045c() {
        super.mo40045c();
        for (RecyclerView.ViewHolder viewHolder : this.viewsSet) {
            ReleaseViewVisitor releaseViewVisitor = this.releaseViewVisitor;
            View view = viewHolder.itemView;
            Intrinsics.m151743i(view, "viewHolder.itemView");
            DivViewVisitorKt.m122357a(releaseViewVisitor, view);
        }
        this.viewsSet.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    /* JADX INFO: renamed from: h */
    public RecyclerView.ViewHolder mo40050h(int viewType) {
        RecyclerView.ViewHolder viewHolderMo40050h = super.mo40050h(viewType);
        if (viewHolderMo40050h == null) {
            return null;
        }
        this.viewsSet.remove(viewHolderMo40050h);
        return viewHolderMo40050h;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.RecycledViewPool
    /* JADX INFO: renamed from: k */
    public void mo40052k(RecyclerView.ViewHolder scrap) {
        super.mo40052k(scrap);
        if (scrap != null) {
            this.viewsSet.add(scrap);
        }
    }
}
