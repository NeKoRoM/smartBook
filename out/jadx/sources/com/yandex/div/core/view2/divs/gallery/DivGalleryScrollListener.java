package com.yandex.div.core.view2.divs.gallery;

import android.view.View;
import androidx.core.view.ViewGroupKt;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.core.view2.BindingContext;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div.core.view2.DivVisibilityActionTracker;
import com.yandex.div.core.view2.divs.widgets.DivRecyclerView;
import com.yandex.div.internal.core.DivItemBuilderResult;
import com.yandex.div2.Div;
import com.yandex.div2.DivGallery;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010(\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010%R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\"\u00104\u001a\u00020-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u00065"}, m150671d2 = {"Lcom/yandex/div/core/view2/divs/gallery/DivGalleryScrollListener;", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "Lcom/yandex/div/core/view2/BindingContext;", "bindingContext", "Lcom/yandex/div/core/view2/divs/widgets/DivRecyclerView;", "recycler", "Lcom/yandex/div/core/view2/divs/gallery/DivGalleryItemHelper;", "galleryItemHelper", "Lcom/yandex/div2/DivGallery;", "galleryDiv", "<init>", "(Lcom/yandex/div/core/view2/BindingContext;Lcom/yandex/div/core/view2/divs/widgets/DivRecyclerView;Lcom/yandex/div/core/view2/divs/gallery/DivGalleryItemHelper;Lcom/yandex/div2/DivGallery;)V", "", "a", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "newState", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", "dx", "dy", "onScrolled", "(Landroidx/recyclerview/widget/RecyclerView;II)V", "Lcom/yandex/div/core/view2/BindingContext;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/yandex/div/core/view2/divs/widgets/DivRecyclerView;", "c", "Lcom/yandex/div/core/view2/divs/gallery/DivGalleryItemHelper;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/yandex/div2/DivGallery;", "Lcom/yandex/div/core/view2/Div2View;", "e", "Lcom/yandex/div/core/view2/Div2View;", "divView", "f", "I", "minimumSignificantDx", "g", "totalDelta", "", "h", "Z", "alreadyLogged", "", "i", "Ljava/lang/String;", "getDirection", "()Ljava/lang/String;", "setDirection", "(Ljava/lang/String;)V", "direction", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class DivGalleryScrollListener extends RecyclerView.OnScrollListener {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final BindingContext bindingContext;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final DivRecyclerView recycler;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final DivGalleryItemHelper galleryItemHelper;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final DivGallery galleryDiv;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Div2View divView;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final int minimumSignificantDx;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int totalDelta;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean alreadyLogged;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private String direction;

    public DivGalleryScrollListener(BindingContext bindingContext, DivRecyclerView recycler, DivGalleryItemHelper galleryItemHelper, DivGallery galleryDiv) {
        Intrinsics.m151744j(bindingContext, "bindingContext");
        Intrinsics.m151744j(recycler, "recycler");
        Intrinsics.m151744j(galleryItemHelper, "galleryItemHelper");
        Intrinsics.m151744j(galleryDiv, "galleryDiv");
        this.bindingContext = bindingContext;
        this.recycler = recycler;
        this.galleryItemHelper = galleryItemHelper;
        this.galleryDiv = galleryDiv;
        Div2View divView = bindingContext.getDivView();
        this.divView = divView;
        this.minimumSignificantDx = divView.getConfig().mo120084a();
        this.direction = "next";
    }

    /* JADX INFO: renamed from: a */
    private final void m122076a() {
        DivVisibilityActionTracker divVisibilityActionTrackerMo120167F = this.divView.getDiv2Component().mo120167F();
        Intrinsics.m151743i(divVisibilityActionTrackerMo120167F, "divView.div2Component.visibilityActionTracker");
        divVisibilityActionTrackerMo120167F.m121175y(SequencesKt.m157807O(ViewGroupKt.m28099b(this.recycler)));
        for (View view : ViewGroupKt.m28099b(this.recycler)) {
            int childAdapterPosition = this.recycler.getChildAdapterPosition(view);
            if (childAdapterPosition != -1) {
                RecyclerView.Adapter adapter = this.recycler.getAdapter();
                Intrinsics.m151742h(adapter, "null cannot be cast to non-null type com.yandex.div.core.view2.divs.gallery.DivGalleryAdapter");
                divVisibilityActionTrackerMo120167F.m121172q(this.bindingContext, view, ((DivItemBuilderResult) ((DivGalleryAdapter) adapter).getVisibleItems().get(childAdapterPosition)).m123281c());
            }
        }
        Map mapM121171n = divVisibilityActionTrackerMo120167F.m121171n();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapM121171n.entrySet()) {
            if (!SequencesKt.m157812o(ViewGroupKt.m28099b(this.recycler), entry.getKey())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            divVisibilityActionTrackerMo120167F.m121173r(this.bindingContext, (View) entry2.getKey(), (Div) entry2.getValue());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
        Intrinsics.m151744j(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, newState);
        if (newState == 1) {
            this.alreadyLogged = false;
        }
        if (newState == 0) {
            this.divView.getDiv2Component().mo120174g().mo119953i(this.divView, this.bindingContext.getExpressionResolver(), this.galleryDiv, this.galleryItemHelper.mo39741l(), this.galleryItemHelper.mo39758w(), this.direction);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
        Intrinsics.m151744j(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, dx, dy);
        int iMo39744n = this.minimumSignificantDx;
        if (iMo39744n <= 0) {
            iMo39744n = this.galleryItemHelper.mo39744n() / 20;
        }
        int iAbs = this.totalDelta + Math.abs(dx) + Math.abs(dy);
        this.totalDelta = iAbs;
        if (iAbs > iMo39744n) {
            this.totalDelta = 0;
            if (!this.alreadyLogged) {
                this.alreadyLogged = true;
                this.divView.getDiv2Component().mo120174g().mo119955k(this.divView);
                this.direction = (dx > 0 || dy > 0) ? "next" : "back";
            }
            m122076a();
        }
    }
}
