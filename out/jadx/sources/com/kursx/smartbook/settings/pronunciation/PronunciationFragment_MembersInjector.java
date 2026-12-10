package com.kursx.smartbook.settings.pronunciation;

import com.kursx.smartbook.settings.adapter.SettingsAdapter;
import com.kursx.smartbook.shared.TTS;
import com.kursx.smartbook.shared.routing.Router;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes10.dex */
@DaggerGenerated
@QualifierMetadata
public final class PronunciationFragment_MembersInjector implements MembersInjector<PronunciationFragment> {
    /* JADX INFO: renamed from: a */
    public static void m107342a(PronunciationFragment pronunciationFragment, PronunciationSettingsViewModel.Factory factory) {
        pronunciationFragment.factory = factory;
    }

    /* JADX INFO: renamed from: b */
    public static void m107343b(PronunciationFragment pronunciationFragment, Router router) {
        pronunciationFragment.router = router;
    }

    /* JADX INFO: renamed from: c */
    public static void m107344c(PronunciationFragment pronunciationFragment, SettingsAdapter settingsAdapter) {
        pronunciationFragment.settingsAdapter = settingsAdapter;
    }

    /* JADX INFO: renamed from: d */
    public static void m107345d(PronunciationFragment pronunciationFragment, TTS tts) {
        pronunciationFragment.tts = tts;
    }
}
