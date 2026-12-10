package com.yandex.mobile.ads.impl;

import android.location.Location;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class mo0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Object f155605a;

    public mo0(@NotNull Object taskObject) {
        Intrinsics.m151744j(taskObject, "taskObject");
        this.f155605a = taskObject;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Location m138920a() {
        Object objM143251a = yh1.C22841a.m143251a(this.f155605a, "getResult", new Object[0]);
        if (objM143251a instanceof Location) {
            return (Location) objM143251a;
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m138921b() {
        Object objM143251a = yh1.C22841a.m143251a(this.f155605a, "isComplete", new Object[0]);
        Boolean bool = objM143251a instanceof Boolean ? (Boolean) objM143251a : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
