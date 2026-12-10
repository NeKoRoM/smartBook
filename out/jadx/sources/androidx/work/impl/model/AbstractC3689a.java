package androidx.work.impl.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.work.impl.model.a */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC3689a {
    /* JADX INFO: renamed from: a */
    public static SystemIdInfo m42427a(SystemIdInfoDao systemIdInfoDao, WorkGenerationalId id) {
        Intrinsics.m151744j(id, "id");
        return systemIdInfoDao.mo42313a(id.getWorkSpecId(), id.getGeneration());
    }

    /* JADX INFO: renamed from: b */
    public static void m42428b(SystemIdInfoDao systemIdInfoDao, WorkGenerationalId id) {
        Intrinsics.m151744j(id, "id");
        systemIdInfoDao.mo42318f(id.getWorkSpecId(), id.getGeneration());
    }
}
