package ru.yoomoney.sdk.auth.p464ui;

import android.content.Context;
import android.text.Editable;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatEditText;
import com.json.C13588if;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.C26106R;
import ru.yoomoney.sdk.gui.widget.TextInputView;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\u001b\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007R7\u0010\b\u001a\u001f\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0015\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Lru/yoomoney/sdk/auth/ui/PasswordInputView;", "Lru/yoomoney/sdk/gui/widget/TextInputView;", "Lru/yoomoney/sdk/auth/ui/UiLIbTextInputView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "displayPasswordListener", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", C13588if.f100689k, "", "getDisplayPasswordListener", "()Lkotlin/jvm/functions/Function1;", "setDisplayPasswordListener", "(Lkotlin/jvm/functions/Function1;)V", "displayPasswordView", "Landroid/widget/ImageView;", "isPasswordVisible", "()Z", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PasswordInputView extends TextInputView {

    @Nullable
    private Function1<? super Boolean, Unit> displayPasswordListener;

    @NotNull
    private final ImageView displayPasswordView;

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.ui.PasswordInputView$a */
    public static final class C26855a extends Lambda implements Function1<AppCompatEditText, Boolean> {
        public C26855a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            AppCompatEditText it = (AppCompatEditText) obj;
            Intrinsics.m151744j(it, "it");
            Editable text = PasswordInputView.this.getEditText().getText();
            return Boolean.valueOf(!(text == null || text.length() == 0));
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public PasswordInputView(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PasswordInputView(@NotNull final Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.m151744j(context, "context");
        final ImageView imageView = new ImageView(context);
        imageView.setImageResource(C26106R.drawable.ic_hide_m);
        imageView.setContentDescription(context.getString(C26106R.string.password_input_content_description_show_data));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: ru.yoomoney.sdk.auth.ui.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PasswordInputView.m168829displayPasswordView$lambda2$lambda1(this.f189571b, imageView, context, view);
            }
        });
        this.displayPasswordView = imageView;
        AppCompatEditText editText = getEditText();
        editText.setInputType(TsExtractor.TS_STREAM_TYPE_AC3);
        editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        addAction(imageView, new C26855a());
    }

    public /* synthetic */ PasswordInputView(Context context, AttributeSet attributeSet, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: displayPasswordView$lambda-2$lambda-1, reason: not valid java name */
    public static final void m168829displayPasswordView$lambda2$lambda1(PasswordInputView this$0, ImageView this_apply, Context context, View view) {
        int i3;
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(this_apply, "$this_apply");
        Intrinsics.m151744j(context, "$context");
        AppCompatEditText editText = this$0.getEditText();
        if (this$0.isPasswordVisible()) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            this_apply.setImageResource(C26106R.drawable.ic_hide_m);
            i3 = C26106R.string.password_input_content_description_show_data;
        } else {
            editText.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            this_apply.setImageResource(C26106R.drawable.ic_show_m);
            i3 = C26106R.string.password_input_content_description_hide_data;
        }
        this_apply.setContentDescription(context.getString(i3));
        editText.setSelection(editText.length());
        Function1<? super Boolean, Unit> function1 = this$0.displayPasswordListener;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(this$0.isPasswordVisible()));
        }
    }

    @Nullable
    public final Function1<Boolean, Unit> getDisplayPasswordListener() {
        return this.displayPasswordListener;
    }

    public final boolean isPasswordVisible() {
        return Intrinsics.m151739e(getEditText().getTransformationMethod(), HideReturnsTransformationMethod.getInstance());
    }

    public final void setDisplayPasswordListener(@Nullable Function1<? super Boolean, Unit> function1) {
        this.displayPasswordListener = function1;
    }
}
