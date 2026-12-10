package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupMenu;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class ou1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final kd1 f156473a;

    public /* synthetic */ ou1() {
        this(new kd1());
    }

    public ou1(@NotNull kd1 iconsManager) {
        Intrinsics.m151744j(iconsManager, "iconsManager");
        this.f156473a = iconsManager;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final PopupMenu m139542a(@NotNull View view, @NotNull hf0 imageProvider, @NotNull List<du1> items) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(imageProvider, "imageProvider");
        Intrinsics.m151744j(items, "items");
        PopupMenu popupMenu = new PopupMenu(view.getContext(), view, 5);
        this.f156473a.getClass();
        kd1.m138172a(popupMenu);
        Menu menu = popupMenu.getMenu();
        Context context = view.getContext();
        int size = items.size();
        for (int i3 = 0; i3 < size; i3++) {
            du1 du1Var = items.get(i3);
            Intrinsics.m151741g(context);
            Intrinsics.m151741g(menu);
            fu1 fu1VarM135574c = du1Var.m135574c();
            MenuItem menuItemAdd = menu.add(0, i3, i3, fu1VarM135574c.m136465b());
            Intrinsics.m151741g(menuItemAdd);
            menuItemAdd.setIcon(new BitmapDrawable(context.getResources(), imageProvider.mo136987a(fu1VarM135574c.m136464a())));
        }
        return popupMenu;
    }
}
