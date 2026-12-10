package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes12.dex */
public abstract class MotionKey implements TypedValues {

    /* JADX INFO: renamed from: f */
    public static int f32304f = -1;

    /* JADX INFO: renamed from: a */
    public int f32305a;

    /* JADX INFO: renamed from: b */
    int f32306b;

    /* JADX INFO: renamed from: c */
    String f32307c;

    /* JADX INFO: renamed from: d */
    public int f32308d;

    /* JADX INFO: renamed from: e */
    public HashMap f32309e;

    public MotionKey() {
        int i3 = f32304f;
        this.f32305a = i3;
        this.f32306b = i3;
        this.f32307c = null;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: a */
    public boolean mo24530a(int i3, int i4) {
        if (i3 != 100) {
            return false;
        }
        this.f32305a = i4;
        return true;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: b */
    public boolean mo24531b(int i3, float f3) {
        return false;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: c */
    public boolean mo24532c(int i3, boolean z2) {
        return false;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    /* JADX INFO: renamed from: d */
    public boolean mo24533d(int i3, String str) {
        if (i3 != 101) {
            return false;
        }
        this.f32307c = str;
        return true;
    }

    /* JADX INFO: renamed from: f */
    public abstract void mo24615f(HashMap map);

    @Override // 
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public abstract MotionKey clone();

    /* JADX INFO: renamed from: h */
    public MotionKey mo24617h(MotionKey motionKey) {
        this.f32305a = motionKey.f32305a;
        this.f32306b = motionKey.f32306b;
        this.f32307c = motionKey.f32307c;
        this.f32308d = motionKey.f32308d;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public abstract void mo24618i(HashSet hashSet);

    /* JADX INFO: renamed from: j */
    public void mo24619j(HashMap map) {
    }

    /* JADX INFO: renamed from: k */
    float m24620k(Object obj) {
        return obj instanceof Float ? ((Float) obj).floatValue() : Float.parseFloat(obj.toString());
    }

    /* JADX INFO: renamed from: l */
    int m24621l(Object obj) {
        return obj instanceof Integer ? ((Integer) obj).intValue() : Integer.parseInt(obj.toString());
    }
}
