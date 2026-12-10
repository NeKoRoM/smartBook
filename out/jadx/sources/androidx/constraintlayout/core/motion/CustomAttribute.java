package androidx.constraintlayout.core.motion;

/* JADX INFO: loaded from: classes12.dex */
public class CustomAttribute {

    /* JADX INFO: renamed from: a */
    private AttributeType f32177a;

    /* JADX INFO: renamed from: b */
    private int f32178b;

    /* JADX INFO: renamed from: c */
    private float f32179c;

    /* JADX INFO: renamed from: d */
    boolean f32180d;

    /* JADX INFO: renamed from: e */
    private int f32181e;

    /* JADX INFO: loaded from: classes4.dex */
    public enum AttributeType {
        INT_TYPE,
        FLOAT_TYPE,
        COLOR_TYPE,
        COLOR_DRAWABLE_TYPE,
        STRING_TYPE,
        BOOLEAN_TYPE,
        DIMENSION_TYPE,
        REFERENCE_TYPE
    }

    /* JADX INFO: renamed from: a */
    public void m24499a(float[] fArr) {
        switch (this.f32177a) {
            case INT_TYPE:
                fArr[0] = this.f32178b;
                return;
            case FLOAT_TYPE:
                fArr[0] = this.f32179c;
                return;
            case COLOR_TYPE:
            case COLOR_DRAWABLE_TYPE:
                int i3 = this.f32181e;
                int i4 = (i3 >> 24) & 255;
                float fPow = (float) Math.pow(((i3 >> 16) & 255) / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(((i3 >> 8) & 255) / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow((i3 & 255) / 255.0f, 2.2d);
                fArr[0] = fPow;
                fArr[1] = fPow2;
                fArr[2] = fPow3;
                fArr[3] = i4 / 255.0f;
                return;
            case STRING_TYPE:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case BOOLEAN_TYPE:
                fArr[0] = this.f32180d ? 1.0f : 0.0f;
                return;
            case DIMENSION_TYPE:
                fArr[0] = this.f32179c;
                return;
            default:
                return;
        }
    }

    /* JADX INFO: renamed from: b */
    public int m24500b() {
        int iOrdinal = this.f32177a.ordinal();
        return (iOrdinal == 2 || iOrdinal == 3) ? 4 : 1;
    }
}
