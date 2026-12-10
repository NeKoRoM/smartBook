package com.kursx.smartbook.settings.reader;

import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.preferences.Colors;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes13.dex */
@DaggerGenerated
@QualifierMetadata
public final class WallpapersFragment_MembersInjector implements MembersInjector<WallpapersFragment> {
    /* JADX INFO: renamed from: a */
    public static void m107582a(WallpapersFragment wallpapersFragment, Colors colors) {
        wallpapersFragment.colors = colors;
    }

    /* JADX INFO: renamed from: b */
    public static void m107583b(WallpapersFragment wallpapersFragment, DirectoriesManager directoriesManager) {
        wallpapersFragment.directoriesManager = directoriesManager;
    }

    /* JADX INFO: renamed from: c */
    public static void m107584c(WallpapersFragment wallpapersFragment, FilesManager filesManager) {
        wallpapersFragment.filesManager = filesManager;
    }

    /* JADX INFO: renamed from: d */
    public static void m107585d(WallpapersFragment wallpapersFragment, Preferences preferences) {
        wallpapersFragment.prefs = preferences;
    }
}
