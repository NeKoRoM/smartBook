package com.kursx.smartbook.translation.picker;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.TTS;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.translation.TranslationManager;
import com.kursx.smartbook.translation.picker.TranslationMvpView;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes9.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class TranslationPresenter_Factory<V extends TranslationMvpView> implements Factory<TranslationPresenter<V>> {

    /* JADX INFO: renamed from: a */
    private final Provider f120620a;

    /* JADX INFO: renamed from: b */
    private final Provider f120621b;

    /* JADX INFO: renamed from: c */
    private final Provider f120622c;

    /* JADX INFO: renamed from: d */
    private final Provider f120623d;

    /* JADX INFO: renamed from: b */
    public static TranslationPresenter m110545b(TTS tts, TranslationManager translationManager, Router router, Preferences preferences) {
        return new TranslationPresenter(tts, translationManager, router, preferences);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public TranslationPresenter get() {
        return m110545b((TTS) this.f120620a.get(), (TranslationManager) this.f120621b.get(), (Router) this.f120622c.get(), (Preferences) this.f120623d.get());
    }
}
