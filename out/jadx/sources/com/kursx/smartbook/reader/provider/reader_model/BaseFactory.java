package com.kursx.smartbook.reader.provider.reader_model;

import com.google.android.gms.ads.RequestConfiguration;
import com.kursx.smartbook.p211db.book.ChapterModel;
import com.kursx.smartbook.reader.provider.reader_model.ReaderUIState;
import kotlin.Metadata;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\u000e\b\u0000\u0010\u0002 \u0001*\u0006\u0012\u0002\b\u00030\u00012\u00020\u0003J-\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/reader_model/BaseFactory;", "Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "Lcom/kursx/smartbook/db/book/ChapterModel;", "chapterModel", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect;", "viewController", "Lkotlinx/coroutines/CoroutineScope;", "viewModelScope", "a", "(Lcom/kursx/smartbook/db/book/ChapterModel;Lkotlinx/coroutines/flow/MutableSharedFlow;Lkotlinx/coroutines/CoroutineScope;)Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface BaseFactory<T extends ReaderUIState<?>> {
    /* JADX INFO: renamed from: a */
    ReaderUIState mo99549a(ChapterModel chapterModel, MutableSharedFlow viewController, CoroutineScope viewModelScope);
}
