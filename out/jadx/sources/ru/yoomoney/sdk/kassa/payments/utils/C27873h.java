package ru.yoomoney.sdk.kassa.payments.utils;

import android.text.InputFilter;
import android.text.Spanned;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.utils.h */
/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class C27873h implements InputFilter {

    /* JADX INFO: renamed from: a */
    public final String f194149a;

    public C27873h() {
        Intrinsics.m151744j("[^\\d ]*", "pattern");
        this.f194149a = "[^\\d ]*";
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence source, int i3, int i4, Spanned dest, int i5, int i6) {
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(dest, "dest");
        String strM157912j = new Regex(this.f194149a).m157912j(source.subSequence(i3, i4).toString(), "");
        int length = strM157912j.length() - 1;
        int i7 = 0;
        boolean z2 = false;
        while (i7 <= length) {
            boolean z3 = Intrinsics.m151746l(strM157912j.charAt(!z2 ? i7 : length), 32) <= 0;
            if (z2) {
                if (!z3) {
                    break;
                }
                length--;
            } else if (z3) {
                i7++;
            } else {
                z2 = true;
            }
        }
        return strM157912j.subSequence(i7, length + 1).toString();
    }
}
