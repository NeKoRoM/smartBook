package com.yandex.div.storage;

import com.yandex.div.storage.database.DatabaseOpenHelper;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
/* synthetic */ class DivStorageImpl$openHelper$2 implements DatabaseOpenHelper.UpgradeCallback, FunctionAdapter {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ DivStorageImpl f136498a;

    DivStorageImpl$openHelper$2(DivStorageImpl divStorageImpl) {
        this.f136498a = divStorageImpl;
    }

    @Override // com.yandex.div.storage.database.DatabaseOpenHelper.UpgradeCallback
    /* JADX INFO: renamed from: a */
    public final void mo124321a(DatabaseOpenHelper.Database p2, int i3, int i4) {
        Intrinsics.m151744j(p2, "p0");
        this.f136498a.m124302v(p2, i3, i4);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof DatabaseOpenHelper.UpgradeCallback) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.m151739e(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function getFunctionDelegate() {
        return new FunctionReferenceImpl(3, this.f136498a, DivStorageImpl.class, "onUpgrade", "onUpgrade(Lcom/yandex/div/storage/database/DatabaseOpenHelper$Database;II)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
