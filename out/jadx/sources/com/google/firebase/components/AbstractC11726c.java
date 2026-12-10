package com.google.firebase.components;

import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import java.util.Set;

/* JADX INFO: renamed from: com.google.firebase.components.c */
/* JADX INFO: loaded from: classes10.dex */
public abstract /* synthetic */ class AbstractC11726c {
    /* JADX INFO: renamed from: a */
    public static Object m82564a(ComponentContainer componentContainer, Qualified qualified) {
        Provider providerMo82475e = componentContainer.mo82475e(qualified);
        if (providerMo82475e == null) {
            return null;
        }
        return providerMo82475e.get();
    }

    /* JADX INFO: renamed from: b */
    public static Object m82565b(ComponentContainer componentContainer, Class cls) {
        return componentContainer.mo82478h(Qualified.m82563b(cls));
    }

    /* JADX INFO: renamed from: c */
    public static Deferred m82566c(ComponentContainer componentContainer, Class cls) {
        return componentContainer.mo82474d(Qualified.m82563b(cls));
    }

    /* JADX INFO: renamed from: d */
    public static Provider m82567d(ComponentContainer componentContainer, Class cls) {
        return componentContainer.mo82475e(Qualified.m82563b(cls));
    }

    /* JADX INFO: renamed from: e */
    public static Set m82568e(ComponentContainer componentContainer, Qualified qualified) {
        return (Set) componentContainer.mo82477g(qualified).get();
    }

    /* JADX INFO: renamed from: f */
    public static Set m82569f(ComponentContainer componentContainer, Class cls) {
        return componentContainer.mo82476f(Qualified.m82563b(cls));
    }
}
