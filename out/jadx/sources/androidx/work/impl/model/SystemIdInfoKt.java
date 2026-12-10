package androidx.work.impl.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Landroidx/work/impl/model/WorkGenerationalId;", "generationalId", "", "systemId", "Landroidx/work/impl/model/SystemIdInfo;", "a", "(Landroidx/work/impl/model/WorkGenerationalId;I)Landroidx/work/impl/model/SystemIdInfo;", "work-runtime_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SystemIdInfoKt {
    /* JADX INFO: renamed from: a */
    public static final SystemIdInfo m42324a(WorkGenerationalId generationalId, int i3) {
        Intrinsics.m151744j(generationalId, "generationalId");
        return new SystemIdInfo(generationalId.getWorkSpecId(), generationalId.getGeneration(), i3);
    }
}
