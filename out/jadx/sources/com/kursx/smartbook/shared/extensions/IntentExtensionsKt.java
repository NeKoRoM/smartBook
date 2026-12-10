package com.kursx.smartbook.shared.extensions;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Landroid/content/Intent;", "", "a", "(Landroid/content/Intent;)Ljava/lang/String;", "shared_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class IntentExtensionsKt {
    /* JADX INFO: renamed from: a */
    public static final String m108745a(Intent intent) {
        List listO0;
        String str;
        String strW1;
        Intrinsics.m151744j(intent, "<this>");
        String stringExtra = intent.getStringExtra("android.intent.extra.TEXT");
        if (Intrinsics.m151739e(intent.getAction(), "android.intent.action.TRANSLATE") || Intrinsics.m151739e(intent.getAction(), "android.intent.action.DEFINE")) {
            return stringExtra;
        }
        if (!Intrinsics.m151739e(intent.getAction(), "android.intent.action.SEND")) {
            return (Build.VERSION.SDK_INT < 23 || !Intrinsics.m151739e(intent.getAction(), "android.intent.action.PROCESS_TEXT")) ? intent.getStringExtra("TEXT") : intent.getStringExtra("android.intent.extra.PROCESS_TEXT");
        }
        Bundle extras = intent.getExtras();
        if (!KotlinExtensionsKt.m108754i(extras != null ? Boolean.valueOf(extras.containsKey("org.chromium.chrome.extra.TASK_ID")) : null)) {
            return stringExtra;
        }
        if (!KotlinExtensionsKt.m108754i(stringExtra != null ? Boolean.valueOf(new Regex("^\".*\"\\n https.*$").m157911i(stringExtra)) : null)) {
            return stringExtra;
        }
        if (stringExtra == null || (listO0 = StringsKt.m157995O0(stringExtra, new String[]{"\n"}, false, 0, 6, null)) == null || (str = (String) listO0.get(0)) == null || (strW1 = StringsKt.m158078w1(str, 1)) == null) {
            return null;
        }
        return StringsKt.m158077v1(strW1, 1);
    }
}
