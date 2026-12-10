package androidx.constraintlayout.core.motion;

/* JADX INFO: loaded from: classes14.dex */
public class CustomVariable {

    /* JADX INFO: renamed from: a */
    String f32191a;

    /* JADX INFO: renamed from: b */
    private int f32192b;

    /* JADX INFO: renamed from: c */
    private int f32193c;

    /* JADX INFO: renamed from: d */
    private float f32194d;

    /* JADX INFO: renamed from: e */
    private String f32195e;

    /* JADX INFO: renamed from: f */
    boolean f32196f;

    public CustomVariable(CustomVariable customVariable) {
        this.f32193c = Integer.MIN_VALUE;
        this.f32194d = Float.NaN;
        this.f32195e = null;
        this.f32191a = customVariable.f32191a;
        this.f32192b = customVariable.f32192b;
        this.f32193c = customVariable.f32193c;
        this.f32194d = customVariable.f32194d;
        this.f32195e = customVariable.f32195e;
        this.f32196f = customVariable.f32196f;
    }

    public CustomVariable(String str, int i3, float f3) {
        this.f32193c = Integer.MIN_VALUE;
        this.f32195e = null;
        this.f32191a = str;
        this.f32192b = i3;
        this.f32194d = f3;
    }

    public CustomVariable(String str, int i3, int i4) {
        this.f32193c = Integer.MIN_VALUE;
        this.f32194d = Float.NaN;
        this.f32195e = null;
        this.f32191a = str;
        this.f32192b = i3;
        if (i3 == 901) {
            this.f32194d = i4;
        } else {
            this.f32193c = i4;
        }
    }

    public CustomVariable(String str, int i3, boolean z2) {
        this.f32193c = Integer.MIN_VALUE;
        this.f32194d = Float.NaN;
        this.f32195e = null;
        this.f32191a = str;
        this.f32192b = i3;
        this.f32196f = z2;
    }

    /* JADX INFO: renamed from: a */
    private static int m24502a(int i3) {
        int i4 = (i3 & (~(i3 >> 31))) - 255;
        return (i4 & (i4 >> 31)) + 255;
    }

    /* JADX INFO: renamed from: b */
    public static String m24503b(int i3) {
        String str = "00000000" + Integer.toHexString(i3);
        return "#" + str.substring(str.length() - 8);
    }

    /* JADX INFO: renamed from: c */
    public CustomVariable m24504c() {
        return new CustomVariable(this);
    }

    /* JADX INFO: renamed from: d */
    public boolean m24505d() {
        return this.f32196f;
    }

    /* JADX INFO: renamed from: e */
    public float m24506e() {
        return this.f32194d;
    }

    /* JADX INFO: renamed from: f */
    public int m24507f() {
        return this.f32193c;
    }

    /* JADX INFO: renamed from: g */
    public String m24508g() {
        return this.f32191a;
    }

    /* JADX INFO: renamed from: h */
    public String m24509h() {
        return this.f32195e;
    }

    /* JADX INFO: renamed from: i */
    public int m24510i() {
        return this.f32192b;
    }

    /* JADX INFO: renamed from: j */
    public float m24511j() {
        switch (this.f32192b) {
            case 900:
                return this.f32193c;
            case 901:
                return this.f32194d;
            case 902:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 903:
                throw new RuntimeException("Cannot interpolate String");
            case 904:
                return this.f32196f ? 1.0f : 0.0f;
            case 905:
                return this.f32194d;
            default:
                return Float.NaN;
        }
    }

    /* JADX INFO: renamed from: k */
    public void m24512k(float[] fArr) {
        switch (this.f32192b) {
            case 900:
                fArr[0] = this.f32193c;
                return;
            case 901:
                fArr[0] = this.f32194d;
                return;
            case 902:
                int i3 = this.f32193c;
                int i4 = (i3 >> 24) & 255;
                float fPow = (float) Math.pow(((i3 >> 16) & 255) / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(((i3 >> 8) & 255) / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow((i3 & 255) / 255.0f, 2.2d);
                fArr[0] = fPow;
                fArr[1] = fPow2;
                fArr[2] = fPow3;
                fArr[3] = i4 / 255.0f;
                return;
            case 903:
                throw new RuntimeException("Cannot interpolate String");
            case 904:
                fArr[0] = this.f32196f ? 1.0f : 0.0f;
                return;
            case 905:
                fArr[0] = this.f32194d;
                return;
            default:
                return;
        }
    }

    /* JADX INFO: renamed from: l */
    public boolean m24513l() {
        int i3 = this.f32192b;
        return (i3 == 903 || i3 == 904 || i3 == 906) ? false : true;
    }

    /* JADX INFO: renamed from: m */
    public int m24514m() {
        return this.f32192b != 902 ? 1 : 4;
    }

    /* JADX INFO: renamed from: n */
    public void m24515n(boolean z2) {
        this.f32196f = z2;
    }

    /* JADX INFO: renamed from: o */
    public void m24516o(float f3) {
        this.f32194d = f3;
    }

    /* JADX INFO: renamed from: p */
    public void m24517p(int i3) {
        this.f32193c = i3;
    }

    /* JADX INFO: renamed from: q */
    public void m24518q(MotionWidget motionWidget, float[] fArr) {
        int i3 = this.f32192b;
        switch (i3) {
            case 900:
                motionWidget.m24583H(this.f32191a, i3, (int) fArr[0]);
                return;
            case 901:
            case 905:
                motionWidget.m24582G(this.f32191a, i3, fArr[0]);
                return;
            case 902:
                motionWidget.m24583H(this.f32191a, this.f32192b, (m24502a((int) (fArr[3] * 255.0f)) << 24) | (m24502a((int) (((float) Math.pow(fArr[0], 0.45454545454545453d)) * 255.0f)) << 16) | (m24502a((int) (((float) Math.pow(fArr[1], 0.45454545454545453d)) * 255.0f)) << 8) | m24502a((int) (((float) Math.pow(fArr[2], 0.45454545454545453d)) * 255.0f)));
                return;
            case 903:
            case 906:
                throw new RuntimeException("unable to interpolate " + this.f32191a);
            case 904:
                motionWidget.m24584I(this.f32191a, i3, fArr[0] > 0.5f);
                return;
            default:
                return;
        }
    }

    /* JADX INFO: renamed from: r */
    public void m24519r(Object obj) {
        switch (this.f32192b) {
            case 900:
            case 906:
                this.f32193c = ((Integer) obj).intValue();
                break;
            case 901:
                this.f32194d = ((Float) obj).floatValue();
                break;
            case 902:
                this.f32193c = ((Integer) obj).intValue();
                break;
            case 903:
                this.f32195e = (String) obj;
                break;
            case 904:
                this.f32196f = ((Boolean) obj).booleanValue();
                break;
            case 905:
                this.f32194d = ((Float) obj).floatValue();
                break;
        }
    }

    /* JADX INFO: renamed from: s */
    public void m24520s(float[] fArr) {
        switch (this.f32192b) {
            case 900:
            case 906:
                this.f32193c = (int) fArr[0];
                return;
            case 901:
            case 905:
                this.f32194d = fArr[0];
                return;
            case 902:
                this.f32193c = ((Math.round(fArr[3] * 255.0f) & 255) << 24) | ((Math.round(((float) Math.pow(fArr[0], 0.5d)) * 255.0f) & 255) << 16) | ((Math.round(((float) Math.pow(fArr[1], 0.5d)) * 255.0f) & 255) << 8) | (Math.round(((float) Math.pow(fArr[2], 0.5d)) * 255.0f) & 255);
                return;
            case 903:
                throw new RuntimeException("Cannot interpolate String");
            case 904:
                this.f32196f = ((double) fArr[0]) > 0.5d;
                return;
            default:
                return;
        }
    }

    public String toString() {
        String str = this.f32191a + ':';
        switch (this.f32192b) {
            case 900:
                return str + this.f32193c;
            case 901:
                return str + this.f32194d;
            case 902:
                return str + m24503b(this.f32193c);
            case 903:
                return str + this.f32195e;
            case 904:
                return str + Boolean.valueOf(this.f32196f);
            case 905:
                return str + this.f32194d;
            default:
                return str + "????";
        }
    }
}
