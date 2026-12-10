package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.InflateException;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.PathParser;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class AnimatorInflaterCompat {

    /* JADX INFO: loaded from: classes8.dex */
    private static class PathDataEvaluator implements TypeEvaluator<PathParser.PathDataNode[]> {

        /* JADX INFO: renamed from: a */
        private PathParser.PathDataNode[] f47974a;

        PathDataEvaluator() {
        }

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PathParser.PathDataNode[] evaluate(float f3, PathParser.PathDataNode[] pathDataNodeArr, PathParser.PathDataNode[] pathDataNodeArr2) {
            if (!PathParser.m27101b(pathDataNodeArr, pathDataNodeArr2)) {
                throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
            }
            if (!PathParser.m27101b(this.f47974a, pathDataNodeArr)) {
                this.f47974a = PathParser.m27105f(pathDataNodeArr);
            }
            for (int i3 = 0; i3 < pathDataNodeArr.length; i3++) {
                this.f47974a[i3].m27119h(pathDataNodeArr[i3], pathDataNodeArr2[i3], f3);
            }
            return this.f47974a;
        }
    }

    /* JADX INFO: renamed from: a */
    private static Animator m41148a(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, float f3) {
        return m41149b(context, resources, theme, xmlPullParser, Xml.asAttributeSet(xmlPullParser), null, 0, f3);
    }

    /* JADX INFO: renamed from: b */
    private static Animator m41149b(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, AttributeSet attributeSet, AnimatorSet animatorSet, int i3, float f3) throws XmlPullParserException, IOException {
        int i4;
        int depth = xmlPullParser.getDepth();
        Animator animatorM41159l = null;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlPullParser.next();
            i4 = 0;
            if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                break;
            }
            if (next == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("objectAnimator")) {
                    animatorM41159l = m41161n(context, resources, theme, attributeSet, f3, xmlPullParser);
                } else {
                    if (name.equals("animator")) {
                        animatorM41159l = m41159l(context, resources, theme, attributeSet, null, f3, xmlPullParser);
                    } else if (name.equals("set")) {
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        TypedArray typedArrayM27049k = TypedArrayUtils.m27049k(resources, theme, attributeSet, AndroidResources.f47952h);
                        m41149b(context, resources, theme, xmlPullParser, attributeSet, animatorSet2, TypedArrayUtils.m27045g(typedArrayM27049k, xmlPullParser, "ordering", 0, 0), f3);
                        typedArrayM27049k.recycle();
                        animatorM41159l = animatorSet2;
                    } else {
                        if (!name.equals("propertyValuesHolder")) {
                            throw new RuntimeException("Unknown animator name: " + xmlPullParser.getName());
                        }
                        PropertyValuesHolder[] propertyValuesHolderArrM41163p = m41163p(context, resources, theme, xmlPullParser, Xml.asAttributeSet(xmlPullParser));
                        if (propertyValuesHolderArrM41163p != null && (animatorM41159l instanceof ValueAnimator)) {
                            ((ValueAnimator) animatorM41159l).setValues(propertyValuesHolderArrM41163p);
                        }
                        i4 = 1;
                    }
                    if (animatorSet == null && i4 == 0) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(animatorM41159l);
                    }
                }
                if (animatorSet == null) {
                }
            }
        }
        if (animatorSet != null && arrayList != null) {
            Animator[] animatorArr = new Animator[arrayList.size()];
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                animatorArr[i4] = (Animator) it.next();
                i4++;
            }
            if (i3 == 0) {
                animatorSet.playTogether(animatorArr);
            } else {
                animatorSet.playSequentially(animatorArr);
            }
        }
        return animatorM41159l;
    }

    /* JADX INFO: renamed from: c */
    private static Keyframe m41150c(Keyframe keyframe, float f3) {
        if (keyframe.getType() == Float.TYPE) {
            return Keyframe.ofFloat(f3);
        }
        return keyframe.getType() == Integer.TYPE ? Keyframe.ofInt(f3) : Keyframe.ofObject(f3);
    }

    /* JADX INFO: renamed from: d */
    private static void m41151d(Keyframe[] keyframeArr, float f3, int i3, int i4) {
        float f4 = f3 / ((i4 - i3) + 2);
        while (i3 <= i4) {
            keyframeArr[i3].setFraction(keyframeArr[i3 - 1].getFraction() + f4);
            i3++;
        }
    }

    /* JADX INFO: renamed from: e */
    private static PropertyValuesHolder m41152e(TypedArray typedArray, int i3, int i4, int i5, String str) {
        int color;
        int color2;
        int color3;
        PropertyValuesHolder propertyValuesHolderOfFloat;
        PropertyValuesHolder propertyValuesHolderOfObject;
        TypedValue typedValuePeekValue = typedArray.peekValue(i4);
        boolean z2 = typedValuePeekValue != null;
        int i6 = z2 ? typedValuePeekValue.type : 0;
        TypedValue typedValuePeekValue2 = typedArray.peekValue(i5);
        boolean z3 = typedValuePeekValue2 != null;
        int i7 = z3 ? typedValuePeekValue2.type : 0;
        if (i3 == 4) {
            i3 = ((z2 && m41155h(i6)) || (z3 && m41155h(i7))) ? 3 : 0;
        }
        boolean z4 = i3 == 0;
        PropertyValuesHolder propertyValuesHolderOfInt = null;
        if (i3 == 2) {
            String string = typedArray.getString(i4);
            String string2 = typedArray.getString(i5);
            PathParser.PathDataNode[] pathDataNodeArrM27103d = PathParser.m27103d(string);
            PathParser.PathDataNode[] pathDataNodeArrM27103d2 = PathParser.m27103d(string2);
            if (pathDataNodeArrM27103d == null && pathDataNodeArrM27103d2 == null) {
                return null;
            }
            if (pathDataNodeArrM27103d == null) {
                if (pathDataNodeArrM27103d2 != null) {
                    return PropertyValuesHolder.ofObject(str, new PathDataEvaluator(), pathDataNodeArrM27103d2);
                }
                return null;
            }
            PathDataEvaluator pathDataEvaluator = new PathDataEvaluator();
            if (pathDataNodeArrM27103d2 == null) {
                propertyValuesHolderOfObject = PropertyValuesHolder.ofObject(str, pathDataEvaluator, pathDataNodeArrM27103d);
            } else {
                if (!PathParser.m27101b(pathDataNodeArrM27103d, pathDataNodeArrM27103d2)) {
                    throw new InflateException(" Can't morph from " + string + " to " + string2);
                }
                propertyValuesHolderOfObject = PropertyValuesHolder.ofObject(str, pathDataEvaluator, pathDataNodeArrM27103d, pathDataNodeArrM27103d2);
            }
            return propertyValuesHolderOfObject;
        }
        ArgbEvaluator argbEvaluatorM41168a = i3 == 3 ? ArgbEvaluator.m41168a() : null;
        if (z4) {
            if (z2) {
                float dimension = i6 == 5 ? typedArray.getDimension(i4, 0.0f) : typedArray.getFloat(i4, 0.0f);
                if (z3) {
                    propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, dimension, i7 == 5 ? typedArray.getDimension(i5, 0.0f) : typedArray.getFloat(i5, 0.0f));
                } else {
                    propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, dimension);
                }
            } else {
                propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, i7 == 5 ? typedArray.getDimension(i5, 0.0f) : typedArray.getFloat(i5, 0.0f));
            }
            propertyValuesHolderOfInt = propertyValuesHolderOfFloat;
        } else if (z2) {
            if (i6 == 5) {
                color2 = (int) typedArray.getDimension(i4, 0.0f);
            } else {
                color2 = m41155h(i6) ? typedArray.getColor(i4, 0) : typedArray.getInt(i4, 0);
            }
            if (z3) {
                if (i7 == 5) {
                    color3 = (int) typedArray.getDimension(i5, 0.0f);
                } else {
                    color3 = m41155h(i7) ? typedArray.getColor(i5, 0) : typedArray.getInt(i5, 0);
                }
                propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color2, color3);
            } else {
                propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color2);
            }
        } else if (z3) {
            if (i7 == 5) {
                color = (int) typedArray.getDimension(i5, 0.0f);
            } else {
                color = m41155h(i7) ? typedArray.getColor(i5, 0) : typedArray.getInt(i5, 0);
            }
            propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color);
        }
        if (propertyValuesHolderOfInt == null || argbEvaluatorM41168a == null) {
            return propertyValuesHolderOfInt;
        }
        propertyValuesHolderOfInt.setEvaluator(argbEvaluatorM41168a);
        return propertyValuesHolderOfInt;
    }

    /* JADX INFO: renamed from: f */
    private static int m41153f(TypedArray typedArray, int i3, int i4) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i3);
        boolean z2 = typedValuePeekValue != null;
        int i5 = z2 ? typedValuePeekValue.type : 0;
        TypedValue typedValuePeekValue2 = typedArray.peekValue(i4);
        boolean z3 = typedValuePeekValue2 != null;
        return ((z2 && m41155h(i5)) || (z3 && m41155h(z3 ? typedValuePeekValue2.type : 0))) ? 3 : 0;
    }

    /* JADX INFO: renamed from: g */
    private static int m41154g(Resources resources, Resources.Theme theme, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        TypedArray typedArrayM27049k = TypedArrayUtils.m27049k(resources, theme, attributeSet, AndroidResources.f47954j);
        int i3 = 0;
        TypedValue typedValueM27050l = TypedArrayUtils.m27050l(typedArrayM27049k, xmlPullParser, "value", 0);
        if (typedValueM27050l != null && m41155h(typedValueM27050l.type)) {
            i3 = 3;
        }
        typedArrayM27049k.recycle();
        return i3;
    }

    /* JADX INFO: renamed from: h */
    private static boolean m41155h(int i3) {
        return i3 >= 28 && i3 <= 31;
    }

    /* JADX INFO: renamed from: i */
    public static Animator m41156i(Context context, int i3) {
        return Build.VERSION.SDK_INT >= 24 ? AnimatorInflater.loadAnimator(context, i3) : m41157j(context, context.getResources(), context.getTheme(), i3);
    }

    /* JADX INFO: renamed from: j */
    public static Animator m41157j(Context context, Resources resources, Resources.Theme theme, int i3) {
        return m41158k(context, resources, theme, i3, 1.0f);
    }

    /* JADX INFO: renamed from: k */
    public static Animator m41158k(Context context, Resources resources, Resources.Theme theme, int i3, float f3) {
        XmlResourceParser animation = null;
        try {
            try {
                try {
                    animation = resources.getAnimation(i3);
                    Animator animatorM41148a = m41148a(context, resources, theme, animation, f3);
                    if (animation != null) {
                        animation.close();
                    }
                    return animatorM41148a;
                } catch (IOException e3) {
                    Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i3));
                    notFoundException.initCause(e3);
                    throw notFoundException;
                }
            } catch (XmlPullParserException e4) {
                Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i3));
                notFoundException2.initCause(e4);
                throw notFoundException2;
            }
        } catch (Throwable th) {
            if (animation != null) {
                animation.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: l */
    private static ValueAnimator m41159l(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ValueAnimator valueAnimator, float f3, XmlPullParser xmlPullParser) {
        TypedArray typedArrayM27049k = TypedArrayUtils.m27049k(resources, theme, attributeSet, AndroidResources.f47951g);
        TypedArray typedArrayM27049k2 = TypedArrayUtils.m27049k(resources, theme, attributeSet, AndroidResources.f47955k);
        if (valueAnimator == null) {
            valueAnimator = new ValueAnimator();
        }
        m41164q(valueAnimator, typedArrayM27049k, typedArrayM27049k2, f3, xmlPullParser);
        int iM27046h = TypedArrayUtils.m27046h(typedArrayM27049k, xmlPullParser, "interpolator", 0, 0);
        if (iM27046h > 0) {
            valueAnimator.setInterpolator(AnimationUtilsCompat.m41147a(context, iM27046h));
        }
        typedArrayM27049k.recycle();
        if (typedArrayM27049k2 != null) {
            typedArrayM27049k2.recycle();
        }
        return valueAnimator;
    }

    /* JADX INFO: renamed from: m */
    private static Keyframe m41160m(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, int i3, XmlPullParser xmlPullParser) {
        Keyframe keyframeOfFloat;
        TypedArray typedArrayM27049k = TypedArrayUtils.m27049k(resources, theme, attributeSet, AndroidResources.f47954j);
        float fM27044f = TypedArrayUtils.m27044f(typedArrayM27049k, xmlPullParser, "fraction", 3, -1.0f);
        TypedValue typedValueM27050l = TypedArrayUtils.m27050l(typedArrayM27049k, xmlPullParser, "value", 0);
        boolean z2 = typedValueM27050l != null;
        if (i3 == 4) {
            i3 = (z2 && m41155h(typedValueM27050l.type)) ? 3 : 0;
        }
        if (!z2) {
            keyframeOfFloat = i3 == 0 ? Keyframe.ofFloat(fM27044f) : Keyframe.ofInt(fM27044f);
        } else if (i3 != 0) {
            keyframeOfFloat = (i3 == 1 || i3 == 3) ? Keyframe.ofInt(fM27044f, TypedArrayUtils.m27045g(typedArrayM27049k, xmlPullParser, "value", 0, 0)) : null;
        } else {
            keyframeOfFloat = Keyframe.ofFloat(fM27044f, TypedArrayUtils.m27044f(typedArrayM27049k, xmlPullParser, "value", 0, 0.0f));
        }
        int iM27046h = TypedArrayUtils.m27046h(typedArrayM27049k, xmlPullParser, "interpolator", 1, 0);
        if (iM27046h > 0) {
            keyframeOfFloat.setInterpolator(AnimationUtilsCompat.m41147a(context, iM27046h));
        }
        typedArrayM27049k.recycle();
        return keyframeOfFloat;
    }

    /* JADX INFO: renamed from: n */
    private static ObjectAnimator m41161n(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, float f3, XmlPullParser xmlPullParser) {
        ObjectAnimator objectAnimator = new ObjectAnimator();
        m41159l(context, resources, theme, attributeSet, objectAnimator, f3, xmlPullParser);
        return objectAnimator;
    }

    /* JADX INFO: renamed from: o */
    private static PropertyValuesHolder m41162o(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, String str, int i3) throws XmlPullParserException, IOException {
        int size;
        PropertyValuesHolder propertyValuesHolderOfKeyframe = null;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 3 || next == 1) {
                break;
            }
            if (xmlPullParser.getName().equals("keyframe")) {
                if (i3 == 4) {
                    i3 = m41154g(resources, theme, Xml.asAttributeSet(xmlPullParser), xmlPullParser);
                }
                Keyframe keyframeM41160m = m41160m(context, resources, theme, Xml.asAttributeSet(xmlPullParser), i3, xmlPullParser);
                if (keyframeM41160m != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(keyframeM41160m);
                }
                xmlPullParser.next();
            }
        }
        if (arrayList != null && (size = arrayList.size()) > 0) {
            Keyframe keyframe = (Keyframe) arrayList.get(0);
            Keyframe keyframe2 = (Keyframe) arrayList.get(size - 1);
            float fraction = keyframe2.getFraction();
            if (fraction < 1.0f) {
                if (fraction < 0.0f) {
                    keyframe2.setFraction(1.0f);
                } else {
                    arrayList.add(arrayList.size(), m41150c(keyframe2, 1.0f));
                    size++;
                }
            }
            float fraction2 = keyframe.getFraction();
            if (fraction2 != 0.0f) {
                if (fraction2 < 0.0f) {
                    keyframe.setFraction(0.0f);
                } else {
                    arrayList.add(0, m41150c(keyframe, 0.0f));
                    size++;
                }
            }
            Keyframe[] keyframeArr = new Keyframe[size];
            arrayList.toArray(keyframeArr);
            for (int i4 = 0; i4 < size; i4++) {
                Keyframe keyframe3 = keyframeArr[i4];
                if (keyframe3.getFraction() < 0.0f) {
                    if (i4 == 0) {
                        keyframe3.setFraction(0.0f);
                    } else {
                        int i5 = size - 1;
                        if (i4 == i5) {
                            keyframe3.setFraction(1.0f);
                        } else {
                            int i6 = i4;
                            for (int i7 = i4 + 1; i7 < i5 && keyframeArr[i7].getFraction() < 0.0f; i7++) {
                                i6 = i7;
                            }
                            m41151d(keyframeArr, keyframeArr[i6 + 1].getFraction() - keyframeArr[i4 - 1].getFraction(), i4, i6);
                        }
                    }
                }
            }
            propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe(str, keyframeArr);
            if (i3 == 3) {
                propertyValuesHolderOfKeyframe.setEvaluator(ArgbEvaluator.m41168a());
            }
        }
        return propertyValuesHolderOfKeyframe;
    }

    /* JADX INFO: renamed from: p */
    private static PropertyValuesHolder[] m41163p(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        int i3;
        PropertyValuesHolder[] propertyValuesHolderArr = null;
        ArrayList arrayList = null;
        while (true) {
            int eventType = xmlPullParser.getEventType();
            if (eventType == 3 || eventType == 1) {
                break;
            }
            if (eventType != 2) {
                xmlPullParser.next();
            } else {
                if (xmlPullParser.getName().equals("propertyValuesHolder")) {
                    TypedArray typedArrayM27049k = TypedArrayUtils.m27049k(resources, theme, attributeSet, AndroidResources.f47953i);
                    String strM27047i = TypedArrayUtils.m27047i(typedArrayM27049k, xmlPullParser, "propertyName", 3);
                    int iM27045g = TypedArrayUtils.m27045g(typedArrayM27049k, xmlPullParser, "valueType", 2, 4);
                    PropertyValuesHolder propertyValuesHolderM41162o = m41162o(context, resources, theme, xmlPullParser, strM27047i, iM27045g);
                    if (propertyValuesHolderM41162o == null) {
                        propertyValuesHolderM41162o = m41152e(typedArrayM27049k, iM27045g, 0, 1, strM27047i);
                    }
                    if (propertyValuesHolderM41162o != null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(propertyValuesHolderM41162o);
                    }
                    typedArrayM27049k.recycle();
                }
                xmlPullParser.next();
            }
        }
        if (arrayList != null) {
            int size = arrayList.size();
            propertyValuesHolderArr = new PropertyValuesHolder[size];
            for (i3 = 0; i3 < size; i3++) {
                propertyValuesHolderArr[i3] = (PropertyValuesHolder) arrayList.get(i3);
            }
        }
        return propertyValuesHolderArr;
    }

    /* JADX INFO: renamed from: q */
    private static void m41164q(ValueAnimator valueAnimator, TypedArray typedArray, TypedArray typedArray2, float f3, XmlPullParser xmlPullParser) {
        long jM27045g = TypedArrayUtils.m27045g(typedArray, xmlPullParser, IronSourceConstants.EVENTS_DURATION, 1, 300);
        long jM27045g2 = TypedArrayUtils.m27045g(typedArray, xmlPullParser, "startOffset", 2, 0);
        int iM27045g = TypedArrayUtils.m27045g(typedArray, xmlPullParser, "valueType", 7, 4);
        if (TypedArrayUtils.m27048j(xmlPullParser, "valueFrom") && TypedArrayUtils.m27048j(xmlPullParser, "valueTo")) {
            if (iM27045g == 4) {
                iM27045g = m41153f(typedArray, 5, 6);
            }
            PropertyValuesHolder propertyValuesHolderM41152e = m41152e(typedArray, iM27045g, 5, 6, "");
            if (propertyValuesHolderM41152e != null) {
                valueAnimator.setValues(propertyValuesHolderM41152e);
            }
        }
        valueAnimator.setDuration(jM27045g);
        valueAnimator.setStartDelay(jM27045g2);
        valueAnimator.setRepeatCount(TypedArrayUtils.m27045g(typedArray, xmlPullParser, "repeatCount", 3, 0));
        valueAnimator.setRepeatMode(TypedArrayUtils.m27045g(typedArray, xmlPullParser, "repeatMode", 4, 1));
        if (typedArray2 != null) {
            m41165r(valueAnimator, typedArray2, iM27045g, f3, xmlPullParser);
        }
    }

    /* JADX INFO: renamed from: r */
    private static void m41165r(ValueAnimator valueAnimator, TypedArray typedArray, int i3, float f3, XmlPullParser xmlPullParser) {
        ObjectAnimator objectAnimator = (ObjectAnimator) valueAnimator;
        String strM27047i = TypedArrayUtils.m27047i(typedArray, xmlPullParser, "pathData", 1);
        if (strM27047i == null) {
            objectAnimator.setPropertyName(TypedArrayUtils.m27047i(typedArray, xmlPullParser, "propertyName", 0));
            return;
        }
        String strM27047i2 = TypedArrayUtils.m27047i(typedArray, xmlPullParser, "propertyXName", 2);
        String strM27047i3 = TypedArrayUtils.m27047i(typedArray, xmlPullParser, "propertyYName", 3);
        if (i3 != 2) {
        }
        if (strM27047i2 != null || strM27047i3 != null) {
            m41166s(PathParser.m27104e(strM27047i), objectAnimator, f3 * 0.5f, strM27047i2, strM27047i3);
            return;
        }
        throw new InflateException(typedArray.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
    }

    /* JADX INFO: renamed from: s */
    private static void m41166s(Path path, ObjectAnimator objectAnimator, float f3, String str, String str2) {
        int i3 = 1;
        PathMeasure pathMeasure = new PathMeasure(path, false);
        ArrayList arrayList = new ArrayList();
        float f4 = 0.0f;
        arrayList.add(Float.valueOf(0.0f));
        float length = 0.0f;
        do {
            length += pathMeasure.getLength();
            arrayList.add(Float.valueOf(length));
        } while (pathMeasure.nextContour());
        PathMeasure pathMeasure2 = new PathMeasure(path, false);
        int iMin = Math.min(100, ((int) (length / f3)) + 1);
        float[] fArr = new float[iMin];
        float[] fArr2 = new float[iMin];
        float[] fArr3 = new float[2];
        float f5 = length / (iMin - 1);
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i4 >= iMin) {
                break;
            }
            pathMeasure2.getPosTan(f4 - ((Float) arrayList.get(i5)).floatValue(), fArr3, null);
            fArr[i4] = fArr3[0];
            fArr2[i4] = fArr3[1];
            f4 += f5;
            int i6 = i5 + 1;
            if (i6 < arrayList.size() && f4 > ((Float) arrayList.get(i6)).floatValue()) {
                pathMeasure2.nextContour();
                i5 = i6;
            }
            i3 = 1;
            i4++;
        }
        PropertyValuesHolder propertyValuesHolderOfFloat = str != null ? PropertyValuesHolder.ofFloat(str, fArr) : null;
        PropertyValuesHolder propertyValuesHolderOfFloat2 = str2 != null ? PropertyValuesHolder.ofFloat(str2, fArr2) : null;
        if (propertyValuesHolderOfFloat == null) {
            PropertyValuesHolder[] propertyValuesHolderArr = new PropertyValuesHolder[i3];
            propertyValuesHolderArr[0] = propertyValuesHolderOfFloat2;
            objectAnimator.setValues(propertyValuesHolderArr);
        } else if (propertyValuesHolderOfFloat2 == null) {
            PropertyValuesHolder[] propertyValuesHolderArr2 = new PropertyValuesHolder[i3];
            propertyValuesHolderArr2[0] = propertyValuesHolderOfFloat;
            objectAnimator.setValues(propertyValuesHolderArr2);
        } else {
            PropertyValuesHolder[] propertyValuesHolderArr3 = new PropertyValuesHolder[2];
            propertyValuesHolderArr3[0] = propertyValuesHolderOfFloat;
            propertyValuesHolderArr3[i3] = propertyValuesHolderOfFloat2;
            objectAnimator.setValues(propertyValuesHolderArr3);
        }
    }
}
