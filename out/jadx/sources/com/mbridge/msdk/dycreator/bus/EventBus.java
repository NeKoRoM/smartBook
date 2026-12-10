package com.mbridge.msdk.dycreator.bus;

import android.os.Looper;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes11.dex */
public final class EventBus {

    /* JADX INFO: renamed from: b */
    private static volatile EventBus f122535b;

    /* JADX INFO: renamed from: n */
    private boolean f122547n;

    /* JADX INFO: renamed from: a */
    static ExecutorService f122534a = Executors.newCachedThreadPool();
    public static String TAG = "Event";

    /* JADX INFO: renamed from: c */
    private static final Map<Class<?>, List<Class<?>>> f122536c = new HashMap();

    /* JADX INFO: renamed from: d */
    private final Map<Class<?>, CopyOnWriteArrayList<Subscription>> f122537d = new HashMap();

    /* JADX INFO: renamed from: e */
    private final Map<Object, List<Class<?>>> f122538e = new HashMap();

    /* JADX INFO: renamed from: f */
    private final Map<Class<?>, Object> f122539f = new ConcurrentHashMap();

    /* JADX INFO: renamed from: g */
    private final ThreadLocal<List<Object>> f122540g = new ThreadLocal<List<Object>>() { // from class: com.mbridge.msdk.dycreator.bus.EventBus.1
        @Override // java.lang.ThreadLocal
        protected /* synthetic */ List<Object> initialValue() {
            return new ArrayList();
        }
    };

    /* JADX INFO: renamed from: h */
    private final ThreadLocal<BooleanWrapper> f122541h = new ThreadLocal<BooleanWrapper>() { // from class: com.mbridge.msdk.dycreator.bus.EventBus.2
        @Override // java.lang.ThreadLocal
        protected /* synthetic */ BooleanWrapper initialValue() {
            return new BooleanWrapper();
        }
    };

    /* JADX INFO: renamed from: i */
    private String f122542i = "onEvent";

    /* JADX INFO: renamed from: j */
    private final HandlerPoster f122543j = new HandlerPoster(this, Looper.getMainLooper(), 10);

    /* JADX INFO: renamed from: k */
    private final BackgroundPoster f122544k = new BackgroundPoster(this);

    /* JADX INFO: renamed from: l */
    private final AsyncPoster f122545l = new AsyncPoster(this);

    /* JADX INFO: renamed from: m */
    private final SubscriberMethodFinder f122546m = new SubscriberMethodFinder();

    /* JADX INFO: renamed from: o */
    private boolean f122548o = true;

    /* JADX INFO: renamed from: p */
    private Map<String, Object> f122549p = new ConcurrentHashMap();

    /* JADX INFO: renamed from: com.mbridge.msdk.dycreator.bus.EventBus$3 */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class C162733 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f122552a;

        static {
            int[] iArr = new int[ThreadMode.values().length];
            f122552a = iArr;
            try {
                iArr[ThreadMode.PostThread.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f122552a[ThreadMode.MainThread.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f122552a[ThreadMode.BackgroundThread.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f122552a[ThreadMode.Async.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static final class BooleanWrapper {

        /* JADX INFO: renamed from: a */
        boolean f122553a;

        BooleanWrapper() {
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    interface PostCallback {
        void onPostCompleted(List<SubscriberExceptionEvent> list);
    }

    /* JADX INFO: renamed from: a */
    private List<Class<?>> m111805a(Class<?> cls) {
        List<Class<?>> arrayList;
        Map<Class<?>, List<Class<?>>> map = f122536c;
        synchronized (map) {
            try {
                arrayList = map.get(cls);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    for (Class<?> superclass = cls; superclass != null; superclass = superclass.getSuperclass()) {
                        arrayList.add(superclass);
                        m111812a(arrayList, superclass.getInterfaces());
                    }
                    f122536c.put(cls, arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private void m111806a(Subscription subscription, Object obj) throws Error {
        try {
            subscription.f122571b.f122564a.invoke(subscription.f122570a, obj);
        } catch (IllegalAccessException e3) {
            throw new IllegalStateException("Unexpected exception", e3);
        } catch (InvocationTargetException e4) {
            Throwable cause = e4.getCause();
            if (!(obj instanceof SubscriberExceptionEvent)) {
                if (this.f122548o) {
                    Log.e(TAG, "Could not dispatch event: " + obj.getClass() + " to subscribing class " + subscription.f122570a.getClass(), cause);
                }
                post(new SubscriberExceptionEvent(this, cause, obj, subscription.f122570a));
                return;
            }
            Log.e(TAG, "SubscriberExceptionEvent subscriber " + subscription.f122570a.getClass() + " threw an exception", cause);
            SubscriberExceptionEvent subscriberExceptionEvent = (SubscriberExceptionEvent) obj;
            Log.e(TAG, "Initial event " + subscriberExceptionEvent.causingEvent + " caused exception in " + subscriberExceptionEvent.causingSubscriber, subscriberExceptionEvent.throwable);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m111807a(Subscription subscription, Object obj, boolean z2) {
        int i3 = C162733.f122552a[subscription.f122571b.f122565b.ordinal()];
        if (i3 == 1) {
            m111806a(subscription, obj);
            return;
        }
        if (i3 == 2) {
            if (z2) {
                m111806a(subscription, obj);
                return;
            } else {
                this.f122543j.m111814a(subscription, obj);
                return;
            }
        }
        if (i3 == 3) {
            if (z2) {
                this.f122544k.enqueue(subscription, obj);
                return;
            } else {
                m111806a(subscription, obj);
                return;
            }
        }
        if (i3 == 4) {
            this.f122545l.enqueue(subscription, obj);
            return;
        }
        throw new IllegalStateException("Unknown thread mode: " + subscription.f122571b.f122565b);
    }

    /* JADX INFO: renamed from: a */
    private void m111808a(Object obj, SubscriberMethod subscriberMethod, boolean z2) {
        Object obj2;
        this.f122547n = true;
        Class<?> cls = subscriberMethod.f122566c;
        CopyOnWriteArrayList<Subscription> copyOnWriteArrayList = this.f122537d.get(cls);
        Subscription subscription = new Subscription(obj, subscriberMethod);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.f122537d.put(cls, copyOnWriteArrayList);
        } else {
            Iterator<Subscription> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                if (it.next().equals(subscription)) {
                    throw new EventBusException("Subscriber " + obj.getClass() + " already registered to event " + cls);
                }
            }
        }
        subscriberMethod.f122564a.setAccessible(true);
        copyOnWriteArrayList.add(subscription);
        List<Class<?>> arrayList = this.f122538e.get(obj);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f122538e.put(obj, arrayList);
        }
        arrayList.add(cls);
        if (z2) {
            synchronized (this.f122539f) {
                obj2 = this.f122539f.get(cls);
            }
            if (obj2 != null) {
                m111807a(subscription, obj2, Looper.getMainLooper() == Looper.myLooper());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m111809a(Object obj, Class<?> cls) {
        CopyOnWriteArrayList<Subscription> copyOnWriteArrayList = this.f122537d.get(cls);
        if (copyOnWriteArrayList != null) {
            int size = copyOnWriteArrayList.size();
            int i3 = 0;
            while (i3 < size) {
                if (copyOnWriteArrayList.get(i3).f122570a == obj) {
                    copyOnWriteArrayList.remove(i3);
                    i3--;
                    size--;
                }
                i3++;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m111810a(Object obj, String str, boolean z2) {
        Iterator<SubscriberMethod> it = this.f122546m.m111823a(obj.getClass(), str).iterator();
        while (it.hasNext()) {
            m111808a(obj, it.next(), z2);
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m111811a(Object obj, String str, boolean z2, Class<?> cls, Class<?>... clsArr) {
        try {
            for (SubscriberMethod subscriberMethod : this.f122546m.m111823a(obj.getClass(), str)) {
                if (cls == subscriberMethod.f122566c) {
                    m111808a(obj, subscriberMethod, z2);
                } else if (clsArr != null) {
                    for (Class<?> cls2 : clsArr) {
                        if (cls2 == subscriberMethod.f122566c) {
                            m111808a(obj, subscriberMethod, z2);
                            break;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m111812a(List<Class<?>> list, Class<?>[] clsArr) {
        for (Class<?> cls : clsArr) {
            if (!list.contains(cls)) {
                list.add(cls);
                m111812a(list, cls.getInterfaces());
            }
        }
    }

    public static void clearCaches() {
        SubscriberMethodFinder.m111821a();
        f122536c.clear();
    }

    public static void clearSkipMethodNameVerifications() {
        SubscriberMethodFinder.clearSkipMethodNameVerifications();
    }

    public static EventBus getDefault() {
        if (f122535b == null) {
            synchronized (EventBus.class) {
                try {
                    if (f122535b == null) {
                        f122535b = new EventBus();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f122535b;
    }

    public static void skipMethodNameVerificationFor(Class<?> cls) {
        SubscriberMethodFinder.m111822a(cls);
    }

    /* JADX INFO: renamed from: a */
    final void m111813a(PendingPost pendingPost) {
        Object obj = pendingPost.f122559a;
        Subscription subscription = pendingPost.f122560b;
        PendingPost.m111816a(pendingPost);
        m111806a(subscription, obj);
    }

    public final void configureLogSubscriberExceptions(boolean z2) {
        if (this.f122547n) {
            throw new EventBusException("This method must be called before any registration");
        }
        this.f122548o = z2;
    }

    public final Object getStickyEvent(Class<?> cls) {
        Object obj;
        synchronized (this.f122539f) {
            obj = this.f122539f.get(cls);
        }
        return obj;
    }

    public final void post(Object obj) {
        CopyOnWriteArrayList<Subscription> copyOnWriteArrayList;
        List<Object> list = this.f122540g.get();
        list.add(obj);
        BooleanWrapper booleanWrapper = this.f122541h.get();
        if (booleanWrapper.f122553a) {
            return;
        }
        boolean z2 = Looper.getMainLooper() == Looper.myLooper();
        booleanWrapper.f122553a = true;
        while (!list.isEmpty()) {
            try {
                Object objRemove = list.remove(0);
                if (objRemove != null) {
                    try {
                        Class<?> cls = objRemove.getClass();
                        List<Class<?>> listM111805a = m111805a(cls);
                        int size = listM111805a.size();
                        boolean z3 = false;
                        for (int i3 = 0; i3 < size; i3++) {
                            Class<?> cls2 = listM111805a.get(i3);
                            synchronized (this) {
                                try {
                                    copyOnWriteArrayList = this.f122537d.get(cls2);
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            if (copyOnWriteArrayList != null) {
                                Iterator<Subscription> it = copyOnWriteArrayList.iterator();
                                while (it.hasNext()) {
                                    m111807a(it.next(), objRemove, z2);
                                }
                                z3 = true;
                            }
                        }
                        if (!z3) {
                            Log.d(TAG, "No subscripers registered for event " + cls);
                            if (cls != NoSubscriberEvent.class && cls != SubscriberExceptionEvent.class) {
                                post(new NoSubscriberEvent(this, objRemove));
                            }
                        }
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                }
            } catch (Throwable th2) {
                booleanWrapper.f122553a = false;
                throw th2;
            }
        }
        booleanWrapper.f122553a = false;
    }

    public final void postSticky(Object obj) {
        post(obj);
        synchronized (this.f122539f) {
            this.f122539f.put(obj.getClass(), obj);
        }
    }

    public final void register(Object obj) {
        m111810a(obj, this.f122542i, false);
    }

    public final void register(Object obj, Class<?> cls, Class<?>... clsArr) {
        m111811a(obj, this.f122542i, false, cls, clsArr);
    }

    public final void register(Object obj, String str) {
        m111810a(obj, str, false);
    }

    public final synchronized void register(Object obj, String str, Class<?> cls, Class<?>... clsArr) {
        m111811a(obj, str, false, cls, clsArr);
    }

    public final void register(String str, Object obj) {
        Map<String, Object> map = this.f122549p;
        if (map != null && map.containsKey(str)) {
            unregister(this.f122549p.get(str));
        }
        this.f122549p.put(str, obj);
        m111810a(obj, this.f122542i, false);
    }

    public final void registerSticky(Object obj) {
        m111810a(obj, this.f122542i, true);
    }

    public final void registerSticky(Object obj, Class<?> cls, Class<?>... clsArr) {
        m111811a(obj, this.f122542i, true, cls, clsArr);
    }

    public final void registerSticky(Object obj, String str) {
        m111810a(obj, str, true);
    }

    public final synchronized void registerSticky(Object obj, String str, Class<?> cls, Class<?>... clsArr) {
        m111811a(obj, str, true, cls, clsArr);
    }

    public final void release() {
        if (f122535b != null) {
            f122535b = null;
            f122534a = null;
            Map<Class<?>, List<Class<?>>> map = f122536c;
            if (map != null && map.size() > 0) {
                map.clear();
            }
            Map<Class<?>, CopyOnWriteArrayList<Subscription>> map2 = this.f122537d;
            if (map2 != null && map2.size() > 0) {
                this.f122537d.clear();
            }
            Map<Object, List<Class<?>>> map3 = this.f122538e;
            if (map3 != null && map3.size() > 0) {
                this.f122538e.clear();
            }
            Map<Class<?>, Object> map4 = this.f122539f;
            if (map4 != null && map4.size() > 0) {
                this.f122539f.clear();
            }
            Map<String, Object> map5 = this.f122549p;
            if (map5 == null || map5.size() <= 0) {
                return;
            }
            this.f122549p.clear();
        }
    }

    public final Object removeStickyEvent(Class<?> cls) {
        Object objRemove;
        synchronized (this.f122539f) {
            objRemove = this.f122539f.remove(cls);
        }
        return objRemove;
    }

    public final boolean removeStickyEvent(Object obj) {
        synchronized (this.f122539f) {
            try {
                Class<?> cls = obj.getClass();
                if (!obj.equals(this.f122539f.get(cls))) {
                    return false;
                }
                this.f122539f.remove(cls);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void unregister(Object obj) {
        try {
            List<Class<?>> list = this.f122538e.get(obj);
            if (list != null) {
                Iterator<Class<?>> it = list.iterator();
                while (it.hasNext()) {
                    m111809a(obj, it.next());
                }
                this.f122538e.remove(obj);
            } else {
                Log.w(TAG, "Subscriber to unregister was not registered before: " + obj.getClass());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void unregister(Object obj, Class<?>... clsArr) {
        try {
            if (clsArr.length == 0) {
                throw new IllegalArgumentException("Provide at least one event class");
            }
            List<Class<?>> list = this.f122538e.get(obj);
            if (list != null) {
                for (Class<?> cls : clsArr) {
                    m111809a(obj, cls);
                    list.remove(cls);
                }
                if (list.isEmpty()) {
                    this.f122538e.remove(obj);
                }
            } else {
                Log.w(TAG, "Subscriber to unregister was not registered before: " + obj.getClass());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void unregister(String str) {
        try {
            Map<String, Object> map = this.f122549p;
            if (map != null && map.containsKey(str)) {
                Object objRemove = this.f122549p.remove(str);
                List<Class<?>> list = this.f122538e.get(objRemove);
                if (list != null) {
                    Iterator<Class<?>> it = list.iterator();
                    while (it.hasNext()) {
                        m111809a(objRemove, it.next());
                    }
                    this.f122538e.remove(objRemove);
                } else {
                    Log.w(TAG, "Subscriber to unregister was not registered before: " + objRemove.getClass());
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
