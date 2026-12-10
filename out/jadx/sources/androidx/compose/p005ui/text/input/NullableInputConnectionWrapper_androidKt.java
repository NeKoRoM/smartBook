package androidx.compose.p005ui.text.input;

import android.os.Build;
import android.view.inputmethod.InputConnection;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a+\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"Landroid/view/inputmethod/InputConnection;", "delegate", "Lkotlin/Function1;", "Landroidx/compose/ui/text/input/NullableInputConnectionWrapper;", "", "onConnectionClosed", "a", "(Landroid/view/inputmethod/InputConnection;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/text/input/NullableInputConnectionWrapper;", "ui_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class NullableInputConnectionWrapper_androidKt {
    /* JADX INFO: renamed from: a */
    public static final NullableInputConnectionWrapper m23092a(InputConnection inputConnection, Function1 function1) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 34) {
            return new NullableInputConnectionWrapperApi34(inputConnection, function1);
        }
        if (i3 >= 25) {
            return new NullableInputConnectionWrapperApi25(inputConnection, function1);
        }
        return i3 >= 24 ? new NullableInputConnectionWrapperApi24(inputConnection, function1) : new NullableInputConnectionWrapperApi21(inputConnection, function1);
    }
}
