package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes14.dex */
abstract class Action<T> {

    /* JADX INFO: renamed from: a */
    final Picasso f130909a;

    /* JADX INFO: renamed from: b */
    final Request f130910b;

    /* JADX INFO: renamed from: c */
    final WeakReference f130911c;

    /* JADX INFO: renamed from: d */
    final boolean f130912d;

    /* JADX INFO: renamed from: e */
    final int f130913e;

    /* JADX INFO: renamed from: f */
    final int f130914f;

    /* JADX INFO: renamed from: g */
    final int f130915g;

    /* JADX INFO: renamed from: h */
    final Drawable f130916h;

    /* JADX INFO: renamed from: i */
    final String f130917i;

    /* JADX INFO: renamed from: j */
    final Object f130918j;

    /* JADX INFO: renamed from: k */
    boolean f130919k;

    /* JADX INFO: renamed from: l */
    boolean f130920l;

    /* JADX INFO: loaded from: classes10.dex */
    static class RequestWeakReference<M> extends WeakReference<M> {

        /* JADX INFO: renamed from: a */
        final Action f130921a;

        RequestWeakReference(Action action, Object obj, ReferenceQueue referenceQueue) {
            super(obj, referenceQueue);
            this.f130921a = action;
        }
    }

    Action(Picasso picasso, Object obj, Request request, int i3, int i4, int i5, Drawable drawable, String str, Object obj2, boolean z2) {
        this.f130909a = picasso;
        this.f130910b = request;
        this.f130911c = obj == null ? null : new RequestWeakReference(this, obj, picasso.f131031k);
        this.f130913e = i3;
        this.f130914f = i4;
        this.f130912d = z2;
        this.f130915g = i5;
        this.f130916h = drawable;
        this.f130917i = str;
        this.f130918j = obj2 == null ? this : obj2;
    }

    /* JADX INFO: renamed from: a */
    void mo119498a() {
        this.f130920l = true;
    }

    /* JADX INFO: renamed from: b */
    abstract void mo119499b(Bitmap bitmap, Picasso.LoadedFrom loadedFrom);

    /* JADX INFO: renamed from: c */
    abstract void mo119500c(Exception exc);

    /* JADX INFO: renamed from: d */
    String m119501d() {
        return this.f130917i;
    }

    /* JADX INFO: renamed from: e */
    int m119502e() {
        return this.f130913e;
    }

    /* JADX INFO: renamed from: f */
    int m119503f() {
        return this.f130914f;
    }

    /* JADX INFO: renamed from: g */
    Picasso m119504g() {
        return this.f130909a;
    }

    /* JADX INFO: renamed from: h */
    Picasso.Priority m119505h() {
        return this.f130910b.f131100t;
    }

    /* JADX INFO: renamed from: i */
    Request m119506i() {
        return this.f130910b;
    }

    /* JADX INFO: renamed from: j */
    Object m119507j() {
        return this.f130918j;
    }

    /* JADX INFO: renamed from: k */
    Object mo119508k() {
        WeakReference weakReference = this.f130911c;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    /* JADX INFO: renamed from: l */
    boolean m119509l() {
        return this.f130920l;
    }

    /* JADX INFO: renamed from: m */
    boolean m119510m() {
        return this.f130919k;
    }
}
