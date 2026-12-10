package com.mbridge.msdk.foundation.tools;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.as */
/* JADX INFO: loaded from: classes3.dex */
public final class C16502as {

    /* JADX INFO: renamed from: a */
    private static boolean f123571a;

    /* JADX INFO: renamed from: a */
    private static int m113111a(View view, ViewGroup viewGroup) {
        int i3 = 0;
        while (i3 < viewGroup.getChildCount() && viewGroup.getChildAt(i3) != view) {
            i3++;
        }
        return i3;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m113112a(View view) {
        return !(view != null && (view.getTag() instanceof String) && "mb_wm".equals(view.getTag())) && view.getBackground() != null && view.getBackground().getAlpha() > 127 && view.getAlpha() > 0.5f;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x00fc A[SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static boolean m113113a(View view, int i3) {
        if (view == null) {
            return true;
        }
        if (view.getVisibility() != 0) {
            C16489af.m112967b("ViewUtils", "Banner Judge : Banner's not visible.");
            return true;
        }
        if (view.getAlpha() < 0.5f) {
            C16489af.m112967b("ViewUtils", "Banner Judge : Banner's alpha must set up 50%.");
            return true;
        }
        if (view.getParent() != null && (view.getParent() instanceof ViewGroup) && ((ViewGroup) view.getParent()).getVisibility() != 0) {
            C16489af.m112967b("ViewUtils", "View Judge : View's container is not visible.");
            return true;
        }
        Rect rect = new Rect();
        boolean globalVisibleRect = view.getGlobalVisibleRect(rect);
        boolean z2 = ((float) ((rect.bottom - rect.top) * (rect.right - rect.left))) > ((float) (view.getMeasuredHeight() * view.getMeasuredWidth())) * (i3 == 1 ? 0.0f : 0.5f);
        boolean z3 = globalVisibleRect && z2;
        C16489af.m112967b("ViewUtils", "View Judge : partVisible is " + globalVisibleRect + " halfPercentVisible is " + z2);
        StringBuilder sb = new StringBuilder();
        sb.append("View Judge : totalViewVisible is ");
        sb.append(z3);
        C16489af.m112967b("ViewUtils", sb.toString());
        if (!z3) {
            return true;
        }
        View view2 = view;
        while (view2.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view2.getParent();
            for (int iM113111a = m113111a(view2, viewGroup) + 1; iM113111a < viewGroup.getChildCount(); iM113111a++) {
                View childAt = viewGroup.getChildAt(iM113111a);
                if (childAt.getVisibility() == 0 && m113114a(view, childAt, i3)) {
                    if (childAt instanceof ViewGroup) {
                        ViewGroup viewGroup2 = (ViewGroup) childAt;
                        if (viewGroup2.getChildCount() > 0) {
                            C16489af.m112967b("ViewUtils", "View Judge : Covered by ViewGroup.");
                            boolean zM113115a = m113115a(view, viewGroup2, i3);
                            f123571a = false;
                            if (zM113115a) {
                                return true;
                            }
                        } else if (m113112a(childAt)) {
                            C16489af.m112967b("ViewUtils", "View Judge : View Covered and Cover View is not transparent.");
                            return true;
                        }
                    } else if (m113112a(childAt)) {
                        C16489af.m112967b("ViewUtils", "View Judge : View Covered and Cover View is not transparent.");
                        return true;
                    }
                }
            }
            view2 = viewGroup;
        }
        C16489af.m112967b("ViewUtils", "View Judge : Well done, View is not covered.");
        return false;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m113114a(View view, View view2, int i3) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        Rect rect2 = new Rect();
        view2.getGlobalVisibleRect(rect2);
        if (!Rect.intersects(rect, rect2)) {
            return false;
        }
        int iMin = Math.min(rect.right, rect2.right) - Math.max(rect.left, rect2.left);
        int iMin2 = Math.min(rect.bottom, rect2.bottom) - Math.max(rect.top, rect2.top);
        return (i3 != 1 && (iMin * iMin2) * 2 >= view.getMeasuredHeight() * view.getMeasuredWidth()) || (i3 == 1 && iMin * iMin2 >= view.getMeasuredHeight() * view.getMeasuredWidth());
    }

    /* JADX INFO: renamed from: a */
    private static boolean m113115a(View view, ViewGroup viewGroup, int i3) {
        for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
            C16489af.m112967b("ViewUtils", "View Judge : Start Loop");
            View childAt = viewGroup.getChildAt(i4);
            if (childAt.getVisibility() == 0 && m113114a(view, childAt, i3)) {
                if ((childAt instanceof WebView) && childAt.getVisibility() == 0) {
                    C16489af.m112967b("ViewUtils", "View Judge : View Covered by WebView.");
                    f123571a = true;
                }
                if (m113112a(childAt)) {
                    C16489af.m112967b("ViewUtils", "View Judge : View Covered and Cover ViewGroup is not transparent.");
                    f123571a = true;
                }
                if (f123571a) {
                    break;
                }
                if (childAt instanceof ViewGroup) {
                    m113115a(view, (ViewGroup) childAt, i3);
                }
            }
        }
        return f123571a;
    }
}
