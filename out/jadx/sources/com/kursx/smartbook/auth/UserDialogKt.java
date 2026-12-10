package com.kursx.smartbook.auth;

import android.content.Context;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.shared.Product;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Lcom/kursx/smartbook/common/UserDto;", "Landroid/content/Context;", "context", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/common/UserDto;Landroid/content/Context;)Ljava/lang/String;", "auth_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class UserDialogKt {
    /* JADX INFO: renamed from: b */
    public static final String m100149b(UserDto userDto, final Context context) {
        List listO0;
        String strE0;
        Intrinsics.m151744j(userDto, "<this>");
        Intrinsics.m151744j(context, "context");
        String str = userDto.getEmail() + "\n\n";
        String purchases = userDto.getPurchases();
        if (purchases != null && (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) != null && (strE0 = CollectionsKt.m151091E0(listO0, ",\n", null, null, 0, null, new Function1() { // from class: com.kursx.smartbook.auth.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UserDialogKt.m100150c(context, (String) obj);
            }
        }, 30, null)) != null) {
            str = ((Object) str) + context.getString(com.kursx.smartbook.shared.R.string.f117919y5) + ":\n\n" + strE0;
        }
        if (userDto.getSubscription() == null) {
            return str;
        }
        return ((Object) str) + "\n" + context.getString(com.kursx.smartbook.shared.R.string.f117701a7) + " -> " + userDto.getSubscriptionEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final CharSequence m100150c(Context context, String purchase) {
        Intrinsics.m151744j(purchase, "purchase");
        if (Intrinsics.m151739e(purchase, Product.SUBSCRIPTION.mo108386d())) {
            String string = context.getString(com.kursx.smartbook.shared.R.string.f117701a7);
            Intrinsics.m151743i(string, "getString(...)");
            return string;
        }
        if (Intrinsics.m151739e(purchase, Product.HALF_YEAR_SUBSCRIPTION.mo108386d())) {
            return "Semi-annual subscription";
        }
        if (Intrinsics.m151739e(purchase, Product.YEAR_SUBSCRIPTION.mo108386d())) {
            String string2 = context.getString(com.kursx.smartbook.shared.R.string.f117787k);
            Intrinsics.m151743i(string2, "getString(...)");
            return string2;
        }
        if (Intrinsics.m151739e(purchase, Product.YEAR_SUBSCRIPTION_1.mo108386d())) {
            String string3 = context.getString(com.kursx.smartbook.shared.R.string.f117787k);
            Intrinsics.m151743i(string3, "getString(...)");
            return string3;
        }
        if (Intrinsics.m151739e(purchase, Product.ADS.mo108386d())) {
            String string4 = context.getString(com.kursx.smartbook.shared.R.string.f117619R6);
            Intrinsics.m151743i(string4, "getString(...)");
            return string4;
        }
        if (Intrinsics.m151739e(purchase, Product.PREMIUM.mo108386d())) {
            String string5 = context.getString(com.kursx.smartbook.shared.R.string.f117591O5);
            Intrinsics.m151743i(string5, "getString(...)");
            return string5;
        }
        if (Intrinsics.m151739e(purchase, Product.REWORD_PREMIUM.mo108386d())) {
            String string6 = context.getString(com.kursx.smartbook.shared.R.string.f117591O5);
            Intrinsics.m151743i(string6, "getString(...)");
            return string6;
        }
        if (Intrinsics.m151739e(purchase, Product.OXFORD.mo108386d())) {
            String string7 = context.getString(com.kursx.smartbook.shared.R.string.f117719c5);
            Intrinsics.m151743i(string7, "getString(...)");
            return string7;
        }
        if (Intrinsics.m151739e(purchase, Product.REVERSO.mo108386d())) {
            String string8 = context.getString(com.kursx.smartbook.shared.R.string.f117618R5);
            Intrinsics.m151743i(string8, "getString(...)");
            return string8;
        }
        if (Intrinsics.m151739e(purchase, Product.RECOMMENDATIONS.mo108386d())) {
            String string9 = context.getString(com.kursx.smartbook.shared.R.string.f117664W6);
            Intrinsics.m151743i(string9, "getString(...)");
            return string9;
        }
        if (Intrinsics.m151739e(purchase, Product.PREMIUM_BOOKS.mo108386d())) {
            String string10 = context.getString(com.kursx.smartbook.shared.R.string.f117628S6);
            Intrinsics.m151743i(string10, "getString(...)");
            return string10;
        }
        if (!Intrinsics.m151739e(purchase, "donate") && !Intrinsics.m151739e(purchase, "donation")) {
            return purchase;
        }
        String string11 = context.getString(com.kursx.smartbook.shared.R.string.f117532I0);
        Intrinsics.m151743i(string11, "getString(...)");
        return string11;
    }
}
