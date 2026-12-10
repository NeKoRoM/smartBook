package com.kursx.smartbook.news;

import android.content.Context;
import com.kursx.smartbook.common.PreferredLanguage;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.RegionManagerImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.serialization.json.Json;

/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class UpdatesPrefs_Factory implements Factory<UpdatesPrefs> {

    /* JADX INFO: renamed from: a */
    private final Provider f111487a;

    /* JADX INFO: renamed from: b */
    private final Provider f111488b;

    /* JADX INFO: renamed from: c */
    private final Provider f111489c;

    /* JADX INFO: renamed from: d */
    private final Provider f111490d;

    /* JADX INFO: renamed from: e */
    private final Provider f111491e;

    /* JADX INFO: renamed from: f */
    private final Provider f111492f;

    /* JADX INFO: renamed from: g */
    private final Provider f111493g;

    /* JADX INFO: renamed from: b */
    public static UpdatesPrefs m104175b(Context context, FirebaseRemoteConfig firebaseRemoteConfig, RegionManagerImpl regionManagerImpl, PreferredLanguage preferredLanguage, PurchasesChecker purchasesChecker, BooksDao booksDao, Json json) {
        return new UpdatesPrefs(context, firebaseRemoteConfig, regionManagerImpl, preferredLanguage, purchasesChecker, booksDao, json);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public UpdatesPrefs get() {
        return m104175b((Context) this.f111487a.get(), (FirebaseRemoteConfig) this.f111488b.get(), (RegionManagerImpl) this.f111489c.get(), (PreferredLanguage) this.f111490d.get(), (PurchasesChecker) this.f111491e.get(), (BooksDao) this.f111492f.get(), (Json) this.f111493g.get());
    }
}
