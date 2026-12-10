package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: loaded from: classes7.dex */
public class ConstraintAttribute {

    /* JADX INFO: renamed from: a */
    private boolean f33963a;

    /* JADX INFO: renamed from: b */
    String f33964b;

    /* JADX INFO: renamed from: c */
    private AttributeType f33965c;

    /* JADX INFO: renamed from: d */
    private int f33966d;

    /* JADX INFO: renamed from: e */
    private float f33967e;

    /* JADX INFO: renamed from: f */
    private String f33968f;

    /* JADX INFO: renamed from: g */
    boolean f33969g;

    /* JADX INFO: renamed from: h */
    private int f33970h;

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.ConstraintAttribute$1 */
    /* JADX INFO: loaded from: classes9.dex */
    static /* synthetic */ class C19361 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f33971a;

        static {
            int[] iArr = new int[AttributeType.values().length];
            f33971a = iArr;
            try {
                iArr[AttributeType.REFERENCE_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f33971a[AttributeType.BOOLEAN_TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f33971a[AttributeType.STRING_TYPE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f33971a[AttributeType.COLOR_TYPE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f33971a[AttributeType.COLOR_DRAWABLE_TYPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f33971a[AttributeType.INT_TYPE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f33971a[AttributeType.FLOAT_TYPE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f33971a[AttributeType.DIMENSION_TYPE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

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

    public ConstraintAttribute(ConstraintAttribute constraintAttribute, Object obj) {
        this.f33963a = false;
        this.f33964b = constraintAttribute.f33964b;
        this.f33965c = constraintAttribute.f33965c;
        m26105k(obj);
    }

    public ConstraintAttribute(String str, AttributeType attributeType, Object obj, boolean z2) {
        this.f33964b = str;
        this.f33965c = attributeType;
        this.f33963a = z2;
        m26105k(obj);
    }

    /* JADX INFO: renamed from: b */
    public static HashMap m26095b(HashMap map, View view) {
        HashMap map2 = new HashMap();
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            ConstraintAttribute constraintAttribute = (ConstraintAttribute) map.get(str);
            try {
                if (str.equals("BackgroundColor")) {
                    map2.put(str, new ConstraintAttribute(constraintAttribute, Integer.valueOf(((ColorDrawable) view.getBackground()).getColor())));
                } else {
                    map2.put(str, new ConstraintAttribute(constraintAttribute, cls.getMethod("getMap" + str, null).invoke(view, null)));
                }
            } catch (IllegalAccessException e3) {
                e3.printStackTrace();
            } catch (NoSuchMethodException e4) {
                e4.printStackTrace();
            } catch (InvocationTargetException e5) {
                e5.printStackTrace();
            }
        }
        return map2;
    }

    /* JADX INFO: renamed from: i */
    public static void m26096i(Context context, XmlPullParser xmlPullParser, HashMap map) {
        AttributeType attributeType;
        Object objValueOf;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), R.styleable.f34574c5);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        String string = null;
        Object objValueOf2 = null;
        AttributeType attributeType2 = null;
        boolean z2 = false;
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i3);
            if (index == R.styleable.f34586d5) {
                string = typedArrayObtainStyledAttributes.getString(index);
                if (string != null && string.length() > 0) {
                    string = Character.toUpperCase(string.charAt(0)) + string.substring(1);
                }
            } else if (index == R.styleable.f34706n5) {
                string = typedArrayObtainStyledAttributes.getString(index);
                z2 = true;
            } else if (index == R.styleable.f34598e5) {
                objValueOf2 = Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(index, false));
                attributeType2 = AttributeType.BOOLEAN_TYPE;
            } else {
                if (index == R.styleable.f34622g5) {
                    attributeType = AttributeType.COLOR_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == R.styleable.f34610f5) {
                    attributeType = AttributeType.COLOR_DRAWABLE_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getColor(index, 0));
                } else if (index == R.styleable.f34670k5) {
                    attributeType = AttributeType.DIMENSION_TYPE;
                    objValueOf = Float.valueOf(TypedValue.applyDimension(1, typedArrayObtainStyledAttributes.getDimension(index, 0.0f), context.getResources().getDisplayMetrics()));
                } else if (index == R.styleable.f34634h5) {
                    attributeType = AttributeType.DIMENSION_TYPE;
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == R.styleable.f34646i5) {
                    attributeType = AttributeType.FLOAT_TYPE;
                    objValueOf = Float.valueOf(typedArrayObtainStyledAttributes.getFloat(index, Float.NaN));
                } else if (index == R.styleable.f34658j5) {
                    attributeType = AttributeType.INT_TYPE;
                    objValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getInteger(index, -1));
                } else if (index == R.styleable.f34694m5) {
                    attributeType = AttributeType.STRING_TYPE;
                    objValueOf = typedArrayObtainStyledAttributes.getString(index);
                } else if (index == R.styleable.f34682l5) {
                    attributeType = AttributeType.REFERENCE_TYPE;
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    if (resourceId == -1) {
                        resourceId = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    objValueOf = Integer.valueOf(resourceId);
                }
                Object obj = objValueOf;
                attributeType2 = attributeType;
                objValueOf2 = obj;
            }
        }
        if (string != null && objValueOf2 != null) {
            map.put(string, new ConstraintAttribute(string, attributeType2, objValueOf2, z2));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: renamed from: j */
    public static void m26097j(View view, HashMap map) {
        Class<?> cls = view.getClass();
        for (String str : map.keySet()) {
            ConstraintAttribute constraintAttribute = (ConstraintAttribute) map.get(str);
            String str2 = constraintAttribute.f33963a ? str : "set" + str;
            try {
                switch (C19361.f33971a[constraintAttribute.f33965c.ordinal()]) {
                    case 1:
                        cls.getMethod(str2, Integer.TYPE).invoke(view, Integer.valueOf(constraintAttribute.f33966d));
                        break;
                    case 2:
                        cls.getMethod(str2, Boolean.TYPE).invoke(view, Boolean.valueOf(constraintAttribute.f33969g));
                        break;
                    case 3:
                        cls.getMethod(str2, CharSequence.class).invoke(view, constraintAttribute.f33968f);
                        break;
                    case 4:
                        cls.getMethod(str2, Integer.TYPE).invoke(view, Integer.valueOf(constraintAttribute.f33970h));
                        break;
                    case 5:
                        Method method = cls.getMethod(str2, Drawable.class);
                        ColorDrawable colorDrawable = new ColorDrawable();
                        colorDrawable.setColor(constraintAttribute.f33970h);
                        method.invoke(view, colorDrawable);
                        break;
                    case 6:
                        cls.getMethod(str2, Integer.TYPE).invoke(view, Integer.valueOf(constraintAttribute.f33966d));
                        break;
                    case 7:
                        cls.getMethod(str2, Float.TYPE).invoke(view, Float.valueOf(constraintAttribute.f33967e));
                        break;
                    case 8:
                        cls.getMethod(str2, Float.TYPE).invoke(view, Float.valueOf(constraintAttribute.f33967e));
                        break;
                }
            } catch (IllegalAccessException e3) {
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                e3.printStackTrace();
            } catch (NoSuchMethodException e4) {
                Log.e("TransitionLayout", e4.getMessage());
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                StringBuilder sb = new StringBuilder();
                sb.append(cls.getName());
                sb.append(" must have a method ");
                sb.append(str2);
                Log.e("TransitionLayout", sb.toString());
            } catch (InvocationTargetException e5) {
                Log.e("TransitionLayout", " Custom Attribute \"" + str + "\" not found on " + cls.getName());
                e5.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m26098a(View view) {
        String str;
        Class<?> cls = view.getClass();
        String str2 = this.f33964b;
        if (this.f33963a) {
            str = str2;
        } else {
            str = "set" + str2;
        }
        try {
            switch (C19361.f33971a[this.f33965c.ordinal()]) {
                case 1:
                case 6:
                    cls.getMethod(str, Integer.TYPE).invoke(view, Integer.valueOf(this.f33966d));
                    break;
                case 2:
                    cls.getMethod(str, Boolean.TYPE).invoke(view, Boolean.valueOf(this.f33969g));
                    break;
                case 3:
                    cls.getMethod(str, CharSequence.class).invoke(view, this.f33968f);
                    break;
                case 4:
                    cls.getMethod(str, Integer.TYPE).invoke(view, Integer.valueOf(this.f33970h));
                    break;
                case 5:
                    Method method = cls.getMethod(str, Drawable.class);
                    ColorDrawable colorDrawable = new ColorDrawable();
                    colorDrawable.setColor(this.f33970h);
                    method.invoke(view, colorDrawable);
                    break;
                case 7:
                    cls.getMethod(str, Float.TYPE).invoke(view, Float.valueOf(this.f33967e));
                    break;
                case 8:
                    cls.getMethod(str, Float.TYPE).invoke(view, Float.valueOf(this.f33967e));
                    break;
                default:
                    break;
            }
        } catch (IllegalAccessException e3) {
            Log.e("TransitionLayout", " Custom Attribute \"" + str2 + "\" not found on " + cls.getName());
            e3.printStackTrace();
        } catch (NoSuchMethodException e4) {
            Log.e("TransitionLayout", e4.getMessage());
            Log.e("TransitionLayout", " Custom Attribute \"" + str2 + "\" not found on " + cls.getName());
            StringBuilder sb = new StringBuilder();
            sb.append(cls.getName());
            sb.append(" must have a method ");
            sb.append(str);
            Log.e("TransitionLayout", sb.toString());
        } catch (InvocationTargetException e5) {
            Log.e("TransitionLayout", " Custom Attribute \"" + str2 + "\" not found on " + cls.getName());
            e5.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public String m26099c() {
        return this.f33964b;
    }

    /* JADX INFO: renamed from: d */
    public AttributeType m26100d() {
        return this.f33965c;
    }

    /* JADX INFO: renamed from: e */
    public float m26101e() {
        switch (C19361.f33971a[this.f33965c.ordinal()]) {
            case 2:
                return this.f33969g ? 1.0f : 0.0f;
            case 3:
                throw new RuntimeException("Cannot interpolate String");
            case 4:
            case 5:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 6:
                return this.f33966d;
            case 7:
                return this.f33967e;
            case 8:
                return this.f33967e;
            default:
                return Float.NaN;
        }
    }

    /* JADX INFO: renamed from: f */
    public void m26102f(float[] fArr) {
        switch (C19361.f33971a[this.f33965c.ordinal()]) {
            case 2:
                fArr[0] = this.f33969g ? 1.0f : 0.0f;
                return;
            case 3:
                throw new RuntimeException("Color does not have a single color to interpolate");
            case 4:
            case 5:
                int i3 = this.f33970h;
                int i4 = (i3 >> 24) & 255;
                float fPow = (float) Math.pow(((i3 >> 16) & 255) / 255.0f, 2.2d);
                float fPow2 = (float) Math.pow(((i3 >> 8) & 255) / 255.0f, 2.2d);
                float fPow3 = (float) Math.pow((i3 & 255) / 255.0f, 2.2d);
                fArr[0] = fPow;
                fArr[1] = fPow2;
                fArr[2] = fPow3;
                fArr[3] = i4 / 255.0f;
                return;
            case 6:
                fArr[0] = this.f33966d;
                return;
            case 7:
                fArr[0] = this.f33967e;
                return;
            case 8:
                fArr[0] = this.f33967e;
                return;
            default:
                return;
        }
    }

    /* JADX INFO: renamed from: g */
    public boolean m26103g() {
        int i3 = C19361.f33971a[this.f33965c.ordinal()];
        return (i3 == 1 || i3 == 2 || i3 == 3) ? false : true;
    }

    /* JADX INFO: renamed from: h */
    public int m26104h() {
        int i3 = C19361.f33971a[this.f33965c.ordinal()];
        return (i3 == 4 || i3 == 5) ? 4 : 1;
    }

    /* JADX INFO: renamed from: k */
    public void m26105k(Object obj) {
        switch (C19361.f33971a[this.f33965c.ordinal()]) {
            case 1:
            case 6:
                this.f33966d = ((Integer) obj).intValue();
                break;
            case 2:
                this.f33969g = ((Boolean) obj).booleanValue();
                break;
            case 3:
                this.f33968f = (String) obj;
                break;
            case 4:
            case 5:
                this.f33970h = ((Integer) obj).intValue();
                break;
            case 7:
                this.f33967e = ((Float) obj).floatValue();
                break;
            case 8:
                this.f33967e = ((Float) obj).floatValue();
                break;
        }
    }
}
