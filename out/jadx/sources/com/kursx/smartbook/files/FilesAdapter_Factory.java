package com.kursx.smartbook.files;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class FilesAdapter_Factory implements Factory<FilesAdapter> {

    /* JADX INFO: renamed from: a */
    private final Provider f109601a;

    /* JADX INFO: renamed from: b */
    public static FilesAdapter m102958b(FilesPresenter filesPresenter) {
        return new FilesAdapter(filesPresenter);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public FilesAdapter get() {
        return m102958b((FilesPresenter) this.f109601a.get());
    }
}
