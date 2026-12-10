package com.kursx.smartbook.reader.controllers;

import androidx.appcompat.app.AppCompatActivity;
import com.kursx.smartbook.p211db.book.ChapterModel;
import com.kursx.smartbook.reader.provider.reader_model.p218vm.ReaderViewModel;
import dagger.internal.DaggerGenerated;

/* JADX INFO: loaded from: classes7.dex */
@DaggerGenerated
public final class ReaderViewController_Factory_Impl implements ReaderViewController.Factory {

    /* JADX INFO: renamed from: a */
    private final C28445ReaderViewController_Factory f113167a;

    @Override // com.kursx.smartbook.reader.controllers.ReaderViewController.Factory
    /* JADX INFO: renamed from: a */
    public ReaderViewController mo99547a(AppCompatActivity appCompatActivity, ReaderViewModel readerViewModel, ChapterModel chapterModel) {
        return this.f113167a.m105350a(appCompatActivity, readerViewModel, chapterModel);
    }
}
