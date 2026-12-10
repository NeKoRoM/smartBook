package com.yandex.div.core.util.mask;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.C14170v8;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0004\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\f\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\b\u001a\u0012\u0012\b\u0012\u00060\u0005j\u0002`\u0006\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0015\u001a\u00020\u0012*\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u00122\u0006\u0010\u001c\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\"\u0010#J!\u0010&\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u00122\b\u0010%\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b&\u0010'J\u001b\u0010)\u001a\u00020\u00072\n\u0010(\u001a\u00060\u0005j\u0002`\u0006H\u0016¢\u0006\u0004\b)\u0010*R$\u0010\b\u001a\u0012\u0012\b\u0012\u00060\u0005j\u0002`\u0006\u0012\u0004\u0012\u00020\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u00100\u001a\u00020-8\u0002X\u0082D¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020-018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00107\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010:\u001a\u0002088BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00109R\u0018\u0010<\u001a\u00020\u0012*\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u0010\u001e¨\u0006="}, m150671d2 = {"Lcom/yandex/div/core/util/mask/CurrencyInputMask;", "Lcom/yandex/div/core/util/mask/BaseInputMask;", "Ljava/util/Locale;", CommonUrlParts.LOCALE, "Lkotlin/Function1;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "onError", "<init>", "(Ljava/util/Locale;Lkotlin/jvm/functions/Function1;)V", "", "forValue", "F", "(Ljava/lang/Number;)V", "Ljava/text/NumberFormat;", "A", "(Ljava/text/NumberFormat;)Ljava/text/NumberFormat;", "", "Lcom/yandex/div/core/util/mask/TextDiff;", "diff", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Ljava/lang/String;Lcom/yandex/div/core/util/mask/TextDiff;)Ljava/lang/String;", "", "index", "", "E", "(Lcom/yandex/div/core/util/mask/TextDiff;I)Z", "pattern", "B", "(Ljava/lang/String;)Ljava/lang/String;", "H", "(Ljava/util/Locale;)V", "newRawValue", "s", "(Ljava/lang/String;)V", "newValue", C14170v8.h.f104147L, "a", "(Ljava/lang/String;Ljava/lang/Integer;)V", "exception", "r", "(Ljava/lang/Exception;)V", "e", "Lkotlin/jvm/functions/Function1;", "", "f", "C", "currencyKey", "", "g", "Ljava/util/List;", "separators", "h", "Ljava/text/NumberFormat;", "currencyFormatter", "Ljava/text/DecimalFormatSymbols;", "()Ljava/text/DecimalFormatSymbols;", "decimalFormatSymbols", "D", "withNbsp", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class CurrencyInputMask extends BaseInputMask {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Function1 onError;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final char currencyKey;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final List separators;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private NumberFormat currencyFormatter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CurrencyInputMask(Locale locale, Function1 onError) {
        super(new BaseInputMask.MaskData("", CollectionsKt.m151042n(), false));
        Intrinsics.m151744j(locale, "locale");
        Intrinsics.m151744j(onError, "onError");
        this.onError = onError;
        this.currencyKey = (char) 164;
        this.separators = CollectionsKt.m151045q('.', ',');
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(locale);
        Intrinsics.m151743i(currencyInstance, "getCurrencyInstance(locale)");
        this.currencyFormatter = m120862A(currencyInstance);
    }

    /* JADX INFO: renamed from: A */
    private final NumberFormat m120862A(NumberFormat numberFormat) throws IOException {
        DecimalFormat decimalFormat = numberFormat instanceof DecimalFormat ? (DecimalFormat) numberFormat : null;
        if (decimalFormat != null) {
            String pattern = decimalFormat.toPattern();
            Intrinsics.m151743i(pattern, "toPattern()");
            StringBuilder sb = new StringBuilder();
            int length = pattern.length();
            for (int i3 = 0; i3 < length; i3++) {
                char cCharAt = pattern.charAt(i3);
                if (cCharAt != this.currencyKey) {
                    sb.append(cCharAt);
                }
            }
            String string = sb.toString();
            Intrinsics.m151743i(string, "filterTo(StringBuilder(), predicate).toString()");
            decimalFormat.applyPattern(StringsKt.m158044o1(string).toString());
        }
        return numberFormat;
    }

    /* JADX INFO: renamed from: B */
    private final String m120863B(String pattern) {
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < pattern.length(); i3++) {
            char cCharAt = pattern.charAt(i3);
            if (Character.isDigit(cCharAt)) {
                sb.append('#');
            } else {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: C */
    private final DecimalFormatSymbols m120864C() {
        NumberFormat numberFormat = this.currencyFormatter;
        Intrinsics.m151742h(numberFormat, "null cannot be cast to non-null type java.text.DecimalFormat");
        DecimalFormatSymbols decimalFormatSymbols = ((DecimalFormat) numberFormat).getDecimalFormatSymbols();
        Intrinsics.m151743i(decimalFormatSymbols, "currencyFormatter as Dec…mat).decimalFormatSymbols");
        return decimalFormatSymbols;
    }

    /* JADX INFO: renamed from: D */
    private final String m120865D(String str) {
        return StringsKt.m157962I(str, ' ', (char) 160, false, 4, null);
    }

    /* JADX INFO: renamed from: E */
    private final boolean m120866E(TextDiff diff, int index) {
        return diff.getStart() <= index && index < diff.getStart() + diff.getAdded();
    }

    /* JADX INFO: renamed from: F */
    private final void m120867F(Number forValue) {
        String formatted = this.currencyFormatter.format(forValue);
        Intrinsics.m151743i(formatted, "formatted");
        String strM120863B = m120863B(formatted);
        BaseInputMask.MaskKey maskKey = new BaseInputMask.MaskKey('#', "\\d", '0');
        char decimalSeparator = m120864C().getDecimalSeparator();
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        sb.append(m120864C().getDecimalSeparator());
        sb.append(']');
        m120849y(new BaseInputMask.MaskData(strM120863B, CollectionsKt.m151045q(maskKey, new BaseInputMask.MaskKey(decimalSeparator, sb.toString(), m120864C().getDecimalSeparator())), getMaskData().getAlwaysVisible()), false);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    /* JADX INFO: renamed from: G */
    private final String m120868G(String str, TextDiff textDiff) {
        int i3;
        int start;
        int i4;
        char decimalSeparator = m120864C().getDecimalSeparator();
        int i5 = 0;
        while (true) {
            i3 = -1;
            if (i5 >= str.length()) {
                i5 = -1;
                break;
            }
            if (str.charAt(i5) == decimalSeparator && !m120866E(textDiff, i5)) {
                break;
            }
            i5++;
        }
        if (textDiff.getAdded() != 1 || textDiff.getRemoved() != 0) {
            start = -1;
        } else if (this.separators.contains(Character.valueOf(str.charAt(textDiff.getStart())))) {
            start = textDiff.getStart();
        } else {
            start = -1;
        }
        int maximumFractionDigits = this.currencyFormatter.getMaximumFractionDigits();
        if (i5 != -1) {
            i4 = maximumFractionDigits;
            for (int i6 = i5; i6 < str.length(); i6++) {
                if (Character.isDigit(str.charAt(i6)) && !m120866E(textDiff, i6)) {
                    i4--;
                }
            }
        } else {
            i4 = maximumFractionDigits;
            int i7 = 0;
            int i8 = 0;
            boolean z2 = false;
            while (i7 < str.length()) {
                char cCharAt = str.charAt(i7);
                int i9 = i8 + 1;
                boolean zM120866E = m120866E(textDiff, i8);
                if (cCharAt == decimalSeparator) {
                    z2 = true;
                } else if (!zM120866E && z2 && Character.isDigit(cCharAt)) {
                    i4--;
                }
                i7++;
                i8 = i9;
            }
        }
        boolean z3 = StringsKt.m158005V(str, decimalSeparator, false, 2, null) || start != -1;
        StringBuilder sb = new StringBuilder();
        boolean z4 = false;
        for (int length = str.length() - 1; length >= 0; length--) {
            char cCharAt2 = str.charAt(length);
            boolean z5 = sb.length() <= maximumFractionDigits;
            if (!Character.isDigit(cCharAt2)) {
                if (z5 && i5 == -1 && length == start) {
                    sb.append(decimalSeparator);
                } else if (z5 && cCharAt2 == decimalSeparator && (i5 == length || i5 == -1)) {
                    sb.append(decimalSeparator);
                    i5 = length;
                }
                z4 = true;
            } else if (!m120866E(textDiff, length) || z4 || !z3) {
                sb.append(cCharAt2);
            } else if (i4 > 0) {
                sb.append(cCharAt2);
                i4--;
            }
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        String string2 = StringsKt.m158067C1(string).toString();
        int length2 = string2.length();
        for (int i10 = 0; i10 < length2; i10++) {
            if (string2.charAt(i10) != m120864C().getZeroDigit()) {
                i3 = i10;
                break;
            }
        }
        if (i3 <= 0) {
            return string2;
        }
        return string2.charAt(i3) == m120864C().getDecimalSeparator() ? StringsKt.m158077v1(string2, i3 - 1) : StringsKt.m158077v1(string2, i3);
    }

    /* JADX INFO: renamed from: H */
    public final void m120869H(Locale locale) {
        Intrinsics.m151744j(locale, "locale");
        String strI = StringsKt.m157962I(m120841p(), m120864C().getDecimalSeparator(), '.', false, 4, null);
        NumberFormat currencyInstance = NumberFormat.getCurrencyInstance(locale);
        Intrinsics.m151743i(currencyInstance, "getCurrencyInstance(locale)");
        this.currencyFormatter = m120862A(currencyInstance);
        BaseInputMask.m120824b(this, StringsKt.m157962I(strI, '.', m120864C().getDecimalSeparator(), false, 4, null), null, 2, null);
    }

    @Override // com.yandex.div.core.util.mask.BaseInputMask
    /* JADX INFO: renamed from: a */
    public void mo120830a(String newValue, Integer position) throws ParseException {
        String strValueOf;
        int iAbs;
        Intrinsics.m151744j(newValue, "newValue");
        TextDiff textDiffM120880a = TextDiff.INSTANCE.m120880a(m120842q(), m120865D(newValue));
        char decimalSeparator = m120864C().getDecimalSeparator();
        String strM120842q = m120842q();
        int length = strM120842q.length() - 1;
        if (length < 0) {
            length = -1;
            break;
        }
        while (true) {
            int i3 = length - 1;
            if (strM120842q.charAt(length) == decimalSeparator) {
                break;
            }
            if (i3 < 0) {
                length = -1;
                break;
            }
            length = i3;
        }
        int length2 = newValue.length() - 1;
        if (length2 < 0) {
            length2 = -1;
            break;
        }
        while (true) {
            int i4 = length2 - 1;
            if (newValue.charAt(length2) == decimalSeparator) {
                break;
            }
            if (i4 < 0) {
                length2 = -1;
                break;
            }
            length2 = i4;
        }
        boolean z2 = length != length2 || (length == -1 && length2 == -1);
        String strM120868G = m120868G(newValue, textDiffM120880a);
        NumberFormat numberFormat = this.currencyFormatter;
        if (StringsKt.m158002T0(strM120868G, decimalSeparator, false, 2, null)) {
            strValueOf = m120864C().getZeroDigit() + strM120868G;
        } else {
            strValueOf = StringsKt.m158041n0(strM120868G) ? String.valueOf(m120864C().getZeroDigit()) : strM120868G;
        }
        Number number = numberFormat.parse(strValueOf);
        if (number == null) {
            number = 0;
        }
        m120833h(textDiffM120880a);
        if (z2) {
            m120867F(number);
        }
        BaseInputMask.m120828v(this, strM120868G, 0, null, 4, null);
        if (m120842q().length() <= textDiffM120880a.getStart() || m120842q().charAt(textDiffM120880a.getStart()) != m120864C().getGroupingSeparator()) {
            iAbs = Math.abs(m120842q().length() - (newValue.length() - (position != null ? position.intValue() : getCursorPosition())));
        } else {
            iAbs = position != null ? position.intValue() : getCursorPosition();
        }
        m120847w(RangesKt.m151907h(iAbs, m120842q().length()));
    }

    @Override // com.yandex.div.core.util.mask.BaseInputMask
    /* JADX INFO: renamed from: r */
    public void mo120843r(Exception exception) {
        Intrinsics.m151744j(exception, "exception");
        this.onError.invoke(exception);
    }

    @Override // com.yandex.div.core.util.mask.BaseInputMask
    /* JADX INFO: renamed from: s */
    public void mo120844s(String newRawValue) throws ParseException {
        Intrinsics.m151744j(newRawValue, "newRawValue");
        Number number = this.currencyFormatter.parse(newRawValue);
        if (number == null) {
            number = 0;
        }
        m120867F(number);
        super.mo120844s(newRawValue);
    }
}
