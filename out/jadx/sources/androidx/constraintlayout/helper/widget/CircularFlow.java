package androidx.constraintlayout.helper.widget;

import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R;
import androidx.constraintlayout.widget.VirtualLayout;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class CircularFlow extends VirtualLayout {

    /* JADX INFO: renamed from: x */
    private static int f33326x;

    /* JADX INFO: renamed from: y */
    private static float f33327y;

    /* JADX INFO: renamed from: n */
    ConstraintLayout f33328n;

    /* JADX INFO: renamed from: o */
    int f33329o;

    /* JADX INFO: renamed from: p */
    private float[] f33330p;

    /* JADX INFO: renamed from: q */
    private int[] f33331q;

    /* JADX INFO: renamed from: r */
    private int f33332r;

    /* JADX INFO: renamed from: s */
    private int f33333s;

    /* JADX INFO: renamed from: t */
    private String f33334t;

    /* JADX INFO: renamed from: u */
    private String f33335u;

    /* JADX INFO: renamed from: v */
    private Float f33336v;

    /* JADX INFO: renamed from: w */
    private Integer f33337w;

    /* JADX INFO: renamed from: A */
    private void m25560A() {
        this.f33328n = (ConstraintLayout) getParent();
        for (int i3 = 0; i3 < this.f33982c; i3++) {
            View viewById = this.f33328n.getViewById(this.f33981b[i3]);
            if (viewById != null) {
                int i4 = f33326x;
                float f3 = f33327y;
                int[] iArr = this.f33331q;
                if (iArr == null || i3 >= iArr.length) {
                    Integer num = this.f33337w;
                    if (num == null || num.intValue() == -1) {
                        Log.e("CircularFlow", "Added radius to view with id: " + ((String) this.f33989k.get(Integer.valueOf(viewById.getId()))));
                    } else {
                        this.f33332r++;
                        if (this.f33331q == null) {
                            this.f33331q = new int[1];
                        }
                        int[] radius = getRadius();
                        this.f33331q = radius;
                        radius[this.f33332r - 1] = i4;
                    }
                } else {
                    i4 = iArr[i3];
                }
                float[] fArr = this.f33330p;
                if (fArr == null || i3 >= fArr.length) {
                    Float f4 = this.f33336v;
                    if (f4 == null || f4.floatValue() == -1.0f) {
                        Log.e("CircularFlow", "Added angle to view with id: " + ((String) this.f33989k.get(Integer.valueOf(viewById.getId()))));
                    } else {
                        this.f33333s++;
                        if (this.f33330p == null) {
                            this.f33330p = new float[1];
                        }
                        float[] angles = getAngles();
                        this.f33330p = angles;
                        angles[this.f33333s - 1] = f3;
                    }
                } else {
                    f3 = fArr[i3];
                }
                ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) viewById.getLayoutParams();
                layoutParams.f34051r = f3;
                layoutParams.f34047p = this.f33329o;
                layoutParams.f34049q = i4;
                viewById.setLayoutParams(layoutParams);
            }
        }
        m26113h();
    }

    private void setAngles(String str) {
        if (str == null) {
            return;
        }
        int i3 = 0;
        this.f33333s = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i3);
            if (iIndexOf == -1) {
                m25561y(str.substring(i3).trim());
                return;
            } else {
                m25561y(str.substring(i3, iIndexOf).trim());
                i3 = iIndexOf + 1;
            }
        }
    }

    private void setRadius(String str) {
        if (str == null) {
            return;
        }
        int i3 = 0;
        this.f33332r = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i3);
            if (iIndexOf == -1) {
                m25562z(str.substring(i3).trim());
                return;
            } else {
                m25562z(str.substring(i3, iIndexOf).trim());
                i3 = iIndexOf + 1;
            }
        }
    }

    /* JADX INFO: renamed from: y */
    private void m25561y(String str) {
        float[] fArr;
        if (str == null || str.length() == 0 || this.f33983d == null || (fArr = this.f33330p) == null) {
            return;
        }
        if (this.f33333s + 1 > fArr.length) {
            this.f33330p = Arrays.copyOf(fArr, fArr.length + 1);
        }
        this.f33330p[this.f33333s] = Integer.parseInt(str);
        this.f33333s++;
    }

    /* JADX INFO: renamed from: z */
    private void m25562z(String str) {
        int[] iArr;
        if (str == null || str.length() == 0 || this.f33983d == null || (iArr = this.f33331q) == null) {
            return;
        }
        if (this.f33332r + 1 > iArr.length) {
            this.f33331q = Arrays.copyOf(iArr, iArr.length + 1);
        }
        this.f33331q[this.f33332r] = (int) (Integer.parseInt(str) * this.f33983d.getResources().getDisplayMetrics().density);
        this.f33332r++;
    }

    public float[] getAngles() {
        return Arrays.copyOf(this.f33330p, this.f33333s);
    }

    public int[] getRadius() {
        return Arrays.copyOf(this.f33331q, this.f33332r);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    /* JADX INFO: renamed from: o */
    protected void mo25563o(AttributeSet attributeSet) {
        super.mo25563o(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.f34702n1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == R.styleable.f34357J1) {
                    this.f33329o = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                } else if (index == R.styleable.f34309F1) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f33334t = string;
                    setAngles(string);
                } else if (index == R.styleable.f34345I1) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.f33335u = string2;
                    setRadius(string2);
                } else if (index == R.styleable.f34321G1) {
                    Float fValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, f33327y));
                    this.f33336v = fValueOf;
                    setDefaultAngle(fValueOf.floatValue());
                } else if (index == R.styleable.f34333H1) {
                    Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, f33326x));
                    this.f33337w = numValueOf;
                    setDefaultRadius(numValueOf.intValue());
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f33334t;
        if (str != null) {
            this.f33330p = new float[1];
            setAngles(str);
        }
        String str2 = this.f33335u;
        if (str2 != null) {
            this.f33331q = new int[1];
            setRadius(str2);
        }
        Float f3 = this.f33336v;
        if (f3 != null) {
            setDefaultAngle(f3.floatValue());
        }
        Integer num = this.f33337w;
        if (num != null) {
            setDefaultRadius(num.intValue());
        }
        m25560A();
    }

    public void setDefaultAngle(float f3) {
        f33327y = f3;
    }

    public void setDefaultRadius(int i3) {
        f33326x = i3;
    }
}
