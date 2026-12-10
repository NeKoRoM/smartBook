package com.kursx.smartbook.files;

import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.shared.routing.Router;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes12.dex */
@DaggerGenerated
@QualifierMetadata
public final class FilesActivity_MembersInjector implements MembersInjector<FilesActivity> {
    /* JADX INFO: renamed from: a */
    public static void m102946a(FilesActivity filesActivity, FilesAdapter filesAdapter) {
        filesActivity.adapter = filesAdapter;
    }

    /* JADX INFO: renamed from: b */
    public static void m102947b(FilesActivity filesActivity, FilesManager filesManager) {
        filesActivity.filesManager = filesManager;
    }

    /* JADX INFO: renamed from: c */
    public static void m102948c(FilesActivity filesActivity, FilesMvpPresenter filesMvpPresenter) {
        filesActivity.presenter = filesMvpPresenter;
    }

    /* JADX INFO: renamed from: d */
    public static void m102949d(FilesActivity filesActivity, Router router) {
        filesActivity.router = router;
    }
}
