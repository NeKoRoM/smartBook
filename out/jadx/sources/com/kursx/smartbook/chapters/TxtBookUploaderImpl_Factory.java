package com.kursx.smartbook.chapters;

import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.shared.AnalyticsImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class TxtBookUploaderImpl_Factory implements Factory<TxtBookUploaderImpl> {

    /* JADX INFO: renamed from: a */
    private final Provider f106811a;

    /* JADX INFO: renamed from: b */
    private final Provider f106812b;

    /* JADX INFO: renamed from: c */
    private final Provider f106813c;

    /* JADX INFO: renamed from: d */
    private final Provider f106814d;

    /* JADX INFO: renamed from: b */
    public static TxtBookUploaderImpl m100860b(DirectoriesManager directoriesManager, FilesManager filesManager, Api api, AnalyticsImpl analyticsImpl) {
        return new TxtBookUploaderImpl(directoriesManager, filesManager, api, analyticsImpl);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public TxtBookUploaderImpl get() {
        return m100860b((DirectoriesManager) this.f106811a.get(), (FilesManager) this.f106812b.get(), (Api) this.f106813c.get(), (AnalyticsImpl) this.f106814d.get());
    }
}
