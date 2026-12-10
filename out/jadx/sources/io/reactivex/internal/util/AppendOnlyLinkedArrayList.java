package io.reactivex.internal.util;

import io.reactivex.Observer;
import io.reactivex.functions.Predicate;
import org.reactivestreams.Subscriber;

/* JADX INFO: loaded from: classes14.dex */
public class AppendOnlyLinkedArrayList<T> {

    /* JADX INFO: renamed from: a */
    final int f175035a;

    /* JADX INFO: renamed from: b */
    final Object[] f175036b;

    /* JADX INFO: renamed from: c */
    Object[] f175037c;

    /* JADX INFO: renamed from: d */
    int f175038d;

    public interface NonThrowingPredicate<T> extends Predicate<T> {
        @Override // io.reactivex.functions.Predicate
        boolean test(Object obj);
    }

    public AppendOnlyLinkedArrayList(int i3) {
        this.f175035a = i3;
        Object[] objArr = new Object[i3 + 1];
        this.f175036b = objArr;
        this.f175037c = objArr;
    }

    /* JADX INFO: renamed from: a */
    public boolean m150428a(Observer observer) {
        Object[] objArr = this.f175036b;
        int i3 = this.f175035a;
        while (true) {
            if (objArr == null) {
                return false;
            }
            for (int i4 = 0; i4 < i3; i4++) {
                Object[] objArr2 = objArr[i4];
                if (objArr2 == null) {
                    break;
                }
                if (NotificationLite.m150472c(objArr2, observer)) {
                    return true;
                }
            }
            objArr = objArr[i3];
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m150429b(Subscriber subscriber) {
        Object[] objArr = this.f175036b;
        int i3 = this.f175035a;
        while (true) {
            if (objArr == null) {
                return false;
            }
            for (int i4 = 0; i4 < i3; i4++) {
                Object[] objArr2 = objArr[i4];
                if (objArr2 == null) {
                    break;
                }
                if (NotificationLite.m150473d(objArr2, subscriber)) {
                    return true;
                }
            }
            objArr = objArr[i3];
        }
    }

    /* JADX INFO: renamed from: c */
    public void m150430c(Object obj) {
        int i3 = this.f175035a;
        int i4 = this.f175038d;
        if (i4 == i3) {
            Object[] objArr = new Object[i3 + 1];
            this.f175037c[i3] = objArr;
            this.f175037c = objArr;
            i4 = 0;
        }
        this.f175037c[i4] = obj;
        this.f175038d = i4 + 1;
    }

    /* JADX INFO: renamed from: d */
    public void m150431d(NonThrowingPredicate nonThrowingPredicate) {
        int i3 = this.f175035a;
        for (Object[] objArr = this.f175036b; objArr != null; objArr = objArr[i3]) {
            for (int i4 = 0; i4 < i3; i4++) {
                Object obj = objArr[i4];
                if (obj == null) {
                    break;
                } else {
                    if (nonThrowingPredicate.test(obj)) {
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m150432e(Object obj) {
        this.f175036b[0] = obj;
    }
}
