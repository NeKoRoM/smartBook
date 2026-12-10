package io.reactivex.internal.disposables;

import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class ListCompositeDisposable implements Disposable, DisposableContainer {

    /* JADX INFO: renamed from: b */
    List f170713b;

    /* JADX INFO: renamed from: c */
    volatile boolean f170714c;

    @Override // io.reactivex.internal.disposables.DisposableContainer
    /* JADX INFO: renamed from: a */
    public boolean mo149456a(Disposable disposable) {
        if (!mo149457b(disposable)) {
            return false;
        }
        disposable.dispose();
        return true;
    }

    @Override // io.reactivex.internal.disposables.DisposableContainer
    /* JADX INFO: renamed from: b */
    public boolean mo149457b(Disposable disposable) {
        ObjectHelper.m149532d(disposable, "Disposable item is null");
        if (this.f170714c) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f170714c) {
                    return false;
                }
                List list = this.f170713b;
                if (list != null && list.remove(disposable)) {
                    return true;
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // io.reactivex.internal.disposables.DisposableContainer
    /* JADX INFO: renamed from: c */
    public boolean mo149458c(Disposable disposable) {
        ObjectHelper.m149532d(disposable, "d is null");
        if (!this.f170714c) {
            synchronized (this) {
                try {
                    if (!this.f170714c) {
                        List linkedList = this.f170713b;
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            this.f170713b = linkedList;
                        }
                        linkedList.add(disposable);
                        return true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        disposable.dispose();
        return false;
    }

    @Override // io.reactivex.disposables.Disposable
    /* JADX INFO: renamed from: d */
    public boolean mo149435d() {
        return this.f170714c;
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        if (this.f170714c) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f170714c) {
                    return;
                }
                this.f170714c = true;
                List list = this.f170713b;
                this.f170713b = null;
                m149503e(list);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    void m149503e(List list) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        ArrayList arrayList = null;
        while (it.hasNext()) {
            try {
                ((Disposable) it.next()).dispose();
            } catch (Throwable th) {
                Exceptions.m149474b(th);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(th);
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new CompositeException(arrayList);
            }
            throw ExceptionHelper.m150459e((Throwable) arrayList.get(0));
        }
    }
}
