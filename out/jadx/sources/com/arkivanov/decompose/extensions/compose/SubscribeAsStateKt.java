package com.arkivanov.decompose.extensions.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import com.arkivanov.decompose.Cancellation;
import com.arkivanov.decompose.value.Value;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a9\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00022\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m150671d2 = {"", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/arkivanov/decompose/value/Value;", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "policy", "Landroidx/compose/runtime/State;", "a", "(Lcom/arkivanov/decompose/value/Value;Landroidx/compose/runtime/SnapshotMutationPolicy;Landroidx/compose/runtime/Composer;II)Landroidx/compose/runtime/State;", "extensions-compose_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class SubscribeAsStateKt {
    /* JADX INFO: renamed from: a */
    public static final State m54659a(final Value value, SnapshotMutationPolicy snapshotMutationPolicy, Composer composer, int i3, int i4) {
        Intrinsics.m151744j(value, "<this>");
        composer.mo14908K(-220138742);
        if ((i4 & 1) != 0) {
            snapshotMutationPolicy = SnapshotStateKt.m15834q();
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-220138742, i3, -1, "com.arkivanov.decompose.extensions.compose.subscribeAsState (SubscribeAsState.kt:18)");
        }
        composer.mo14908K(-1780314181);
        boolean zMo14935p = composer.mo14935p(value) | composer.mo14935p(snapshotMutationPolicy);
        Object objMo14909L = composer.mo14909L();
        if (zMo14935p || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = SnapshotStateKt.m15826i(value.mo55076a(), snapshotMutationPolicy);
            composer.mo14902E(objMo14909L);
        }
        final MutableState mutableState = (MutableState) objMo14909L;
        composer.mo14919V();
        EffectsKt.m15217b(value, new Function1<DisposableEffectScope, DisposableEffectResult>() { // from class: com.arkivanov.decompose.extensions.compose.SubscribeAsStateKt$subscribeAsState$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final DisposableEffectResult invoke(DisposableEffectScope DisposableEffect) {
                Intrinsics.m151744j(DisposableEffect, "$this$DisposableEffect");
                Value value2 = value;
                final MutableState mutableState2 = mutableState;
                final Cancellation cancellationMo55077b = value2.mo55077b(new Function1<Object, Unit>() { // from class: com.arkivanov.decompose.extensions.compose.SubscribeAsStateKt$subscribeAsState$1$disposable$1
                    {
                        super(1);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m54661b(Object it) {
                        Intrinsics.m151744j(it, "it");
                        mutableState2.setValue(it);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        m54661b(obj);
                        return Unit.f175455a;
                    }
                });
                return new DisposableEffectResult() { // from class: com.arkivanov.decompose.extensions.compose.SubscribeAsStateKt$subscribeAsState$1$invoke$$inlined$onDispose$1
                    @Override // androidx.compose.runtime.DisposableEffectResult
                    public void dispose() {
                        cancellationMo55077b.cancel();
                    }
                };
            }
        }, composer, 8);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14919V();
        return mutableState;
    }
}
