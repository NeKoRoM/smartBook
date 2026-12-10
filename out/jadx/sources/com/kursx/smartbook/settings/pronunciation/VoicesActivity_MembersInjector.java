package com.kursx.smartbook.settings.pronunciation;

import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.TTS;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes12.dex */
@DaggerGenerated
@QualifierMetadata
public final class VoicesActivity_MembersInjector implements MembersInjector<VoicesActivity> {
    /* JADX INFO: renamed from: a */
    public static void m107410a(VoicesActivity voicesActivity, ABTesting aBTesting) {
        voicesActivity.abTesting = aBTesting;
    }

    /* JADX INFO: renamed from: b */
    public static void m107411b(VoicesActivity voicesActivity, BooksDao booksDao) {
        voicesActivity.booksDao = booksDao;
    }

    /* JADX INFO: renamed from: c */
    public static void m107412c(VoicesActivity voicesActivity, LanguageStorage languageStorage) {
        voicesActivity.languageStorage = languageStorage;
    }

    /* JADX INFO: renamed from: d */
    public static void m107413d(VoicesActivity voicesActivity, Preferences preferences) {
        voicesActivity.prefs = preferences;
    }

    /* JADX INFO: renamed from: e */
    public static void m107414e(VoicesActivity voicesActivity, TTS tts) {
        voicesActivity.tts = tts;
    }
}
