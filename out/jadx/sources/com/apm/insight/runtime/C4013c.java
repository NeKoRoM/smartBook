package com.apm.insight.runtime;

import androidx.annotation.NonNull;
import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.IOOMCallback;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.apm.insight.runtime.c */
/* JADX INFO: loaded from: classes11.dex */
public class C4013c {

    /* JADX INFO: renamed from: a */
    private final List<ICrashCallback> f52368a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: b */
    private final List<ICrashCallback> f52369b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c */
    private final List<ICrashCallback> f52370c = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: d */
    private final List<ICrashCallback> f52371d = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: e */
    private final List<IOOMCallback> f52372e = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: com.apm.insight.runtime.c$1, reason: invalid class name */
    /* JADX INFO: loaded from: classes13.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f52373a;

        static {
            int[] iArr = new int[CrashType.values().length];
            f52373a = iArr;
            try {
                iArr[CrashType.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f52373a[CrashType.ANR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f52373a[CrashType.JAVA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f52373a[CrashType.LAUNCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f52373a[CrashType.NATIVE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public List<IOOMCallback> m45306a() {
        return this.f52372e;
    }

    /* JADX INFO: renamed from: a */
    void m45307a(ICrashCallback iCrashCallback, CrashType crashType) {
        List<ICrashCallback> list;
        int i3 = AnonymousClass1.f52373a[crashType.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 3) {
                    list = this.f52369b;
                } else if (i3 == 4) {
                    list = this.f52368a;
                } else if (i3 != 5) {
                    return;
                } else {
                    list = this.f52370c;
                }
            }
            list.add(iCrashCallback);
        }
        this.f52368a.add(iCrashCallback);
        this.f52369b.add(iCrashCallback);
        this.f52370c.add(iCrashCallback);
        list = this.f52371d;
        list.add(iCrashCallback);
    }

    /* JADX INFO: renamed from: a */
    void m45308a(IOOMCallback iOOMCallback) {
        this.f52372e.add(iOOMCallback);
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public List<ICrashCallback> m45309b() {
        return this.f52368a;
    }

    /* JADX INFO: renamed from: b */
    void m45310b(ICrashCallback iCrashCallback, CrashType crashType) {
        List<ICrashCallback> list;
        int i3 = AnonymousClass1.f52373a[crashType.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 3) {
                    list = this.f52369b;
                } else if (i3 == 4) {
                    list = this.f52368a;
                } else if (i3 != 5) {
                    return;
                } else {
                    list = this.f52370c;
                }
            }
            list.remove(iCrashCallback);
        }
        this.f52368a.remove(iCrashCallback);
        this.f52369b.remove(iCrashCallback);
        this.f52370c.remove(iCrashCallback);
        list = this.f52371d;
        list.remove(iCrashCallback);
    }

    /* JADX INFO: renamed from: b */
    void m45311b(IOOMCallback iOOMCallback) {
        this.f52372e.remove(iOOMCallback);
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public List<ICrashCallback> m45312c() {
        return this.f52369b;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public List<ICrashCallback> m45313d() {
        return this.f52370c;
    }

    @NonNull
    /* JADX INFO: renamed from: e */
    public List<ICrashCallback> m45314e() {
        return this.f52371d;
    }
}
