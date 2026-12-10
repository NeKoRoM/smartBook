package com.bykv.p040vk.openvk.preload.p054a.p056b.p057a;

import com.bykv.p040vk.openvk.preload.p054a.AbstractC5566t;
import com.bykv.p040vk.openvk.preload.p054a.C5552f;
import com.bykv.p040vk.openvk.preload.p054a.InterfaceC5556j;
import com.bykv.p040vk.openvk.preload.p054a.InterfaceC5563q;
import com.bykv.p040vk.openvk.preload.p054a.InterfaceC5567u;
import com.bykv.p040vk.openvk.preload.p054a.p055a.InterfaceC5509b;
import com.bykv.p040vk.openvk.preload.p054a.p056b.C5534c;
import com.bykv.p040vk.openvk.preload.p054a.p060c.C5545a;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.a.d */
/* JADX INFO: loaded from: classes9.dex */
public final class C5519d implements InterfaceC5567u {

    /* JADX INFO: renamed from: a */
    private final C5534c f62336a;

    public C5519d(C5534c c5534c) {
        this.f62336a = c5534c;
    }

    /* JADX INFO: renamed from: a */
    static AbstractC5566t<?> m55794a(C5534c c5534c, C5552f c5552f, C5545a<?> c5545a, InterfaceC5509b interfaceC5509b) {
        AbstractC5566t<?> c5527l;
        Object objMo55873a = c5534c.m55872a(C5545a.m55908a((Class) interfaceC5509b.m55778a())).mo55873a();
        if (objMo55873a instanceof AbstractC5566t) {
            c5527l = (AbstractC5566t) objMo55873a;
        } else if (objMo55873a instanceof InterfaceC5567u) {
            c5527l = ((InterfaceC5567u) objMo55873a).mo55788a(c5552f, c5545a);
        } else {
            boolean z2 = objMo55873a instanceof InterfaceC5563q;
            if (!z2 && !(objMo55873a instanceof InterfaceC5556j)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + objMo55873a.getClass().getName() + " as a @JsonAdapter for " + c5545a.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            c5527l = new C5527l<>(z2 ? (InterfaceC5563q) objMo55873a : null, objMo55873a instanceof InterfaceC5556j ? (InterfaceC5556j) objMo55873a : null, c5552f, c5545a);
        }
        return (c5527l == null || !interfaceC5509b.m55779b()) ? c5527l : c5527l.m55970a();
    }

    @Override // com.bykv.p040vk.openvk.preload.p054a.InterfaceC5567u
    /* JADX INFO: renamed from: a */
    public final <T> AbstractC5566t<T> mo55788a(C5552f c5552f, C5545a<T> c5545a) {
        InterfaceC5509b interfaceC5509b = (InterfaceC5509b) c5545a.f62546b.getAnnotation(InterfaceC5509b.class);
        if (interfaceC5509b == null) {
            return null;
        }
        return (AbstractC5566t<T>) m55794a(this.f62336a, c5552f, c5545a, interfaceC5509b);
    }
}
