package com.yandex.metrica.impl.p356ob;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.C3 */
/* JADX INFO: loaded from: classes12.dex */
public class C19897C3 implements InterfaceC20390Vm<Thread, C20827m7> {
    @Override // com.yandex.metrica.impl.p356ob.InterfaceC20390Vm
    @NonNull
    /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public C20827m7 mo130123a(Thread thread) {
        String name = thread.getName();
        int priority = thread.getPriority();
        long id = thread.getId();
        ThreadGroup threadGroup = thread.getThreadGroup();
        return new C20827m7(name, priority, id, threadGroup != null ? threadGroup.getName() : "", null, null);
    }
}
