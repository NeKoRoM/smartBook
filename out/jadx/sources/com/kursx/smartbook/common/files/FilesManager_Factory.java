package com.kursx.smartbook.common.files;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class FilesManager_Factory implements Factory<FilesManager> {

    /* JADX INFO: renamed from: a */
    private final Provider f107119a;

    /* JADX INFO: renamed from: b */
    public static FilesManager m101120b(DirectoriesManager directoriesManager) {
        return new FilesManager(directoriesManager);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public FilesManager get() {
        return m101120b((DirectoriesManager) this.f107119a.get());
    }
}
