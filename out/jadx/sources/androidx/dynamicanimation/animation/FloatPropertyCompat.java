package androidx.dynamicanimation.animation;

import android.util.FloatProperty;

/* JADX INFO: loaded from: classes9.dex */
public abstract class FloatPropertyCompat<T> {

    /* JADX INFO: renamed from: a */
    final String f37301a;

    /* JADX INFO: renamed from: androidx.dynamicanimation.animation.FloatPropertyCompat$1 */
    /* JADX INFO: loaded from: classes7.dex */
    final class C22751 extends FloatPropertyCompat<Object> {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ FloatProperty f37302b;

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: a */
        public float mo30344a(Object obj) {
            return ((Float) this.f37302b.get(obj)).floatValue();
        }

        @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
        /* JADX INFO: renamed from: b */
        public void mo30345b(Object obj, float f3) {
            this.f37302b.setValue(obj, f3);
        }
    }

    public FloatPropertyCompat(String str) {
        this.f37301a = str;
    }

    /* JADX INFO: renamed from: a */
    public abstract float mo30344a(Object obj);

    /* JADX INFO: renamed from: b */
    public abstract void mo30345b(Object obj, float f3);
}
