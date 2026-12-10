package com.afollestad.materialdialogs.list;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.R;
import com.afollestad.materialdialogs.internal.list.DialogRecyclerView;
import com.afollestad.materialdialogs.utils.ColorsKt;
import com.afollestad.materialdialogs.utils.MDUtil;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0002\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/afollestad/materialdialogs/MaterialDialog;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/afollestad/materialdialogs/MaterialDialog;)Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroid/graphics/drawable/Drawable;", "a", "(Lcom/afollestad/materialdialogs/MaterialDialog;)Landroid/graphics/drawable/Drawable;", "core"}, m150672k = 2, m150673mv = {1, 4, 0})
public final class DialogListExtKt {
    /* JADX INFO: renamed from: a */
    public static final Drawable m43514a(MaterialDialog getItemSelector) {
        int iM43521c;
        Intrinsics.m151745k(getItemSelector, "$this$getItemSelector");
        MDUtil mDUtil = MDUtil.f50860a;
        Context context = getItemSelector.getContext();
        Intrinsics.m151740f(context, "context");
        Drawable drawableM43537p = MDUtil.m43537p(mDUtil, context, null, Integer.valueOf(R.attr.f50564r), null, 10, null);
        if ((drawableM43537p instanceof RippleDrawable) && (iM43521c = ColorsKt.m43521c(getItemSelector, null, Integer.valueOf(R.attr.f50566t), null, 5, null)) != 0) {
            ((RippleDrawable) drawableM43537p).setColor(ColorStateList.valueOf(iM43521c));
        }
        return drawableM43537p;
    }

    /* JADX INFO: renamed from: b */
    public static final RecyclerView.Adapter m43515b(MaterialDialog getListAdapter) {
        Intrinsics.m151745k(getListAdapter, "$this$getListAdapter");
        DialogRecyclerView recyclerView = getListAdapter.getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW java.lang.String().getContentLayout().getRecyclerView();
        if (recyclerView != null) {
            return recyclerView.getAdapter();
        }
        return null;
    }
}
