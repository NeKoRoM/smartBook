package com.kursx.smartbook.chapters;

import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: com.kursx.smartbook.chapters.ChaptersViewModel_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes14.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C28438ChaptersViewModel_Factory {

    /* JADX INFO: renamed from: a */
    private final Provider f106729a;

    /* JADX INFO: renamed from: b */
    private final Provider f106730b;

    /* JADX INFO: renamed from: c */
    private final Provider f106731c;

    /* JADX INFO: renamed from: d */
    private final Provider f106732d;

    /* JADX INFO: renamed from: b */
    public static ChaptersViewModel m100849b(TxtBookUploader txtBookUploader, Sb2BookDownloader sb2BookDownloader, FilesManager filesManager, FirebaseRemoteConfig firebaseRemoteConfig) {
        return new ChaptersViewModel(txtBookUploader, sb2BookDownloader, filesManager, firebaseRemoteConfig);
    }

    /* JADX INFO: renamed from: a */
    public ChaptersViewModel m100850a() {
        return m100849b((TxtBookUploader) this.f106729a.get(), (Sb2BookDownloader) this.f106730b.get(), (FilesManager) this.f106731c.get(), (FirebaseRemoteConfig) this.f106732d.get());
    }
}
