package com.yandex.div.internal.widget.tabs;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.customview.widget.ViewDragHelper;
import androidx.viewpager.widget.ViewPager;
import com.yandex.div.internal.util.NestedHorizontalScrollCompanion;
import com.yandex.div.internal.widget.OnInterceptTouchEventListener;
import com.yandex.div.internal.widget.OnInterceptTouchEventListenerHost;
import java.util.Set;

/* JADX INFO: loaded from: classes11.dex */
public class ScrollableViewPager extends RtlViewPager implements OnInterceptTouchEventListenerHost {

    /* JADX INFO: renamed from: o0 */
    private final NestedHorizontalScrollCompanion f136235o0;

    /* JADX INFO: renamed from: p0 */
    private ViewDragHelper f136236p0;

    /* JADX INFO: renamed from: q0 */
    private boolean f136237q0;

    /* JADX INFO: renamed from: r0 */
    private boolean f136238r0;

    /* JADX INFO: renamed from: s0 */
    private boolean f136239s0;

    /* JADX INFO: renamed from: t0 */
    private boolean f136240t0;

    /* JADX INFO: renamed from: u0 */
    private Set f136241u0;

    /* JADX INFO: renamed from: v0 */
    private OnInterceptTouchEventListener f136242v0;

    public ScrollableViewPager(Context context) {
        this(context, null);
    }

    public ScrollableViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f136235o0 = new NestedHorizontalScrollCompanion((ViewPager) this);
        this.f136237q0 = true;
        this.f136238r0 = true;
        this.f136239s0 = false;
        this.f136240t0 = false;
    }

    /* JADX INFO: renamed from: Y */
    private boolean m124104Y(MotionEvent motionEvent) {
        if (!this.f136238r0 && this.f136236p0 != null) {
            if ((motionEvent.getAction() & 255) == 0) {
                this.f136239s0 = false;
            }
            this.f136236p0.m28917H(motionEvent);
        }
        Set set = this.f136241u0;
        if (set != null) {
            this.f136240t0 = this.f136237q0 && set.contains(Integer.valueOf(getCurrentItem()));
        }
        return (this.f136239s0 || this.f136240t0 || !this.f136237q0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        this.f136235o0.m123547c(motionEvent);
        return zDispatchTouchEvent;
    }

    @Nullable
    public OnInterceptTouchEventListener getOnInterceptTouchEventListener() {
        return this.f136242v0;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        OnInterceptTouchEventListener onInterceptTouchEventListener = this.f136242v0;
        return (onInterceptTouchEventListener != null ? onInterceptTouchEventListener.mo122361a(this, motionEvent) : false) || (m124104Y(motionEvent) && super.onInterceptTouchEvent(motionEvent));
    }

    @Override // android.view.View
    protected void onScrollChanged(int i3, int i4, int i5, int i6) {
        super.onScrollChanged(i3, i4, i5, i6);
        this.f136235o0.m123546b();
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return m124104Y(motionEvent) && super.onTouchEvent(motionEvent);
    }

    public void setDisabledScrollPages(@Nullable Set<Integer> set) {
        this.f136241u0 = set;
    }

    public void setEdgeScrollEnabled(boolean z2) {
        this.f136238r0 = z2;
        if (z2) {
            return;
        }
        ViewDragHelper viewDragHelperM28904p = ViewDragHelper.m28904p(this, new ViewDragHelper.Callback() { // from class: com.yandex.div.internal.widget.tabs.ScrollableViewPager.1
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: f */
            public void mo28941f(int i3, int i4) {
                super.mo28941f(i3, i4);
                ScrollableViewPager scrollableViewPager = ScrollableViewPager.this;
                boolean z3 = true;
                if ((i3 & 2) == 0 && (i3 & 1) == 0) {
                    z3 = false;
                }
                scrollableViewPager.f136239s0 = z3;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /* JADX INFO: renamed from: m */
            public boolean mo28948m(View view, int i3) {
                return false;
            }
        });
        this.f136236p0 = viewDragHelperM28904p;
        viewDragHelperM28904p.m28920O(3);
    }

    public void setOnInterceptTouchEventListener(@Nullable OnInterceptTouchEventListener onInterceptTouchEventListener) {
        this.f136242v0 = onInterceptTouchEventListener;
    }

    public void setScrollEnabled(boolean z2) {
        this.f136237q0 = z2;
    }
}
