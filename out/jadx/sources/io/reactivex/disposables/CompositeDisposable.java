package io.reactivex.disposables;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.internal.disposables.DisposableContainer;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.OpenHashSet;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes14.dex */
public final class CompositeDisposable implements Disposable, DisposableContainer {

    /* JADX INFO: renamed from: b */
    OpenHashSet f170698b;

    /* JADX INFO: renamed from: c */
    volatile boolean f170699c;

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
        ObjectHelper.m149532d(disposable, "disposables is null");
        if (this.f170699c) {
            return false;
        }
        synchronized (this) {
            try {
                if (this.f170699c) {
                    return false;
                }
                OpenHashSet openHashSet = this.f170698b;
                if (openHashSet != null && openHashSet.m150487e(disposable)) {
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
        ObjectHelper.m149532d(disposable, "disposable is null");
        if (!this.f170699c) {
            synchronized (this) {
                try {
                    if (!this.f170699c) {
                        OpenHashSet openHashSet = this.f170698b;
                        if (openHashSet == null) {
                            openHashSet = new OpenHashSet();
                            this.f170698b = openHashSet;
                        }
                        openHashSet.m150484a(disposable);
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
        return this.f170699c;
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        if (this.f170699c) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f170699c) {
                    return;
                }
                this.f170699c = true;
                OpenHashSet openHashSet = this.f170698b;
                this.f170698b = null;
                m149460f(openHashSet);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m149459e() {
        if (this.f170699c) {
            return;
        }
        synchronized (this) {
            try {
                if (this.f170699c) {
                    return;
                }
                OpenHashSet openHashSet = this.f170698b;
                this.f170698b = null;
                m149460f(openHashSet);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    void m149460f(OpenHashSet openHashSet) {
        if (openHashSet == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Object obj : openHashSet.m150485b()) {
            if (obj instanceof Disposable) {
                try {
                    ((Disposable) obj).dispose();
                } catch (Throwable th) {
                    Exceptions.m149474b(th);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th);
                }
            }
        }
        if (arrayList != null) {
            if (arrayList.size() != 1) {
                throw new CompositeException(arrayList);
            }
            throw ExceptionHelper.m150459e((Throwable) arrayList.get(0));
        }
    }

    /* JADX INFO: renamed from: g */
    public int m149461g() {
        if (this.f170699c) {
            return 0;
        }
        synchronized (this) {
            try {
                if (this.f170699c) {
                    return 0;
                }
                OpenHashSet openHashSet = this.f170698b;
                return openHashSet != null ? openHashSet.m150489g() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
