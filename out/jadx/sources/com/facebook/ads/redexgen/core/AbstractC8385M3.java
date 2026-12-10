package com.facebook.ads.redexgen.core;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build;
import android.text.Layout;
import android.transition.AutoTransition;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.protocol.AdPlacementType;
import io.appmetrica.analytics.BuildConfig;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.M3 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8385M3 {
    public static byte[] A00;
    public static String[] A01 = {"aXQ8cQ350VCAT2mitcvykUGHubvGx6C9", "NAK0YApfoevBcA8nU2", "YHwKc8bJ3fYIczYaga21kucMEh7K8adi", "qYAOAoZ496ND8", "6pHjubFxbGGqNA8P9d", "3r9qhhsI1oDbETggKvxV5tdwn", "sRn13xQSljRP603ULBb8dNJbjS", "vNgqutu69Vtz3tnibxv52jRaXo"};
    public static final int A02;
    public static final int A03;
    public static final ConcurrentHashMap<Integer, Integer> A04;
    public static final AtomicInteger A05;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 6
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static Drawable A09(int i3, int i4, int i5, int i6) {
        return Build.VERSION.SDK_INT >= 21 ? new RippleDrawable(ColorStateList.valueOf(i4), A06(i3, i6), A07(i5, i6)) : A0A(i3, i4, i6);
    }

    public static String A0D(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 15);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0E() {
        A00 = new byte[]{120, 118, -127, -127, 122, -121, 105, -114, -123, 122, -35, -26, -29, -35, -27, -39, -19, -23, -17, -20, -35, -33, -124, -121, -118, -110, -125, -112, -125, -126, 125, -127, -118, -121, -127, -119, 125, -126, -125, -118, Ascii.DEL, -105, 125, -117, -111, -40, -35, -29, -44, -31, -30, -29, -40, -29, -40, -48, -37, -39, -29, -49, -45, -47, -45, -49, -42, -39, -36, -28, -43, -30, -49, -45, -36, -39, -45, -37, -29, -49, -33, -34, -49, -45, -28, -47, -125, -115, 121, 125, -116, Ascii.DEL, 123, -114, -125, -112, Ascii.DEL, 121, 123, -115, 121, 125, -114, 123, 121, -112, 76, -90, -103, -85, -107, -90, -104, -103, -104, -109, -86, -99, -104, -103, -93, -50, -53, -66, -53, -48, -53, -119, -55, -63, -64, -59, -47, -55, -11, -29, -16, -11, -81, -11, -25, -12, -21, -24, -81, -17, -25, -26, -21, -9, -17, -36, -43, -48, -40, -36, -52, -80, -53, -66, -68, -82, -69, -84, -75, -78, -84, -76};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 9
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static boolean A0g(C9237Zs c9237Zs, EnumC71120g enumC71120g, Map<String, String> map) {
        String str = map.get(A0D(84, 21, 11));
        boolean z2 = str != null && str.equals(Boolean.TRUE.toString());
        if (z2 && (A0f(c9237Zs, enumC71120g) || A0d(enumC71120g, map))) {
            return true;
        }
        String str2 = map.get(A0D(57, 27, 97));
        return z2 && (str2 != null && str2.equals(Boolean.TRUE.toString())) && A0e(enumC71120g, map);
    }

    static {
        A0E();
        A03 = AbstractC72442p.A01(-1, 0);
        A02 = AbstractC72442p.A01(-16777216, BuildConfig.API_LEVEL);
        A05 = new AtomicInteger(1);
        A04 = new ConcurrentHashMap<>();
    }

    public static int A00() {
        int i3;
        int newValue;
        do {
            i3 = A05.get();
            newValue = i3 + 1;
            if (newValue > 16777215) {
                newValue = 1;
            }
        } while (!A05.compareAndSet(i3, newValue));
        return i3;
    }

    public static int A01(int i3) {
        return (int) TypedValue.applyDimension(2, i3, AbstractC8345LP.A03);
    }

    public static int A02(int i3) {
        if (A0c(i3)) {
            return AbstractC72442p.A02(i3, -1, 0.4f);
        }
        return AbstractC72442p.A02(i3, -16777216, 0.2f);
    }

    public static int A03(TextView textView) {
        Layout layout;
        int lineCount;
        if (textView == null || textView.getLayout() == null || (lineCount = (layout = textView.getLayout()).getLineCount()) <= 0) {
            return 0;
        }
        double ellipsisCount = layout.getEllipsisCount(lineCount - 1);
        double ellipsisCount2 = ellipsisCount / (((double) textView.getText().length()) - ellipsisCount);
        if (A01[3].length() == 20) {
            throw new RuntimeException();
        }
        A01[3] = "IkK7ljd8WWfE470H6O9Fo";
        return (int) Math.ceil(ellipsisCount2);
    }

    public static int A04(TextView textView, int i3) {
        int lineHeightTitle = A03(textView);
        int lines = 0;
        int extraLinesRequired = textView.getLineHeight();
        while (i3 > extraLinesRequired && lines < lineHeightTitle) {
            lines++;
            i3 -= extraLinesRequired;
        }
        return lines;
    }

    public static Drawable A05(int i3, int i4) {
        return A08(i3, A02(i3), i4);
    }

    public static Drawable A06(int i3, int i4) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i3);
        gradientDrawable.setCornerRadius(i4);
        return gradientDrawable;
    }

    public static Drawable A07(int i3, int i4) {
        float[] fArr = new float[8];
        Arrays.fill(fArr, i4);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
        shapeDrawable.getPaint().setColor(i3);
        return shapeDrawable;
    }

    public static Drawable A08(int i3, int i4, int i5) {
        return A09(i3, i4, i3, i5);
    }

    public static StateListDrawable A0A(int i3, int i4, int i5) {
        return A0B(new int[][]{new int[]{R.attr.state_pressed}, new int[0]}, new int[]{i4, i3}, i5);
    }

    public static StateListDrawable A0B(int[][] iArr, int[] iArr2, int i3) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        int i4 = 0;
        while (true) {
            int length = iArr.length;
            String[] strArr = A01;
            String str = strArr[7];
            String str2 = strArr[6];
            int i5 = str.length();
            if (i5 != str2.length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[4] = "YKf7NEmPl3xejVzEDC";
            strArr2[1] = "WRDdubv1OiIiL9yW5q";
            if (i4 < length) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(iArr2[i4]);
                gradientDrawable.setCornerRadius(i3);
                stateListDrawable.addState(iArr[i4], gradientDrawable);
                i4++;
            } else {
                return stateListDrawable;
            }
        }
    }

    public static TextView A0C(ViewGroup viewGroup) {
        for (int i3 = 0; i3 < i; i3++) {
            View childAt = viewGroup.getChildAt(i3);
            if (childAt instanceof TextView) {
                TextView textView = (TextView) childAt;
                if (A01[3].length() == 20) {
                    throw new RuntimeException();
                }
                String[] strArr = A01;
                strArr[0] = "6RJtTYzLBnUcHRvsTatmkmWKIun16hlE";
                strArr[2] = "BwINbhkVgYMYeGJED3O8k6L5SNrYNN6g";
                return textView;
            }
            if (childAt instanceof ViewGroup) {
                A0C((ViewGroup) childAt);
            }
        }
        return null;
    }

    public static void A0F(int i3, View view) {
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.8f, 1.0f, 0.8f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(i3 / 3);
        scaleAnimation.setInterpolator(new AccelerateInterpolator());
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.8f, 1.0f, 0.8f, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation2.setDuration((i3 / 3) * 2);
        scaleAnimation2.setInterpolator(new BounceInterpolator());
        scaleAnimation.setAnimationListener(new C8981Vh(view, scaleAnimation2));
        view.startAnimation(scaleAnimation);
    }

    public static void A0G(int i3, View view) {
        Integer viewId = A04.get(Integer.valueOf(i3));
        if (viewId != null) {
            view.setId(viewId.intValue());
        } else {
            A0K(view);
        }
    }

    public static void A0H(View view) {
        A0N(view, 8);
    }

    public static void A0I(View view) {
        ViewParent parent = view.getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            A0T((ViewGroup) parent);
        }
    }

    public static void A0J(View view) {
        if (view == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (A01[3].length() == 20) {
            throw new RuntimeException();
        }
        A01[3] = "DU33ZJN3ug5gIBKNKyYbqVVAVCFz";
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
    }

    public static void A0K(View view) {
        if (view == null) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 17) {
            view.setId(View.generateViewId());
        } else {
            view.setId(A00());
        }
    }

    public static void A0L(View view) {
        A0N(view, 0);
    }

    public static void A0M(View view, int i3) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.setBackground(new ColorDrawable(i3));
        } else {
            view.setBackgroundDrawable(new ColorDrawable(i3));
        }
    }

    public static void A0N(View view, int i3) {
        if (view != null) {
            view.setVisibility(i3);
        }
    }

    public static void A0O(View view, int i3, int i4) {
        A0S(view, A08(i3, A02(i3), i4));
    }

    public static void A0P(View view, int i3, int i4, int i5) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{A03, A02});
        gradientDrawable.setCornerRadius(i3);
        gradientDrawable.setStroke(i4, i5);
        A0S(view, gradientDrawable);
    }

    public static void A0Q(View view, int i3, int i4, int i5) {
        A0S(view, A09(i3, A02(i3), i4, i5));
    }

    public static void A0R(View view, Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{A03, A02});
        gradientDrawable.setCornerRadius(0.0f);
        A0S(view, gradientDrawable);
    }

    public static void A0S(View view, Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.setBackground(drawable);
        } else {
            view.setBackgroundDrawable(drawable);
        }
    }

    public static void A0T(ViewGroup viewGroup) {
        if (Build.VERSION.SDK_INT > 19) {
            A0U(viewGroup, 200);
        }
    }

    public static void A0U(ViewGroup viewGroup, int i3) {
        if (Build.VERSION.SDK_INT > 19) {
            A0W(viewGroup, new AutoTransition(), i3);
        }
    }

    public static void A0V(ViewGroup viewGroup, Transition transition) {
        if (Build.VERSION.SDK_INT > 19) {
            A0W(viewGroup, transition, 200);
        }
    }

    public static void A0W(ViewGroup viewGroup, Transition transition, int i3) {
        transition.setDuration(i3);
        transition.setInterpolator(new AccelerateDecelerateInterpolator());
        TransitionManager.beginDelayedTransition(viewGroup, transition);
    }

    public static void A0X(Button button) {
        Typeface typeface;
        if (Build.VERSION.SDK_INT >= 21) {
            String[] strArr = A01;
            if (strArr[0].charAt(20) != strArr[2].charAt(20)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[7] = "0eysB36Fl0fjQH1dJXMQGfNSZ7";
            strArr2[6] = "2uEiWgVZ3g024XFvQ4YapgJ5oH";
            typeface = Typeface.create(A0D(119, 13, 77), 0);
        } else {
            typeface = Typeface.create(Typeface.SANS_SERIF, 1);
        }
        button.setTypeface(typeface);
    }

    public static void A0Y(TextView textView, boolean z2, int i3) {
        Typeface typeface;
        if (!z2) {
            typeface = Typeface.create(Typeface.SANS_SERIF, 0);
        } else if (Build.VERSION.SDK_INT < 21) {
            typeface = Typeface.create(Typeface.SANS_SERIF, 1);
        } else {
            if (A01[5].length() != 25) {
                throw new RuntimeException();
            }
            A01[3] = "EYVeEO4Fu";
            typeface = Typeface.create(A0D(132, 17, BuildConfig.API_LEVEL), 0);
        }
        textView.setTypeface(typeface);
        textView.setTextSize(2, i3);
    }

    public static void A0Z(Toast toast, String str, int i3, int i4, int i5) {
        if (toast == null) {
            return;
        }
        toast.setGravity(i3, i4, i5);
        TextView textViewA0C = A0C((ViewGroup) toast.getView());
        if (textViewA0C != null) {
            textViewA0C.setText(str);
            textViewA0C.setGravity(17);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x006b  */
    /* JADX WARN: Code duplicated, block: B:12:0x0075  */
    /* JADX WARN: Code duplicated, block: B:6:0x000e  */
    public static void A0a(Map<String, String> map, AbstractC9379cD abstractC9379cD) {
        byte b3;
        String strA0D;
        if (abstractC9379cD == null) {
            return;
        }
        String strA0c = abstractC9379cD.A0c();
        switch (strA0c.hashCode()) {
            case -1364000502:
                if (strA0c.equals(A0D(105, 14, 37))) {
                    b3 = 1;
                } else {
                    b3 = -1;
                }
                strA0D = A0D(0, 10, 6);
                switch (b3) {
                    case 0:
                        map.put(strA0D, AdPlacementType.INTERSTITIAL.name());
                        break;
                    case 1:
                        map.put(strA0D, AdPlacementType.REWARDED_VIDEO.name());
                        break;
                }
                map.put(A0D(149, 8, 88), abstractC9379cD.A0X());
                map.put(A0D(84, 21, 11), String.valueOf(abstractC9379cD.A17()));
                map.put(A0D(57, 27, 97), String.valueOf(abstractC9379cD.A13()));
                map.put(A0D(22, 23, 15), String.valueOf(abstractC9379cD.A0U()));
                return;
            case 604727084:
                String strA0D2 = A0D(45, 12, 96);
                if (A01[3].length() == 20) {
                    throw new RuntimeException();
                }
                A01[3] = "p9FB";
                if (strA0c.equals(strA0D2)) {
                    b3 = 0;
                } else {
                    b3 = -1;
                }
                strA0D = A0D(0, 10, 6);
                switch (b3) {
                    case 0:
                        map.put(strA0D, AdPlacementType.INTERSTITIAL.name());
                        break;
                    case 1:
                        map.put(strA0D, AdPlacementType.REWARDED_VIDEO.name());
                        break;
                }
                map.put(A0D(149, 8, 88), abstractC9379cD.A0X());
                map.put(A0D(84, 21, 11), String.valueOf(abstractC9379cD.A17()));
                map.put(A0D(57, 27, 97), String.valueOf(abstractC9379cD.A13()));
                map.put(A0D(22, 23, 15), String.valueOf(abstractC9379cD.A0U()));
                return;
            default:
                b3 = -1;
                strA0D = A0D(0, 10, 6);
                switch (b3) {
                    case 0:
                        map.put(strA0D, AdPlacementType.INTERSTITIAL.name());
                        break;
                    case 1:
                        map.put(strA0D, AdPlacementType.REWARDED_VIDEO.name());
                        break;
                }
                map.put(A0D(149, 8, 88), abstractC9379cD.A0X());
                map.put(A0D(84, 21, 11), String.valueOf(abstractC9379cD.A17()));
                map.put(A0D(57, 27, 97), String.valueOf(abstractC9379cD.A13()));
                map.put(A0D(22, 23, 15), String.valueOf(abstractC9379cD.A0U()));
                return;
        }
    }

    public static void A0b(View... viewArr) {
        for (View view : viewArr) {
            A0J(view);
        }
    }

    public static boolean A0c(int i3) {
        return AbstractC72442p.A00(i3) < 0.5d;
    }

    public static boolean A0d(EnumC71120g enumC71120g, Map<String, String> extraData) {
        boolean nonIabDestination = !A0D(157, 9, 58).equals(extraData.get(A0D(10, 12, 107)));
        boolean nonCtaClick = enumC71120g != EnumC71120g.A08;
        return nonIabDestination && nonCtaClick;
    }

    public static boolean A0e(EnumC71120g enumC71120g, Map<String, String> extraData) {
        boolean zEquals = A0D(157, 9, 58).equals(extraData.get(A0D(10, 12, 107)));
        boolean ctaClick = enumC71120g != EnumC71120g.A08;
        return zEquals && ctaClick;
    }

    public static boolean A0f(C9237Zs c9237Zs, EnumC71120g enumC71120g) {
        return enumC71120g == EnumC71120g.A08 && C8187Im.A2j(c9237Zs);
    }
}
