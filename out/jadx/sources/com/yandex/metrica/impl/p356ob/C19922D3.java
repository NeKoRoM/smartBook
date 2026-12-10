package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.D3 */
/* JADX INFO: loaded from: classes12.dex */
public class C19922D3 implements InterfaceC20340Tm<Thread, StackTraceElement[], C20827m7> {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20340Tm
    @NonNull
    /* JADX INFO: renamed from: a */
    public C20827m7 mo130154a(@NonNull Thread thread, @Nullable StackTraceElement[] stackTraceElementArr) {
        Thread thread2 = thread;
        StackTraceElement[] stackTraceElementArr2 = stackTraceElementArr;
        String name = thread2.getName();
        int priority = thread2.getPriority();
        long id = thread2.getId();
        ThreadGroup threadGroup = thread2.getThreadGroup();
        return new C20827m7(name, priority, id, threadGroup != null ? threadGroup.getName() : "", Integer.valueOf(thread2.getState().ordinal()), stackTraceElementArr2 == null ? null : Arrays.asList(stackTraceElementArr2));
    }
}
