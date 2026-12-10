package com.kursx.smartbook.reader.provider.reader_model;

import com.kursx.smartbook.p211db.book.ChapterModel;
import dagger.internal.DaggerGenerated;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: loaded from: classes11.dex */
@DaggerGenerated
public final class OldFb2ReaderUIState_Factory_Impl implements OldFb2ReaderUIState.Factory {

    /* JADX INFO: renamed from: a */
    private final C28448OldFb2ReaderUIState_Factory f113745a;

    @Override // com.kursx.smartbook.reader.provider.reader_model.BaseFactory
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public OldFb2ReaderUIState mo99549a(ChapterModel chapterModel, MutableSharedFlow mutableSharedFlow, CoroutineScope coroutineScope) {
        return this.f113745a.m105653a(chapterModel, mutableSharedFlow, coroutineScope);
    }
}
