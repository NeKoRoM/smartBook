package com.afollestad.materialdialogs.internal.button;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatButton;
import com.afollestad.materialdialogs.R;
import com.afollestad.materialdialogs.ThemeKt;
import com.afollestad.materialdialogs.utils.ColorsKt;
import com.afollestad.materialdialogs.utils.MDUtil;
import com.afollestad.materialdialogs.utils.ViewsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, m150671d2 = {"Lcom/afollestad/materialdialogs/internal/button/DialogActionButton;", "Landroidx/appcompat/widget/AppCompatButton;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "baseContext", "appContext", "", "stacked", "", "a", "(Landroid/content/Context;Landroid/content/Context;Z)V", "enabled", "setEnabled", "(Z)V", "", "f", "I", "enabledColor", "g", "disabledColor", "h", "Ljava/lang/Integer;", "enabledColorOverride", "i", "Companion", "core"}, m150672k = 1, m150673mv = {1, 4, 0})
public final class DialogActionButton extends AppCompatButton {

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private int enabledColor;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private int disabledColor;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private Integer enabledColorOverride;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DialogActionButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.m151745k(context, "context");
        setClickable(true);
        setFocusable(true);
    }

    /* JADX INFO: renamed from: a */
    public final void m43454a(Context baseContext, final Context appContext, boolean stacked) {
        int iM43536l;
        Intrinsics.m151745k(baseContext, "baseContext");
        Intrinsics.m151745k(appContext, "appContext");
        MDUtil mDUtil = MDUtil.f50860a;
        setSupportAllCaps(mDUtil.m43553r(appContext, R.attr.f50552f, 1) == 1);
        boolean zM43426b = ThemeKt.m43426b(appContext);
        this.enabledColor = MDUtil.m43536l(mDUtil, appContext, null, Integer.valueOf(R.attr.f50554h), new Function0<Integer>() { // from class: com.afollestad.materialdialogs.internal.button.DialogActionButton$update$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: b */
            public final int m43455b() {
                return MDUtil.m43536l(MDUtil.f50860a, appContext, null, Integer.valueOf(R.attr.f50550d), null, 10, null);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                return Integer.valueOf(m43455b());
            }
        }, 2, null);
        this.disabledColor = MDUtil.m43536l(mDUtil, baseContext, Integer.valueOf(zM43426b ? R.color.f50568b : R.color.f50567a), null, null, 12, null);
        Integer num = this.enabledColorOverride;
        setTextColor(num != null ? num.intValue() : this.enabledColor);
        Drawable drawableM43537p = MDUtil.m43537p(mDUtil, baseContext, null, Integer.valueOf(R.attr.f50553g), null, 10, null);
        if ((drawableM43537p instanceof RippleDrawable) && (iM43536l = MDUtil.m43536l(mDUtil, baseContext, null, Integer.valueOf(R.attr.f50566t), new Function0<Integer>() { // from class: com.afollestad.materialdialogs.internal.button.DialogActionButton$update$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: b */
            public final int m43456b() {
                return ColorsKt.m43519a(MDUtil.m43536l(MDUtil.f50860a, appContext, null, Integer.valueOf(R.attr.f50550d), null, 10, null), 0.12f);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                return Integer.valueOf(m43456b());
            }
        }, 2, null)) != 0) {
            ((RippleDrawable) drawableM43537p).setColor(ColorStateList.valueOf(iM43536l));
        }
        setBackground(drawableM43537p);
        if (stacked) {
            ViewsKt.m43564f(this);
        } else {
            setGravity(17);
        }
        setEnabled(isEnabled());
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean enabled) {
        int iIntValue;
        super.setEnabled(enabled);
        if (enabled) {
            Integer num = this.enabledColorOverride;
            iIntValue = num != null ? num.intValue() : this.enabledColor;
        } else {
            iIntValue = this.disabledColor;
        }
        setTextColor(iIntValue);
    }
}
