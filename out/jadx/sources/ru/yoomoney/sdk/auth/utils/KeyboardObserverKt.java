package ru.yoomoney.sdk.auth.utils;

import android.graphics.Rect;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleEventObserver;
import androidx.p504lifecycle.LifecycleOwner;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.yoomoney.sdk.gui.utils.extensions.ViewExtensions;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062!\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00030\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, m150671d2 = {"heightPercent", "", "addKeyboardListener", "", "Landroid/view/ViewGroup;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "keyboardIsOpened", "auth_release"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class KeyboardObserverKt {
    private static final double heightPercent = 0.2d;

    public static final void addKeyboardListener(@NotNull final ViewGroup viewGroup, @NotNull final LifecycleOwner lifecycleOwner, @NotNull final Function1<? super Boolean, Unit> listener) {
        Intrinsics.m151744j(viewGroup, "<this>");
        Intrinsics.m151744j(lifecycleOwner, "lifecycleOwner");
        Intrinsics.m151744j(listener, "listener");
        final ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: ru.yoomoney.sdk.auth.utils.b
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                KeyboardObserverKt.m168831addKeyboardListener$lambda0(viewGroup, lifecycleOwner, listener);
            }
        };
        viewGroup.getViewTreeObserver().addOnGlobalLayoutListener(onGlobalLayoutListener);
        lifecycleOwner.getLifecycle().mo31327a(new LifecycleEventObserver() { // from class: ru.yoomoney.sdk.auth.utils.KeyboardObserverKt.addKeyboardListener.1
            @Override // androidx.p504lifecycle.LifecycleEventObserver
            public void onStateChanged(@NotNull LifecycleOwner source, @NotNull Lifecycle.Event event) {
                Intrinsics.m151744j(source, "source");
                Intrinsics.m151744j(event, "event");
                if (event == Lifecycle.Event.ON_DESTROY) {
                    ViewExtensions.m166277g(viewGroup, onGlobalLayoutListener);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: addKeyboardListener$lambda-0, reason: not valid java name */
    public static final void m168831addKeyboardListener$lambda0(ViewGroup this_addKeyboardListener, LifecycleOwner lifecycleOwner, Function1 listener) {
        Intrinsics.m151744j(this_addKeyboardListener, "$this_addKeyboardListener");
        Intrinsics.m151744j(lifecycleOwner, "$lifecycleOwner");
        Intrinsics.m151744j(listener, "$listener");
        Rect rect = new Rect();
        this_addKeyboardListener.getWindowVisibleDisplayFrame(rect);
        int height = this_addKeyboardListener.getRootView().getHeight();
        int i3 = height - rect.bottom;
        if (lifecycleOwner.getLifecycle().getState().m31339b(Lifecycle.State.STARTED)) {
            listener.invoke(Boolean.valueOf(((double) i3) > ((double) height) * heightPercent));
        }
    }
}
