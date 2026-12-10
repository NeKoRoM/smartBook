package com.yandex.mobile.ads.impl;

import android.view.MenuItem;
import android.widget.PopupMenu;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
public final class iu1 implements PopupMenu.OnMenuItemClickListener {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final qz1 f153923a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final uz0 f153924b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final List<du1> f153925c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final k01 f153926d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final g41 f153927e;

    public iu1(@NotNull qz1 trackingUrlHandler, @NotNull uz0 clickReporterCreator, @NotNull List<du1> items, @NotNull k01 nativeAdEventController, @NotNull g41 nativeOpenUrlHandlerCreator) {
        Intrinsics.m151744j(trackingUrlHandler, "trackingUrlHandler");
        Intrinsics.m151744j(clickReporterCreator, "clickReporterCreator");
        Intrinsics.m151744j(items, "items");
        Intrinsics.m151744j(nativeAdEventController, "nativeAdEventController");
        Intrinsics.m151744j(nativeOpenUrlHandlerCreator, "nativeOpenUrlHandlerCreator");
        this.f153923a = trackingUrlHandler;
        this.f153924b = clickReporterCreator;
        this.f153925c = items;
        this.f153926d = nativeAdEventController;
        this.f153927e = nativeOpenUrlHandlerCreator;
    }

    @Override // android.widget.PopupMenu.OnMenuItemClickListener
    public final boolean onMenuItemClick(@NotNull MenuItem menuItem) {
        Intrinsics.m151744j(menuItem, "menuItem");
        int itemId = menuItem.getItemId();
        if (itemId >= this.f153925c.size()) {
            return true;
        }
        du1 du1Var = this.f153925c.get(itemId);
        fn0 fn0VarM135572a = du1Var.m135572a();
        f41 f41VarM136587a = this.f153927e.m136587a(this.f153924b.m141803a(du1Var.m135573b(), "social_action"));
        this.f153926d.m137889a(fn0VarM135572a);
        this.f153923a.m140208a(fn0VarM135572a.m136249d());
        String strM136250e = fn0VarM135572a.m136250e();
        if (strM136250e == null || strM136250e.length() == 0) {
            return true;
        }
        f41VarM136587a.mo135475a(strM136250e);
        return true;
    }
}
