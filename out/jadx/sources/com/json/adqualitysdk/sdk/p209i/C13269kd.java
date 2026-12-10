package com.json.adqualitysdk.sdk.p209i;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.kd */
/* JADX INFO: loaded from: classes3.dex */
public final class C13269kd {

    /* JADX INFO: renamed from: ﾒ */
    private static Rect f99027 = new Rect();

    /* JADX INFO: renamed from: ﻐ */
    public static <E extends View> E m93277(Activity activity, Class<E> cls, int i3, List<String> list, String str) {
        ArrayList arrayList = new ArrayList();
        m93288(activity, cls, i3, str, true, false, null, list, arrayList);
        if (arrayList.size() > 0) {
            return (E) arrayList.get(0);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ﻐ */
    public static <E extends View> void m93278(View view, Class<E> cls, String str, boolean z2, boolean z3, List<Integer> list, List<String> list2, List<E> list3) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                View childAt = viewGroup.getChildAt(i3);
                if (m93286(childAt, cls, str, list, list2)) {
                    list3.add(childAt);
                    if (z2) {
                        return;
                    }
                    if (z3) {
                        m93278(childAt, cls, str, z2, z3, list, list2, list3);
                    }
                } else {
                    m93278(childAt, cls, str, z2, z3, list, list2, list3);
                    if (list3 != 0 && list3.size() > 0 && z2) {
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ﻛ */
    public static Activity m93279(View view) {
        if (view != null) {
            View view2 = view;
            while (view2.getId() != 16908290 && (view2.getParent() instanceof View)) {
                view2 = (View) view2.getParent();
            }
            for (Context context = view2.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                if (context instanceof Activity) {
                    return (Activity) context;
                }
            }
            View viewFindViewById = view.findViewById(R.id.content);
            if (viewFindViewById != null && (viewFindViewById.getContext() instanceof Activity)) {
                return (Activity) viewFindViewById.getContext();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ﻛ */
    public static View m93280(Activity activity) {
        return activity.findViewById(R.id.content);
    }

    /* JADX INFO: renamed from: ﻛ */
    public static <E extends View> void m93281(Activity activity, Class<E> cls, boolean z2, List<Integer> list, List<String> list2, List<E> list3) {
        m93288(activity, cls, -1, null, false, z2, list, list2, list3);
    }

    /* JADX INFO: renamed from: ﻛ */
    private static <E extends View> void m93282(View view, Class<E> cls, String str, boolean z2, boolean z3, List<Integer> list, List<String> list2, List<E> list3) {
        View view2 = view;
        while (view2.getParent() != null && (view2.getParent() instanceof ViewGroup)) {
            view2 = (View) view2.getParent();
        }
        m93278(view2, cls, str, z2, z3, list, list2, list3);
    }

    /* JADX INFO: renamed from: ﻛ */
    public static <E extends View> void m93283(View view, Class<E> cls, boolean z2, boolean z3, List<Integer> list, List<String> list2, List<E> list3) {
        m93278(view, cls, null, z2, z3, list, list2, list3);
    }

    /* JADX INFO: renamed from: ｋ */
    public static View m93284(View view) {
        while (view.getParent() instanceof View) {
            view = (View) view.getParent();
        }
        return view;
    }

    /* JADX INFO: renamed from: ｋ */
    private static boolean m93285(List list) {
        return list == null || list.isEmpty();
    }

    /* JADX INFO: renamed from: ﾇ */
    public static <E extends View> boolean m93286(View view, Class<E> cls, String str, List<Integer> list, List<String> list2) {
        if (!cls.isInstance(view)) {
            return false;
        }
        if ((m93285(list) || list.contains(Integer.valueOf(view.getId()))) && !m93290(list2, view)) {
            return str == null || view.getClass().getName().startsWith(str);
        }
        return false;
    }

    /* JADX INFO: renamed from: ﾒ */
    public static <E extends View> E m93287(View view, Class<E> cls, boolean z2) {
        ArrayList arrayList = new ArrayList();
        m93283(view, cls, true, z2, null, null, arrayList);
        if (arrayList.isEmpty()) {
            return null;
        }
        return (E) arrayList.get(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ﾒ */
    public static <E extends View> void m93288(Activity activity, Class<E> cls, int i3, String str, boolean z2, boolean z3, List<Integer> list, List<String> list2, List<E> list3) {
        if (i3 != -1) {
            View viewFindViewById = activity.findViewById(i3);
            if (cls.isInstance(viewFindViewById)) {
                list3.add(viewFindViewById);
                if (z2) {
                    return;
                }
            }
            m93278(viewFindViewById, cls, str, z2, z3, list, list2, list3);
            if (list3.size() > 0 && z2) {
                return;
            }
        }
        View viewFindViewById2 = activity.findViewById(R.id.content);
        if (viewFindViewById2 != null) {
            m93282(viewFindViewById2, cls, str, z2, z3, list, list2, list3);
        }
    }

    /* JADX INFO: renamed from: ﾒ */
    public static boolean m93289(View view) {
        view.getHitRect(f99027);
        return view.getGlobalVisibleRect(f99027);
    }

    /* JADX INFO: renamed from: ﾒ */
    private static boolean m93290(List<String> list, View view) {
        return list != null && list.contains(view.getClass().getName());
    }
}
