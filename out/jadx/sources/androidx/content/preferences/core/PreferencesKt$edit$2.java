package androidx.content.preferences.core;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@"}, m150671d2 = {"<anonymous>", "Landroidx/datastore/preferences/core/Preferences;", "it"}, m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.datastore.preferences.core.PreferencesKt$edit$2", m151441f = "Preferences.kt", m151442l = {329}, m151443m = "invokeSuspend")
final class PreferencesKt$edit$2 extends SuspendLambda implements Function2<Preferences, Continuation<? super Preferences>, Object> {

    /* JADX INFO: renamed from: l */
    int f36564l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f36565m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Function2 f36566n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PreferencesKt$edit$2(Function2 function2, Continuation continuation) {
        super(2, continuation);
        this.f36566n = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        PreferencesKt$edit$2 preferencesKt$edit$2 = new PreferencesKt$edit$2(this.f36566n, continuation);
        preferencesKt$edit$2.f36565m = obj;
        return preferencesKt$edit$2;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Preferences preferences, Continuation continuation) {
        return ((PreferencesKt$edit$2) create(preferences, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f36564l;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            MutablePreferences mutablePreferences = (MutablePreferences) this.f36565m;
            ResultKt.m150695b(obj);
            return mutablePreferences;
        }
        ResultKt.m150695b(obj);
        MutablePreferences mutablePreferencesM29092c = ((Preferences) this.f36565m).m29092c();
        Function2 function2 = this.f36566n;
        this.f36565m = mutablePreferencesM29092c;
        this.f36564l = 1;
        return function2.invoke(mutablePreferencesM29092c, this) == objF ? objF : mutablePreferencesM29092c;
    }
}
