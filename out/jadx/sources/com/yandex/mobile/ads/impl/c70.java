package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.Menu;
import android.widget.ImageView;
import android.widget.PopupMenu;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class c70 {
    @NotNull
    /* JADX INFO: renamed from: a */
    public static PopupMenu m134733a(@NotNull Context context, @NotNull ImageView view, @NotNull List items) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(items, "items");
        PopupMenu popupMenu = new PopupMenu(context, view, 5);
        Menu menu = popupMenu.getMenu();
        Iterator it = items.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            menu.add(0, i3, 0, ((t60.C22486a) it.next()).m141018a());
            i3++;
        }
        return popupMenu;
    }
}
