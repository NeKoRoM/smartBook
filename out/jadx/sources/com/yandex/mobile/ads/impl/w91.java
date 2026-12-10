package com.yandex.mobile.ads.impl;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class w91 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v4, types: [android.view.View, android.view.ViewGroup, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.view.View] */
    @NotNull
    /* JADX INFO: renamed from: a */
    public static ArrayList m142360a(@NotNull View view) {
        Intrinsics.m151744j(view, "view");
        ArrayList arrayList = new ArrayList();
        int i3 = w92.f160460b;
        Intrinsics.m151744j(view, "view");
        ViewParent parent = view.getParent();
        ?? r3 = view;
        ?? view2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        while (view2 != 0) {
            int childCount = view2.getChildCount();
            for (int iIndexOfChild = view2.indexOfChild(r3) + 1; iIndexOfChild < childCount; iIndexOfChild++) {
                View childAt = view2.getChildAt(iIndexOfChild);
                Intrinsics.m151741g(childAt);
                arrayList.addAll(m142361b(childAt));
            }
            Intrinsics.m151744j(view2, "view");
            ViewParent parent2 = view2.getParent();
            ViewGroup viewGroup = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            r3 = view2;
            view2 = viewGroup;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (view.getZ() <= ((View) obj).getZ()) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: b */
    private static List m142361b(View view) {
        List listC = CollectionsKt.m151031c();
        if (!w92.m142375d(view)) {
            if (!(view instanceof ViewGroup) || w92.m142376e(view)) {
                listC.add(view);
            } else {
                ViewGroup viewGroup = (ViewGroup) view;
                List listC2 = CollectionsKt.m151031c();
                int childCount = viewGroup.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = viewGroup.getChildAt(i3);
                    Intrinsics.m151741g(childAt);
                    listC2.addAll(m142361b(childAt));
                }
                listC.addAll(CollectionsKt.m151029a(listC2));
            }
        }
        return CollectionsKt.m151029a(listC);
    }
}
