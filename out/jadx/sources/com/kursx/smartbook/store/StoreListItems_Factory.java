package com.kursx.smartbook.store;

import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.QuestionLinksImpl;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.StringResource;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class StoreListItems_Factory implements Factory<StoreListItems> {

    /* JADX INFO: renamed from: a */
    private final Provider f119294a;

    /* JADX INFO: renamed from: b */
    private final Provider f119295b;

    /* JADX INFO: renamed from: c */
    private final Provider f119296c;

    /* JADX INFO: renamed from: d */
    private final Provider f119297d;

    /* JADX INFO: renamed from: e */
    private final Provider f119298e;

    /* JADX INFO: renamed from: f */
    private final Provider f119299f;

    /* JADX INFO: renamed from: b */
    public static StoreListItems m109520b(Preferences preferences, StringResource stringResource, DirectoriesManager directoriesManager, RegionManagerImpl regionManagerImpl, PurchasesChecker purchasesChecker, QuestionLinksImpl questionLinksImpl) {
        return new StoreListItems(preferences, stringResource, directoriesManager, regionManagerImpl, purchasesChecker, questionLinksImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public StoreListItems get() {
        return m109520b((Preferences) this.f119294a.get(), (StringResource) this.f119295b.get(), (DirectoriesManager) this.f119296c.get(), (RegionManagerImpl) this.f119297d.get(), (PurchasesChecker) this.f119298e.get(), (QuestionLinksImpl) this.f119299f.get());
    }
}
