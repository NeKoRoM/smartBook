package com.kursx.smartbook.chapters;

import com.kursx.smartbook.p211db.table.BookEntity;
import java.io.File;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002$\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0001¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/chapters/Sb2BookDownloader;", "Lkotlin/Function2;", "Lcom/kursx/smartbook/db/table/BookEntity;", "Lkotlin/coroutines/Continuation;", "Lkotlin/Result;", "Ljava/io/File;", "", "chapters_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface Sb2BookDownloader extends Function2<BookEntity, Continuation<? super Result<? extends File>>, Object>, SuspendFunction {
}
