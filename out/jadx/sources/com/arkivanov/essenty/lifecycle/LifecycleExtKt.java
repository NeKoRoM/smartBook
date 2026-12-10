package com.arkivanov.essenty.lifecycle;

import com.json.C14170v8;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a}\u0010\n\u001a\u00020\t*\u00020\u00002\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/arkivanov/essenty/lifecycle/Lifecycle;", "Lkotlin/Function0;", "", "onCreate", "onStart", C14170v8.h.f104203u0, C14170v8.h.f104201t0, "onStop", "onDestroy", "Lcom/arkivanov/essenty/lifecycle/Lifecycle$Callbacks;", "a", "(Lcom/arkivanov/essenty/lifecycle/Lifecycle;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lcom/arkivanov/essenty/lifecycle/Lifecycle$Callbacks;", "lifecycle_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LifecycleExtKt {
    /* JADX INFO: renamed from: a */
    public static final Lifecycle.Callbacks m55131a(Lifecycle lifecycle, final Function0 function0, final Function0 function1, final Function0 function2, final Function0 function3, final Function0 function4, final Function0 function5) {
        Intrinsics.m151744j(lifecycle, "<this>");
        Lifecycle.Callbacks callbacks = new Lifecycle.Callbacks() { // from class: com.arkivanov.essenty.lifecycle.LifecycleExtKt$subscribe$1
            @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
            public void onCreate() {
                Function0 function6 = function0;
                if (function6 != null) {
                    function6.invoke();
                }
            }

            @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
            public void onDestroy() {
                Function0 function6 = function5;
                if (function6 != null) {
                    function6.invoke();
                }
            }

            @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
            public void onPause() {
                Function0 function6 = function3;
                if (function6 != null) {
                    function6.invoke();
                }
            }

            @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
            public void onResume() {
                Function0 function6 = function2;
                if (function6 != null) {
                    function6.invoke();
                }
            }

            @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
            public void onStart() {
                Function0 function6 = function1;
                if (function6 != null) {
                    function6.invoke();
                }
            }

            @Override // com.arkivanov.essenty.lifecycle.Lifecycle.Callbacks
            public void onStop() {
                Function0 function6 = function4;
                if (function6 != null) {
                    function6.invoke();
                }
            }
        };
        lifecycle.mo54882b(callbacks);
        return callbacks;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Lifecycle.Callbacks m55132b(Lifecycle lifecycle, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            function0 = null;
        }
        if ((i3 & 2) != 0) {
            function1 = null;
        }
        if ((i3 & 4) != 0) {
            function2 = null;
        }
        if ((i3 & 8) != 0) {
            function3 = null;
        }
        if ((i3 & 16) != 0) {
            function4 = null;
        }
        if ((i3 & 32) != 0) {
            function5 = null;
        }
        return m55131a(lifecycle, function0, function1, function2, function3, function4, function5);
    }
}
