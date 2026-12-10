package com.bykv.p040vk.openvk.preload.p062b;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.b.c */
/* JADX INFO: loaded from: classes4.dex */
public final class C5573c {
    /* JADX INFO: renamed from: a */
    public static <IN> InterfaceC5570b<IN> m55984a(List<C5578h> list, InterfaceC5575e interfaceC5575e, AbstractC5574d abstractC5574d) {
        if (list == null) {
            throw new IllegalArgumentException("interceptors == null !");
        }
        if (interfaceC5575e == null) {
            interfaceC5575e = new InterfaceC5575e.a();
        }
        return new C5579i(Collections.unmodifiableList(new ArrayList(list)), 0, interfaceC5575e, abstractC5574d);
    }
}
