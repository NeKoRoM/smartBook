package ru.yoomoney.sdk.gui.widget.pager;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0011\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000e\u0010\u000bJ\u001f\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u000bJ\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001cR\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010#¨\u0006'"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/pager/RecyclerViewAttacherPagerIndicator;", "Lru/yoomoney/sdk/gui/widget/pager/AttacherPagerIndicator;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "<init>", "(Landroidx/recyclerview/widget/RecyclerView;)V", "Landroid/view/View;", "i", "()Landroid/view/View;", "", "o", "()I", C13832nb.f102296q, "l", CampaignEx.JSON_KEY_AD_K, C14170v8.h.f104147L, "", "offset", "j", "(IF)I", "getCount", "", "a", "(I)V", "Lru/yoomoney/sdk/gui/widget/pager/ScrollListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lru/yoomoney/sdk/gui/widget/pager/ScrollListener;)V", "Landroidx/recyclerview/widget/RecyclerView;", "Lru/yoomoney/sdk/gui/widget/pager/ScrollListener;", "Landroidx/recyclerview/widget/LinearLayoutManager;", "c", "Landroidx/recyclerview/widget/LinearLayoutManager;", "manager", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "I", "measuredChildWidth", "e", "measuredChildHeight", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class RecyclerViewAttacherPagerIndicator implements AttacherPagerIndicator {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final RecyclerView recyclerView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private ScrollListener listener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final LinearLayoutManager manager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private int measuredChildWidth;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private int measuredChildHeight;

    public RecyclerViewAttacherPagerIndicator(RecyclerView recyclerView) {
        Intrinsics.m151744j(recyclerView, "recyclerView");
        this.recyclerView = recyclerView;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.m151742h(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        this.manager = (LinearLayoutManager) layoutManager;
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: ru.yoomoney.sdk.gui.widget.pager.RecyclerViewAttacherPagerIndicator.1
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView v2, int newState) {
                Intrinsics.m151744j(v2, "v");
                ScrollListener scrollListener = RecyclerViewAttacherPagerIndicator.this.listener;
                if (scrollListener != null) {
                    scrollListener.mo166489c(newState);
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView2, int dx, int dy) {
                float fM166508n;
                int measuredHeight;
                Intrinsics.m151744j(recyclerView2, "recyclerView");
                View viewM166503i = RecyclerViewAttacherPagerIndicator.this.m166503i();
                if (viewM166503i == null) {
                    return;
                }
                int childAdapterPosition = recyclerView2.getChildAdapterPosition(viewM166503i);
                if (RecyclerViewAttacherPagerIndicator.this.manager.getOrientation() == 0) {
                    fM166508n = RecyclerViewAttacherPagerIndicator.this.m166509o() - viewM166503i.getX();
                    measuredHeight = viewM166503i.getMeasuredWidth();
                } else {
                    fM166508n = RecyclerViewAttacherPagerIndicator.this.m166508n() - viewM166503i.getY();
                    measuredHeight = viewM166503i.getMeasuredHeight();
                }
                float f3 = fM166508n / measuredHeight;
                double d3 = f3;
                if (0.0d > d3 || d3 > 1.0d || childAdapterPosition >= RecyclerViewAttacherPagerIndicator.this.getCount()) {
                    return;
                }
                int iM166504j = RecyclerViewAttacherPagerIndicator.this.m166504j(childAdapterPosition, f3);
                ScrollListener scrollListener = RecyclerViewAttacherPagerIndicator.this.listener;
                if (scrollListener != null) {
                    scrollListener.mo166488b(iM166504j, f3);
                }
                ScrollListener scrollListener2 = RecyclerViewAttacherPagerIndicator.this.listener;
                if (scrollListener2 != null) {
                    scrollListener2.mo166487a(iM166504j);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:16:0x003e A[PHI: r6
      0x003e: PHI (r6v3 float) = (r6v2 float), (r6v4 float) binds: [B:20:0x0057, B:15:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: i */
    public final View m166503i() {
        float y2;
        if (getCount() == 0) {
            return null;
        }
        int childCount = this.recyclerView.getChildCount();
        int i3 = Integer.MAX_VALUE;
        View view = null;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = this.manager.getChildAt(i4);
            if (childAt == null) {
                return null;
            }
            if (this.manager.getOrientation() == 0) {
                y2 = childAt.getX();
                float measuredWidth = childAt.getMeasuredWidth() + y2;
                if (measuredWidth < i3 && measuredWidth >= m166509o()) {
                    i3 = (int) y2;
                    view = childAt;
                }
            } else {
                y2 = childAt.getY();
                float measuredHeight = childAt.getMeasuredHeight() + y2;
                if (measuredHeight < i3 && measuredHeight >= m166508n()) {
                    i3 = (int) y2;
                    view = childAt;
                }
            }
        }
        return view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final int m166504j(int position, float offset) {
        return ((double) offset) >= 0.5d ? position + 1 : position;
    }

    /* JADX INFO: renamed from: k */
    private final int m166505k() {
        if (this.measuredChildHeight == 0) {
            int childCount = this.recyclerView.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = this.recyclerView.getChildAt(i3);
                if (childAt.getMeasuredHeight() != 0) {
                    this.measuredChildWidth = childAt.getMeasuredHeight();
                    return this.measuredChildHeight;
                }
            }
        }
        return this.measuredChildHeight;
    }

    /* JADX INFO: renamed from: l */
    private final int m166506l() {
        if (this.measuredChildWidth == 0) {
            int childCount = this.recyclerView.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = this.recyclerView.getChildAt(i3);
                if (childAt.getMeasuredWidth() != 0) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    this.measuredChildWidth = measuredWidth;
                    return measuredWidth;
                }
            }
        }
        return this.measuredChildWidth;
    }

    /* JADX INFO: renamed from: m */
    private static final int m166507m(RecyclerViewAttacherPagerIndicator recyclerViewAttacherPagerIndicator) {
        return recyclerViewAttacherPagerIndicator.manager.getItemCount();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public final int m166508n() {
        return ((this.recyclerView.getMeasuredHeight() - m166505k()) / 2) + m166505k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public final int m166509o() {
        return (this.recyclerView.getMeasuredWidth() - m166506l()) / 2;
    }

    @Override // ru.yoomoney.sdk.gui.widget.pager.AttacherPagerIndicator
    /* JADX INFO: renamed from: a */
    public void mo166474a(int position) {
        this.recyclerView.scrollToPosition(position);
    }

    @Override // ru.yoomoney.sdk.gui.widget.pager.AttacherPagerIndicator
    /* JADX INFO: renamed from: b */
    public void mo166475b(ScrollListener listener) {
        Intrinsics.m151744j(listener, "listener");
        this.listener = listener;
    }

    @Override // ru.yoomoney.sdk.gui.widget.pager.AttacherPagerIndicator
    public int getCount() {
        return m166507m(this);
    }
}
