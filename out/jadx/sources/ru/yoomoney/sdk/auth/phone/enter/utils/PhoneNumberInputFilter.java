package ru.yoomoney.sdk.auth.phone.enter.utils;

import android.text.InputFilter;
import android.text.Spanned;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J8\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, m150671d2 = {"Lru/yoomoney/sdk/auth/phone/enter/utils/PhoneNumberInputFilter;", "Landroid/text/InputFilter;", "prefix", "", "(Ljava/lang/String;)V", "filter", "", "source", "start", "", TtmlNode.END, "dest", "Landroid/text/Spanned;", "dstart", "dend", "auth_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class PhoneNumberInputFilter implements InputFilter {

    @NotNull
    private final String prefix;

    public PhoneNumberInputFilter(@NotNull String prefix) {
        Intrinsics.m151744j(prefix, "prefix");
        this.prefix = prefix;
    }

    @Override // android.text.InputFilter
    @NotNull
    public CharSequence filter(@NotNull CharSequence source, int start, int end, @NotNull Spanned dest, int dstart, int dend) {
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(dest, "dest");
        if (dend >= this.prefix.length() || !StringsKt.m157971R(dest.toString(), this.prefix, false, 2, null)) {
            return new Regex("[^\\d+()\\- ]").m157912j(source.subSequence(start, end).toString(), "");
        }
        if (!Intrinsics.m151739e(source, "")) {
            return "";
        }
        String strSubstring = this.prefix.substring(0, dend);
        Intrinsics.m151743i(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }
}
