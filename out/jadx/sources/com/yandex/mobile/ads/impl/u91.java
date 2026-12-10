package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class u91 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final w91 f159159a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final v91 f159160b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final t91 f159161c;

    public /* synthetic */ u91() {
        this(new w91(), new v91(), new t91());
    }

    public u91(@NotNull w91 overlappingViewsProvider, @NotNull v91 overlappingRectsProvider, @NotNull t91 overlappingAreaEvaluator) {
        Intrinsics.m151744j(overlappingViewsProvider, "overlappingViewsProvider");
        Intrinsics.m151744j(overlappingRectsProvider, "overlappingRectsProvider");
        Intrinsics.m151744j(overlappingAreaEvaluator, "overlappingAreaEvaluator");
        this.f159159a = overlappingViewsProvider;
        this.f159160b = overlappingRectsProvider;
        this.f159161c = overlappingAreaEvaluator;
    }

    /* JADX INFO: renamed from: a */
    public final int m141377a(@NotNull View view, @NotNull Rect viewRect) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(viewRect, "viewRect");
        int i3 = wp1.f160607l;
        wp1 wp1VarM142505a = wp1.C22708a.m142505a();
        Context context = view.getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        un1 un1VarM142488a = wp1VarM142505a.m142488a(context);
        if (un1VarM142488a == null || !un1VarM142488a.m141537h0()) {
            return 0;
        }
        this.f159159a.getClass();
        ArrayList<View> overlappingViews = w91.m142360a(view);
        this.f159160b.getClass();
        Intrinsics.m151744j(viewRect, "viewRect");
        Intrinsics.m151744j(overlappingViews, "overlappingViews");
        ArrayList<Rect> arrayList = new ArrayList();
        for (View view2 : overlappingViews) {
            Rect rect = new Rect();
            if (view2.getGlobalVisibleRect(rect)) {
                arrayList.add(rect);
            }
        }
        for (Rect rect2 : arrayList) {
            int i4 = rect2.left;
            int i5 = viewRect.left;
            rect2.left = RangesKt.m151907h(RangesKt.m151903d(i4, i5), viewRect.right);
            int i6 = rect2.top;
            int i7 = viewRect.top;
            rect2.top = RangesKt.m151907h(RangesKt.m151903d(i6, i7), viewRect.bottom);
            int i8 = rect2.right;
            int i9 = viewRect.left;
            rect2.right = RangesKt.m151907h(RangesKt.m151903d(i8, i9), viewRect.right);
            int i10 = rect2.bottom;
            int i11 = viewRect.top;
            rect2.bottom = RangesKt.m151907h(RangesKt.m151903d(i10, i11), viewRect.bottom);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            Rect rect3 = (Rect) obj;
            if (rect3.width() > 0 && rect3.height() > 0) {
                arrayList2.add(obj);
            }
        }
        int size = arrayList2.size();
        List listSubList = arrayList2;
        if (size > 100) {
            listSubList = arrayList2.subList(0, 100);
        }
        this.f159161c.getClass();
        return t91.m141032a(viewRect, listSubList);
    }
}
