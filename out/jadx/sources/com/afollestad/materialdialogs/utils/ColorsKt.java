package com.afollestad.materialdialogs.utils;

import android.graphics.Color;
import com.afollestad.materialdialogs.MaterialDialog;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a=\u0010\u0006\u001a\u00020\u0001*\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001aB\u0010\u000e\u001a\u00020\b*\u00020\u00002\u0006\u0010\t\u001a\u00020\b2%\b\u0002\u0010\u0005\u001a\u001f\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u0001\u0018\u00010\nH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0012\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Lcom/afollestad/materialdialogs/MaterialDialog;", "", "res", "attr", "Lkotlin/Function0;", "fallback", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/afollestad/materialdialogs/MaterialDialog;Ljava/lang/Integer;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;)I", "", "attrs", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "forAttr", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/afollestad/materialdialogs/MaterialDialog;[ILkotlin/jvm/functions/Function1;)[I", "", "alpha", "a", "(IF)I", "core"}, m150672k = 2, m150673mv = {1, 4, 0})
public final class ColorsKt {
    /* JADX INFO: renamed from: a */
    public static final int m43519a(int i3, float f3) {
        return Color.argb((int) (255 * f3), Color.red(i3), Color.green(i3), Color.blue(i3));
    }

    /* JADX INFO: renamed from: b */
    public static final int m43520b(MaterialDialog resolveColor, Integer num, Integer num2, Function0 function0) {
        Intrinsics.m151745k(resolveColor, "$this$resolveColor");
        return MDUtil.f50860a.m43548k(resolveColor.getWindowContext(), num, num2, function0);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ int m43521c(MaterialDialog materialDialog, Integer num, Integer num2, Function0 function0, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            num = null;
        }
        if ((i3 & 2) != 0) {
            num2 = null;
        }
        if ((i3 & 4) != 0) {
            function0 = null;
        }
        return m43520b(materialDialog, num, num2, function0);
    }

    /* JADX INFO: renamed from: d */
    public static final int[] m43522d(MaterialDialog resolveColors, int[] attrs, Function1 function1) {
        Intrinsics.m151745k(resolveColors, "$this$resolveColors");
        Intrinsics.m151745k(attrs, "attrs");
        return MDUtil.f50860a.m43549m(resolveColors.getWindowContext(), attrs, function1);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ int[] m43523e(MaterialDialog materialDialog, int[] iArr, Function1 function1, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            function1 = null;
        }
        return m43522d(materialDialog, iArr, function1);
    }
}
