package com.kursx.smartbook.search;

import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.search.p219vm.SearchViewModel;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.IFonts;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes4.dex */
@DaggerGenerated
@QualifierMetadata
public final class SearchFragment_MembersInjector implements MembersInjector<SearchFragment> {
    /* JADX INFO: renamed from: a */
    public static void m105967a(SearchFragment searchFragment, ABTesting aBTesting) {
        searchFragment.abTesting = aBTesting;
    }

    /* JADX INFO: renamed from: b */
    public static void m105968b(SearchFragment searchFragment, BookmarksDao bookmarksDao) {
        searchFragment.bookmarksDao = bookmarksDao;
    }

    /* JADX INFO: renamed from: c */
    public static void m105969c(SearchFragment searchFragment, Colors colors) {
        searchFragment.colors = colors;
    }

    /* JADX INFO: renamed from: d */
    public static void m105970d(SearchFragment searchFragment, SearchViewModel.Factory factory) {
        searchFragment.factory = factory;
    }

    /* JADX INFO: renamed from: e */
    public static void m105971e(SearchFragment searchFragment, FilesManager filesManager) {
        searchFragment.filesManager = filesManager;
    }

    /* JADX INFO: renamed from: f */
    public static void m105972f(SearchFragment searchFragment, IFonts iFonts) {
        searchFragment.fonts = iFonts;
    }

    /* JADX INFO: renamed from: g */
    public static void m105973g(SearchFragment searchFragment, Preferences preferences) {
        searchFragment.prefs = preferences;
    }

    /* JADX INFO: renamed from: h */
    public static void m105974h(SearchFragment searchFragment, Router router) {
        searchFragment.router = router;
    }
}
