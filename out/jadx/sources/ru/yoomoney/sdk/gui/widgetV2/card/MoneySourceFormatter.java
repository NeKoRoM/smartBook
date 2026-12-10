package ru.yoomoney.sdk.gui.widgetV2.card;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.yoomoney.sdk.kassa.payments.p472ui.view.BankCardViewKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, m150671d2 = {"Lru/yoomoney/sdk/gui/widgetV2/card/MoneySourceFormatter;", "", "<init>", "()V", "", BankCardViewKt.EXTRA_CARD_NUMBER, "a", "(Ljava/lang/String;)Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "ru.yoomoney.sdk.gui.ui-lib"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class MoneySourceFormatter {

    /* JADX INFO: renamed from: a */
    public static final MoneySourceFormatter f190644a = new MoneySourceFormatter();

    private MoneySourceFormatter() {
    }

    /* JADX INFO: renamed from: a */
    public final String m166553a(String cardNumber) {
        Intrinsics.m151744j(cardNumber, "cardNumber");
        return "•• " + StringsKt.m158070F1(StringsKt.m158044o1(cardNumber).toString(), 4);
    }

    /* JADX INFO: renamed from: b */
    public final String m166554b(String cardNumber) {
        Intrinsics.m151744j(cardNumber, "cardNumber");
        return StringsKt.m158070F1(StringsKt.m158044o1(cardNumber).toString(), 4);
    }
}
