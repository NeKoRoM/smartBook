package ru.yoomoney.sdk.gui.widget.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.StateSet;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ru.yoomoney.sdk.gui.utils.extensions.DeviceUtilKt;
import ru.yoomoney.sdk.gui.utils.extensions.GuiContextExtensions;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u0015\n\u0002\b\u0007\u001a+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a7\u0010\t\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\n\u001a1\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\b\b\u0001\u0010\u000e\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a?\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0013\u0010\u0014\u001a?\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0015\u0010\u0014\u001a\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0017\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u001f\u0010\u001e\u001a\u0017\u0010 \u001a\u00020\u001c2\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b \u0010\u001e\u001a\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002¢\u0006\u0004\b#\u0010$\u001a\u0017\u0010%\u001a\u00020\"2\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b%\u0010&\u001a\u0017\u0010'\u001a\u00020\"2\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b'\u0010&\u001a\u0017\u0010(\u001a\u00020\"2\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b(\u0010&¨\u0006)"}, m150671d2 = {"Landroid/content/Context;", "context", "Lkotlin/Function1;", "", "Landroid/graphics/drawable/Drawable;", "createDrawable", "j", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;)Landroid/graphics/drawable/Drawable;", "customActionColor", "l", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Ljava/lang/Integer;)Landroid/graphics/drawable/Drawable;", "actionDrawable", "pressedDrawable", "disabledDrawable", "rippleColor", "Landroid/graphics/drawable/StateListDrawable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;I)Landroid/graphics/drawable/StateListDrawable;", "mask", "o", "(Landroid/content/Context;Lkotlin/jvm/functions/Function1;ILandroid/graphics/drawable/Drawable;)Landroid/graphics/drawable/Drawable;", "i", "", "radius", "color", "Landroid/graphics/drawable/GradientDrawable;", CampaignEx.JSON_KEY_AD_Q, "(FI)Landroid/graphics/drawable/GradientDrawable;", "Landroid/content/res/ColorStateList;", "h", "(Landroid/content/Context;)Landroid/content/res/ColorStateList;", "g", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "", C13832nb.f102296q, "()[[I", "e", "(Landroid/content/Context;)[I", "f", "c", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ButtonUtilsKt {
    /* JADX INFO: renamed from: b */
    private static final StateListDrawable m166388b(Drawable drawable, Drawable drawable2, Drawable drawable3, int i3) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        if (DeviceUtilKt.m166256a()) {
            stateListDrawable.addState(new int[]{-16842910}, drawable3);
            stateListDrawable.addState(StateSet.WILD_CARD, new RippleDrawable(ColorStateList.valueOf(i3), drawable, drawable));
        } else {
            stateListDrawable.addState(new int[]{R.attr.state_pressed}, drawable2);
            stateListDrawable.addState(new int[]{R.attr.state_enabled}, drawable);
            stateListDrawable.addState(new int[]{-16842910}, drawable3);
            stateListDrawable.addState(StateSet.WILD_CARD, drawable);
        }
        return stateListDrawable;
    }

    /* JADX INFO: renamed from: c */
    private static final int[] m166389c(Context context) {
        return new int[]{ContextCompat.getColor(context, ru.yoomoney.sdk.gui.gui.R.color.f189816h), ContextCompat.getColor(context, ru.yoomoney.sdk.gui.gui.R.color.f189809a)};
    }

    /* JADX INFO: renamed from: d */
    public static final ColorStateList m166390d(Context context) {
        Intrinsics.m151744j(context, "context");
        return new ColorStateList(m166400n(), m166389c(context));
    }

    /* JADX INFO: renamed from: e */
    private static final int[] m166391e(Context context) {
        return new int[]{ContextCompat.getColor(context, ru.yoomoney.sdk.gui.gui.R.color.f189816h), GuiContextExtensions.m166265e(context, ru.yoomoney.sdk.gui.gui.R.attr.f189788f)};
    }

    /* JADX INFO: renamed from: f */
    private static final int[] m166392f(Context context) {
        return new int[]{ContextCompat.getColor(context, ru.yoomoney.sdk.gui.gui.R.color.f189817i), GuiContextExtensions.m166265e(context, ru.yoomoney.sdk.gui.gui.R.attr.f189788f)};
    }

    /* JADX INFO: renamed from: g */
    public static final ColorStateList m166393g(Context context) {
        Intrinsics.m151744j(context, "context");
        return new ColorStateList(m166400n(), m166392f(context));
    }

    /* JADX INFO: renamed from: h */
    public static final ColorStateList m166394h(Context context) {
        Intrinsics.m151744j(context, "context");
        return new ColorStateList(m166400n(), m166391e(context));
    }

    /* JADX INFO: renamed from: i */
    public static final Drawable m166395i(Context context, Function1 createDrawable, int i3, Drawable drawable) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(createDrawable, "createDrawable");
        int iM166265e = GuiContextExtensions.m166265e(context, ru.yoomoney.sdk.gui.gui.R.attr.f189788f);
        int color = ContextCompat.getColor(context, ru.yoomoney.sdk.gui.gui.R.color.f189810b);
        int iM27078e = ColorUtils.m27078e(iM166265e, color, 0.5f);
        Drawable drawable2 = (Drawable) createDrawable.invoke(Integer.valueOf(iM166265e));
        Drawable drawable3 = (Drawable) createDrawable.invoke(Integer.valueOf(color));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{-16842910}, drawable3);
        int[] iArr = StateSet.WILD_CARD;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i3);
        if (drawable == null) {
            drawable = drawable2;
        }
        stateListDrawable.addState(iArr, new RippleDrawable(colorStateListValueOf, drawable2, drawable));
        return stateListDrawable;
    }

    /* JADX INFO: renamed from: j */
    public static final Drawable m166396j(Context context, Function1 createDrawable) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(createDrawable, "createDrawable");
        int iM166265e = GuiContextExtensions.m166265e(context, ru.yoomoney.sdk.gui.gui.R.attr.f189788f);
        int color = ContextCompat.getColor(context, ru.yoomoney.sdk.gui.gui.R.color.f189813e);
        return m166388b((Drawable) createDrawable.invoke(Integer.valueOf(iM166265e)), (Drawable) createDrawable.invoke(Integer.valueOf(color)), (Drawable) createDrawable.invoke(Integer.valueOf(ContextCompat.getColor(context, ru.yoomoney.sdk.gui.gui.R.color.f189810b))), color);
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ Drawable m166397k(final Context context, Function1 function1, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            function1 = new Function1<Integer, GradientDrawable>() { // from class: ru.yoomoney.sdk.gui.widget.button.ButtonUtilsKt$getPrimaryButtonBackground$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final GradientDrawable m166405b(int i4) {
                    return ButtonUtilsKt.m166403q(context.getResources().getDimension(ru.yoomoney.sdk.gui.gui.R.dimen.f189838q), i4);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    return m166405b(((Number) obj2).intValue());
                }
            };
        }
        return m166396j(context, function1);
    }

    /* JADX INFO: renamed from: l */
    public static final Drawable m166398l(Context context, Function1 createDrawable, Integer num) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(createDrawable, "createDrawable");
        int iIntValue = num != null ? num.intValue() : GuiContextExtensions.m166265e(context, ru.yoomoney.sdk.gui.gui.R.attr.f189788f);
        int color = ContextCompat.getColor(context, ru.yoomoney.sdk.gui.gui.R.color.f189813e);
        return m166388b((Drawable) createDrawable.invoke(Integer.valueOf(iIntValue)), (Drawable) createDrawable.invoke(Integer.valueOf(color)), (Drawable) createDrawable.invoke(Integer.valueOf(ContextCompat.getColor(context, ru.yoomoney.sdk.gui.gui.R.color.f189810b))), color);
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ Drawable m166399m(final Context context, Function1 function1, Integer num, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            function1 = new Function1<Integer, GradientDrawable>() { // from class: ru.yoomoney.sdk.gui.widget.button.ButtonUtilsKt$getPrimaryIconBackground$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final GradientDrawable m166406b(int i4) {
                    return ButtonUtilsKt.m166403q(context.getResources().getDimension(ru.yoomoney.sdk.gui.gui.R.dimen.f189838q), i4);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    return m166406b(((Number) obj2).intValue());
                }
            };
        }
        if ((i3 & 4) != 0) {
            num = null;
        }
        return m166398l(context, function1, num);
    }

    /* JADX INFO: renamed from: n */
    private static final int[][] m166400n() {
        return new int[][]{new int[]{-16842910}, new int[]{R.attr.state_enabled}};
    }

    /* JADX INFO: renamed from: o */
    public static final Drawable m166401o(Context context, Function1 createDrawable, int i3, Drawable drawable) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(createDrawable, "createDrawable");
        int iM166265e = GuiContextExtensions.m166265e(context, ru.yoomoney.sdk.gui.gui.R.attr.f189788f);
        int color = ContextCompat.getColor(context, ru.yoomoney.sdk.gui.gui.R.color.f189810b);
        int iM27078e = ColorUtils.m27078e(iM166265e, color, 0.5f);
        Drawable drawable2 = (Drawable) createDrawable.invoke(Integer.valueOf(iM166265e));
        Drawable drawable3 = (Drawable) createDrawable.invoke(Integer.valueOf(color));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{-16842910}, drawable3);
        int[] iArr = StateSet.WILD_CARD;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i3);
        if (drawable == null) {
            drawable = drawable2;
        }
        stateListDrawable.addState(iArr, new RippleDrawable(colorStateListValueOf, drawable2, drawable));
        return stateListDrawable;
    }

    /* JADX INFO: renamed from: p */
    public static /* synthetic */ Drawable m166402p(Context context, Function1 function1, int i3, Drawable drawable, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i3 = ContextCompat.getColor(context, ru.yoomoney.sdk.gui.gui.R.color.f189813e);
        }
        if ((i4 & 8) != 0) {
            drawable = null;
        }
        return m166401o(context, function1, i3, drawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final GradientDrawable m166403q(float f3, int i3) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i3);
        gradientDrawable.setCornerRadius(f3);
        return gradientDrawable;
    }
}
