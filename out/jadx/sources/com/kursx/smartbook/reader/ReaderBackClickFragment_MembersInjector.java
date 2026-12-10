package com.kursx.smartbook.reader;

import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes6.dex */
@DaggerGenerated
@QualifierMetadata
public final class ReaderBackClickFragment_MembersInjector implements MembersInjector<ReaderBackClickFragment> {
    /* JADX INFO: renamed from: a */
    public static void m105191a(ReaderBackClickFragment readerBackClickFragment, Colors colors) {
        readerBackClickFragment.colors = colors;
    }

    /* JADX INFO: renamed from: b */
    public static void m105192b(ReaderBackClickFragment readerBackClickFragment, FilesManager filesManager) {
        readerBackClickFragment.filesManager = filesManager;
    }

    /* JADX INFO: renamed from: c */
    public static void m105193c(ReaderBackClickFragment readerBackClickFragment, Preferences preferences) {
        readerBackClickFragment.prefs = preferences;
    }

    /* JADX INFO: renamed from: d */
    public static void m105194d(ReaderBackClickFragment readerBackClickFragment, Router router) {
        readerBackClickFragment.router = router;
    }
}
