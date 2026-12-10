package com.yandex.div.storage.database;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p400io.CloseableKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"com/yandex/div/storage/database/StorageStatements$readData$1", "Lcom/yandex/div/storage/database/StorageStatement;", "Lcom/yandex/div/storage/database/SqlCompiler;", "compiler", "", "a", "(Lcom/yandex/div/storage/database/SqlCompiler;)V", "", "toString", "()Ljava/lang/String;", "div-storage_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class StorageStatements$readData$1 implements StorageStatement {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Function1 f136585a;

    @Override // com.yandex.div.storage.database.StorageStatement
    /* JADX INFO: renamed from: a */
    public void mo124382a(SqlCompiler compiler) {
        Intrinsics.m151744j(compiler, "compiler");
        ReadState readStateMo124369a = compiler.mo124369a("SELECT * FROM cards", new String[0]);
        try {
            this.f136585a.invoke(readStateMo124369a);
            CloseableKt.m151481a(readStateMo124369a, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.m151481a(readStateMo124369a, th);
                throw th2;
            }
        }
    }

    public String toString() {
        return "Selecting all div data";
    }
}
