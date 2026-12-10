package com.yandex.div.histogram;

import android.os.Handler;
import android.os.Looper;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\n¨\u0006\f"}, m150671d2 = {"Lcom/yandex/div/histogram/DefaultTaskExecutor;", "Lcom/yandex/div/histogram/TaskExecutor;", "<init>", "()V", "Lkotlin/Function0;", "", "task", "a", "(Lkotlin/jvm/functions/Function0;)V", "Landroid/os/Handler;", "Landroid/os/Handler;", "handler", "div-histogram_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
public final class DefaultTaskExecutor implements TaskExecutor {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Handler handler = new Handler(Looper.getMainLooper());

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m123136c(Function0 tmp0) {
        Intrinsics.m151744j(tmp0, "$tmp0");
        tmp0.invoke();
    }

    @Override // com.yandex.div.histogram.TaskExecutor
    /* JADX INFO: renamed from: a */
    public void mo123137a(final Function0 task) {
        Intrinsics.m151744j(task, "task");
        if (Intrinsics.m151739e(Looper.myLooper(), Looper.getMainLooper())) {
            task.invoke();
        } else {
            this.handler.post(new Runnable() { // from class: com.yandex.div.histogram.b
                @Override // java.lang.Runnable
                public final void run() {
                    DefaultTaskExecutor.m123136c(task);
                }
            });
        }
    }
}
