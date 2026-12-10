package com.yandex.div.storage;

import com.yandex.div.storage.database.DatabaseOpenHelper;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
/* synthetic */ class DivStorageImpl$openHelper$1 implements DatabaseOpenHelper.CreateCallback, FunctionAdapter {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ DivStorageImpl f136497a;

    DivStorageImpl$openHelper$1(DivStorageImpl divStorageImpl) {
        this.f136497a = divStorageImpl;
    }

    @Override // com.yandex.div.storage.database.DatabaseOpenHelper.CreateCallback
    /* JADX INFO: renamed from: a */
    public final void mo124320a(DatabaseOpenHelper.Database p2) {
        Intrinsics.m151744j(p2, "p0");
        this.f136497a.m124301u(p2);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof DatabaseOpenHelper.CreateCallback) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.m151739e(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.f136497a, DivStorageImpl.class, "onCreate", "onCreate(Lcom/yandex/div/storage/database/DatabaseOpenHelper$Database;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
