package ru.yoomoney.sdk.gui.widget;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.StateSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.app.NotificationCompat;
import androidx.core.widget.TextViewCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;
import ru.yoomoney.sdk.gui.utils.extensions.DrawableExtensions;
import ru.yoomoney.sdk.gui.utils.extensions.GuiContextExtensions;
import ru.yoomoney.sdk.gui.widget.text.TextTitle3View;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\fJ\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\fJ\u000f\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\fJ\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020 2\u0006\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b%\u0010&J\u001f\u0010)\u001a\u00020 2\u0006\u0010'\u001a\u00020\u00062\u0006\u0010$\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\nH\u0014¢\u0006\u0004\b+\u0010\fJ\u0017\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020 H\u0016¢\u0006\u0004\b-\u0010.R*\u00104\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u0010\u0017R?\u0010>\u001a\u001f\u0012\u0013\u0012\u001106¢\u0006\f\b7\u0012\b\b8\u0012\u0004\b\b(/\u0012\u0004\u0012\u00020\n\u0018\u0001058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u0018\u0010B\u001a\u00060?j\u0002`@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010AR\u0014\u0010F\u001a\u00020C8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010ER$\u0010/\u001a\u0002062\u0006\u0010G\u001a\u0002068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010K¨\u0006L"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widget/ConfirmCodeInputView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "f", "()V", "", "char", "g", "(C)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "e", "h", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "length", "a", "(I)V", "Landroid/graphics/drawable/StateListDrawable;", "c", "()Landroid/graphics/drawable/StateListDrawable;", "Landroid/view/inputmethod/EditorInfo;", "outAttrs", "Landroid/view/inputmethod/InputConnection;", "onCreateInputConnection", "(Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection;", "", "onCheckIsTextEditor", "()Z", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "keyCode", "Landroid/view/KeyEvent;", "onKeyUp", "(ILandroid/view/KeyEvent;)Z", "onDetachedFromWindow", "enabled", "setEnabled", "(Z)V", "value", "I", "getMaxLength", "()I", "setMaxLength", "maxLength", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "Lkotlin/jvm/functions/Function1;", "getOnValueChangedListener", "()Lkotlin/jvm/functions/Function1;", "setOnValueChangedListener", "(Lkotlin/jvm/functions/Function1;)V", "onValueChangedListener", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "Ljava/lang/StringBuilder;", "stringBuilder", "Landroid/view/inputmethod/InputMethodManager;", "getInputMethodManager", "()Landroid/view/inputmethod/InputMethodManager;", "inputMethodManager", "code", "getValue", "()Ljava/lang/String;", "setValue", "(Ljava/lang/String;)V", "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class ConfirmCodeInputView extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private int maxLength;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Function1 onValueChangedListener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final StringBuilder stringBuilder;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ConfirmCodeInputView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfirmCodeInputView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Intrinsics.m151744j(context, "context");
        this.maxLength = 6;
        this.stringBuilder = new StringBuilder(6);
        setOrientation(0);
        setFocusableInTouchMode(true);
        setGravity(1);
        setBackground(m166308c());
        m166306a(6);
        m166313h();
    }

    public /* synthetic */ ConfirmCodeInputView(Context context, AttributeSet attributeSet, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i4 & 2) != 0 ? null : attributeSet, (i4 & 4) != 0 ? 0 : i3);
    }

    /* JADX INFO: renamed from: a */
    private final void m166306a(int length) {
        Drawable drawableM166259a;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(getResources().getDimensionPixelSize(R.dimen.f189832k), getResources().getDimensionPixelSize(R.dimen.f189833l));
        layoutParams.setMarginStart(getResources().getDimensionPixelSize(R.dimen.f189838q));
        layoutParams.setMarginEnd(getResources().getDimensionPixelSize(R.dimen.f189838q));
        removeAllViews();
        int i3 = 1;
        if (1 > length) {
            return;
        }
        while (true) {
            Context context = getContext();
            Intrinsics.m151743i(context, "context");
            TextTitle3View textTitle3View = new TextTitle3View(context, null, 0, 6, null);
            textTitle3View.setGravity(17);
            Drawable drawableM875b = AppCompatResources.m875b(textTitle3View.getContext(), R.drawable.f189844c);
            LinearLayout.LayoutParams layoutParams2 = null;
            if (drawableM875b != null) {
                Context context2 = textTitle3View.getContext();
                Intrinsics.m151743i(context2, "context");
                drawableM166259a = DrawableExtensions.m166259a(drawableM875b, GuiContextExtensions.m166265e(context2, R.attr.f189787e));
            } else {
                drawableM166259a = null;
            }
            textTitle3View.setBackground(drawableM166259a);
            TextViewCompat.m28767o(textTitle3View, R.style.f189963g);
            if (length == 6 && i3 == 3) {
                layoutParams2 = new LinearLayout.LayoutParams(getResources().getDimensionPixelSize(R.dimen.f189832k), getResources().getDimensionPixelSize(R.dimen.f189833l));
                layoutParams2.setMarginStart(getResources().getDimensionPixelSize(R.dimen.f189838q));
                layoutParams2.setMarginEnd(getResources().getDimensionPixelSize(R.dimen.f189835n));
            }
            if (layoutParams2 == null) {
                layoutParams2 = layoutParams;
            }
            addView(textTitle3View, layoutParams2);
            if (i3 == length) {
                return;
            } else {
                i3++;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m166307b() {
        int childCount = getChildCount();
        int i3 = 0;
        while (i3 < childCount) {
            View childAt = getChildAt(i3);
            Intrinsics.m151742h(childAt, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView) childAt).setText(i3 < this.stringBuilder.length() ? String.valueOf(this.stringBuilder.charAt(i3)) : "");
            i3++;
        }
    }

    /* JADX INFO: renamed from: c */
    private final StateListDrawable m166308c() {
        StateListDrawable stateListDrawable = new StateListDrawable();
        ColorDrawable colorDrawable = new ColorDrawable(0);
        stateListDrawable.addState(new int[]{-16842919}, colorDrawable);
        stateListDrawable.addState(new int[]{-16842908}, colorDrawable);
        stateListDrawable.addState(StateSet.WILD_CARD, colorDrawable);
        return stateListDrawable;
    }

    /* JADX INFO: renamed from: d */
    private final void m166309d() {
        getInputMethodManager().hideSoftInputFromWindow(getWindowToken(), 0);
    }

    /* JADX INFO: renamed from: e */
    private final void m166310e() {
        Function1 function1 = this.onValueChangedListener;
        if (function1 != null) {
            String string = this.stringBuilder.toString();
            Intrinsics.m151743i(string, "stringBuilder.toString()");
            function1.invoke(string);
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m166311f() {
        if (this.stringBuilder.length() > 0) {
            StringBuilder sb = this.stringBuilder;
            sb.setLength(sb.length() - 1);
            m166307b();
            m166310e();
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m166312g(char c3) {
        if (this.stringBuilder.length() < 6) {
            this.stringBuilder.append(c3);
            m166307b();
            m166310e();
        }
    }

    private final InputMethodManager getInputMethodManager() {
        Object systemService = getContext().getSystemService("input_method");
        Intrinsics.m151742h(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        return (InputMethodManager) systemService;
    }

    /* JADX INFO: renamed from: h */
    private final void m166313h() {
        if (requestFocus() && requestFocusFromTouch()) {
            getInputMethodManager().showSoftInput(this, 1);
        }
    }

    public final int getMaxLength() {
        return this.maxLength;
    }

    @Nullable
    public final Function1<String, Unit> getOnValueChangedListener() {
        return this.onValueChangedListener;
    }

    @NotNull
    public final String getValue() {
        String string = this.stringBuilder.toString();
        Intrinsics.m151743i(string, "stringBuilder.toString()");
        return string;
    }

    @Override // android.view.View
    public boolean onCheckIsTextEditor() {
        return true;
    }

    @Override // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo outAttrs) {
        Intrinsics.m151744j(outAttrs, "outAttrs");
        outAttrs.inputType = 2;
        outAttrs.imeOptions = 33554432;
        return new BaseInputConnection(this, false);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        m166309d();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int keyCode, KeyEvent event) {
        Intrinsics.m151744j(event, "event");
        if (keyCode == 67) {
            m166311f();
            return true;
        }
        if (keyCode == 66) {
            m166309d();
            return true;
        }
        char unicodeChar = (char) event.getUnicodeChar();
        if (!Character.isDigit(unicodeChar)) {
            return super.onKeyDown(keyCode, event);
        }
        m166312g(unicodeChar);
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.m151744j(event, "event");
        super.onTouchEvent(event);
        int action = event.getAction();
        if (action == 0) {
            return true;
        }
        if (action != 1) {
            return false;
        }
        m166313h();
        return true;
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        if (enabled) {
            m166313h();
        } else {
            m166309d();
        }
    }

    public final void setMaxLength(int i3) {
        this.maxLength = i3;
        StringsKt.m157945i(this.stringBuilder);
        m166306a(i3);
    }

    public final void setOnValueChangedListener(@Nullable Function1<? super String, Unit> function1) {
        this.onValueChangedListener = function1;
    }

    public final void setValue(@NotNull String code) {
        Intrinsics.m151744j(code, "code");
        StringsKt.m157945i(this.stringBuilder);
        this.stringBuilder.append(code);
        m166307b();
        m166310e();
    }
}
