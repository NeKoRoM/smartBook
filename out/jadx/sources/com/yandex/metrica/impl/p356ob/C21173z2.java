package com.yandex.metrica.impl.p356ob;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.z2 */
/* JADX INFO: loaded from: classes13.dex */
public class C21173z2 implements C21116x.b {

    /* JADX INFO: renamed from: g */
    @Nullable
    @SuppressLint({"StaticFieldLeak"})
    private static volatile C21173z2 f149347g;

    /* JADX INFO: renamed from: a */
    @NonNull
    private final Context f149348a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private C21092w2 f149349b;

    /* JADX INFO: renamed from: c */
    @NonNull
    private WeakReference<Activity> f149350c = new WeakReference<>(null);

    /* JADX INFO: renamed from: d */
    @NonNull
    private final C19978F9 f149351d;

    /* JADX INFO: renamed from: e */
    @NonNull
    private final C21119x2 f149352e;

    /* JADX INFO: renamed from: f */
    private boolean f149353f;

    @VisibleForTesting
    C21173z2(@NonNull Context context, @NonNull C19978F9 c19978f9, @NonNull C21119x2 c21119x2) {
        this.f149348a = context;
        this.f149351d = c19978f9;
        this.f149352e = c21119x2;
        this.f149349b = c19978f9.m130296r();
        this.f149353f = c19978f9.m130302w();
        C20442Y.m131616g().m131617a().m133354a(this);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static C21173z2 m133517a(@NonNull Context context) {
        if (f149347g == null) {
            synchronized (C21173z2.class) {
                try {
                    if (f149347g == null) {
                        f149347g = new C21173z2(context, new C19978F9(C20254Qa.m130989a(context).m131001c()), new C21119x2());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f149347g;
    }

    /* JADX INFO: renamed from: b */
    private void m133518b(@Nullable Context context) {
        C21092w2 c21092w2M133369a;
        if (context == null || (c21092w2M133369a = this.f149352e.m133369a(context)) == null || c21092w2M133369a.equals(this.f149349b)) {
            return;
        }
        this.f149349b = c21092w2M133369a;
        this.f149351d.m130249a(c21092w2M133369a);
    }

    @Nullable
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public synchronized C21092w2 m133519a() {
        try {
            m133518b(this.f149350c.get());
            if (this.f149349b == null) {
                if (!C20345U2.m131417a(30)) {
                    m133518b(this.f149348a);
                } else if (!this.f149353f) {
                    m133518b(this.f149348a);
                    this.f149353f = true;
                    this.f149351d.m130304y();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f149349b;
    }

    @Override // com.yandex.metrica.impl.p356ob.C21116x.b
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public synchronized void mo133355a(@NonNull Activity activity) {
        this.f149350c = new WeakReference<>(activity);
        if (this.f149349b == null) {
            m133518b(activity);
        }
    }
}
