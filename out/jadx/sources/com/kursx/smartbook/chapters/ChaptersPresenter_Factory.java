package com.kursx.smartbook.chapters;

import com.kursx.chapters.ChaptersMvpView;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ChaptersPresenter_Factory<V extends ChaptersMvpView> implements Factory<ChaptersPresenter<V>> {

    private static final class InstanceHolder {

        /* JADX INFO: renamed from: a */
        private static final ChaptersPresenter_Factory f106716a = new ChaptersPresenter_Factory();
    }

    /* JADX INFO: renamed from: b */
    public static ChaptersPresenter m100840b() {
        return new ChaptersPresenter();
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ChaptersPresenter get() {
        return m100840b();
    }
}
