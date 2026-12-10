package com.kursx.smartbook.reader.provider.reader_model;

import com.kursx.smartbook.p211db.book.ChapterModel;
import dagger.internal.DaggerGenerated;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: loaded from: classes11.dex */
@DaggerGenerated
public final class TxtReaderUIState_Factory_Impl extends TxtReaderUIState.Factory {

    /* JADX INFO: renamed from: a */
    private final C28451TxtReaderUIState_Factory f113855a;

    @Override // com.kursx.smartbook.reader.provider.reader_model.BaseFactory
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public TxtReaderUIState mo99549a(ChapterModel chapterModel, MutableSharedFlow mutableSharedFlow, CoroutineScope coroutineScope) {
        return this.f113855a.m105693a(chapterModel, mutableSharedFlow, coroutineScope);
    }
}
