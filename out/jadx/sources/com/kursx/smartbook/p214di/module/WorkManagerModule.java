package com.kursx.smartbook.p214di.module;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.startup.Initializer;
import androidx.work.WorkManager;
import dagger.Module;
import dagger.hilt.InstallIn;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/di/module/WorkManagerModule;", "Landroidx/startup/Initializer;", "Landroidx/work/WorkManager;", "<init>", "()V", "Landroid/content/Context;", "context", "a", "(Landroid/content/Context;)Landroidx/work/WorkManager;", "", "Ljava/lang/Class;", "dependencies", "()Ljava/util/List;", "app_googleRelease"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@Module
@InstallIn
public final class WorkManagerModule implements Initializer<WorkManager> {

    /* JADX INFO: renamed from: a */
    public static final WorkManagerModule f108445a = new WorkManagerModule();

    private WorkManagerModule() {
    }

    @Override // androidx.startup.Initializer
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public WorkManager create(Context context) {
        Intrinsics.m151744j(context, "context");
        WorkManager workManagerM41938f = WorkManager.m41938f(context);
        Intrinsics.m151743i(workManagerM41938f, "getInstance(...)");
        return workManagerM41938f;
    }

    @Override // androidx.startup.Initializer
    public List dependencies() {
        return CollectionsKt.m151042n();
    }
}
