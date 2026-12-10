package com.kursx.smartbook.home.adapter;

import com.kursx.smartbook.p211db.ThumbnailDrawer;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.interfaces.BookSitesInitializer;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class HomeAdapter_Factory implements Factory<HomeAdapter> {

    /* JADX INFO: renamed from: a */
    private final Provider f109899a;

    /* JADX INFO: renamed from: b */
    private final Provider f109900b;

    /* JADX INFO: renamed from: c */
    private final Provider f109901c;

    /* JADX INFO: renamed from: d */
    private final Provider f109902d;

    /* JADX INFO: renamed from: b */
    public static HomeAdapter m103181b(ThumbnailDrawer thumbnailDrawer, BookSitesInitializer bookSitesInitializer, PurchasesChecker purchasesChecker, StringResource stringResource) {
        return new HomeAdapter(thumbnailDrawer, bookSitesInitializer, purchasesChecker, stringResource);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public HomeAdapter get() {
        return m103181b((ThumbnailDrawer) this.f109899a.get(), (BookSitesInitializer) this.f109900b.get(), (PurchasesChecker) this.f109901c.get(), (StringResource) this.f109902d.get());
    }
}
