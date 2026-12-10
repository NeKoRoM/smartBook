package com.kursx.smartbook.cards;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.customview.DialogCustomViewExtKt;
import com.json.C14170v8;
import com.kursx.smartbook.cards.databinding.DialogTranslationWithContextBinding;
import com.kursx.smartbook.shared.DialogBuilder;
import com.kursx.smartbook.shared.Util;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lcom/kursx/smartbook/cards/TranslationDialog;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/cards/WordEditingAdapter$TranslationItem;", "item", "", "hint", "Lcom/kursx/smartbook/cards/WordEditingAdapter;", "adapter", "", C14170v8.h.f104147L, "", "editable", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/content/Context;Lcom/kursx/smartbook/cards/WordEditingAdapter$TranslationItem;Ljava/lang/String;Lcom/kursx/smartbook/cards/WordEditingAdapter;IZ)V", "cards_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class TranslationDialog {

    /* JADX INFO: renamed from: a */
    public static final TranslationDialog f106415a = new TranslationDialog();

    private TranslationDialog() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m100592e(DialogTranslationWithContextBinding dialogTranslationWithContextBinding, WordEditingAdapter.TranslationItem translationItem, String str, View view) {
        TextView dialogContextExample = dialogTranslationWithContextBinding.f106591c;
        Intrinsics.m151743i(dialogContextExample, "dialogContextExample");
        ViewExtensionsKt.m108795p(dialogContextExample);
        if (translationItem.getContext().length() == 0) {
            dialogTranslationWithContextBinding.f106590b.setText(str);
            return;
        }
        dialogTranslationWithContextBinding.f106590b.setText(translationItem.getContext() + "\n" + str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final void m100593f(DialogTranslationWithContextBinding dialogTranslationWithContextBinding, WordEditingAdapter.TranslationItem translationItem, WordEditingAdapter wordEditingAdapter, int i3, MaterialDialog materialDialog, View view) {
        EditText dialogTranslation = dialogTranslationWithContextBinding.f106593e;
        Intrinsics.m151743i(dialogTranslation, "dialogTranslation");
        if (ViewExtensionsKt.m108775H(dialogTranslation).length() > 0) {
            EditText dialogTranslation2 = dialogTranslationWithContextBinding.f106593e;
            Intrinsics.m151743i(dialogTranslation2, "dialogTranslation");
            translationItem.m100741f(ViewExtensionsKt.m108775H(dialogTranslation2));
            EditText dialogContext = dialogTranslationWithContextBinding.f106590b;
            Intrinsics.m151743i(dialogContext, "dialogContext");
            translationItem.m100740e(ViewExtensionsKt.m108775H(dialogContext));
            translationItem.m100739d(true);
            wordEditingAdapter.notifyItemChanged(i3);
        }
        materialDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final void m100594g(MaterialDialog materialDialog, View view) {
        materialDialog.dismiss();
    }

    /* JADX INFO: renamed from: d */
    public final void m100595d(Context context, final WordEditingAdapter.TranslationItem item, final String hint, final WordEditingAdapter adapter, final int position, boolean editable) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(item, "item");
        Intrinsics.m151744j(hint, "hint");
        Intrinsics.m151744j(adapter, "adapter");
        final DialogTranslationWithContextBinding dialogTranslationWithContextBindingM100744a = DialogTranslationWithContextBinding.m100744a(View.inflate(context, R.layout.f106413b, null));
        Intrinsics.m151743i(dialogTranslationWithContextBindingM100744a, "bind(...)");
        final MaterialDialog materialDialogM43438b = DialogCustomViewExtKt.m43438b(DialogBuilder.f117290a.m108233d(context), null, dialogTranslationWithContextBindingM100744a.getRoot(), false, false, false, false, 57, null);
        materialDialogM43438b.show();
        SpannableString spannableString = new SpannableString(hint);
        spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 0);
        dialogTranslationWithContextBindingM100744a.f106591c.setText(spannableString);
        dialogTranslationWithContextBindingM100744a.f106593e.setText(item.getText());
        dialogTranslationWithContextBindingM100744a.f106590b.setText(item.getContext());
        if (hint.length() <= 0 || StringsKt.m158003U(item.getContext(), hint, true)) {
            TextView dialogContextExample = dialogTranslationWithContextBindingM100744a.f106591c;
            Intrinsics.m151743i(dialogContextExample, "dialogContextExample");
            ViewExtensionsKt.m108795p(dialogContextExample);
        } else {
            dialogTranslationWithContextBindingM100744a.f106591c.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.cards.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TranslationDialog.m100592e(dialogTranslationWithContextBindingM100744a, item, hint, view);
                }
            });
        }
        if (editable) {
            dialogTranslationWithContextBindingM100744a.f106595g.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.cards.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TranslationDialog.m100593f(dialogTranslationWithContextBindingM100744a, item, adapter, position, materialDialogM43438b, view);
                }
            });
        } else {
            Button dialogTranslationSave = dialogTranslationWithContextBindingM100744a.f106595g;
            Intrinsics.m151743i(dialogTranslationSave, "dialogTranslationSave");
            ViewExtensionsKt.m108795p(dialogTranslationSave);
            if (item.getContext().length() == 0) {
                EditText dialogContext = dialogTranslationWithContextBindingM100744a.f106590b;
                Intrinsics.m151743i(dialogContext, "dialogContext");
                ViewExtensionsKt.m108795p(dialogContext);
                TextView dialogContextLabel = dialogTranslationWithContextBindingM100744a.f106592d;
                Intrinsics.m151743i(dialogContextLabel, "dialogContextLabel");
                ViewExtensionsKt.m108795p(dialogContextLabel);
            }
        }
        dialogTranslationWithContextBindingM100744a.f106594f.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.cards.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TranslationDialog.m100594g(materialDialogM43438b, view);
            }
        });
        if (item.getText().length() == 0) {
            Util util = Util.f118038a;
            EditText dialogTranslation = dialogTranslationWithContextBindingM100744a.f106593e;
            Intrinsics.m151743i(dialogTranslation, "dialogTranslation");
            util.m108597m(dialogTranslation);
        }
    }
}
