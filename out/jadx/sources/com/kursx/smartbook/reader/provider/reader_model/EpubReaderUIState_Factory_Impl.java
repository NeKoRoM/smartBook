package com.kursx.smartbook.reader.provider.reader_model;

import com.kursx.smartbook.p211db.book.ChapterModel;
import dagger.internal.DaggerGenerated;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: loaded from: classes10.dex */
@DaggerGenerated
public final class EpubReaderUIState_Factory_Impl extends EpubReaderUIState.Factory {

    /* JADX INFO: renamed from: a */
    private final C28446EpubReaderUIState_Factory f113681a;

    @Override // com.kursx.smartbook.reader.provider.reader_model.BaseFactory
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public EpubReaderUIState mo99549a(ChapterModel chapterModel, MutableSharedFlow mutableSharedFlow, CoroutineScope coroutineScope) {
        return this.f113681a.m105644a(chapterModel, mutableSharedFlow, coroutineScope);
    }
}
