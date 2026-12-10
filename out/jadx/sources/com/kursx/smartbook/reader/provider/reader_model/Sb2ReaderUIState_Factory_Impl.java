package com.kursx.smartbook.reader.provider.reader_model;

import com.kursx.smartbook.p211db.book.ChapterModel;
import dagger.internal.DaggerGenerated;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: loaded from: classes4.dex */
@DaggerGenerated
public final class Sb2ReaderUIState_Factory_Impl extends Sb2ReaderUIState.Factory {

    /* JADX INFO: renamed from: a */
    private final C28449Sb2ReaderUIState_Factory f113799a;

    @Override // com.kursx.smartbook.reader.provider.reader_model.BaseFactory
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Sb2ReaderUIState mo99549a(ChapterModel chapterModel, MutableSharedFlow mutableSharedFlow, CoroutineScope coroutineScope) {
        return this.f113799a.m105684a(chapterModel, mutableSharedFlow, coroutineScope);
    }
}
