package ru.yoomoney.sdk.kassa.payments.utils;

import android.text.Editable;
import android.text.TextWatcher;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.utils.o */
/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class C27880o implements TextWatcher {

    /* JADX INFO: renamed from: b */
    public String f194156b;

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable s2) {
        Intrinsics.m151744j(s2, "s");
        String string = s2.toString();
        if (Intrinsics.m151739e(string, this.f194156b)) {
            return;
        }
        this.f194156b = string;
        StringBuilder sb = new StringBuilder();
        int length = string.length();
        for (int i3 = 0; i3 < length; i3++) {
            char cCharAt = string.charAt(i3);
            if (Character.isDigit(cCharAt)) {
                sb.append(cCharAt);
            }
        }
        String string2 = sb.toString();
        Intrinsics.m151743i(string2, "filterTo(StringBuilder(), predicate).toString()");
        int length2 = string2.length();
        if (length2 > 0) {
            char cCharAt2 = string2.charAt(0);
            if (cCharAt2 == '0') {
                if (length2 > 1 && string2.charAt(1) == '0') {
                    string2 = string2.substring(0, 1);
                    Intrinsics.m151743i(string2, "this as java.lang.String…ing(startIndex, endIndex)");
                }
                int length3 = string2.length();
                if (length3 > 2) {
                    StringBuilder sb2 = new StringBuilder();
                    String strSubstring = string2.substring(0, 2);
                    Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    sb2.append(strSubstring);
                    sb2.append('/');
                    String strSubstring2 = string2.substring(2, length3);
                    Intrinsics.m151743i(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    sb2.append(strSubstring2);
                    string2 = sb2.toString();
                }
            } else if (cCharAt2 != '1') {
                string2 = length2 == 1 ? "0".concat(string2) : "";
            } else if (length2 > 1) {
                char cCharAt3 = string2.charAt(1);
                if (cCharAt3 == '0' || cCharAt3 == '1' || cCharAt3 == '2') {
                    int length4 = string2.length();
                    if (length4 > 2) {
                        StringBuilder sb3 = new StringBuilder();
                        String strSubstring3 = string2.substring(0, 2);
                        Intrinsics.m151743i(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                        sb3.append(strSubstring3);
                        sb3.append('/');
                        String strSubstring4 = string2.substring(2, length4);
                        Intrinsics.m151743i(strSubstring4, "this as java.lang.String…ing(startIndex, endIndex)");
                        sb3.append(strSubstring4);
                        string2 = sb3.toString();
                    }
                } else {
                    string2 = string2.substring(0, 1);
                    Intrinsics.m151743i(string2, "this as java.lang.String…ing(startIndex, endIndex)");
                }
            }
        }
        s2.replace(0, s2.length(), string2);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence s2, int i3, int i4, int i5) {
        Intrinsics.m151744j(s2, "s");
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence s2, int i3, int i4, int i5) {
        Intrinsics.m151744j(s2, "s");
    }
}
