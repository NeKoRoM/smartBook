package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.MotionWidget;
import androidx.constraintlayout.core.motion.utils.FloatRect;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public class MotionKeyTrigger extends MotionKey {

    /* JADX INFO: renamed from: g */
    private int f32377g = -1;

    /* JADX INFO: renamed from: h */
    private String f32378h = null;

    /* JADX INFO: renamed from: i */
    private int f32379i;

    /* JADX INFO: renamed from: j */
    private String f32380j;

    /* JADX INFO: renamed from: k */
    private String f32381k;

    /* JADX INFO: renamed from: l */
    private int f32382l;

    /* JADX INFO: renamed from: m */
    private int f32383m;

    /* JADX INFO: renamed from: n */
    float f32384n;

    /* JADX INFO: renamed from: o */
    private boolean f32385o;

    /* JADX INFO: renamed from: p */
    private boolean f32386p;

    /* JADX INFO: renamed from: q */
    private boolean f32387q;

    /* JADX INFO: renamed from: r */
    private float f32388r;

    /* JADX INFO: renamed from: s */
    private float f32389s;

    /* JADX INFO: renamed from: t */
    private boolean f32390t;

    /* JADX INFO: renamed from: u */
    int f32391u;

    /* JADX INFO: renamed from: v */
    int f32392v;

    /* JADX INFO: renamed from: w */
    int f32393w;

    /* JADX INFO: renamed from: x */
    FloatRect f32394x;

    /* JADX INFO: renamed from: y */
    FloatRect f32395y;

    public MotionKeyTrigger() {
        int i3 = MotionKey.f32304f;
        this.f32379i = i3;
        this.f32380j = null;
        this.f32381k = null;
        this.f32382l = i3;
        this.f32383m = i3;
        this.f32384n = 0.1f;
        this.f32385o = true;
        this.f32386p = true;
        this.f32387q = true;
        this.f32388r = Float.NaN;
        this.f32390t = false;
        this.f32391u = i3;
        this.f32392v = i3;
        this.f32393w = i3;
        this.f32394x = new FloatRect();
        this.f32395y = new FloatRect();
        this.f32308d = 5;
        this.f32309e = new HashMap();
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey, androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: a */
    public boolean mo24530a(int i3, int i4) {
        if (i3 == 307) {
            this.f32383m = i4;
            return true;
        }
        if (i3 == 308) {
            this.f32382l = m24621l(Integer.valueOf(i4));
            return true;
        }
        if (i3 == 311) {
            this.f32379i = i4;
            return true;
        }
        switch (i3) {
            case 301:
                this.f32393w = i4;
                return true;
            case 302:
                this.f32392v = i4;
                return true;
            case 303:
                this.f32391u = i4;
                return true;
            default:
                return super.mo24530a(i3, i4);
        }
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey, androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: b */
    public boolean mo24531b(int i3, float f3) {
        if (i3 != 305) {
            return super.mo24531b(i3, f3);
        }
        this.f32384n = f3;
        return true;
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey, androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: c */
    public boolean mo24532c(int i3, boolean z2) {
        if (i3 != 304) {
            return super.mo24532c(i3, z2);
        }
        this.f32390t = z2;
        return true;
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey, androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: d */
    public boolean mo24533d(int i3, String str) {
        if (i3 == 309) {
            this.f32381k = str;
            return true;
        }
        if (i3 == 310) {
            this.f32380j = str;
            return true;
        }
        if (i3 != 312) {
            return super.mo24533d(i3, str);
        }
        this.f32378h = str;
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x000b  */
    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: e */
    public int mo24534e(String str) {
        str.hashCode();
        switch (str) {
            case "positiveCross":
                return 309;
            case "viewTransitionOnPositiveCross":
                return 302;
            case "triggerCollisionId":
                return 307;
            case "triggerID":
                return 308;
            case "negativeCross":
                return 310;
            case "triggerCollisionView":
                return 306;
            case "viewTransitionOnNegativeCross":
                return 303;
            case "triggerSlack":
                return 305;
            case "viewTransitionOnCross":
                return 301;
            case "postLayout":
                return 304;
            case "triggerReceiver":
                return 311;
            default:
                return -1;
        }
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey
    /* JADX INFO: renamed from: f */
    public void mo24615f(HashMap map) {
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey
    /* JADX INFO: renamed from: g */
    public MotionKey clone() {
        return new MotionKeyTrigger().m24627n(this);
    }

    @Override // androidx.constraintlayout.core.motion.key.MotionKey
    /* JADX INFO: renamed from: i */
    public void mo24618i(HashSet hashSet) {
    }

    /* JADX INFO: renamed from: m */
    public void m24626m(float f3, MotionWidget motionWidget) {
    }

    /* JADX INFO: renamed from: n */
    public MotionKeyTrigger m24627n(MotionKey motionKey) {
        super.mo24617h(motionKey);
        MotionKeyTrigger motionKeyTrigger = (MotionKeyTrigger) motionKey;
        this.f32377g = motionKeyTrigger.f32377g;
        this.f32378h = motionKeyTrigger.f32378h;
        this.f32379i = motionKeyTrigger.f32379i;
        this.f32380j = motionKeyTrigger.f32380j;
        this.f32381k = motionKeyTrigger.f32381k;
        this.f32382l = motionKeyTrigger.f32382l;
        this.f32383m = motionKeyTrigger.f32383m;
        this.f32384n = motionKeyTrigger.f32384n;
        this.f32385o = motionKeyTrigger.f32385o;
        this.f32386p = motionKeyTrigger.f32386p;
        this.f32387q = motionKeyTrigger.f32387q;
        this.f32388r = motionKeyTrigger.f32388r;
        this.f32389s = motionKeyTrigger.f32389s;
        this.f32390t = motionKeyTrigger.f32390t;
        this.f32394x = motionKeyTrigger.f32394x;
        this.f32395y = motionKeyTrigger.f32395y;
        return this;
    }
}
