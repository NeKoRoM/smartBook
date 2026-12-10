package ru.yoomoney.sdk.auth.utils;

import android.os.Build;
import android.widget.EditText;
import com.applovin.sdk.AppLovinEventParameters;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0002\u001a\f\u0010\u0006\u001a\u00020\u0001*\u00020\u0007H\u0000\u001a\f\u0010\b\u001a\u00020\u0001*\u00020\u0007H\u0000¨\u0006\t"}, m150671d2 = {"runOnSdkVersion", "", "version", "", "block", "Lkotlin/Function0;", "applyPasswordAutofillHint", "Landroid/widget/EditText;", "applyUserNameAutofillHint", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class EditTextExtensionsKt {

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.utils.EditTextExtensionsKt$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class C26864a extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ EditText f189591a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26864a(EditText editText) {
            super(0);
            this.f189591a = editText;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            this.f189591a.setAutofillHints(new String[]{"password"});
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: ru.yoomoney.sdk.auth.utils.EditTextExtensionsKt$b */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class C26865b extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ EditText f189592a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C26865b(EditText editText) {
            super(0);
            this.f189592a = editText;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            this.f189592a.setAutofillHints(new String[]{AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER});
            return Unit.f175455a;
        }
    }

    public static final void applyPasswordAutofillHint(@NotNull EditText editText) {
        Intrinsics.m151744j(editText, "<this>");
        runOnSdkVersion(26, new C26864a(editText));
    }

    public static final void applyUserNameAutofillHint(@NotNull EditText editText) {
        Intrinsics.m151744j(editText, "<this>");
        runOnSdkVersion(26, new C26865b(editText));
    }

    private static final void runOnSdkVersion(int i3, Function0<Unit> function0) {
        if (Build.VERSION.SDK_INT >= i3) {
            function0.invoke();
        }
    }
}
