package ru.yoomoney.sdk.auth.phone.enter.utils;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.yoomoney.sdk.auth.utils.PhoneUtilsKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0012\b\u0010\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J*\u0010\u000e\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0016J \u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0012H\u0002J \u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0012H\u0002J*\u0010\u001d\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J(\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\r2\u0006\u0010!\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020\u00122\u0006\u0010#\u001a\u00020\u0010H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/utils/PhoneNumberDetectionWatcher;", "Landroid/text/TextWatcher;", "editText", "Landroid/widget/EditText;", TtmlNode.TAG_REGION, "", "(Landroid/widget/EditText;Ljava/lang/String;)V", "isFormatting", "", "previousFormattedString", "afterTextChanged", "", "editable", "Landroid/text/Editable;", "beforeTextChanged", "s", "", "start", "", "count", "after", "changeCursorPositionIfNeed", "strFormatted", "str", "currentPosition", "getCursorPositionAfterFormat", "formattedString", "originalString", "originalPosition", "onTextChanged", "before", "replaceEditTextInput", "ed", "st", "en", "text", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public class PhoneNumberDetectionWatcher implements TextWatcher {

    @NotNull
    private final EditText editText;
    private boolean isFormatting;

    @Nullable
    private String previousFormattedString;

    @NotNull
    private final String region;

    public PhoneNumberDetectionWatcher(@NotNull EditText editText, @NotNull String region) {
        Intrinsics.m151744j(editText, "editText");
        Intrinsics.m151744j(region, "region");
        this.editText = editText;
        this.region = region;
    }

    private final void changeCursorPositionIfNeed(String strFormatted, String str, int currentPosition) {
        int cursorPositionAfterFormat;
        if (!Intrinsics.m151739e(strFormatted, this.previousFormattedString) && (cursorPositionAfterFormat = getCursorPositionAfterFormat(strFormatted, str, currentPosition)) >= 0 && cursorPositionAfterFormat <= this.editText.getText().length()) {
            this.editText.setSelection(cursorPositionAfterFormat);
        }
        this.previousFormattedString = strFormatted;
    }

    private final int getCursorPositionAfterFormat(String formattedString, String originalString, int originalPosition) {
        int i3;
        int i4 = 0;
        if (originalString.length() >= originalPosition) {
            CharSequence charSequenceSubSequence = originalString.subSequence(originalPosition, originalString.length());
            i3 = 0;
            for (int i5 = 0; i5 < charSequenceSubSequence.length(); i5++) {
                if (Character.isDigit(charSequenceSubSequence.charAt(i5))) {
                    i3++;
                }
            }
        } else {
            i3 = 0;
        }
        int length = formattedString.length();
        while (i3 > i4 && length > 0) {
            length--;
            if (Character.isDigit(formattedString.charAt(length))) {
                i4++;
            }
        }
        return length;
    }

    private final void replaceEditTextInput(Editable ed, int st, int en, CharSequence text) {
        this.isFormatting = true;
        ed.replace(st, en, text);
        this.isFormatting = false;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(@Nullable Editable editable) {
        if (this.isFormatting || editable == null) {
            return;
        }
        String string = editable.toString();
        String andMaskNumber = PhoneUtilsKt.formatAndMaskNumber(string, this.region);
        if (Intrinsics.m151739e(string, andMaskNumber)) {
            return;
        }
        int selectionEnd = this.editText.getSelectionEnd();
        replaceEditTextInput(editable, 0, editable.length(), andMaskNumber);
        changeCursorPositionIfNeed(andMaskNumber, string, selectionEnd);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(@Nullable CharSequence s2, int start, int count, int after) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(@Nullable CharSequence s2, int start, int before, int count) {
    }
}
