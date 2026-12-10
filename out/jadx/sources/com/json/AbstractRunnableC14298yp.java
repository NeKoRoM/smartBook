package com.json;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.yp */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0002H&¨\u0006\t"}, m150671d2 = {"Lcom/ironsource/yp;", "Ljava/lang/Runnable;", "", "run", "", "t", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public abstract class AbstractRunnableC14298yp implements Runnable {
    /* JADX INFO: renamed from: a */
    public abstract void mo93692a() throws Exception;

    /* JADX INFO: renamed from: a */
    public void mo97152a(@NotNull Throwable t2) {
        Intrinsics.m151744j(t2, "t");
        C13674ks.m95746a(t2);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            mo93692a();
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            try {
                mo97152a(th);
            } catch (Throwable th2) {
                C13582i9.m95343d().m95345a(th2);
            }
        }
    }
}
