package com.kursx.smartbook.parallator;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.json.C14170v8;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.parallator.databinding.DialogAddingBinding;
import com.kursx.smartbook.shared.Util;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001+B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J!\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u001c\u001a\u0004\b'\u0010(¨\u0006,"}, m150671d2 = {"Lcom/kursx/smartbook/parallator/CreateChapterDialog;", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "<init>", "()V", "Lcom/kursx/smartbook/parallator/ChapterItem;", "chapterItem", "", "g0", "(Lcom/kursx/smartbook/parallator/ChapterItem;)V", "m0", "Landroid/view/View;", "v", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Lcom/kursx/smartbook/parallator/databinding/DialogAddingBinding;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "d0", "()Lcom/kursx/smartbook/parallator/databinding/DialogAddingBinding;", "binding", "", "c", "Lkotlin/Lazy;", "h0", "()Z", "isSource", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "e0", "()I", C14170v8.h.f104147L, "Lcom/kursx/smartbook/parallator/ParallatorViewModel;", "f", "f0", "()Lcom/kursx/smartbook/parallator/ParallatorViewModel;", "viewModel", "g", "Companion", "parallator_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class CreateChapterDialog extends BottomSheetDialogFragment {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Lazy isSource;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy position;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX INFO: renamed from: h */
    static final /* synthetic */ KProperty[] f112280h = {Reflection.m151775j(new PropertyReference1Impl(CreateChapterDialog.class, "binding", "getBinding()Lcom/kursx/smartbook/parallator/databinding/DialogAddingBinding;", 0))};

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Lcom/kursx/smartbook/parallator/CreateChapterDialog$Companion;", "", "<init>", "()V", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "", C14170v8.h.f104147L, "", "isSource", "", "a", "(Lcom/kursx/smartbook/shared/routing/Router;IZ)V", "", "POSITION", "Ljava/lang/String;", "SOURCE", "parallator_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m104753a(Router router, int position, boolean isSource) {
            Intrinsics.m151744j(router, "router");
            Bundle bundle = new Bundle();
            bundle.putInt("POSITION", position);
            bundle.putBoolean("SOURCE", isSource);
            router.mo104102g(Router.BottomSheet.CreateChapter.f118294a, BundleKt.m27422b(TuplesKt.m150704a("POSITION", Integer.valueOf(position)), TuplesKt.m150704a("SOURCE", Boolean.valueOf(isSource))));
        }
    }

    public CreateChapterDialog() {
        super(R.layout.f112417b);
        this.binding = FragmentViewBindings.m42712e(this, new Function1<CreateChapterDialog, DialogAddingBinding>() { // from class: com.kursx.smartbook.parallator.CreateChapterDialog$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return DialogAddingBinding.m104851a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
        this.isSource = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.parallator.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(CreateChapterDialog.m104747i0(this.f112465b));
            }
        });
        this.position = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.parallator.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(CreateChapterDialog.m104750l0(this.f112466b));
            }
        });
        this.viewModel = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.parallator.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CreateChapterDialog.m104752n0(this.f112467b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public final DialogAddingBinding m104742d0() {
        return (DialogAddingBinding) this.binding.getValue(this, f112280h[0]);
    }

    /* JADX INFO: renamed from: e0 */
    private final int m104743e0() {
        return ((Number) this.position.getValue()).intValue();
    }

    /* JADX INFO: renamed from: f0 */
    private final ParallatorViewModel m104744f0() {
        return (ParallatorViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: renamed from: g0 */
    private final void m104745g0(final ChapterItem chapterItem) {
        EditText text = m104742d0().f112452d;
        Intrinsics.m151743i(text, "text");
        text.addTextChangedListener(new TextWatcher() { // from class: com.kursx.smartbook.parallator.CreateChapterDialog$initItems$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s2) {
                TextView paste = this.f112285b.m104742d0().f112450b;
                Intrinsics.m151743i(paste, "paste");
                paste.setVisibility(s2 == null || s2.length() == 0 ? 0 : 8);
                if (this.f112285b.m104746h0()) {
                    chapterItem.m104710o(String.valueOf(s2));
                } else {
                    chapterItem.m104712r(String.valueOf(s2));
                }
                this.f112285b.m104751m0();
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text2, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text2, int start, int before, int count) {
            }
        });
        String source = m104746h0() ? chapterItem.getSource() : chapterItem.getTranslation();
        if (source != null) {
            m104742d0().f112452d.setText(source);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public final boolean m104746h0() {
        return ((Boolean) this.isSource.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public static final boolean m104747i0(CreateChapterDialog createChapterDialog) {
        return createChapterDialog.requireArguments().getBoolean("SOURCE");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public static final void m104748j0(ClipboardManager clipboardManager, CreateChapterDialog createChapterDialog, View view) {
        ClipData.Item itemAt;
        CharSequence text;
        ClipData primaryClip = clipboardManager.getPrimaryClip();
        if (primaryClip == null || (itemAt = primaryClip.getItemAt(0)) == null || (text = itemAt.getText()) == null) {
            return;
        }
        createChapterDialog.m104742d0().f112452d.setText(text);
        createChapterDialog.m104742d0().f112452d.setSelection(text.length());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public static final void m104749k0(CreateChapterDialog createChapterDialog, ChapterItem chapterItem, View view) {
        String translation;
        String source;
        if (createChapterDialog.m104746h0()) {
            if (chapterItem.m104703f() == null && ((source = chapterItem.getSource()) == null || source.length() == 0)) {
                Context contextRequireContext = createChapterDialog.requireContext();
                Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
                ContextExtensionsKt.m101033e(contextRequireContext, com.kursx.smartbook.shared.R.string.f117593O7, 0, 2, null);
                return;
            } else if (chapterItem.getName().length() == 0) {
                chapterItem.m104709l(createChapterDialog.getString(com.kursx.smartbook.shared.R.string.f117630T) + " " + (createChapterDialog.m104743e0() + 1));
            }
        } else if (chapterItem.m104705h() == null && ((translation = chapterItem.getTranslation()) == null || translation.length() == 0)) {
            Context contextRequireContext2 = createChapterDialog.requireContext();
            Intrinsics.m151743i(contextRequireContext2, "requireContext(...)");
            ContextExtensionsKt.m101033e(contextRequireContext2, com.kursx.smartbook.shared.R.string.f117593O7, 0, 2, null);
            return;
        }
        createChapterDialog.dismiss();
        Util util = Util.f118038a;
        EditText text = createChapterDialog.m104742d0().f112452d;
        Intrinsics.m151743i(text, "text");
        util.m108592g(text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public static final int m104750l0(CreateChapterDialog createChapterDialog) {
        return createChapterDialog.requireArguments().getInt("POSITION");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public final void m104751m0() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.m151742h(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.kursx.smartbook.parallator.ParallatorActivity");
        ((ParallatorActivity) fragmentActivityRequireActivity).m104789J0().notifyItemChanged(m104743e0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public static final ParallatorViewModel m104752n0(CreateChapterDialog createChapterDialog) {
        FragmentActivity fragmentActivityRequireActivity = createChapterDialog.requireActivity();
        Intrinsics.m151742h(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.kursx.smartbook.parallator.ParallatorActivity");
        return ((ParallatorActivity) fragmentActivityRequireActivity).m104797R0();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.m151744j(dialog, "dialog");
        super.onDismiss(dialog);
        m104751m0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View v2, Bundle savedInstanceState) {
        Intrinsics.m151744j(v2, "v");
        if (m104743e0() == m104744f0().mo104687q().getItems().size()) {
            dismiss();
            return;
        }
        Object systemService = requireContext().getSystemService("clipboard");
        Intrinsics.m151742h(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        final ClipboardManager clipboardManager = (ClipboardManager) systemService;
        m104742d0().f112450b.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.parallator.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreateChapterDialog.m104748j0(clipboardManager, this, view);
            }
        });
        Object obj = m104744f0().mo104687q().getItems().get(m104743e0());
        Intrinsics.m151743i(obj, "get(...)");
        final ChapterItem chapterItem = (ChapterItem) obj;
        m104742d0().f112451c.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.parallator.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreateChapterDialog.m104749k0(this.f112470b, chapterItem, view);
            }
        });
        m104745g0(chapterItem);
    }
}
