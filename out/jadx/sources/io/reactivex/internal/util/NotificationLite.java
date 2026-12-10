package io.reactivex.internal.util;

import com.json.C14170v8;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import java.io.Serializable;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

/* JADX INFO: loaded from: classes9.dex */
public enum NotificationLite {
    COMPLETE;

    static final class DisposableNotification implements Serializable {

        /* JADX INFO: renamed from: b */
        final Disposable f175060b;

        DisposableNotification(Disposable disposable) {
            this.f175060b = disposable;
        }

        public String toString() {
            return "NotificationLite.Disposable[" + this.f175060b + C14170v8.i.f104248e;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static final class ErrorNotification implements Serializable {

        /* JADX INFO: renamed from: b */
        final Throwable f175061b;

        ErrorNotification(Throwable th) {
            this.f175061b = th;
        }

        public boolean equals(Object obj) {
            if (obj instanceof ErrorNotification) {
                return ObjectHelper.m149531c(this.f175061b, ((ErrorNotification) obj).f175061b);
            }
            return false;
        }

        public int hashCode() {
            return this.f175061b.hashCode();
        }

        public String toString() {
            return "NotificationLite.Error[" + this.f175061b + C14170v8.i.f104248e;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class SubscriptionNotification implements Serializable {

        /* JADX INFO: renamed from: b */
        final Subscription f175062b;

        SubscriptionNotification(Subscription subscription) {
            this.f175062b = subscription;
        }

        public String toString() {
            return "NotificationLite.Subscription[" + this.f175062b + C14170v8.i.f104248e;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m150470a(Object obj, Observer observer) {
        if (obj == COMPLETE) {
            observer.onComplete();
            return true;
        }
        if (obj instanceof ErrorNotification) {
            observer.onError(((ErrorNotification) obj).f175061b);
            return true;
        }
        observer.onNext(obj);
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m150471b(Object obj, Subscriber subscriber) {
        if (obj == COMPLETE) {
            subscriber.onComplete();
            return true;
        }
        if (obj instanceof ErrorNotification) {
            subscriber.onError(((ErrorNotification) obj).f175061b);
            return true;
        }
        subscriber.onNext(obj);
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m150472c(Object obj, Observer observer) {
        if (obj == COMPLETE) {
            observer.onComplete();
            return true;
        }
        if (obj instanceof ErrorNotification) {
            observer.onError(((ErrorNotification) obj).f175061b);
            return true;
        }
        if (obj instanceof DisposableNotification) {
            observer.mo104236a(((DisposableNotification) obj).f175060b);
            return false;
        }
        observer.onNext(obj);
        return false;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m150473d(Object obj, Subscriber subscriber) {
        if (obj == COMPLETE) {
            subscriber.onComplete();
            return true;
        }
        if (obj instanceof ErrorNotification) {
            subscriber.onError(((ErrorNotification) obj).f175061b);
            return true;
        }
        if (obj instanceof SubscriptionNotification) {
            subscriber.mo149384e(((SubscriptionNotification) obj).f175062b);
            return false;
        }
        subscriber.onNext(obj);
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static Object m150474e() {
        return COMPLETE;
    }

    /* JADX INFO: renamed from: g */
    public static Object m150475g(Disposable disposable) {
        return new DisposableNotification(disposable);
    }

    /* JADX INFO: renamed from: i */
    public static Object m150476i(Throwable th) {
        return new ErrorNotification(th);
    }

    /* JADX INFO: renamed from: j */
    public static Throwable m150477j(Object obj) {
        return ((ErrorNotification) obj).f175061b;
    }

    /* JADX INFO: renamed from: k */
    public static Object m150478k(Object obj) {
        return obj;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m150479m(Object obj) {
        return obj == COMPLETE;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m150480n(Object obj) {
        return obj instanceof ErrorNotification;
    }

    /* JADX INFO: renamed from: p */
    public static Object m150481p(Object obj) {
        return obj;
    }

    /* JADX INFO: renamed from: q */
    public static Object m150482q(Subscription subscription) {
        return new SubscriptionNotification(subscription);
    }

    @Override // java.lang.Enum
    public String toString() {
        return "NotificationLite.Complete";
    }
}
