package com.bykv.p040vk.openvk.preload.p054a.p056b.p059b;

import com.bykv.p040vk.openvk.preload.p054a.p056b.C5536e;
import java.lang.reflect.AccessibleObject;

/* JADX INFO: renamed from: com.bykv.vk.openvk.preload.a.b.b.b */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractC5532b {

    /* JADX INFO: renamed from: a */
    private static final AbstractC5532b f62467a;

    static {
        f62467a = C5536e.m55884a() < 9 ? new C5531a() : new C5533c();
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC5532b m55867a() {
        return f62467a;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo55866a(AccessibleObject accessibleObject);
}
