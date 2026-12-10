package com.yandex.mobile.ads.impl;

import android.view.MenuItem;
import android.widget.PopupMenu;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class ld1 implements PopupMenu.OnMenuItemClickListener {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22428s8 f155051a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final List<t60.C22486a> f155052b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ij1 f155053c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final k01 f155054d;

    public ld1(@NotNull C22428s8 adTracker, @NotNull List<t60.C22486a> items, @NotNull ij1 reporter, @NotNull k01 nativeAdEventController) {
        Intrinsics.m151744j(adTracker, "adTracker");
        Intrinsics.m151744j(items, "items");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(nativeAdEventController, "nativeAdEventController");
        this.f155051a = adTracker;
        this.f155052b = items;
        this.f155053c = reporter;
        this.f155054d = nativeAdEventController;
    }

    @Override // android.widget.PopupMenu.OnMenuItemClickListener
    public final boolean onMenuItemClick(@NotNull MenuItem menuItem) {
        Intrinsics.m151744j(menuItem, "menuItem");
        int itemId = menuItem.getItemId();
        if (itemId >= this.f155052b.size()) {
            return true;
        }
        this.f155051a.m140665a(this.f155052b.get(itemId).m141019b());
        this.f155053c.mo137494a(dj1.EnumC21483b.f151531E);
        this.f155054d.mo137676a();
        return true;
    }
}
