package com.kursx.smartbook.chapters;

import com.kursx.chapters.ChaptersMvpPresenter;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes4.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ChaptersAdapter_Factory implements Factory<ChaptersAdapter> {

    /* JADX INFO: renamed from: a */
    private final Provider f106715a;

    /* JADX INFO: renamed from: b */
    public static ChaptersAdapter m100838b(ChaptersMvpPresenter chaptersMvpPresenter) {
        return new ChaptersAdapter(chaptersMvpPresenter);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ChaptersAdapter get() {
        return m100838b((ChaptersMvpPresenter) this.f106715a.get());
    }
}
