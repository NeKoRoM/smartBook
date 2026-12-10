package com.kursx.smartbook.settings.advanced;

import android.content.Context;
import com.kursx.smartbook.onyx.EInkApi;
import com.kursx.smartbook.p211db.repository.DividingRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.settings.UnnecessaryFilesMigration;
import com.kursx.smartbook.settings.adapter.SettingsAdapter;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.QuestionLinksImpl;
import com.kursx.smartbook.shared.StringResource;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: com.kursx.smartbook.settings.advanced.AdvancedSettingsViewModel_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C28453AdvancedSettingsViewModel_Factory {

    /* JADX INFO: renamed from: a */
    private final Provider f115787a;

    /* JADX INFO: renamed from: b */
    private final Provider f115788b;

    /* JADX INFO: renamed from: c */
    private final Provider f115789c;

    /* JADX INFO: renamed from: d */
    private final Provider f115790d;

    /* JADX INFO: renamed from: e */
    private final Provider f115791e;

    /* JADX INFO: renamed from: f */
    private final Provider f115792f;

    /* JADX INFO: renamed from: g */
    private final Provider f115793g;

    /* JADX INFO: renamed from: h */
    private final Provider f115794h;

    /* JADX INFO: renamed from: i */
    private final Provider f115795i;

    /* JADX INFO: renamed from: j */
    private final Provider f115796j;

    /* JADX INFO: renamed from: k */
    private final Provider f115797k;

    /* JADX INFO: renamed from: l */
    private final Provider f115798l;

    /* JADX INFO: renamed from: m */
    private final Provider f115799m;

    /* JADX INFO: renamed from: b */
    public static AdvancedSettingsViewModel m107063b(Context context, Preferences preferences, EncrDataImpl encrDataImpl, SettingsAdapter settingsAdapter, ABTesting aBTesting, StringResource stringResource, PurchasesChecker purchasesChecker, EInkApi eInkApi, UnnecessaryFilesMigration unnecessaryFilesMigration, DividingRepository dividingRepository, ExportBackupInteractor exportBackupInteractor, ImportBackupInteractor importBackupInteractor, QuestionLinksImpl questionLinksImpl) {
        return new AdvancedSettingsViewModel(context, preferences, encrDataImpl, settingsAdapter, aBTesting, stringResource, purchasesChecker, eInkApi, unnecessaryFilesMigration, dividingRepository, exportBackupInteractor, importBackupInteractor, questionLinksImpl);
    }

    /* JADX INFO: renamed from: a */
    public AdvancedSettingsViewModel m107064a() {
        return m107063b((Context) this.f115787a.get(), (Preferences) this.f115788b.get(), (EncrDataImpl) this.f115789c.get(), (SettingsAdapter) this.f115790d.get(), (ABTesting) this.f115791e.get(), (StringResource) this.f115792f.get(), (PurchasesChecker) this.f115793g.get(), (EInkApi) this.f115794h.get(), (UnnecessaryFilesMigration) this.f115795i.get(), (DividingRepository) this.f115796j.get(), (ExportBackupInteractor) this.f115797k.get(), (ImportBackupInteractor) this.f115798l.get(), (QuestionLinksImpl) this.f115799m.get());
    }
}
