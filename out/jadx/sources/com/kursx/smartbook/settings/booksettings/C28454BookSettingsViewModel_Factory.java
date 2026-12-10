package com.kursx.smartbook.settings.booksettings;

import android.content.Context;
import androidx.p504lifecycle.SavedStateHandle;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.settings.adapter.SettingsAdapter;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.QuestionLinksImpl;
import com.kursx.smartbook.shared.StringResource;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: com.kursx.smartbook.settings.booksettings.BookSettingsViewModel_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C28454BookSettingsViewModel_Factory {

    /* JADX INFO: renamed from: a */
    private final Provider f115973a;

    /* JADX INFO: renamed from: b */
    private final Provider f115974b;

    /* JADX INFO: renamed from: c */
    private final Provider f115975c;

    /* JADX INFO: renamed from: d */
    private final Provider f115976d;

    /* JADX INFO: renamed from: e */
    private final Provider f115977e;

    /* JADX INFO: renamed from: f */
    private final Provider f115978f;

    /* JADX INFO: renamed from: g */
    private final Provider f115979g;

    /* JADX INFO: renamed from: h */
    private final Provider f115980h;

    /* JADX INFO: renamed from: b */
    public static BookSettingsViewModel m107184b(Context context, PurchasesChecker purchasesChecker, StringResource stringResource, Preferences preferences, SettingsAdapter settingsAdapter, FilesManager filesManager, QuestionLinksImpl questionLinksImpl, DatabaseHelper databaseHelper, SavedStateHandle savedStateHandle) {
        return new BookSettingsViewModel(context, purchasesChecker, stringResource, preferences, settingsAdapter, filesManager, questionLinksImpl, databaseHelper, savedStateHandle);
    }

    /* JADX INFO: renamed from: a */
    public BookSettingsViewModel m107185a(SavedStateHandle savedStateHandle) {
        return m107184b((Context) this.f115973a.get(), (PurchasesChecker) this.f115974b.get(), (StringResource) this.f115975c.get(), (Preferences) this.f115976d.get(), (SettingsAdapter) this.f115977e.get(), (FilesManager) this.f115978f.get(), (QuestionLinksImpl) this.f115979g.get(), (DatabaseHelper) this.f115980h.get(), savedStateHandle);
    }
}
