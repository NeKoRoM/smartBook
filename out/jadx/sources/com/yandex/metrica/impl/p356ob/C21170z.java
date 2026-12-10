package com.yandex.metrica.impl.p356ob;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z */
/* JADX INFO: loaded from: classes8.dex */
public class C21170z {

    /* JADX INFO: renamed from: a */
    @NonNull
    private final WeakHashMap<Activity, a> f149306a = new WeakHashMap<>();

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z$a */
    /* JADX INFO: loaded from: classes11.dex */
    public enum a {
        UNDEFINED,
        RESUMED,
        PAUSED
    }

    /* JADX INFO: renamed from: a */
    public boolean m133512a(@Nullable Activity activity, @NonNull a aVar) {
        if (activity != null && this.f149306a.get(activity) == aVar) {
            return false;
        }
        if (activity == null) {
            return true;
        }
        this.f149306a.put(activity, aVar);
        return true;
    }
}
