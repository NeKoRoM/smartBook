package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.CustomAttribute;
import androidx.constraintlayout.core.motion.CustomVariable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public class KeyFrameArray {

    /* JADX INFO: loaded from: classes.dex */
    public static class CustomArray {

        /* JADX INFO: renamed from: a */
        int[] f32463a;

        /* JADX INFO: renamed from: b */
        CustomAttribute[] f32464b;

        /* JADX INFO: renamed from: c */
        int f32465c;

        /* JADX INFO: renamed from: a */
        public int m24670a(int i3) {
            return this.f32463a[i3];
        }

        /* JADX INFO: renamed from: b */
        public int m24671b() {
            return this.f32465c;
        }

        /* JADX INFO: renamed from: c */
        public CustomAttribute m24672c(int i3) {
            return this.f32464b[this.f32463a[i3]];
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static class CustomVar {

        /* JADX INFO: renamed from: a */
        int[] f32466a = new int[101];

        /* JADX INFO: renamed from: b */
        CustomVariable[] f32467b = new CustomVariable[101];

        /* JADX INFO: renamed from: c */
        int f32468c;

        public CustomVar() {
            m24674b();
        }

        /* JADX INFO: renamed from: a */
        public void m24673a(int i3, CustomVariable customVariable) {
            if (this.f32467b[i3] != null) {
                m24676d(i3);
            }
            this.f32467b[i3] = customVariable;
            int[] iArr = this.f32466a;
            int i4 = this.f32468c;
            this.f32468c = i4 + 1;
            iArr[i4] = i3;
            Arrays.sort(iArr);
        }

        /* JADX INFO: renamed from: b */
        public void m24674b() {
            Arrays.fill(this.f32466a, 999);
            Arrays.fill(this.f32467b, (Object) null);
            this.f32468c = 0;
        }

        /* JADX INFO: renamed from: c */
        public int m24675c(int i3) {
            return this.f32466a[i3];
        }

        /* JADX INFO: renamed from: d */
        public void m24676d(int i3) {
            this.f32467b[i3] = null;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                int i6 = this.f32468c;
                if (i4 >= i6) {
                    this.f32468c = i6 - 1;
                    return;
                }
                int[] iArr = this.f32466a;
                if (i3 == iArr[i4]) {
                    iArr[i4] = 999;
                    i5++;
                }
                if (i4 != i5) {
                    iArr[i4] = iArr[i5];
                }
                i5++;
                i4++;
            }
        }

        /* JADX INFO: renamed from: e */
        public int m24677e() {
            return this.f32468c;
        }

        /* JADX INFO: renamed from: f */
        public CustomVariable m24678f(int i3) {
            return this.f32467b[this.f32466a[i3]];
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    static class FloatArray {

        /* JADX INFO: renamed from: a */
        int[] f32469a;

        /* JADX INFO: renamed from: b */
        float[][] f32470b;

        /* JADX INFO: renamed from: c */
        int f32471c;

        /* JADX INFO: renamed from: a */
        public void m24679a(int i3, float[] fArr) {
            if (this.f32470b[i3] != null) {
                m24680b(i3);
            }
            this.f32470b[i3] = fArr;
            int[] iArr = this.f32469a;
            int i4 = this.f32471c;
            this.f32471c = i4 + 1;
            iArr[i4] = i3;
            Arrays.sort(iArr);
        }

        /* JADX INFO: renamed from: b */
        public void m24680b(int i3) {
            this.f32470b[i3] = null;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                int i6 = this.f32471c;
                if (i4 >= i6) {
                    this.f32471c = i6 - 1;
                    return;
                }
                int[] iArr = this.f32469a;
                if (i3 == iArr[i4]) {
                    iArr[i4] = 999;
                    i5++;
                }
                if (i4 != i5) {
                    iArr[i4] = iArr[i5];
                }
                i5++;
                i4++;
            }
        }

        /* JADX INFO: renamed from: c */
        public float[] m24681c(int i3) {
            return this.f32470b[this.f32469a[i3]];
        }
    }
}
