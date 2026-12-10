package com.bytedance.sdk.openadsdk.utils;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.core.C6740pq;
import java.util.List;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.lu */
/* JADX INFO: loaded from: classes14.dex */
public class C6978lu {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.lu$Sg */
    /* JADX INFO: loaded from: classes8.dex */
    public interface Sg {
        /* JADX INFO: renamed from: Sg */
        void mo59610Sg();

        void YFl();

        void YFl(View view, boolean z2);

        void YFl(boolean z2);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.lu$YFl */
    /* JADX INFO: loaded from: classes10.dex */
    class YFl implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: Sg */
        final /* synthetic */ ViewGroup f67557Sg;
        View YFl = null;

        YFl(ViewGroup viewGroup) {
            this.f67557Sg = viewGroup;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            try {
                Sg sg = (Sg) this.f67557Sg.getTag(520093765);
                if (this.YFl == null) {
                    ViewGroup viewGroup = this.f67557Sg;
                    C6978lu.m60169Sg(viewGroup, sg, (Integer) viewGroup.getTag(520093766));
                    return;
                }
                Rect rect = new Rect();
                this.YFl.getGlobalVisibleRect(rect);
                Rect rect2 = new Rect();
                this.f67557Sg.getGlobalVisibleRect(rect2);
                if (rect.contains(rect2)) {
                    if (sg != null) {
                        sg.YFl(this.f67557Sg, false);
                    }
                    this.f67557Sg.setTag(520093763, Boolean.FALSE);
                } else {
                    if (sg != null) {
                        sg.YFl(this.f67557Sg, true);
                    }
                    this.f67557Sg.setTag(520093763, Boolean.TRUE);
                }
            } catch (Exception e3) {
                ApmHelper.reportCustomError("onGlobalLayout exception " + this.f67557Sg.getTag(520093765), "ViewUtils", e3);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Sg */
    public static void m60169Sg(View view, Sg sg, Integer num) {
        if (sg == null) {
            return;
        }
        if (num == null) {
            num = 0;
        }
        if (YFl(view, num.intValue())) {
            sg.YFl(view, true);
        }
    }

    public static void YFl(final ViewGroup viewGroup, boolean z2, int i3, Sg sg, List<ViewGroup> list) {
        viewGroup.setTag(520093765, sg);
        viewGroup.setTag(520093766, Integer.valueOf(i3));
        if (viewGroup.getTag(520093764) == Boolean.TRUE) {
            return;
        }
        final YFl yFl = new YFl(viewGroup);
        if (list != null && list.size() > 0) {
            for (int i4 = 0; i4 < list.size(); i4++) {
                list.get(i4).setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.lu.1
                    @Override // android.view.ViewGroup.OnHierarchyChangeListener
                    public void onChildViewAdded(View view, View view2) {
                        yFl.YFl = view2;
                    }

                    @Override // android.view.ViewGroup.OnHierarchyChangeListener
                    public void onChildViewRemoved(View view, View view2) {
                        yFl.YFl = null;
                    }
                });
            }
        }
        viewGroup.getViewTreeObserver().addOnGlobalLayoutListener(yFl);
        if (z2) {
            viewGroup.getViewTreeObserver().addOnScrollChangedListener(new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.utils.lu.2
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public void onScrollChanged() {
                    try {
                        Sg sg2 = (Sg) viewGroup.getTag(520093765);
                        ViewGroup viewGroup2 = viewGroup;
                        C6978lu.m60169Sg(viewGroup2, sg2, (Integer) viewGroup2.getTag(520093766));
                    } catch (Exception e3) {
                        ApmHelper.reportCustomError("onScrollChanged exception " + viewGroup.getTag(520093765), "ViewUtils", e3);
                    }
                }
            });
        }
        viewGroup.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.lu.3
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public void onWindowFocusChanged(boolean z3) {
                try {
                    Sg sg2 = (Sg) viewGroup.getTag(520093765);
                    if (sg2 != null) {
                        sg2.YFl(z3);
                        ViewGroup viewGroup2 = viewGroup;
                        C6978lu.m60169Sg(viewGroup2, sg2, (Integer) viewGroup2.getTag(520093766));
                    }
                } catch (Exception e3) {
                    ApmHelper.reportCustomError("onWindowFocusChanged exception " + viewGroup.getTag(520093765), "ViewUtils", e3);
                }
            }
        });
        viewGroup.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.lu.4
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                Sg sg2 = (Sg) viewGroup.getTag(520093765);
                if (sg2 != null) {
                    sg2.YFl();
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                Sg sg2 = (Sg) viewGroup.getTag(520093765);
                if (sg2 != null) {
                    sg2.mo59610Sg();
                }
            }
        });
        viewGroup.setTag(520093764, Boolean.TRUE);
    }

    private static boolean YFl(View view, int i3) {
        return C6740pq.YFl(view, 20, i3);
    }
}
