package ru.yoomoney.sdk.gui.widgetV2.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.view.result.ActivityResultCaller;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.mbridge.msdk.MBridgeConstans;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.gui.gui.R;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002JT\u0010\u0006\u001a\u00020\u00072%\b\u0002\u0010\b\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00070\t2%\b\u0002\u0010\u000e\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00070\tJ\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u001a\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H&J$\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0007H\u0016J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u001a\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/dialog/YmBaseBottomSheetDialogFragment;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "()V", "visibleListener", "", "Lru/yoomoney/sdk/gui/widgetV2/dialog/DialogVisibleListener;", "attachListener", "", "onShow", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "tag", "onDismiss", "onAttach", "context", "Landroid/content/Context;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDetach", "dialog", "Landroid/content/DialogInterface;", "onViewCreated", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public abstract class YmBaseBottomSheetDialogFragment extends BottomSheetDialogFragment {

    @NotNull
    private List<DialogVisibleListener> visibleListener = new ArrayList();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public static final void m166558W(YmBaseBottomSheetDialogFragment this$0, DialogInterface dialogInterface) {
        View viewFindViewById;
        Intrinsics.m151744j(this$0, "this$0");
        Dialog dialog = this$0.getDialog();
        if (dialog == null || (viewFindViewById = dialog.findViewById(R.id.f189925x)) == null) {
            return;
        }
        viewFindViewById.setBackground(null);
        Iterator<T> it = this$0.visibleListener.iterator();
        while (it.hasNext()) {
            ((DialogVisibleListener) it.next()).onShow(this$0.getTag());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void attachListener$default(YmBaseBottomSheetDialogFragment ymBaseBottomSheetDialogFragment, Function1 function1, Function1 function2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: attachListener");
        }
        if ((i3 & 1) != 0) {
            function1 = new Function1<String, Unit>() { // from class: ru.yoomoney.sdk.gui.widgetV2.dialog.YmBaseBottomSheetDialogFragment.attachListener.1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((String) obj2);
                    return Unit.f175455a;
                }

                public final void invoke(String str) {
                }
            };
        }
        if ((i3 & 2) != 0) {
            function2 = new Function1<String, Unit>() { // from class: ru.yoomoney.sdk.gui.widgetV2.dialog.YmBaseBottomSheetDialogFragment.attachListener.2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((String) obj2);
                    return Unit.f175455a;
                }

                public final void invoke(String str) {
                }
            };
        }
        ymBaseBottomSheetDialogFragment.attachListener(function1, function2);
    }

    public final void attachListener(@NotNull final Function1<? super String, Unit> onShow, @NotNull final Function1<? super String, Unit> onDismiss) {
        Intrinsics.m151744j(onShow, "onShow");
        Intrinsics.m151744j(onDismiss, "onDismiss");
        this.visibleListener.add(new DialogVisibleListener() { // from class: ru.yoomoney.sdk.gui.widgetV2.dialog.YmBaseBottomSheetDialogFragment$attachListener$listener$1
            @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.DialogVisibleListener
            public void onDismiss(String tag) {
                onDismiss.invoke(tag);
            }

            @Override // ru.yoomoney.sdk.gui.widgetV2.dialog.DialogVisibleListener
            public void onShow(String tag) {
                onShow.invoke(tag);
            }
        });
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        super.onAttach(context);
        if (context instanceof DialogVisibleListener) {
            this.visibleListener.add(context);
        } else if (getParentFragment() instanceof DialogVisibleListener) {
            List<DialogVisibleListener> list = this.visibleListener;
            ActivityResultCaller parentFragment = getParentFragment();
            Intrinsics.m151742h(parentFragment, "null cannot be cast to non-null type ru.yoomoney.sdk.gui.widgetV2.dialog.DialogVisibleListener");
            list.add((DialogVisibleListener) parentFragment);
        }
    }

    public abstract View onCreateView(LayoutInflater inflater, ViewGroup container);

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.m151744j(inflater, "inflater");
        View root = inflater.inflate(R.layout.f189938k, container, false);
        ((ViewGroup) root.findViewById(R.id.f189897g)).addView(onCreateView(inflater, container));
        Intrinsics.m151743i(root, "root");
        return root;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.visibleListener.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(@NotNull DialogInterface dialog) {
        Intrinsics.m151744j(dialog, "dialog");
        super.onDismiss(dialog);
        Iterator<T> it = this.visibleListener.iterator();
        while (it.hasNext()) {
            ((DialogVisibleListener) it.next()).onDismiss(getTag());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: ru.yoomoney.sdk.gui.widgetV2.dialog.a
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    YmBaseBottomSheetDialogFragment.m166558W(this.f190694a, dialogInterface);
                }
            });
        }
    }
}
