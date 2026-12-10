package kotlin.reflect.jvm.internal.impl.types;

import com.unity3d.services.ads.gmascar.utils.ScarConstants;

/* JADX INFO: loaded from: classes14.dex */
public enum Variance {
    INVARIANT("", true, true, 0),
    IN_VARIANCE(ScarConstants.IN_SIGNAL_KEY, true, false, -1),
    OUT_VARIANCE("out", false, true, 1);


    /* JADX INFO: renamed from: b */
    private final String f179903b;

    /* JADX INFO: renamed from: c */
    private final boolean f179904c;

    /* JADX INFO: renamed from: d */
    private final boolean f179905d;

    /* JADX INFO: renamed from: f */
    private final int f179906f;

    Variance(String str, boolean z2, boolean z3, int i3) {
        this.f179903b = str;
        this.f179904c = z2;
        this.f179905d = z3;
        this.f179906f = i3;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m157416b() {
        return this.f179905d;
    }

    /* JADX INFO: renamed from: c */
    public final String m157417c() {
        return this.f179903b;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f179903b;
    }
}
