package com.yandex.mobile.ads.impl;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.s0 */
/* JADX INFO: loaded from: classes11.dex */
@SourceDebugExtension
public final class C22416s0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ArrayList f158158a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.s0$a */
    /* JADX INFO: loaded from: classes4.dex */
    static final class a extends Lambda implements Function1<WeakReference<Activity>, Boolean> {

        /* JADX INFO: renamed from: b */
        public static final a f158159b = new a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            WeakReference it = (WeakReference) obj;
            Intrinsics.m151744j(it, "it");
            Activity activity = (Activity) it.get();
            return Boolean.valueOf(activity == null || activity.isFinishing() || activity.isDestroyed());
        }
    }

    public C22416s0(@Nullable Activity activity) {
        ArrayList arrayList = new ArrayList();
        this.f158158a = arrayList;
        if (activity != null) {
            arrayList.add(new WeakReference(activity));
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Activity m140590a() {
        Activity activity;
        synchronized (this) {
            CollectionsKt.m151068M(this.f158158a, a.f158159b);
            WeakReference weakReference = (WeakReference) CollectionsKt.m151152w0(this.f158158a);
            activity = weakReference != null ? (Activity) weakReference.get() : null;
        }
        return activity;
    }

    /* JADX INFO: renamed from: a */
    public final void m140591a(@NotNull Activity activity) {
        Intrinsics.m151744j(activity, "activity");
        synchronized (this) {
            try {
                ArrayList arrayList = this.f158158a;
                if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    do {
                        if (it.hasNext()) {
                        }
                    } while (!Intrinsics.m151739e(((WeakReference) it.next()).get(), activity));
                    Unit unit = Unit.f175455a;
                }
                this.f158158a.add(new WeakReference(activity));
                Objects.toString(activity);
                dl0.m135495a(new Object[0]);
                Unit unit2 = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m140592b(@NotNull Activity activity) {
        Object next;
        Intrinsics.m151744j(activity, "activity");
        synchronized (this) {
            try {
                Iterator it = this.f158158a.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.m151739e(((WeakReference) next).get(), activity));
                WeakReference weakReference = (WeakReference) next;
                if (weakReference != null) {
                    this.f158158a.remove(weakReference);
                    Objects.toString(activity);
                    dl0.m135495a(new Object[0]);
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
