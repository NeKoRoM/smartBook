package com.kursx.smartbook.export.reword;

import com.kursx.smartbook.export.anki.AnkiApi;
import com.kursx.smartbook.prefs.Preferences;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes10.dex */
@DaggerGenerated
@QualifierMetadata
public final class RewordBannerFragment_MembersInjector implements MembersInjector<RewordBannerFragment> {
    /* JADX INFO: renamed from: a */
    public static void m102780a(RewordBannerFragment rewordBannerFragment, AnkiApi ankiApi) {
        rewordBannerFragment.ankiApi = ankiApi;
    }

    /* JADX INFO: renamed from: b */
    public static void m102781b(RewordBannerFragment rewordBannerFragment, Preferences preferences) {
        rewordBannerFragment.prefs = preferences;
    }
}
