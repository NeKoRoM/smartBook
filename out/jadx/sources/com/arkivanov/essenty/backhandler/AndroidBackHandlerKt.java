package com.arkivanov.essenty.backhandler;

import androidx.p504lifecycle.LifecycleOwner;
import androidx.view.OnBackPressedCallback;
import androidx.view.OnBackPressedDispatcher;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u0011\u0010\u000b\u001a\u00020\n*\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Landroidx/activity/OnBackPressedDispatcher;", "onBackPressedDispatcher", "Lcom/arkivanov/essenty/backhandler/BackHandler;", "a", "(Landroidx/activity/OnBackPressedDispatcher;)Lcom/arkivanov/essenty/backhandler/BackHandler;", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/activity/OnBackPressedDispatcher;Landroidx/lifecycle/LifecycleOwner;)Lcom/arkivanov/essenty/backhandler/BackHandler;", "Lcom/arkivanov/essenty/backhandler/BackDispatcher;", "Landroidx/activity/OnBackPressedCallback;", "c", "(Lcom/arkivanov/essenty/backhandler/BackDispatcher;)Landroidx/activity/OnBackPressedCallback;", "back-handler_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
public final class AndroidBackHandlerKt {
    /* JADX INFO: renamed from: a */
    public static final BackHandler m55083a(OnBackPressedDispatcher onBackPressedDispatcher) {
        Intrinsics.m151744j(onBackPressedDispatcher, "onBackPressedDispatcher");
        BackDispatcher backDispatcherM55099a = BackDispatcherKt.m55099a();
        onBackPressedDispatcher.m312h(m55085c(backDispatcherM55099a));
        return backDispatcherM55099a;
    }

    /* JADX INFO: renamed from: b */
    public static final BackHandler m55084b(OnBackPressedDispatcher onBackPressedDispatcher, LifecycleOwner lifecycleOwner) {
        Intrinsics.m151744j(onBackPressedDispatcher, "onBackPressedDispatcher");
        Intrinsics.m151744j(lifecycleOwner, "lifecycleOwner");
        BackDispatcher backDispatcherM55099a = BackDispatcherKt.m55099a();
        onBackPressedDispatcher.m313i(lifecycleOwner, m55085c(backDispatcherM55099a));
        return backDispatcherM55099a;
    }

    /* JADX INFO: renamed from: c */
    public static final OnBackPressedCallback m55085c(BackDispatcher backDispatcher) {
        Intrinsics.m151744j(backDispatcher, "<this>");
        return new OnBackPressedCallbackAdapter(backDispatcher);
    }
}
