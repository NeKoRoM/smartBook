package com.google.firebase.sessions.settings;

import androidx.content.preferences.core.MutablePreferences;
import androidx.content.preferences.core.Preferences;
import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u008a@"}, m150671d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "preferences", "Landroidx/datastore/preferences/core/MutablePreferences;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.google.firebase.sessions.settings.SettingsCache$updateConfigValue$2", m151441f = "SettingsCache.kt", m151442l = {}, m151443m = "invokeSuspend")
final class SettingsCache$updateConfigValue$2 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f92367l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f92368m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Object f92369n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Preferences.Key f92370o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ SettingsCache f92371p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SettingsCache$updateConfigValue$2(Object obj, Preferences.Key key, SettingsCache settingsCache, Continuation continuation) {
        super(2, continuation);
        this.f92369n = obj;
        this.f92370o = key;
        this.f92371p = settingsCache;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SettingsCache$updateConfigValue$2 settingsCache$updateConfigValue$2 = new SettingsCache$updateConfigValue$2(this.f92369n, this.f92370o, this.f92371p, continuation);
        settingsCache$updateConfigValue$2.f92368m = obj;
        return settingsCache$updateConfigValue$2;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(MutablePreferences mutablePreferences, Continuation continuation) {
        return ((SettingsCache$updateConfigValue$2) create(mutablePreferences, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f92367l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        MutablePreferences mutablePreferences = (MutablePreferences) this.f92368m;
        Object obj2 = this.f92369n;
        if (obj2 != null) {
            mutablePreferences.m29087j(this.f92370o, obj2);
        } else {
            mutablePreferences.m29086i(this.f92370o);
        }
        this.f92371p.m86834m(mutablePreferences);
        return Unit.f175455a;
    }
}
