package com.kursx.smartbook.reader.provider.reader_model;

import com.kursx.smartbook.p211db.book.ChapterModel;
import dagger.internal.DaggerGenerated;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: loaded from: classes6.dex */
@DaggerGenerated
public final class SbReaderUIState_Factory_Impl extends SbReaderUIState.Factory {

    /* JADX INFO: renamed from: a */
    private final C28450SbReaderUIState_Factory f113827a;

    @Override // com.kursx.smartbook.reader.provider.reader_model.BaseFactory
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SbReaderUIState mo99549a(ChapterModel chapterModel, MutableSharedFlow mutableSharedFlow, CoroutineScope coroutineScope) {
        return this.f113827a.m105688a(chapterModel, mutableSharedFlow, coroutineScope);
    }
}
