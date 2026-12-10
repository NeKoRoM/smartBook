package com.kursx.smartbook.settings.pronunciation;

import android.content.Context;
import androidx.p504lifecycle.SavedStateHandle;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.settings.adapter.SettingsAdapter;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.QuestionLinksImpl;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.TTS;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: com.kursx.smartbook.settings.pronunciation.PronunciationSettingsViewModel_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C28456PronunciationSettingsViewModel_Factory {

    /* JADX INFO: renamed from: a */
    private final Provider f116312a;

    /* JADX INFO: renamed from: b */
    private final Provider f116313b;

    /* JADX INFO: renamed from: c */
    private final Provider f116314c;

    /* JADX INFO: renamed from: d */
    private final Provider f116315d;

    /* JADX INFO: renamed from: e */
    private final Provider f116316e;

    /* JADX INFO: renamed from: f */
    private final Provider f116317f;

    /* JADX INFO: renamed from: g */
    private final Provider f116318g;

    /* JADX INFO: renamed from: b */
    public static PronunciationSettingsViewModel m107404b(Context context, Preferences preferences, SettingsAdapter settingsAdapter, StringResource stringResource, PurchasesChecker purchasesChecker, TTS tts, QuestionLinksImpl questionLinksImpl, SavedStateHandle savedStateHandle) {
        return new PronunciationSettingsViewModel(context, preferences, settingsAdapter, stringResource, purchasesChecker, tts, questionLinksImpl, savedStateHandle);
    }

    /* JADX INFO: renamed from: a */
    public PronunciationSettingsViewModel m107405a(SavedStateHandle savedStateHandle) {
        return m107404b((Context) this.f116312a.get(), (Preferences) this.f116313b.get(), (SettingsAdapter) this.f116314c.get(), (StringResource) this.f116315d.get(), (PurchasesChecker) this.f116316e.get(), (TTS) this.f116317f.get(), (QuestionLinksImpl) this.f116318g.get(), savedStateHandle);
    }
}
