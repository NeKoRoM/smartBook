package com.yandex.metrica.impl.p356ob;

import android.app.WallpaperManager;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.V2 */
/* JADX INFO: loaded from: classes2.dex */
final class C20370V2<T, R> implements InterfaceC20415Wm<WallpaperManager, Integer> {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ int f146464a;

    C20370V2(int i3) {
        this.f146464a = i3;
    }

    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20415Wm
    /* JADX INFO: renamed from: a */
    public Integer mo130323a(WallpaperManager wallpaperManager) {
        return Integer.valueOf(wallpaperManager.getWallpaperId(this.f146464a));
    }
}
