package com.kursx.smartbook.search.p219vm;

import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.reader.provider.reader_model.EpubReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.Fb2ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.OldFb2ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.Sb2ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.SbReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.TxtReaderUIState;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: com.kursx.smartbook.search.vm.SearchViewModel_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C28452SearchViewModel_Factory {

    /* JADX INFO: renamed from: a */
    private final Provider f114395a;

    /* JADX INFO: renamed from: b */
    private final Provider f114396b;

    /* JADX INFO: renamed from: c */
    private final Provider f114397c;

    /* JADX INFO: renamed from: d */
    private final Provider f114398d;

    /* JADX INFO: renamed from: e */
    private final Provider f114399e;

    /* JADX INFO: renamed from: f */
    private final Provider f114400f;

    /* JADX INFO: renamed from: g */
    private final Provider f114401g;

    /* JADX INFO: renamed from: h */
    private final Provider f114402h;

    /* JADX INFO: renamed from: b */
    public static SearchViewModel m106010b(BookmarksDao bookmarksDao, Preferences preferences, SbReaderUIState.Factory factory, Sb2ReaderUIState.Factory factory2, TxtReaderUIState.Factory factory3, OldFb2ReaderUIState.Factory factory4, Fb2ReaderUIState.Factory factory5, EpubReaderUIState.Factory factory6) {
        return new SearchViewModel(bookmarksDao, preferences, factory, factory2, factory3, factory4, factory5, factory6);
    }

    /* JADX INFO: renamed from: a */
    public SearchViewModel m106011a() {
        return m106010b((BookmarksDao) this.f114395a.get(), (Preferences) this.f114396b.get(), (SbReaderUIState.Factory) this.f114397c.get(), (Sb2ReaderUIState.Factory) this.f114398d.get(), (TxtReaderUIState.Factory) this.f114399e.get(), (OldFb2ReaderUIState.Factory) this.f114400f.get(), (Fb2ReaderUIState.Factory) this.f114401g.get(), (EpubReaderUIState.Factory) this.f114402h.get());
    }
}
