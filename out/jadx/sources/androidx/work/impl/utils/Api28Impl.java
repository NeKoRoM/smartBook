package androidx.work.impl.utils;

import android.app.Application;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@RequiresApi
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m150671d2 = {"Landroidx/work/impl/utils/Api28Impl;", "", "<init>", "()V", "", "a", "()Ljava/lang/String;", "processName", "work-runtime_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class Api28Impl {

    /* JADX INFO: renamed from: a */
    public static final Api28Impl f49308a = new Api28Impl();

    private Api28Impl() {
    }

    @DoNotInline
    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m42433a() {
        String processName = Application.getProcessName();
        Intrinsics.m151743i(processName, "getProcessName()");
        return processName;
    }
}
