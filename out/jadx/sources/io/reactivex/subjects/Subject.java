package io.reactivex.subjects;

import io.reactivex.Observable;
import io.reactivex.Observer;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Subject<T> extends Observable<T> implements Observer<T> {
    /* JADX INFO: renamed from: F */
    public final Subject m150630F() {
        return this instanceof SerializedSubject ? this : new SerializedSubject(this);
    }
}
