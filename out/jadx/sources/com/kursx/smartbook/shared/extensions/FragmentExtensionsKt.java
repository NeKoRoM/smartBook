package com.kursx.smartbook.shared.extensions;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.p504lifecycle.LifecycleCoroutineScope;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.LifecycleOwnerKt;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001am\u0010\u000e\u001a\u00020\r\"\u0004\b\u0000\u0010\u0000*\u00020\u00012.\u0010\b\u001a*\b\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00022\u001a\u0010\n\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00032\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m150671d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/fragment/app/Fragment;", "Lkotlin/Function2;", "Lkotlin/Function1;", "", "", "Lkotlin/coroutines/Continuation;", "", "longProcess", "Lkotlin/Result;", "resultHandler", "", "withDialog", "Lkotlinx/coroutines/Job;", "a", "(Landroidx/fragment/app/Fragment;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Z)Lkotlinx/coroutines/Job;", "shared_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FragmentExtensionsKt {
    /* JADX INFO: renamed from: a */
    public static final Job m108743a(Fragment fragment, Function2 longProcess, Function1 function1, boolean z2) {
        Intrinsics.m151744j(fragment, "<this>");
        Intrinsics.m151744j(longProcess, "longProcess");
        LifecycleOwner viewLifecycleOwner = fragment.getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        LifecycleCoroutineScope lifecycleCoroutineScopeM31350a = LifecycleOwnerKt.m31350a(viewLifecycleOwner);
        Context contextRequireContext = fragment.requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        return ActivityExtensionsKt.m108696c(lifecycleCoroutineScopeM31350a, longProcess, function1, contextRequireContext, z2);
    }
}
