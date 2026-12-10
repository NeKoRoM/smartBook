package ru.yoomoney.sdk.kassa.payments.extensions;

import android.text.SpannableStringBuilder;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Currency;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.Amount;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.extensions.a */
/* JADX INFO: loaded from: classes5.dex */
@JvmName
public final class C27260a {
    /* JADX INFO: renamed from: a */
    public static final CharSequence m166995a(Amount amount) {
        NumberFormat decimalFormat;
        String str;
        CharSequence charSequence;
        Intrinsics.m151744j(amount, "<this>");
        Currency currency = amount.getCurrency();
        Currency currency2 = C27265f.f192603a;
        Intrinsics.m151744j(currency, "<this>");
        Intrinsics.m151744j(currency, "<this>");
        Currency currency3 = C27265f.f192603a;
        if (Intrinsics.m151739e(currency, currency3)) {
            decimalFormat = new DecimalFormat("#,##0.00");
        } else {
            NumberFormat currencyInstance = NumberFormat.getCurrencyInstance();
            currencyInstance.setCurrency(currency);
            Intrinsics.m151743i(currencyInstance, "getCurrencyInstance().ap…y = this@toNumberFormat }");
            decimalFormat = currencyInstance;
        }
        String str2 = decimalFormat.format(amount.getValue());
        Currency currency4 = amount.getCurrency();
        Intrinsics.m151744j(currency4, "<this>");
        if (Intrinsics.m151739e(currency4, currency3)) {
            SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder(str2).append(' ');
            KProperty[] kPropertyArr = C27261b.f192599a;
            Intrinsics.m151744j(spannableStringBuilderAppend, "<this>");
            spannableStringBuilderAppend.append((CharSequence) C27261b.f192600b.getValue(null, C27261b.f192599a[0]));
            str = "SpannableStringBuilder(f…d(' ').appendRoubleSpan()";
            charSequence = spannableStringBuilderAppend;
        } else {
            str = "formatted";
            charSequence = str2;
        }
        Intrinsics.m151743i(charSequence, str);
        return charSequence;
    }
}
