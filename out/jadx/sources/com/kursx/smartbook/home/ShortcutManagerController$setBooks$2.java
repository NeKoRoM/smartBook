package com.kursx.smartbook.home;

import android.content.pm.ShortcutManager;
import com.bytedance.sdk.openadsdk.api.init.AbstractC6440a;
import com.bytedance.sdk.openadsdk.api.init.AbstractC6441b;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.home.ShortcutManagerController$setBooks$2", m151441f = "ShortcutManagerController.kt", m151442l = {}, m151443m = "invokeSuspend")
final class ShortcutManagerController$setBooks$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f109832l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ShortcutManagerController f109833m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ List f109834n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ShortcutManagerController$setBooks$2(ShortcutManagerController shortcutManagerController, List list, Continuation continuation) {
        super(2, continuation);
        this.f109833m = shortcutManagerController;
        this.f109834n = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ShortcutManagerController$setBooks$2(this.f109833m, this.f109834n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ShortcutManagerController$setBooks$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f109832l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        try {
            ShortcutManager shortcutManagerM58241a = AbstractC6441b.m58241a(this.f109833m.context.getSystemService(AbstractC6440a.m58240a()));
            if (shortcutManagerM58241a != null) {
                shortcutManagerM58241a.setDynamicShortcuts(this.f109834n);
            }
        } catch (NullPointerException e3) {
            e3.printStackTrace();
        } catch (SecurityException e4) {
            e4.printStackTrace();
        } catch (RuntimeException e5) {
            e5.printStackTrace();
        }
        return Unit.f175455a;
    }
}
