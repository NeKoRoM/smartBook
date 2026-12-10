package com.yandex.metrica.impl.p356ob;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.cn */
/* JADX INFO: loaded from: classes.dex */
public class C20572cn {

    /* JADX INFO: renamed from: c */
    @Nullable
    @SuppressLint({"StaticFieldLeak"})
    private static volatile C20572cn f147156c;

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f147157a;

    /* JADX INFO: renamed from: b */
    private final Map<String, C20516an> f147158b = new HashMap();

    @VisibleForTesting
    C20572cn(@NonNull Context context) {
        this.f147157a = context;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C20572cn m131896a(@NonNull Context context) {
        if (f147156c == null) {
            synchronized (C20572cn.class) {
                try {
                    if (f147156c == null) {
                        f147156c = new C20572cn(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f147156c;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public C20516an m131897a(@NonNull String str) {
        if (!this.f147158b.containsKey(str)) {
            synchronized (this) {
                try {
                    if (!this.f147158b.containsKey(str)) {
                        this.f147158b.put(str, new C20516an(new ReentrantLock(), new C20544bn(this.f147157a, str)));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f147158b.get(str);
    }
}
