package com.kursx.smartbook.known.words;

import android.content.Context;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.known.words.add.AddKnownWordsStore;
import com.kursx.smartbook.known.words.component.RootComponent;
import com.kursx.smartbook.prefs.SBKey;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n"}, m150671d2 = {"<anonymous>", "", "language"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.known.words.KnownWordsFragment$onCreateView$1$1$1$1$5$1", m151441f = "KnownWordsFragment.kt", m151442l = {182}, m151443m = "invokeSuspend")
final class KnownWordsFragment$onCreateView$1$1$1$1$5$1 extends SuspendLambda implements Function2<String, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: l */
    int f110694l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f110695m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ RootComponent.Child f110696n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ KnownWordsFragment f110697o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KnownWordsFragment$onCreateView$1$1$1$1$5$1(RootComponent.Child child, KnownWordsFragment knownWordsFragment, Continuation continuation) {
        super(2, continuation);
        this.f110696n = child;
        this.f110697o = knownWordsFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        KnownWordsFragment$onCreateView$1$1$1$1$5$1 knownWordsFragment$onCreateView$1$1$1$1$5$1 = new KnownWordsFragment$onCreateView$1$1$1$1$5$1(this.f110696n, this.f110697o, continuation);
        knownWordsFragment$onCreateView$1$1$1$1$5$1.f110695m = obj;
        return knownWordsFragment$onCreateView$1$1$1$1$5$1;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(String str, Continuation continuation) {
        return ((KnownWordsFragment$onCreateView$1$1$1$1$5$1) create(str, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f110694l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            String str = (String) this.f110695m;
            ((RootComponent.Child.AddKnownWords) this.f110696n).getComponent().m103773h(new AddKnownWordsStore.Intent.Loading(true));
            this.f110697o.language = str;
            KnownWordsFragment knownWordsFragment = this.f110697o;
            boolean zM104950k = this.f110697o.m103705e0().m104950k(SBKey.SETTINGS_SAVE_TO_SD.f112699c, false);
            Context contextRequireContext = this.f110697o.requireContext();
            Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
            knownWordsFragment.filesManager = new FilesManager(new DirectoriesManager(zM104950k, contextRequireContext));
            this.f110697o.fileChooser.m420a(Unit.f175455a);
            Channel channel = this.f110697o.dataChannel;
            this.f110694l = 1;
            obj = channel.mo158816G(this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        ((RootComponent.Child.AddKnownWords) this.f110696n).getComponent().m103773h(new AddKnownWordsStore.Intent.Loading(false));
        return obj;
    }
}
