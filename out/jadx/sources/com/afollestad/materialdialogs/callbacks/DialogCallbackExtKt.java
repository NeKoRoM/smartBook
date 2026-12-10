package com.afollestad.materialdialogs.callbacks;

import android.content.DialogInterface;
import com.afollestad.materialdialogs.MaterialDialog;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0004\u001a)\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0016\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001j\u0002`\u0003¢\u0006\u0004\b\u0007\u0010\u0006\u001a1\u0010\n\u001a\u00020\u0002*\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001j\u0002`\u00030\b2\u0006\u0010\t\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/afollestad/materialdialogs/MaterialDialog;", "Lkotlin/Function1;", "", "Lcom/afollestad/materialdialogs/DialogCallback;", "callback", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/afollestad/materialdialogs/MaterialDialog;Lkotlin/jvm/functions/Function1;)Lcom/afollestad/materialdialogs/MaterialDialog;", "c", "", "dialog", "a", "(Ljava/util/List;Lcom/afollestad/materialdialogs/MaterialDialog;)V", "core"}, m150672k = 2, m150673mv = {1, 4, 0})
public final class DialogCallbackExtKt {
    /* JADX INFO: renamed from: a */
    public static final void m43433a(List invokeAll, MaterialDialog dialog) {
        Intrinsics.m151745k(invokeAll, "$this$invokeAll");
        Intrinsics.m151745k(dialog, "dialog");
        Iterator it = invokeAll.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(dialog);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final MaterialDialog m43434b(MaterialDialog onPreShow, Function1 callback) {
        Intrinsics.m151745k(onPreShow, "$this$onPreShow");
        Intrinsics.m151745k(callback, "callback");
        onPreShow.getPreShowListeners().add(callback);
        return onPreShow;
    }

    /* JADX INFO: renamed from: c */
    public static final MaterialDialog m43435c(final MaterialDialog onShow, Function1 callback) {
        Intrinsics.m151745k(onShow, "$this$onShow");
        Intrinsics.m151745k(callback, "callback");
        onShow.getShowListeners().add(callback);
        if (onShow.isShowing()) {
            m43433a(onShow.getShowListeners(), onShow);
        }
        onShow.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.afollestad.materialdialogs.callbacks.DialogCallbackExtKt$onShow$1
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                DialogCallbackExtKt.m43433a(onShow.getShowListeners(), onShow);
            }
        });
        return onShow;
    }
}
