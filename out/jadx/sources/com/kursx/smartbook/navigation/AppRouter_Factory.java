package com.kursx.smartbook.navigation;

import androidx.fragment.app.FragmentActivity;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.load.DefaultBooks;
import com.kursx.smartbook.p211db.DBHelper;
import com.kursx.smartbook.p211db.repository.DividingRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.PurchasesChecker;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class AppRouter_Factory implements Factory<AppRouter> {

    /* JADX INFO: renamed from: a */
    private final Provider f111290a;

    /* JADX INFO: renamed from: b */
    private final Provider f111291b;

    /* JADX INFO: renamed from: c */
    private final Provider f111292c;

    /* JADX INFO: renamed from: d */
    private final Provider f111293d;

    /* JADX INFO: renamed from: e */
    private final Provider f111294e;

    /* JADX INFO: renamed from: f */
    private final Provider f111295f;

    /* JADX INFO: renamed from: g */
    private final Provider f111296g;

    /* JADX INFO: renamed from: h */
    private final Provider f111297h;

    /* JADX INFO: renamed from: i */
    private final Provider f111298i;

    /* JADX INFO: renamed from: b */
    public static AppRouter m104116b(FragmentActivity fragmentActivity, CoroutineScope coroutineScope, FirebaseRemoteConfig firebaseRemoteConfig, DBHelper dBHelper, FilesManager filesManager, PurchasesChecker purchasesChecker, Preferences preferences, DefaultBooks defaultBooks, DividingRepository dividingRepository) {
        return new AppRouter(fragmentActivity, coroutineScope, firebaseRemoteConfig, dBHelper, filesManager, purchasesChecker, preferences, defaultBooks, dividingRepository);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public AppRouter get() {
        return m104116b((FragmentActivity) this.f111290a.get(), (CoroutineScope) this.f111291b.get(), (FirebaseRemoteConfig) this.f111292c.get(), (DBHelper) this.f111293d.get(), (FilesManager) this.f111294e.get(), (PurchasesChecker) this.f111295f.get(), (Preferences) this.f111296g.get(), (DefaultBooks) this.f111297h.get(), (DividingRepository) this.f111298i.get());
    }
}
