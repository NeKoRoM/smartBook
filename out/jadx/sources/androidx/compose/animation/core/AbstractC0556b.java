package androidx.compose.animation.core;

/* JADX INFO: renamed from: androidx.compose.animation.core.b */
/* JADX INFO: loaded from: classes9.dex */
public abstract /* synthetic */ class AbstractC0556b {
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m3754a(double d3) {
        long jDoubleToLongBits = Double.doubleToLongBits(d3);
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }
}
