package com.kursx.smartbook.reader.provider.reader_model;

import com.kursx.smartbook.p211db.book.ChapterModel;
import dagger.internal.DaggerGenerated;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: loaded from: classes4.dex */
@DaggerGenerated
public final class Fb2ReaderUIState_Factory_Impl extends Fb2ReaderUIState.Factory {

    /* JADX INFO: renamed from: a */
    private final C28447Fb2ReaderUIState_Factory f113711a;

    @Override // com.kursx.smartbook.reader.provider.reader_model.BaseFactory
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Fb2ReaderUIState mo99549a(ChapterModel chapterModel, MutableSharedFlow mutableSharedFlow, CoroutineScope coroutineScope) {
        return this.f113711a.m105648a(chapterModel, mutableSharedFlow, coroutineScope);
    }
}
