package com.kursx.smartbook.files;

import com.kursx.smartbook.files.FilesMvpView;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.StringResource;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class FilesPresenter_Factory<V extends FilesMvpView> implements Factory<FilesPresenter<V>> {

    /* JADX INFO: renamed from: a */
    private final Provider f109608a;

    /* JADX INFO: renamed from: b */
    private final Provider f109609b;

    /* JADX INFO: renamed from: b */
    public static FilesPresenter m102967b(Preferences preferences, StringResource stringResource) {
        return new FilesPresenter(preferences, stringResource);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public FilesPresenter get() {
        return m102967b((Preferences) this.f109608a.get(), (StringResource) this.f109609b.get());
    }
}
