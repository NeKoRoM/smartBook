package ru.yoomoney.sdk.gui.widget;

import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.core.view.GestureDetectorCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager.widget.ViewPager;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class RefreshLayout extends SwipeRefreshLayout {

    /* JADX INFO: renamed from: U */
    private final GestureDetectorCompat f190352U;

    /* JADX INFO: renamed from: V */
    final List f190353V;

    /* JADX INFO: renamed from: W */
    MotionEvent f190354W;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.gui.widget.RefreshLayout$1 */
    /* JADX INFO: loaded from: classes8.dex */
    class ViewGroupOnHierarchyChangeListenerC269401 implements ViewGroup.OnHierarchyChangeListener {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ RefreshLayout f190355b;

        /* JADX INFO: renamed from: a */
        private void m166329a(ViewGroup viewGroup) {
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                onChildViewAdded(viewGroup, viewGroup.getChildAt(i3));
            }
        }

        /* JADX INFO: renamed from: b */
        private boolean m166330b(View view) {
            return (view instanceof ScrollView) || (view instanceof RecyclerView) || (view instanceof ViewPager);
        }

        /* JADX INFO: renamed from: c */
        private void m166331c(ViewGroup viewGroup) {
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                onChildViewRemoved(viewGroup, viewGroup.getChildAt(i3));
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewAdded(View view, View view2) {
            if (m166330b(view2)) {
                this.f190355b.f190353V.add(view2);
            }
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                viewGroup.setOnHierarchyChangeListener(this);
                m166329a(viewGroup);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public void onChildViewRemoved(View view, View view2) {
            if (m166330b(view2)) {
                this.f190355b.f190353V.remove(view2);
            }
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                viewGroup.setOnHierarchyChangeListener(null);
                m166331c(viewGroup);
            }
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private final class GestureListener extends GestureDetector.SimpleOnGestureListener {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ RefreshLayout f190356b;

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            this.f190356b.f190354W = motionEvent;
            return super.onDown(motionEvent);
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f3, float f4) {
            this.f190356b.f190354W = null;
            if (Math.abs(f3) > Math.abs(f4)) {
                return this.f190356b.m166328z(motionEvent, false);
            }
            return f4 < 0.0f && this.f190356b.m166328z(motionEvent, true);
        }
    }

    /* JADX INFO: renamed from: A */
    private static boolean m166326A(View view) {
        return view.canScrollHorizontally(-1) || view.canScrollHorizontally(1);
    }

    /* JADX INFO: renamed from: B */
    private static boolean m166327B(View view) {
        return view.canScrollVertically(-1);
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout
    /* JADX INFO: renamed from: c */
    public boolean mo40826c() {
        MotionEvent motionEvent = this.f190354W;
        return motionEvent == null ? super.mo40826c() : m166328z(motionEvent, true);
    }

    @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !this.f190352U.m27750a(motionEvent) && super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: z */
    boolean m166328z(MotionEvent motionEvent, boolean z2) {
        boolean zM166327B = false;
        for (View view : this.f190353V) {
            Rect rect = new Rect();
            view.getGlobalVisibleRect(rect);
            if (rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                zM166327B |= z2 ? m166327B(view) : m166326A(view);
            }
        }
        return zM166327B;
    }
}
