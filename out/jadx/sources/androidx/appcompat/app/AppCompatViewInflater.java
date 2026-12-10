package androidx.appcompat.app;

import android.R;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatCheckedTextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.appcompat.widget.AppCompatRatingBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.AppCompatToggleButton;
import androidx.appcompat.widget.TintContextWrapper;
import androidx.collection.SimpleArrayMap;
import androidx.core.view.ViewCompat;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.MBridgeConstans;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatViewInflater {

    /* JADX INFO: renamed from: b */
    private static final Class[] f2375b = {Context.class, AttributeSet.class};

    /* JADX INFO: renamed from: c */
    private static final int[] f2376c = {R.attr.onClick};

    /* JADX INFO: renamed from: d */
    private static final int[] f2377d = {R.attr.accessibilityHeading};

    /* JADX INFO: renamed from: e */
    private static final int[] f2378e = {R.attr.accessibilityPaneTitle};

    /* JADX INFO: renamed from: f */
    private static final int[] f2379f = {R.attr.screenReaderFocusable};

    /* JADX INFO: renamed from: g */
    private static final String[] f2380g = {"android.widget.", "android.view.", "android.webkit."};

    /* JADX INFO: renamed from: h */
    private static final SimpleArrayMap f2381h = new SimpleArrayMap();

    /* JADX INFO: renamed from: a */
    private final Object[] f2382a = new Object[2];

    /* JADX INFO: loaded from: classes12.dex */
    private static class DeclaredOnClickListener implements View.OnClickListener {

        /* JADX INFO: renamed from: b */
        private final View f2383b;

        /* JADX INFO: renamed from: c */
        private final String f2384c;

        /* JADX INFO: renamed from: d */
        private Method f2385d;

        /* JADX INFO: renamed from: f */
        private Context f2386f;

        public DeclaredOnClickListener(View view, String str) {
            this.f2383b = view;
            this.f2384c = str;
        }

        /* JADX INFO: renamed from: a */
        private void m790a(Context context) {
            String str;
            Method method;
            while (context != null) {
                try {
                    if (!context.isRestricted() && (method = context.getClass().getMethod(this.f2384c, View.class)) != null) {
                        this.f2385d = method;
                        this.f2386f = context;
                        return;
                    }
                } catch (NoSuchMethodException unused) {
                }
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
            int id = this.f2383b.getId();
            if (id == -1) {
                str = "";
            } else {
                str = " with id '" + this.f2383b.getContext().getResources().getResourceEntryName(id) + "'";
            }
            throw new IllegalStateException("Could not find method " + this.f2384c + "(View) in a parent or ancestor Context for android:onClick attribute defined on view " + this.f2383b.getClass() + str);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.f2385d == null) {
                m790a(this.f2383b.getContext());
            }
            try {
                this.f2385d.invoke(this.f2386f, view);
            } catch (IllegalAccessException e3) {
                throw new IllegalStateException("Could not execute non-public method for android:onClick", e3);
            } catch (InvocationTargetException e4) {
                throw new IllegalStateException("Could not execute method for android:onClick", e4);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m768a(Context context, View view, AttributeSet attributeSet) {
        if (Build.VERSION.SDK_INT > 28) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f2377d);
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            ViewCompat.m27960x0(view, typedArrayObtainStyledAttributes.getBoolean(0, false));
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, f2378e);
        if (typedArrayObtainStyledAttributes2.hasValue(0)) {
            ViewCompat.m27964z0(view, typedArrayObtainStyledAttributes2.getString(0));
        }
        typedArrayObtainStyledAttributes2.recycle();
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, f2379f);
        if (typedArrayObtainStyledAttributes3.hasValue(0)) {
            ViewCompat.m27893Q0(view, typedArrayObtainStyledAttributes3.getBoolean(0, false));
        }
        typedArrayObtainStyledAttributes3.recycle();
    }

    /* JADX INFO: renamed from: b */
    private void m769b(View view, AttributeSet attributeSet) {
        Context context = view.getContext();
        if ((context instanceof ContextWrapper) && ViewCompat.m27900U(view)) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f2376c);
            String string = typedArrayObtainStyledAttributes.getString(0);
            if (string != null) {
                view.setOnClickListener(new DeclaredOnClickListener(view, string));
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* JADX INFO: renamed from: s */
    private View m770s(Context context, String str, String str2) {
        String str3;
        SimpleArrayMap simpleArrayMap = f2381h;
        Constructor constructor = (Constructor) simpleArrayMap.get(str);
        if (constructor == null) {
            if (str2 != null) {
                try {
                    str3 = str2 + str;
                } catch (Exception unused) {
                    return null;
                }
            } else {
                str3 = str;
            }
            constructor = Class.forName(str3, false, context.getClassLoader()).asSubclass(View.class).getConstructor(f2375b);
            simpleArrayMap.put(str, constructor);
        }
        constructor.setAccessible(true);
        return (View) constructor.newInstance(this.f2382a);
    }

    /* JADX INFO: renamed from: t */
    private View m771t(Context context, String str, AttributeSet attributeSet) {
        if (str.equals(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW)) {
            str = attributeSet.getAttributeValue(null, "class");
        }
        try {
            Object[] objArr = this.f2382a;
            objArr[0] = context;
            objArr[1] = attributeSet;
            if (-1 != str.indexOf(46)) {
                return m770s(context, str, null);
            }
            int i3 = 0;
            while (true) {
                String[] strArr = f2380g;
                if (i3 >= strArr.length) {
                    return null;
                }
                View viewM770s = m770s(context, str, strArr[i3]);
                if (viewM770s != null) {
                    return viewM770s;
                }
                i3++;
            }
        } catch (Exception unused) {
            return null;
        } finally {
            Object[] objArr2 = this.f2382a;
            objArr2[0] = null;
            objArr2[1] = null;
        }
    }

    /* JADX INFO: renamed from: u */
    private static Context m772u(Context context, AttributeSet attributeSet, boolean z2, boolean z3) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.appcompat.R.styleable.f1961T3, 0, 0);
        int resourceId = z2 ? typedArrayObtainStyledAttributes.getResourceId(androidx.appcompat.R.styleable.f1966U3, 0) : 0;
        if (z3 && resourceId == 0 && (resourceId = typedArrayObtainStyledAttributes.getResourceId(androidx.appcompat.R.styleable.f1971V3, 0)) != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes.recycle();
        if (resourceId != 0) {
            return ((context instanceof ContextThemeWrapper) && ((ContextThemeWrapper) context).m974c() == resourceId) ? context : new ContextThemeWrapper(context, resourceId);
        }
        return context;
    }

    /* JADX INFO: renamed from: v */
    private void m773v(View view, String str) {
        if (view != null) {
            return;
        }
        throw new IllegalStateException(getClass().getName() + " asked to inflate view for <" + str + ">, but returned null");
    }

    /* JADX INFO: renamed from: c */
    protected AppCompatAutoCompleteTextView mo774c(Context context, AttributeSet attributeSet) {
        return new AppCompatAutoCompleteTextView(context, attributeSet);
    }

    /* JADX INFO: renamed from: d */
    protected AppCompatButton mo775d(Context context, AttributeSet attributeSet) {
        return new AppCompatButton(context, attributeSet);
    }

    /* JADX INFO: renamed from: e */
    protected AppCompatCheckBox mo776e(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckBox(context, attributeSet);
    }

    /* JADX INFO: renamed from: f */
    protected AppCompatCheckedTextView m777f(Context context, AttributeSet attributeSet) {
        return new AppCompatCheckedTextView(context, attributeSet);
    }

    /* JADX INFO: renamed from: g */
    protected AppCompatEditText m778g(Context context, AttributeSet attributeSet) {
        return new AppCompatEditText(context, attributeSet);
    }

    /* JADX INFO: renamed from: h */
    protected AppCompatImageButton m779h(Context context, AttributeSet attributeSet) {
        return new AppCompatImageButton(context, attributeSet);
    }

    /* JADX INFO: renamed from: i */
    protected AppCompatImageView m780i(Context context, AttributeSet attributeSet) {
        return new AppCompatImageView(context, attributeSet);
    }

    /* JADX INFO: renamed from: j */
    protected AppCompatMultiAutoCompleteTextView m781j(Context context, AttributeSet attributeSet) {
        return new AppCompatMultiAutoCompleteTextView(context, attributeSet);
    }

    /* JADX INFO: renamed from: k */
    protected AppCompatRadioButton mo782k(Context context, AttributeSet attributeSet) {
        return new AppCompatRadioButton(context, attributeSet);
    }

    /* JADX INFO: renamed from: l */
    protected AppCompatRatingBar m783l(Context context, AttributeSet attributeSet) {
        return new AppCompatRatingBar(context, attributeSet);
    }

    /* JADX INFO: renamed from: m */
    protected AppCompatSeekBar m784m(Context context, AttributeSet attributeSet) {
        return new AppCompatSeekBar(context, attributeSet);
    }

    /* JADX INFO: renamed from: n */
    protected AppCompatSpinner m785n(Context context, AttributeSet attributeSet) {
        return new AppCompatSpinner(context, attributeSet);
    }

    /* JADX INFO: renamed from: o */
    protected AppCompatTextView mo786o(Context context, AttributeSet attributeSet) {
        return new AppCompatTextView(context, attributeSet);
    }

    /* JADX INFO: renamed from: p */
    protected AppCompatToggleButton m787p(Context context, AttributeSet attributeSet) {
        return new AppCompatToggleButton(context, attributeSet);
    }

    /* JADX INFO: renamed from: q */
    protected View m788q(Context context, String str, AttributeSet attributeSet) {
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: r */
    public final View m789r(View view, String str, Context context, AttributeSet attributeSet, boolean z2, boolean z3, boolean z4, boolean z5) {
        View viewM783l;
        Context context2 = (!z2 || view == null) ? context : view.getContext();
        if (z3 || z4) {
            context2 = m772u(context2, attributeSet, z3, z4);
        }
        if (z5) {
            context2 = TintContextWrapper.m1826b(context2);
        }
        str.hashCode();
        byte b3 = -1;
        switch (str.hashCode()) {
            case -1946472170:
                if (str.equals("RatingBar")) {
                    b3 = 0;
                }
                break;
            case -1455429095:
                if (str.equals("CheckedTextView")) {
                    b3 = 1;
                }
                break;
            case -1346021293:
                if (str.equals("MultiAutoCompleteTextView")) {
                    b3 = 2;
                }
                break;
            case -938935918:
                if (str.equals("TextView")) {
                    b3 = 3;
                }
                break;
            case -937446323:
                if (str.equals("ImageButton")) {
                    b3 = 4;
                }
                break;
            case -658531749:
                if (str.equals("SeekBar")) {
                    b3 = 5;
                }
                break;
            case -339785223:
                if (str.equals("Spinner")) {
                    b3 = 6;
                }
                break;
            case 776382189:
                if (str.equals("RadioButton")) {
                    b3 = 7;
                }
                break;
            case 799298502:
                if (str.equals("ToggleButton")) {
                    b3 = 8;
                }
                break;
            case 1125864064:
                if (str.equals("ImageView")) {
                    b3 = 9;
                }
                break;
            case 1413872058:
                if (str.equals("AutoCompleteTextView")) {
                    b3 = 10;
                }
                break;
            case 1601505219:
                if (str.equals("CheckBox")) {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 1666676343:
                if (str.equals("EditText")) {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 2001146706:
                if (str.equals("Button")) {
                    b3 = Ascii.f52480CR;
                }
                break;
        }
        switch (b3) {
            case 0:
                viewM783l = m783l(context2, attributeSet);
                m773v(viewM783l, str);
                break;
            case 1:
                viewM783l = m777f(context2, attributeSet);
                m773v(viewM783l, str);
                break;
            case 2:
                viewM783l = m781j(context2, attributeSet);
                m773v(viewM783l, str);
                break;
            case 3:
                viewM783l = mo786o(context2, attributeSet);
                m773v(viewM783l, str);
                break;
            case 4:
                viewM783l = m779h(context2, attributeSet);
                m773v(viewM783l, str);
                break;
            case 5:
                viewM783l = m784m(context2, attributeSet);
                m773v(viewM783l, str);
                break;
            case 6:
                viewM783l = m785n(context2, attributeSet);
                m773v(viewM783l, str);
                break;
            case 7:
                viewM783l = mo782k(context2, attributeSet);
                m773v(viewM783l, str);
                break;
            case 8:
                viewM783l = m787p(context2, attributeSet);
                m773v(viewM783l, str);
                break;
            case 9:
                viewM783l = m780i(context2, attributeSet);
                m773v(viewM783l, str);
                break;
            case 10:
                viewM783l = mo774c(context2, attributeSet);
                m773v(viewM783l, str);
                break;
            case 11:
                viewM783l = mo776e(context2, attributeSet);
                m773v(viewM783l, str);
                break;
            case 12:
                viewM783l = m778g(context2, attributeSet);
                m773v(viewM783l, str);
                break;
            case 13:
                viewM783l = mo775d(context2, attributeSet);
                m773v(viewM783l, str);
                break;
            default:
                viewM783l = m788q(context2, str, attributeSet);
                break;
        }
        if (viewM783l == null && context != context2) {
            viewM783l = m771t(context2, str, attributeSet);
        }
        if (viewM783l != null) {
            m769b(viewM783l, attributeSet);
            m768a(context2, viewM783l, attributeSet);
        }
        return viewM783l;
    }
}
