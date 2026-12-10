package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.R;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class KeyTrigger extends Key {

    /* JADX INFO: renamed from: A */
    HashMap f33476A;

    /* JADX INFO: renamed from: g */
    private int f33477g = -1;

    /* JADX INFO: renamed from: h */
    private String f33478h = null;

    /* JADX INFO: renamed from: i */
    private int f33479i;

    /* JADX INFO: renamed from: j */
    private String f33480j;

    /* JADX INFO: renamed from: k */
    private String f33481k;

    /* JADX INFO: renamed from: l */
    private int f33482l;

    /* JADX INFO: renamed from: m */
    private int f33483m;

    /* JADX INFO: renamed from: n */
    private View f33484n;

    /* JADX INFO: renamed from: o */
    float f33485o;

    /* JADX INFO: renamed from: p */
    private boolean f33486p;

    /* JADX INFO: renamed from: q */
    private boolean f33487q;

    /* JADX INFO: renamed from: r */
    private boolean f33488r;

    /* JADX INFO: renamed from: s */
    private float f33489s;

    /* JADX INFO: renamed from: t */
    private float f33490t;

    /* JADX INFO: renamed from: u */
    private boolean f33491u;

    /* JADX INFO: renamed from: v */
    int f33492v;

    /* JADX INFO: renamed from: w */
    int f33493w;

    /* JADX INFO: renamed from: x */
    int f33494x;

    /* JADX INFO: renamed from: y */
    RectF f33495y;

    /* JADX INFO: renamed from: z */
    RectF f33496z;

    /* JADX INFO: loaded from: classes14.dex */
    private static class Loader {

        /* JADX INFO: renamed from: a */
        private static SparseIntArray f33497a;

        static {
            SparseIntArray sparseIntArray = new SparseIntArray();
            f33497a = sparseIntArray;
            sparseIntArray.append(R.styleable.f34485U6, 8);
            f33497a.append(R.styleable.f34529Y6, 4);
            f33497a.append(R.styleable.f34540Z6, 1);
            f33497a.append(R.styleable.f34552a7, 2);
            f33497a.append(R.styleable.f34496V6, 7);
            f33497a.append(R.styleable.f34564b7, 6);
            f33497a.append(R.styleable.f34588d7, 5);
            f33497a.append(R.styleable.f34518X6, 9);
            f33497a.append(R.styleable.f34507W6, 10);
            f33497a.append(R.styleable.f34576c7, 11);
            f33497a.append(R.styleable.f34600e7, 12);
            f33497a.append(R.styleable.f34612f7, 13);
            f33497a.append(R.styleable.f34624g7, 14);
        }

        /* JADX INFO: renamed from: a */
        public static void m25753a(KeyTrigger keyTrigger, TypedArray typedArray, Context context) {
            int indexCount = typedArray.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArray.getIndex(i3);
                switch (f33497a.get(index)) {
                    case 1:
                        keyTrigger.f33480j = typedArray.getString(index);
                        break;
                    case 2:
                        keyTrigger.f33481k = typedArray.getString(index);
                        break;
                    case 3:
                    default:
                        Log.e("KeyTrigger", "unused attribute 0x" + Integer.toHexString(index) + "   " + f33497a.get(index));
                        break;
                    case 4:
                        keyTrigger.f33478h = typedArray.getString(index);
                        break;
                    case 5:
                        keyTrigger.f33485o = typedArray.getFloat(index, keyTrigger.f33485o);
                        break;
                    case 6:
                        keyTrigger.f33482l = typedArray.getResourceId(index, keyTrigger.f33482l);
                        break;
                    case 7:
                        if (MotionLayout.f33571E0) {
                            int resourceId = typedArray.getResourceId(index, keyTrigger.f33398b);
                            keyTrigger.f33398b = resourceId;
                            if (resourceId == -1) {
                                keyTrigger.f33399c = typedArray.getString(index);
                            }
                        } else if (typedArray.peekValue(index).type == 3) {
                            keyTrigger.f33399c = typedArray.getString(index);
                        } else {
                            keyTrigger.f33398b = typedArray.getResourceId(index, keyTrigger.f33398b);
                        }
                        break;
                    case 8:
                        int integer = typedArray.getInteger(index, keyTrigger.f33397a);
                        keyTrigger.f33397a = integer;
                        keyTrigger.f33489s = (integer + 0.5f) / 100.0f;
                        break;
                    case 9:
                        keyTrigger.f33483m = typedArray.getResourceId(index, keyTrigger.f33483m);
                        break;
                    case 10:
                        keyTrigger.f33491u = typedArray.getBoolean(index, keyTrigger.f33491u);
                        break;
                    case 11:
                        keyTrigger.f33479i = typedArray.getResourceId(index, keyTrigger.f33479i);
                        break;
                    case 12:
                        keyTrigger.f33494x = typedArray.getResourceId(index, keyTrigger.f33494x);
                        break;
                    case 13:
                        keyTrigger.f33492v = typedArray.getResourceId(index, keyTrigger.f33492v);
                        break;
                    case 14:
                        keyTrigger.f33493w = typedArray.getResourceId(index, keyTrigger.f33493w);
                        break;
                }
            }
        }
    }

    public KeyTrigger() {
        int i3 = Key.f33396f;
        this.f33479i = i3;
        this.f33480j = null;
        this.f33481k = null;
        this.f33482l = i3;
        this.f33483m = i3;
        this.f33484n = null;
        this.f33485o = 0.1f;
        this.f33486p = true;
        this.f33487q = true;
        this.f33488r = true;
        this.f33489s = Float.NaN;
        this.f33491u = false;
        this.f33492v = i3;
        this.f33493w = i3;
        this.f33494x = i3;
        this.f33495y = new RectF();
        this.f33496z = new RectF();
        this.f33476A = new HashMap();
        this.f33400d = 5;
        this.f33401e = new HashMap();
    }

    /* JADX INFO: renamed from: A */
    private void m25737A(String str, View view) {
        boolean z2 = str.length() == 1;
        if (!z2) {
            str = str.substring(1).toLowerCase(Locale.ROOT);
        }
        for (String str2 : this.f33401e.keySet()) {
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            if (z2 || lowerCase.matches(str)) {
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f33401e.get(str2);
                if (constraintAttribute != null) {
                    constraintAttribute.m26098a(view);
                }
            }
        }
    }

    /* JADX INFO: renamed from: B */
    private void m25738B(RectF rectF, View view, boolean z2) {
        rectF.top = view.getTop();
        rectF.bottom = view.getBottom();
        rectF.left = view.getLeft();
        rectF.right = view.getRight();
        if (z2) {
            view.getMatrix().mapRect(rectF);
        }
    }

    /* JADX INFO: renamed from: z */
    private void m25751z(String str, View view) {
        Method method;
        if (str == null) {
            return;
        }
        if (str.startsWith(".")) {
            m25737A(str, view);
            return;
        }
        if (this.f33476A.containsKey(str)) {
            method = (Method) this.f33476A.get(str);
            if (method == null) {
                return;
            }
        } else {
            method = null;
        }
        if (method == null) {
            try {
                method = view.getClass().getMethod(str, null);
                this.f33476A.put(str, method);
            } catch (NoSuchMethodException unused) {
                this.f33476A.put(str, null);
                Log.e("KeyTrigger", "Could not find method \"" + str + "\"on class " + view.getClass().getSimpleName() + " " + Debug.m25601d(view));
                return;
            }
        }
        try {
            method.invoke(view, null);
        } catch (Exception unused2) {
            Log.e("KeyTrigger", "Exception in call \"" + this.f33478h + "\"on class " + view.getClass().getSimpleName() + " " + Debug.m25601d(view));
        }
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: a */
    public void mo25606a(HashMap map) {
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: b */
    public Key clone() {
        return new KeyTrigger().mo25608c(this);
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: c */
    public Key mo25608c(Key key) {
        super.mo25608c(key);
        KeyTrigger keyTrigger = (KeyTrigger) key;
        this.f33477g = keyTrigger.f33477g;
        this.f33478h = keyTrigger.f33478h;
        this.f33479i = keyTrigger.f33479i;
        this.f33480j = keyTrigger.f33480j;
        this.f33481k = keyTrigger.f33481k;
        this.f33482l = keyTrigger.f33482l;
        this.f33483m = keyTrigger.f33483m;
        this.f33484n = keyTrigger.f33484n;
        this.f33485o = keyTrigger.f33485o;
        this.f33486p = keyTrigger.f33486p;
        this.f33487q = keyTrigger.f33487q;
        this.f33488r = keyTrigger.f33488r;
        this.f33489s = keyTrigger.f33489s;
        this.f33490t = keyTrigger.f33490t;
        this.f33491u = keyTrigger.f33491u;
        this.f33495y = keyTrigger.f33495y;
        this.f33496z = keyTrigger.f33496z;
        this.f33476A = keyTrigger.f33476A;
        return this;
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: d */
    public void mo25609d(HashSet hashSet) {
    }

    @Override // androidx.constraintlayout.motion.widget.Key
    /* JADX INFO: renamed from: e */
    public void mo25610e(Context context, AttributeSet attributeSet) {
        Loader.m25753a(this, context.obtainStyledAttributes(attributeSet, R.styleable.f34474T6), context);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x008d  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00df  */
    /* JADX INFO: renamed from: y */
    public void m25752y(float f3, View view) {
        boolean z2;
        boolean z3;
        boolean z4;
        float f4;
        float f5;
        boolean z5;
        boolean z6;
        float f6;
        float f7;
        boolean z7;
        if (this.f33483m != Key.f33396f) {
            if (this.f33484n == null) {
                this.f33484n = ((ViewGroup) view.getParent()).findViewById(this.f33483m);
            }
            m25738B(this.f33495y, this.f33484n, this.f33491u);
            m25738B(this.f33496z, view, this.f33491u);
            if (this.f33495y.intersect(this.f33496z)) {
                if (this.f33486p) {
                    this.f33486p = false;
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (this.f33488r) {
                    this.f33488r = false;
                    z7 = true;
                } else {
                    z7 = false;
                }
                this.f33487q = true;
                z6 = z7;
                z4 = false;
            } else {
                if (this.f33486p) {
                    z2 = false;
                } else {
                    this.f33486p = true;
                    z2 = true;
                }
                if (this.f33487q) {
                    this.f33487q = false;
                    z4 = true;
                } else {
                    z4 = false;
                }
                this.f33488r = true;
                z6 = false;
            }
        } else {
            if (this.f33486p) {
                float f8 = this.f33489s;
                if ((f3 - f8) * (this.f33490t - f8) < 0.0f) {
                    this.f33486p = false;
                    z2 = true;
                }
                if (this.f33487q) {
                    f6 = this.f33489s;
                    f7 = f3 - f6;
                    if ((this.f33490t - f6) * f7 >= 0.0f && f7 < 0.0f) {
                        this.f33487q = false;
                        z3 = true;
                    }
                    if (this.f33488r) {
                        f4 = this.f33489s;
                        f5 = f3 - f4;
                        if ((this.f33490t - f4) * f5 < 0.0f || f5 <= 0.0f) {
                            z5 = false;
                        } else {
                            this.f33488r = false;
                            z5 = true;
                        }
                        boolean z8 = z3;
                        z6 = z5;
                        z4 = z8;
                    } else {
                        if (Math.abs(f3 - this.f33489s) > this.f33485o) {
                            this.f33488r = true;
                        }
                        z4 = z3;
                        z6 = false;
                    }
                } else if (Math.abs(f3 - this.f33489s) > this.f33485o) {
                    this.f33487q = true;
                }
                z3 = false;
                if (this.f33488r) {
                    f4 = this.f33489s;
                    f5 = f3 - f4;
                    if ((this.f33490t - f4) * f5 < 0.0f) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    boolean z9 = z3;
                    z6 = z5;
                    z4 = z9;
                } else {
                    if (Math.abs(f3 - this.f33489s) > this.f33485o) {
                        this.f33488r = true;
                    }
                    z4 = z3;
                    z6 = false;
                }
            } else if (Math.abs(f3 - this.f33489s) > this.f33485o) {
                this.f33486p = true;
            }
            z2 = false;
            if (this.f33487q) {
                f6 = this.f33489s;
                f7 = f3 - f6;
                if ((this.f33490t - f6) * f7 >= 0.0f) {
                }
                if (this.f33488r) {
                    f4 = this.f33489s;
                    f5 = f3 - f4;
                    if ((this.f33490t - f4) * f5 < 0.0f) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    boolean z10 = z3;
                    z6 = z5;
                    z4 = z10;
                } else {
                    if (Math.abs(f3 - this.f33489s) > this.f33485o) {
                        this.f33488r = true;
                    }
                    z4 = z3;
                    z6 = false;
                }
            } else if (Math.abs(f3 - this.f33489s) > this.f33485o) {
                this.f33487q = true;
            }
            z3 = false;
            if (this.f33488r) {
                f4 = this.f33489s;
                f5 = f3 - f4;
                if ((this.f33490t - f4) * f5 < 0.0f) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                boolean z11 = z3;
                z6 = z5;
                z4 = z11;
            } else {
                if (Math.abs(f3 - this.f33489s) > this.f33485o) {
                    this.f33488r = true;
                }
                z4 = z3;
                z6 = false;
            }
        }
        this.f33490t = f3;
        if (z4 || z2 || z6) {
            ((MotionLayout) view.getParent()).m25846U(this.f33482l, z6, f3);
        }
        View viewFindViewById = this.f33479i == Key.f33396f ? view : ((MotionLayout) view.getParent()).findViewById(this.f33479i);
        if (z4) {
            String str = this.f33480j;
            if (str != null) {
                m25751z(str, viewFindViewById);
            }
            if (this.f33492v != Key.f33396f) {
                ((MotionLayout) view.getParent()).m25868u0(this.f33492v, viewFindViewById);
            }
        }
        if (z6) {
            String str2 = this.f33481k;
            if (str2 != null) {
                m25751z(str2, viewFindViewById);
            }
            if (this.f33493w != Key.f33396f) {
                ((MotionLayout) view.getParent()).m25868u0(this.f33493w, viewFindViewById);
            }
        }
        if (z2) {
            String str3 = this.f33478h;
            if (str3 != null) {
                m25751z(str3, viewFindViewById);
            }
            if (this.f33494x != Key.f33396f) {
                ((MotionLayout) view.getParent()).m25868u0(this.f33494x, viewFindViewById);
            }
        }
    }
}
