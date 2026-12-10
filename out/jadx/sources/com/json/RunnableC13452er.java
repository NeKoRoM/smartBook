package com.json;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.er */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R$\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\u0005\u0010\b¨\u0006\f"}, m150671d2 = {"Lcom/ironsource/er;", "Ljava/lang/Runnable;", "", "run", "", "a", "Ljava/lang/Long;", "()Ljava/lang/Long;", "(Ljava/lang/Long;)V", "timeInForeground", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public class RunnableC13452er implements Runnable {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @Nullable
    private Long timeInForeground;

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Long getTimeInForeground() {
        return this.timeInForeground;
    }

    /* JADX INFO: renamed from: a */
    public final void m94488a(@Nullable Long l2) {
        this.timeInForeground = l2;
    }

    @Override // java.lang.Runnable
    public void run() {
    }
}
