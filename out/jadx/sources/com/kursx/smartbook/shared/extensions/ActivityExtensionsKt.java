package com.kursx.smartbook.shared.extensions;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleCoroutineScope;
import androidx.p504lifecycle.LifecycleOwnerKt;
import com.afollestad.materialdialogs.MaterialDialog;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.kursx.smartbook.shared.R;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001ak\u0010\u0011\u001a\u00020\u0010\"\u0004\b\u0000\u0010\u0004*\u00020\u00002.\u0010\u000b\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00052\u001a\u0010\r\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012\u001au\u0010\u0016\u001a\u00020\u0010\"\u0004\b\u0000\u0010\u0004*\u00020\u00132.\u0010\u000b\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00052\u001a\u0010\r\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0011\u0010\u0019\u001a\u00020\u0018*\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u001a\u001a:\u0010\u001e\u001a\u00020\b*\u00020\u00002'\u0010\u001d\u001a#\b\u0001\u0012\u0004\u0012\u00020\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0005¢\u0006\u0002\b\u001c¢\u0006\u0004\b\u001e\u0010\u001f\u001a>\u0010'\u001a\u00020\b*\u00020 2\b\b\u0001\u0010!\u001a\u00020\u00072!\u0010&\u001a\u001d\u0012\u0013\u0012\u00110\"¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(%\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b'\u0010(\u001a\u001b\u0010)\u001a\u00020\"*\u00020 2\b\b\u0001\u0010!\u001a\u00020\u0007¢\u0006\u0004\b)\u0010*¨\u0006+"}, m150671d2 = {"Landroidx/fragment/app/FragmentActivity;", "Landroid/graphics/Rect;", "i", "(Landroidx/fragment/app/FragmentActivity;)Landroid/graphics/Rect;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/Function2;", "Lkotlin/Function1;", "", "", "Lkotlin/coroutines/Continuation;", "", "longProcess", "Lkotlin/Result;", "resultHandler", "", "withDialog", "Lkotlinx/coroutines/Job;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/fragment/app/FragmentActivity;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Z)Lkotlinx/coroutines/Job;", "Landroidx/lifecycle/LifecycleCoroutineScope;", "Landroid/content/Context;", "context", "c", "(Landroidx/lifecycle/LifecycleCoroutineScope;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroid/content/Context;Z)Lkotlinx/coroutines/Job;", "Lcom/afollestad/materialdialogs/MaterialDialog;", "j", "(Landroid/content/Context;)Lcom/afollestad/materialdialogs/MaterialDialog;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/ExtensionFunctionType;", "block", "f", "(Landroidx/fragment/app/FragmentActivity;Lkotlin/jvm/functions/Function2;)V", "Landroidx/appcompat/app/AppCompatActivity;", "id", "Landroid/view/View;", "Lkotlin/ParameterName;", "name", "v", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "g", "(Landroidx/appcompat/app/AppCompatActivity;ILkotlin/jvm/functions/Function1;)V", "e", "(Landroidx/appcompat/app/AppCompatActivity;I)Landroid/view/View;", "shared_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ActivityExtensionsKt {
    /* JADX INFO: renamed from: b */
    public static final Job m108695b(FragmentActivity fragmentActivity, Function2 longProcess, Function1 function1, boolean z2) {
        Intrinsics.m151744j(fragmentActivity, "<this>");
        Intrinsics.m151744j(longProcess, "longProcess");
        return m108696c(LifecycleOwnerKt.m31350a(fragmentActivity), longProcess, function1, fragmentActivity, z2);
    }

    /* JADX INFO: renamed from: c */
    public static final Job m108696c(LifecycleCoroutineScope lifecycleCoroutineScope, Function2 longProcess, Function1 function1, Context context, boolean z2) {
        Intrinsics.m151744j(lifecycleCoroutineScope, "<this>");
        Intrinsics.m151744j(longProcess, "longProcess");
        Intrinsics.m151744j(context, "context");
        return BuildersKt__Builders_commonKt.m158294d(lifecycleCoroutineScope, null, null, new ActivityExtensionsKt$execute$1(context, z2, function1, longProcess, null), 3, null);
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ Job m108697d(LifecycleCoroutineScope lifecycleCoroutineScope, Function2 function2, Function1 function1, Context context, boolean z2, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            z2 = false;
        }
        return m108696c(lifecycleCoroutineScope, function2, function1, context, z2);
    }

    /* JADX INFO: renamed from: e */
    public static final View m108698e(AppCompatActivity appCompatActivity, int i3) {
        Intrinsics.m151744j(appCompatActivity, "<this>");
        View viewFindViewById = appCompatActivity.findViewById(i3);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        return viewFindViewById;
    }

    /* JADX INFO: renamed from: f */
    public static final void m108699f(FragmentActivity fragmentActivity, Function2 block) {
        Intrinsics.m151744j(fragmentActivity, "<this>");
        Intrinsics.m151744j(block, "block");
        Lifecycle lifecycle = fragmentActivity.getLifecycle();
        Intrinsics.m151743i(lifecycle, "<get-lifecycle>(...)");
        KotlinExtensionsKt.m108757l(lifecycle, block);
    }

    /* JADX INFO: renamed from: g */
    public static final void m108700g(AppCompatActivity appCompatActivity, int i3, final Function1 listener) {
        Intrinsics.m151744j(appCompatActivity, "<this>");
        Intrinsics.m151744j(listener, "listener");
        m108698e(appCompatActivity, i3).setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.shared.extensions.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ActivityExtensionsKt.m108701h(listener, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m108701h(Function1 function1, View view) {
        Intrinsics.m151741g(view);
        function1.invoke(view);
    }

    /* JADX INFO: renamed from: i */
    public static final Rect m108702i(FragmentActivity fragmentActivity) {
        Intrinsics.m151744j(fragmentActivity, "<this>");
        if (Build.VERSION.SDK_INT >= 30) {
            Rect bounds = fragmentActivity.getWindow().getWindowManager().getCurrentWindowMetrics().getBounds();
            Intrinsics.m151741g(bounds);
            return bounds;
        }
        Point point = new Point();
        fragmentActivity.getWindow().getWindowManager().getDefaultDisplay().getSize(point);
        return new Rect(0, 0, point.x, point.y);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    public static final MaterialDialog m108703j(Context context) {
        Intrinsics.m151744j(context, "<this>");
        MaterialDialog materialDialogM43406a = MaterialDialog.m43405y(new MaterialDialog(context, null, 2, 0 == true ? 1 : 0), Integer.valueOf(R.string.f117847q5), null, 2, null).m43406a(false);
        materialDialogM43406a.show();
        return materialDialogM43406a;
    }
}
