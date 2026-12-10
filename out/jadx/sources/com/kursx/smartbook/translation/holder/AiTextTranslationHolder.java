package com.kursx.smartbook.translation.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.view.ViewGroupKt;
import androidx.recyclerview.widget.RecyclerView;
import com.json.C13832nb;
import com.kursx.smartbook.common.Expects_androidKt;
import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.ServerImplKt;
import com.kursx.smartbook.server.exception.IOExtensionsKt;
import com.kursx.smartbook.server.exception.SmartBookHttpException;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.Splitter;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.UpdatesManager;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.preferences.TextPreferences;
import com.kursx.smartbook.shared.preferences.TextPreferencesKt;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.translation.R;
import com.kursx.smartbook.translation.databinding.ItemTextAiBinding;
import com.kursx.smartbook.translation.p224vm.TranslatorEffect;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 42\u00020\u0001:\u00015B\u0081\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\r2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u001d\u0010'\u001a\u00020\r2\u0006\u0010%\u001a\u00020\f2\u0006\u0010&\u001a\u00020\f¢\u0006\u0004\b'\u0010(R#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b8\u0006¢\u0006\f\n\u0004\b#\u0010)\u001a\u0004\b*\u0010+R\u0014\u0010\u001c\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102¨\u00066"}, m150671d2 = {"Lcom/kursx/smartbook/translation/holder/AiTextTranslationHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "translationPreferences", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lkotlinx/coroutines/flow/Flow;", "Lcom/kursx/smartbook/translation/vm/TranslatorEffect;", "effects", "Lkotlin/Function1;", "", "", "grammar", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/common/RemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/shared/UpdatesManager;", "updatesManager", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encrData", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "<init>", "(Landroid/view/ViewGroup;Lcom/kursx/smartbook/shared/preferences/TextPreferences;Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function1;Lcom/kursx/smartbook/shared/StringResource;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/common/RemoteConfig;Lcom/kursx/smartbook/shared/UpdatesManager;Lcom/kursx/smartbook/shared/EncrDataImpl;Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/shared/preferences/Colors;Lcom/kursx/smartbook/prefs/Preferences;)V", "", "isEnabled", "l", "(Z)V", "text", "language", "j", "(Ljava/lang/String;Ljava/lang/String;)V", "Lkotlin/jvm/functions/Function1;", "getGrammar", "()Lkotlin/jvm/functions/Function1;", "m", "Lcom/kursx/smartbook/shared/preferences/Colors;", C13832nb.f102296q, "Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/translation/databinding/ItemTextAiBinding;", "o", "Lcom/kursx/smartbook/translation/databinding/ItemTextAiBinding;", "binding", TtmlNode.TAG_P, "Companion", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AiTextTranslationHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Function1 grammar;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Colors colors;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final ItemTextAiBinding binding;

    /* JADX INFO: renamed from: com.kursx.smartbook.translation.holder.AiTextTranslationHolder$1 */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.translation.holder.AiTextTranslationHolder$1", m151441f = "AiTextTranslationHolder.kt", m151442l = {113}, m151443m = "invokeSuspend")
    static final class C159561 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f120489l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ Flow f120490m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ AiTextTranslationHolder f120491n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ Function1 f120492o;

        /* JADX INFO: renamed from: com.kursx.smartbook.translation.holder.AiTextTranslationHolder$1$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m150671d2 = {"<anonymous>", "", "effect", "Lcom/kursx/smartbook/translation/vm/TranslatorEffect;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "com.kursx.smartbook.translation.holder.AiTextTranslationHolder$1$1", m151441f = "AiTextTranslationHolder.kt", m151442l = {}, m151443m = "invokeSuspend")
        static final class AnonymousClass1 extends SuspendLambda implements Function2<TranslatorEffect, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            int f120493l;

            /* JADX INFO: renamed from: m */
            /* synthetic */ Object f120494m;

            /* JADX INFO: renamed from: n */
            final /* synthetic */ AiTextTranslationHolder f120495n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ Function1 f120496o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AiTextTranslationHolder aiTextTranslationHolder, Function1 function1, Continuation continuation) {
                super(2, continuation);
                this.f120495n = aiTextTranslationHolder;
                this.f120496o = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f120495n, this.f120496o, continuation);
                anonymousClass1.f120494m = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(TranslatorEffect translatorEffect, Continuation continuation) {
                return ((AnonymousClass1) create(translatorEffect, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.m151432f();
                if (this.f120493l != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
                TranslatorEffect translatorEffect = (TranslatorEffect) this.f120494m;
                this.f120495n.m110496l(true);
                if (translatorEffect instanceof TranslatorEffect.ShowAiError) {
                    this.f120495n.binding.f120263d.setText((CharSequence) this.f120496o.invoke(((TranslatorEffect.ShowAiError) translatorEffect).getE()));
                } else {
                    if (!(translatorEffect instanceof TranslatorEffect.ShowAiResponse)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.f120495n.binding.f120263d.setText(((TranslatorEffect.ShowAiResponse) translatorEffect).getCom.ironsource.cr.n java.lang.String());
                }
                return Unit.f175455a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C159561(Flow flow, AiTextTranslationHolder aiTextTranslationHolder, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.f120490m = flow;
            this.f120491n = aiTextTranslationHolder;
            this.f120492o = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C159561(this.f120490m, this.f120491n, this.f120492o, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C159561) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f120489l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Flow flow = this.f120490m;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f120491n, this.f120492o, null);
                this.f120489l = 1;
                if (FlowKt.m159110k(flow, anonymousClass1, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiTextTranslationHolder(ViewGroup parent, TextPreferences translationPreferences, final CoroutineScope coroutineScope, Flow effects, Function1 grammar, final StringResource stringResource, final NetworkManager networkManager, final RemoteConfig remoteConfig, final UpdatesManager updatesManager, final EncrDataImpl encrData, final Router router, Colors colors, Preferences prefs) {
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f119857n, parent, false));
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(translationPreferences, "translationPreferences");
        Intrinsics.m151744j(coroutineScope, "coroutineScope");
        Intrinsics.m151744j(effects, "effects");
        Intrinsics.m151744j(grammar, "grammar");
        Intrinsics.m151744j(stringResource, "stringResource");
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(updatesManager, "updatesManager");
        Intrinsics.m151744j(encrData, "encrData");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(prefs, "prefs");
        this.grammar = grammar;
        this.colors = colors;
        this.prefs = prefs;
        ItemTextAiBinding itemTextAiBindingM110246a = ItemTextAiBinding.m110246a(this.itemView);
        Intrinsics.m151743i(itemTextAiBindingM110246a, "bind(...)");
        this.binding = itemTextAiBindingM110246a;
        TextView response = itemTextAiBindingM110246a.f120263d;
        Intrinsics.m151743i(response, "response");
        TextPreferencesKt.m108915a(response, translationPreferences);
        BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C159561(effects, this, new Function1() { // from class: com.kursx.smartbook.translation.holder.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AiTextTranslationHolder.m110492h(stringResource, networkManager, remoteConfig, coroutineScope, encrData, updatesManager, router, (Throwable) obj);
            }
        }, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final String m110492h(StringResource stringResource, NetworkManager networkManager, RemoteConfig remoteConfig, CoroutineScope coroutineScope, EncrDataImpl encrDataImpl, UpdatesManager updatesManager, Router router, Throwable e3) {
        Intrinsics.m151744j(e3, "e");
        if (e3 instanceof IOException) {
            return IOExtensionsKt.m106298u((IOException) e3, stringResource, networkManager, remoteConfig);
        }
        if (!(e3 instanceof HttpException)) {
            String message = e3.getMessage();
            return message == null ? stringResource.invoke(com.kursx.smartbook.shared.R.string.f117566L7, new Object[0]) : message;
        }
        HttpException httpException = (HttpException) e3;
        Expects_androidKt.m101041c(new SmartBookHttpException(httpException, "ChatGptTextTranslationHolder"), null, 2, null);
        if (ServerImplKt.m106107d(httpException)) {
            BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new AiTextTranslationHolder$failureHandler$1$1(e3, encrDataImpl, updatesManager, router, null), 3, null);
        }
        return "Server error: " + httpException.m165455a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final void m110494k(AiTextTranslationHolder aiTextTranslationHolder, String str, View view) {
        aiTextTranslationHolder.m110496l(false);
        aiTextTranslationHolder.grammar.invoke(str);
    }

    /* JADX INFO: renamed from: j */
    public final void m110495j(String text, String language) {
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(language, "language");
        Splitter.Companion companion = Splitter.INSTANCE;
        List listM108507d = companion.m108507d(text, companion.m108506b(language));
        this.binding.f120261b.removeAllViews();
        int i3 = 0;
        for (Object obj : listM108507d) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            final String str = (String) obj;
            View viewInflate = LayoutInflater.from(ViewExtensionsKt.m108792m(this)).inflate(R.layout.f119861r, (ViewGroup) this.binding.f120261b, true);
            Intrinsics.m151742h(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            Object objC = SequencesKt.m157795C(ViewGroupKt.m28099b((ViewGroup) viewInflate));
            Intrinsics.m151742h(objC, "null cannot be cast to non-null type android.widget.Button");
            Button button = (Button) objC;
            button.setTextColor(this.colors.m108899c(ViewExtensionsKt.m108792m(this)));
            String string = listM108507d.size() == 1 ? ViewExtensionsKt.m108792m(this).getString(com.kursx.smartbook.shared.R.string.f117771i1) : ViewExtensionsKt.m108792m(this).getString(com.kursx.smartbook.shared.R.string.f117771i1) + " " + i4;
            Intrinsics.m151741g(string);
            button.setText(string);
            button.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.translation.holder.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AiTextTranslationHolder.m110494k(this.f120559b, str, view);
                }
            });
            i3 = i4;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m110496l(boolean isEnabled) {
        if (!isEnabled) {
            this.binding.f120263d.setText("");
        }
        ProgressBar progress = this.binding.f120262c;
        Intrinsics.m151743i(progress, "progress");
        progress.setVisibility(!isEnabled ? 0 : 8);
        TextView response = this.binding.f120263d;
        Intrinsics.m151743i(response, "response");
        response.setVisibility(isEnabled ? 0 : 8);
        LinearLayout grammar = this.binding.f120261b;
        Intrinsics.m151743i(grammar, "grammar");
        Iterator f180295a = ViewGroupKt.m28099b(grammar).getF180295a();
        while (f180295a.hasNext()) {
            ((View) f180295a.next()).setEnabled(isEnabled);
        }
    }
}
