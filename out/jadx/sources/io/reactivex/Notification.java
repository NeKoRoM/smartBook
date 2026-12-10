package io.reactivex;

import com.json.C14170v8;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.NotificationLite;

/* JADX INFO: loaded from: classes14.dex */
public final class Notification<T> {

    /* JADX INFO: renamed from: b */
    static final Notification f170659b = new Notification(null);

    /* JADX INFO: renamed from: a */
    final Object f170660a;

    private Notification(Object obj) {
        this.f170660a = obj;
    }

    /* JADX INFO: renamed from: a */
    public static Notification m149390a() {
        return f170659b;
    }

    /* JADX INFO: renamed from: b */
    public static Notification m149391b(Throwable th) {
        ObjectHelper.m149532d(th, "error is null");
        return new Notification(NotificationLite.m150476i(th));
    }

    /* JADX INFO: renamed from: c */
    public static Notification m149392c(Object obj) {
        ObjectHelper.m149532d(obj, "value is null");
        return new Notification(obj);
    }

    /* JADX INFO: renamed from: d */
    public Throwable m149393d() {
        Object obj = this.f170660a;
        if (NotificationLite.m150480n(obj)) {
            return NotificationLite.m150477j(obj);
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public Object m149394e() {
        Object obj = this.f170660a;
        if (obj == null || NotificationLite.m150480n(obj)) {
            return null;
        }
        return this.f170660a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Notification) {
            return ObjectHelper.m149531c(this.f170660a, ((Notification) obj).f170660a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public boolean m149395f() {
        return this.f170660a == null;
    }

    /* JADX INFO: renamed from: g */
    public boolean m149396g() {
        return NotificationLite.m150480n(this.f170660a);
    }

    /* JADX INFO: renamed from: h */
    public boolean m149397h() {
        Object obj = this.f170660a;
        return (obj == null || NotificationLite.m150480n(obj)) ? false : true;
    }

    public int hashCode() {
        Object obj = this.f170660a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public String toString() {
        Object obj = this.f170660a;
        if (obj == null) {
            return "OnCompleteNotification";
        }
        if (NotificationLite.m150480n(obj)) {
            return "OnErrorNotification[" + NotificationLite.m150477j(obj) + C14170v8.i.f104248e;
        }
        return "OnNextNotification[" + this.f170660a + C14170v8.i.f104248e;
    }
}
