package com.afollestad.materialdialogs.input;

import android.content.res.Resources;
import android.graphics.Typeface;
import android.view.View;
import android.widget.EditText;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.WhichButton;
import com.afollestad.materialdialogs.actions.DialogActionExtKt;
import com.afollestad.materialdialogs.callbacks.DialogCallbackExtKt;
import com.afollestad.materialdialogs.customview.DialogCustomViewExtKt;
import com.afollestad.materialdialogs.utils.MDUtil;
import com.google.android.material.textfield.TextInputLayout;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u008f\u0001\u0010\u0018\u001a\u00020\u0000*\u00020\u00002\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000f\u001a\u00020\n2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112 \b\u0002\u0010\u0017\u001a\u001a\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014j\u0002`\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a/\u0010\u001a\u001a\u00020\u0015*\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a/\u0010\u001c\u001a\u00020\u0015*\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001d*2\u0010\u001e\"\u0016\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\u0016\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014¨\u0006\u001f"}, m150671d2 = {"Lcom/afollestad/materialdialogs/MaterialDialog;", "Lcom/google/android/material/textfield/TextInputLayout;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/afollestad/materialdialogs/MaterialDialog;)Lcom/google/android/material/textfield/TextInputLayout;", "e", "Landroid/widget/EditText;", "a", "(Lcom/afollestad/materialdialogs/MaterialDialog;)Landroid/widget/EditText;", "", "hint", "", "hintRes", "", "prefill", "prefillRes", "inputType", "maxLength", "", "waitForPositiveButton", "allowEmpty", "Lkotlin/Function2;", "", "Lcom/afollestad/materialdialogs/input/InputCallback;", "callback", "c", "(Lcom/afollestad/materialdialogs/MaterialDialog;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/CharSequence;Ljava/lang/Integer;ILjava/lang/Integer;ZZLkotlin/jvm/functions/Function2;)Lcom/afollestad/materialdialogs/MaterialDialog;", "f", "(Lcom/afollestad/materialdialogs/MaterialDialog;Ljava/lang/CharSequence;Ljava/lang/Integer;Z)V", "g", "(Lcom/afollestad/materialdialogs/MaterialDialog;Ljava/lang/String;Ljava/lang/Integer;I)V", "InputCallback", "input"}, m150672k = 2, m150673mv = {1, 4, 0})
public final class DialogInputExtKt {
    /* JADX INFO: renamed from: a */
    public static final EditText m43441a(MaterialDialog getInputField) {
        Intrinsics.m151745k(getInputField, "$this$getInputField");
        EditText editText = m43442b(getInputField).getEditText();
        if (editText != null) {
            return editText;
        }
        throw new IllegalStateException("You have not setup this dialog as an input dialog.");
    }

    /* JADX INFO: renamed from: b */
    public static final TextInputLayout m43442b(MaterialDialog getInputLayout) {
        Intrinsics.m151745k(getInputLayout, "$this$getInputLayout");
        Object obj = getInputLayout.getConfig().get("[custom_view_input_layout]");
        if (!(obj instanceof TextInputLayout)) {
            obj = null;
        }
        TextInputLayout textInputLayout = (TextInputLayout) obj;
        if (textInputLayout != null) {
            return textInputLayout;
        }
        TextInputLayout textInputLayoutM43445e = m43445e(getInputLayout);
        getInputLayout.getConfig().put("[custom_view_input_layout]", textInputLayoutM43445e);
        return textInputLayoutM43445e;
    }

    /* JADX INFO: renamed from: c */
    public static final MaterialDialog m43443c(final MaterialDialog input, String str, Integer num, CharSequence charSequence, Integer num2, int i3, final Integer num3, final boolean z2, final boolean z3, final Function2 function2) {
        Intrinsics.m151745k(input, "$this$input");
        DialogCustomViewExtKt.m43438b(input, Integer.valueOf(R.layout.f50677a), null, false, false, false, false, 62, null);
        DialogCallbackExtKt.m43434b(input, new Function1<MaterialDialog, Unit>() { // from class: com.afollestad.materialdialogs.input.DialogInputExtKt$input$1
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m43448b(MaterialDialog it) {
                Intrinsics.m151745k(it, "it");
                InputUtilExtKt.m43453b(input);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m43448b((MaterialDialog) obj);
                return Unit.f175455a;
            }
        });
        if (!DialogActionExtKt.m43431c(input)) {
            MaterialDialog.m43403v(input, Integer.valueOf(android.R.string.ok), null, null, 6, null);
        }
        if (function2 != null && z2) {
            MaterialDialog.m43403v(input, null, null, new Function1<MaterialDialog, Unit>() { // from class: com.afollestad.materialdialogs.input.DialogInputExtKt$input$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m43449b(MaterialDialog it) {
                    Intrinsics.m151745k(it, "it");
                    Function2 function3 = function2;
                    MaterialDialog materialDialog = input;
                    Object text = DialogInputExtKt.m43441a(materialDialog).getText();
                    if (text == null) {
                        text = "";
                    }
                    function3.invoke(materialDialog, text);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m43449b((MaterialDialog) obj);
                    return Unit.f175455a;
                }
            }, 3, null);
        }
        m43446f(input, charSequence, num2, z3);
        m43447g(input, str, num, i3);
        if (num3 != null) {
            TextInputLayout textInputLayoutM43442b = m43442b(input);
            textInputLayoutM43442b.setCounterEnabled(true);
            textInputLayoutM43442b.setCounterMaxLength(num3.intValue());
            InputUtilExtKt.m43452a(input, z3);
        }
        MDUtil.f50860a.m43556v(m43441a(input), new Function1<CharSequence, Unit>() { // from class: com.afollestad.materialdialogs.input.DialogInputExtKt$input$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m43450b(CharSequence it) {
                Function2 function3;
                Intrinsics.m151745k(it, "it");
                if (!z3) {
                    DialogActionExtKt.m43432d(input, WhichButton.POSITIVE, it.length() > 0);
                }
                if (num3 != null) {
                    InputUtilExtKt.m43452a(input, z3);
                }
                if (z2 || (function3 = function2) == null) {
                    return;
                }
                function3.invoke(input, it);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m43450b((CharSequence) obj);
                return Unit.f175455a;
            }
        });
        return input;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ MaterialDialog m43444d(MaterialDialog materialDialog, String str, Integer num, CharSequence charSequence, Integer num2, int i3, Integer num3, boolean z2, boolean z3, Function2 function2, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = null;
        }
        if ((i4 & 2) != 0) {
            num = null;
        }
        if ((i4 & 4) != 0) {
            charSequence = null;
        }
        if ((i4 & 8) != 0) {
            num2 = null;
        }
        if ((i4 & 16) != 0) {
            i3 = 1;
        }
        if ((i4 & 32) != 0) {
            num3 = null;
        }
        if ((i4 & 64) != 0) {
            z2 = true;
        }
        if ((i4 & 128) != 0) {
            z3 = false;
        }
        if ((i4 & 256) != 0) {
            function2 = null;
        }
        return m43443c(materialDialog, str, num, charSequence, num2, i3, num3, z2, z3, function2);
    }

    /* JADX INFO: renamed from: e */
    private static final TextInputLayout m43445e(MaterialDialog materialDialog) {
        View viewFindViewById = DialogCustomViewExtKt.m43439c(materialDialog).findViewById(R.id.f50676a);
        if (!(viewFindViewById instanceof TextInputLayout)) {
            viewFindViewById = null;
        }
        TextInputLayout textInputLayout = (TextInputLayout) viewFindViewById;
        if (textInputLayout != null) {
            return textInputLayout;
        }
        throw new IllegalStateException("You have not setup this dialog as an input dialog.");
    }

    /* JADX INFO: renamed from: f */
    private static final void m43446f(MaterialDialog materialDialog, final CharSequence charSequence, Integer num, boolean z2) {
        Resources resources = materialDialog.getWindowContext().getResources();
        final EditText editTextM43441a = m43441a(materialDialog);
        if (charSequence == null) {
            charSequence = num != null ? resources.getString(num.intValue()) : "";
            Intrinsics.m151740f(charSequence, "if (prefillRes != null) …tring(prefillRes) else \"\"");
        }
        if (charSequence.length() > 0) {
            editTextM43441a.setText(charSequence);
            DialogCallbackExtKt.m43435c(materialDialog, new Function1<MaterialDialog, Unit>() { // from class: com.afollestad.materialdialogs.input.DialogInputExtKt$prefillInput$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: b */
                public final void m43451b(MaterialDialog it) {
                    Intrinsics.m151745k(it, "it");
                    editTextM43441a.setSelection(charSequence.length());
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m43451b((MaterialDialog) obj);
                    return Unit.f175455a;
                }
            });
        }
        DialogActionExtKt.m43432d(materialDialog, WhichButton.POSITIVE, z2 || charSequence.length() > 0);
    }

    /* JADX INFO: renamed from: g */
    private static final void m43447g(MaterialDialog materialDialog, String str, Integer num, int i3) {
        Resources resources = materialDialog.getWindowContext().getResources();
        EditText editTextM43441a = m43441a(materialDialog);
        TextInputLayout textInputLayoutM43442b = m43442b(materialDialog);
        if (str == null) {
            str = num != null ? resources.getString(num.intValue()) : null;
        }
        textInputLayoutM43442b.setHint(str);
        editTextM43441a.setInputType(i3);
        MDUtil.f50860a.m43547i(editTextM43441a, materialDialog.getWindowContext(), Integer.valueOf(R.attr.f50674a), Integer.valueOf(R.attr.f50675b));
        Typeface bodyFont = materialDialog.getBodyFont();
        if (bodyFont != null) {
            editTextM43441a.setTypeface(bodyFont);
        }
    }
}
