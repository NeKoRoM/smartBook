package androidx.loader.app;

import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.collection.SparseArrayCompat;
import androidx.loader.content.Loader;
import androidx.p504lifecycle.AbstractC2395i;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.MutableLiveData;
import androidx.p504lifecycle.Observer;
import androidx.p504lifecycle.ViewModel;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes10.dex */
class LoaderManagerImpl extends LoaderManager {

    /* JADX INFO: renamed from: c */
    static boolean f38554c;

    /* JADX INFO: renamed from: a */
    private final LifecycleOwner f38555a;

    /* JADX INFO: renamed from: b */
    private final LoaderViewModel f38556b;

    /* JADX INFO: loaded from: classes12.dex */
    public static class LoaderInfo<D> extends MutableLiveData<D> implements Loader.OnLoadCompleteListener<D> {

        /* JADX INFO: renamed from: l */
        private final int f38557l;

        /* JADX INFO: renamed from: m */
        private final Bundle f38558m;

        /* JADX INFO: renamed from: n */
        private final Loader f38559n;

        /* JADX INFO: renamed from: o */
        private LifecycleOwner f38560o;

        /* JADX INFO: renamed from: p */
        private LoaderObserver f38561p;

        /* JADX INFO: renamed from: q */
        private Loader f38562q;

        LoaderInfo(int i3, Bundle bundle, Loader loader, Loader loader2) {
            this.f38557l = i3;
            this.f38558m = bundle;
            this.f38559n = loader;
            this.f38562q = loader2;
            loader.registerListener(i3, this);
        }

        @Override // androidx.loader.content.Loader.OnLoadCompleteListener
        /* JADX INFO: renamed from: a */
        public void mo31584a(Loader loader, Object obj) {
            if (LoaderManagerImpl.f38554c) {
                Log.v("LoaderManager", "onLoadComplete: " + this);
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                mo31384o(obj);
                return;
            }
            if (LoaderManagerImpl.f38554c) {
                Log.w("LoaderManager", "onLoadComplete was incorrectly called on a background thread");
            }
            mo31382m(obj);
        }

        @Override // androidx.p504lifecycle.LiveData
        /* JADX INFO: renamed from: k */
        protected void mo31300k() {
            if (LoaderManagerImpl.f38554c) {
                Log.v("LoaderManager", "  Starting: " + this);
            }
            this.f38559n.startLoading();
        }

        @Override // androidx.p504lifecycle.LiveData
        /* JADX INFO: renamed from: l */
        protected void mo31302l() {
            if (LoaderManagerImpl.f38554c) {
                Log.v("LoaderManager", "  Stopping: " + this);
            }
            this.f38559n.stopLoading();
        }

        @Override // androidx.p504lifecycle.LiveData
        /* JADX INFO: renamed from: n */
        public void mo31383n(Observer observer) {
            super.mo31383n(observer);
            this.f38560o = null;
            this.f38561p = null;
        }

        @Override // androidx.p504lifecycle.MutableLiveData, androidx.p504lifecycle.LiveData
        /* JADX INFO: renamed from: o */
        public void mo31384o(Object obj) {
            super.mo31384o(obj);
            Loader loader = this.f38562q;
            if (loader != null) {
                loader.reset();
                this.f38562q = null;
            }
        }

        /* JADX INFO: renamed from: p */
        Loader m31585p(boolean z2) {
            if (LoaderManagerImpl.f38554c) {
                Log.v("LoaderManager", "  Destroying: " + this);
            }
            this.f38559n.cancelLoad();
            this.f38559n.abandon();
            LoaderObserver loaderObserver = this.f38561p;
            if (loaderObserver != null) {
                mo31383n(loaderObserver);
                if (z2) {
                    loaderObserver.m31592d();
                }
            }
            this.f38559n.unregisterListener(this);
            if ((loaderObserver == null || loaderObserver.m31591c()) && !z2) {
                return this.f38559n;
            }
            this.f38559n.reset();
            return this.f38562q;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: q */
        public void m31586q(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f38557l);
            printWriter.print(" mArgs=");
            printWriter.println(this.f38558m);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.f38559n);
            this.f38559n.dump(str + "  ", fileDescriptor, printWriter, strArr);
            if (this.f38561p != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.f38561p);
                this.f38561p.m31590b(str + "  ", printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(m31587r().dataToString(m31377f()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(m31379h());
        }

        /* JADX INFO: renamed from: r */
        Loader m31587r() {
            return this.f38559n;
        }

        /* JADX INFO: renamed from: s */
        void m31588s() {
            LifecycleOwner lifecycleOwner = this.f38560o;
            LoaderObserver loaderObserver = this.f38561p;
            if (lifecycleOwner == null || loaderObserver == null) {
                return;
            }
            super.mo31383n(loaderObserver);
            m31380i(lifecycleOwner, loaderObserver);
        }

        /* JADX INFO: renamed from: t */
        Loader m31589t(LifecycleOwner lifecycleOwner, LoaderManager.LoaderCallbacks loaderCallbacks) {
            LoaderObserver loaderObserver = new LoaderObserver(this.f38559n, loaderCallbacks);
            m31380i(lifecycleOwner, loaderObserver);
            LoaderObserver loaderObserver2 = this.f38561p;
            if (loaderObserver2 != null) {
                mo31383n(loaderObserver2);
            }
            this.f38560o = lifecycleOwner;
            this.f38561p = loaderObserver;
            return this.f38559n;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(64);
            sb.append("LoaderInfo{");
            sb.append(Integer.toHexString(System.identityHashCode(this)));
            sb.append(" #");
            sb.append(this.f38557l);
            sb.append(" : ");
            Class<?> cls = this.f38559n.getClass();
            sb.append(cls.getSimpleName());
            sb.append("{");
            sb.append(Integer.toHexString(System.identityHashCode(cls)));
            sb.append("}}");
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    static class LoaderObserver<D> implements Observer<D> {

        /* JADX INFO: renamed from: a */
        private final Loader f38563a;

        /* JADX INFO: renamed from: b */
        private final LoaderManager.LoaderCallbacks f38564b;

        /* JADX INFO: renamed from: c */
        private boolean f38565c = false;

        LoaderObserver(Loader loader, LoaderManager.LoaderCallbacks loaderCallbacks) {
            this.f38563a = loader;
            this.f38564b = loaderCallbacks;
        }

        @Override // androidx.p504lifecycle.Observer
        /* JADX INFO: renamed from: a */
        public void mo30816a(Object obj) {
            if (LoaderManagerImpl.f38554c) {
                Log.v("LoaderManager", "  onLoadFinished in " + this.f38563a + ": " + this.f38563a.dataToString(obj));
            }
            this.f38565c = true;
            this.f38564b.onLoadFinished(this.f38563a, obj);
        }

        /* JADX INFO: renamed from: b */
        public void m31590b(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.f38565c);
        }

        /* JADX INFO: renamed from: c */
        boolean m31591c() {
            return this.f38565c;
        }

        /* JADX INFO: renamed from: d */
        void m31592d() {
            if (this.f38565c) {
                if (LoaderManagerImpl.f38554c) {
                    Log.v("LoaderManager", "  Resetting: " + this.f38563a);
                }
                this.f38564b.onLoaderReset(this.f38563a);
            }
        }

        public String toString() {
            return this.f38564b.toString();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static class LoaderViewModel extends ViewModel {

        /* JADX INFO: renamed from: f */
        private static final ViewModelProvider.Factory f38566f = new ViewModelProvider.Factory() { // from class: androidx.loader.app.LoaderManagerImpl.LoaderViewModel.1
            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public ViewModel create(Class cls) {
                return new LoaderViewModel();
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                return AbstractC2395i.m31551b(this, cls, creationExtras);
            }

            @Override // androidx.lifecycle.ViewModelProvider.Factory
            public /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                return AbstractC2395i.m31552c(this, kClass, creationExtras);
            }
        };

        /* JADX INFO: renamed from: c */
        private SparseArrayCompat f38567c = new SparseArrayCompat();

        /* JADX INFO: renamed from: d */
        private boolean f38568d = false;

        LoaderViewModel() {
        }

        /* JADX INFO: renamed from: i */
        static LoaderViewModel m31593i(ViewModelStore viewModelStore) {
            return (LoaderViewModel) new ViewModelProvider(viewModelStore, f38566f).get(LoaderViewModel.class);
        }

        @Override // androidx.p504lifecycle.ViewModel
        /* JADX INFO: renamed from: f */
        protected void mo31059f() {
            super.mo31059f();
            int iM2648r = this.f38567c.m2648r();
            for (int i3 = 0; i3 < iM2648r; i3++) {
                ((LoaderInfo) this.f38567c.m2649s(i3)).m31585p(true);
            }
            this.f38567c.m2635b();
        }

        /* JADX INFO: renamed from: g */
        public void m31594g(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f38567c.m2648r() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i3 = 0; i3 < this.f38567c.m2648r(); i3++) {
                    LoaderInfo loaderInfo = (LoaderInfo) this.f38567c.m2649s(i3);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f38567c.m2644n(i3));
                    printWriter.print(": ");
                    printWriter.println(loaderInfo.toString());
                    loaderInfo.m31586q(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        /* JADX INFO: renamed from: h */
        void m31595h() {
            this.f38568d = false;
        }

        /* JADX INFO: renamed from: j */
        LoaderInfo m31596j(int i3) {
            return (LoaderInfo) this.f38567c.m2638e(i3);
        }

        /* JADX INFO: renamed from: k */
        boolean m31597k() {
            return this.f38568d;
        }

        /* JADX INFO: renamed from: l */
        void m31598l() {
            int iM2648r = this.f38567c.m2648r();
            for (int i3 = 0; i3 < iM2648r; i3++) {
                ((LoaderInfo) this.f38567c.m2649s(i3)).m31588s();
            }
        }

        /* JADX INFO: renamed from: n */
        void m31599n(int i3, LoaderInfo loaderInfo) {
            this.f38567c.m2645o(i3, loaderInfo);
        }

        /* JADX INFO: renamed from: o */
        void m31600o() {
            this.f38568d = true;
        }
    }

    LoaderManagerImpl(LifecycleOwner lifecycleOwner, ViewModelStore viewModelStore) {
        this.f38555a = lifecycleOwner;
        this.f38556b = LoaderViewModel.m31593i(viewModelStore);
    }

    /* JADX INFO: renamed from: e */
    private Loader m31583e(int i3, Bundle bundle, LoaderManager.LoaderCallbacks loaderCallbacks, Loader loader) {
        try {
            this.f38556b.m31600o();
            Loader loaderOnCreateLoader = loaderCallbacks.onCreateLoader(i3, bundle);
            if (loaderOnCreateLoader == null) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
            }
            if (loaderOnCreateLoader.getClass().isMemberClass() && !Modifier.isStatic(loaderOnCreateLoader.getClass().getModifiers())) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + loaderOnCreateLoader);
            }
            LoaderInfo loaderInfo = new LoaderInfo(i3, bundle, loaderOnCreateLoader, loader);
            if (f38554c) {
                Log.v("LoaderManager", "  Created new loader " + loaderInfo);
            }
            this.f38556b.m31599n(i3, loaderInfo);
            this.f38556b.m31595h();
            return loaderInfo.m31589t(this.f38555a, loaderCallbacks);
        } catch (Throwable th) {
            this.f38556b.m31595h();
            throw th;
        }
    }

    @Override // androidx.loader.app.LoaderManager
    /* JADX INFO: renamed from: a */
    public void mo31580a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f38556b.m31594g(str, fileDescriptor, printWriter, strArr);
    }

    @Override // androidx.loader.app.LoaderManager
    /* JADX INFO: renamed from: c */
    public Loader mo31581c(int i3, Bundle bundle, LoaderManager.LoaderCallbacks loaderCallbacks) {
        if (this.f38556b.m31597k()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        LoaderInfo loaderInfoM31596j = this.f38556b.m31596j(i3);
        if (f38554c) {
            Log.v("LoaderManager", "initLoader in " + this + ": args=" + bundle);
        }
        if (loaderInfoM31596j == null) {
            return m31583e(i3, bundle, loaderCallbacks, null);
        }
        if (f38554c) {
            Log.v("LoaderManager", "  Re-using existing loader " + loaderInfoM31596j);
        }
        return loaderInfoM31596j.m31589t(this.f38555a, loaderCallbacks);
    }

    @Override // androidx.loader.app.LoaderManager
    /* JADX INFO: renamed from: d */
    public void mo31582d() {
        this.f38556b.m31598l();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("LoaderManager{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" in ");
        Class<?> cls = this.f38555a.getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append("}}");
        return sb.toString();
    }
}
