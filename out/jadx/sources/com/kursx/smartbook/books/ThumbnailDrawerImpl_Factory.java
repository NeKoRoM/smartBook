package com.kursx.smartbook.books;

import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.server.Backends;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes13.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ThumbnailDrawerImpl_Factory implements Factory<ThumbnailDrawerImpl> {

    /* JADX INFO: renamed from: a */
    private final Provider f106305a;

    /* JADX INFO: renamed from: b */
    private final Provider f106306b;

    /* JADX INFO: renamed from: b */
    public static ThumbnailDrawerImpl m100569b(FilesManager filesManager, Backends backends) {
        return new ThumbnailDrawerImpl(filesManager, backends);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ThumbnailDrawerImpl get() {
        return m100569b((FilesManager) this.f106305a.get(), (Backends) this.f106306b.get());
    }
}
