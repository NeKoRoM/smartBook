package androidx.constraintlayout.core.state;

import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class Registry {

    /* JADX INFO: renamed from: b */
    private static final Registry f32728b = new Registry();

    /* JADX INFO: renamed from: a */
    private HashMap f32729a = new HashMap();

    /* JADX INFO: renamed from: a */
    public static Registry m24945a() {
        return f32728b;
    }

    /* JADX INFO: renamed from: b */
    public void m24946b(String str, RegistryCallback registryCallback) {
        this.f32729a.put(str, registryCallback);
    }
}
