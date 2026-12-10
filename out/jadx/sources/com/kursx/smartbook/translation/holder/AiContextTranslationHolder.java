package com.kursx.smartbook.translation.holder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.json.C13832nb;
import com.kursx.smartbook.common.Expects_androidKt;
import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.common.StringExtensions_androidKt;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.server.ServerImplKt;
import com.kursx.smartbook.server.exception.IOExtensionsKt;
import com.kursx.smartbook.server.exception.SmartBookHttpException;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.UpdatesManager;
import com.kursx.smartbook.shared.extensions.KotlinExtensionsKt;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.preferences.TextPreferences;
import com.kursx.smartbook.shared.preferences.TextPreferencesKt;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.translation.R;
import com.kursx.smartbook.translation.databinding.ItemContextAiBinding;
import com.kursx.smartbook.translation.p224vm.TranslatorEffect;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.serialization.internal.HashMapSerializer;
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 J2\u00020\u0001:\u0001KB\u0085\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\u0015\u0010,\u001a\u00020\r2\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-JQ\u00106\u001a\u00020\r2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020.2\u0006\u00101\u001a\u00020.2\u000e\u00103\u001a\n\u0012\u0004\u0012\u00020.\u0018\u0001022\b\u0010\u0014\u001a\u0004\u0018\u00010.2\b\u00104\u001a\u0004\u0018\u00010.2\u0006\u00105\u001a\u00020*¢\u0006\u0004\b6\u00107R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00108R\u0014\u0010;\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010:R\u0014\u0010?\u001a\u00020<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R \u0010D\u001a\u000e\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020A0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020F0E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006L"}, m150671d2 = {"Lcom/kursx/smartbook/translation/holder/AiContextTranslationHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/ViewGroup;", "parent", "Lcom/kursx/smartbook/shared/preferences/TextPreferences;", "translationPreferences", "translationsPreferences", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "Lkotlinx/coroutines/flow/Flow;", "Lcom/kursx/smartbook/translation/vm/TranslatorEffect;", "effects", "Lkotlin/Function0;", "", "synonyms", "examples", "definitions", "translatedDefinitions", "transcription", "explanation", "initialForm", "grammar", "etymology", "translatedEtymology", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/common/RemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/shared/UpdatesManager;", "updatesManager", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encrData", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "<init>", "(Landroid/view/ViewGroup;Lcom/kursx/smartbook/shared/preferences/TextPreferences;Lcom/kursx/smartbook/shared/preferences/TextPreferences;Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lcom/kursx/smartbook/shared/StringResource;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/common/RemoteConfig;Lcom/kursx/smartbook/shared/UpdatesManager;Lcom/kursx/smartbook/shared/EncrDataImpl;Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/shared/preferences/Colors;Lcom/kursx/smartbook/prefs/Preferences;)V", "", "isEnabled", "m", "(Z)V", "", "text", "translation", "translations", "", "transcriptions", "context", "isShort", "l", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;Z)V", "Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/kursx/smartbook/translation/databinding/ItemContextAiBinding;", "Lcom/kursx/smartbook/translation/databinding/ItemContextAiBinding;", "binding", "Lkotlinx/serialization/json/Json;", C13832nb.f102296q, "Lkotlinx/serialization/json/Json;", "json", "Ljava/util/HashMap;", "", "o", "Ljava/util/HashMap;", "clicks", "", "Landroid/widget/Button;", TtmlNode.TAG_P, "Ljava/util/List;", "buttons", CampaignEx.JSON_KEY_AD_Q, "Companion", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AiContextTranslationHolder extends RecyclerView.ViewHolder {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final ItemContextAiBinding binding;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Json json;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final HashMap clicks;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final List buttons;

    /* JADX INFO: renamed from: com.kursx.smartbook.translation.holder.AiContextTranslationHolder$4 */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.translation.holder.AiContextTranslationHolder$4", m151441f = "AiContextTranslationHolder.kt", m151442l = {188}, m151443m = "invokeSuspend")
    static final class C159554 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f120454l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ Flow f120455m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ AiContextTranslationHolder f120456n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ Function1 f120457o;

        /* JADX INFO: renamed from: com.kursx.smartbook.translation.holder.AiContextTranslationHolder$4$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m150671d2 = {"<anonymous>", "", "effect", "Lcom/kursx/smartbook/translation/vm/TranslatorEffect;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "com.kursx.smartbook.translation.holder.AiContextTranslationHolder$4$1", m151441f = "AiContextTranslationHolder.kt", m151442l = {}, m151443m = "invokeSuspend")
        static final class AnonymousClass1 extends SuspendLambda implements Function2<TranslatorEffect, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            int f120458l;

            /* JADX INFO: renamed from: m */
            /* synthetic */ Object f120459m;

            /* JADX INFO: renamed from: n */
            final /* synthetic */ AiContextTranslationHolder f120460n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ Function1 f120461o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AiContextTranslationHolder aiContextTranslationHolder, Function1 function1, Continuation continuation) {
                super(2, continuation);
                this.f120460n = aiContextTranslationHolder;
                this.f120461o = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f120460n, this.f120461o, continuation);
                anonymousClass1.f120459m = obj;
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
                if (this.f120458l != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
                TranslatorEffect translatorEffect = (TranslatorEffect) this.f120459m;
                this.f120460n.m110485m(true);
                if (translatorEffect instanceof TranslatorEffect.ShowAiError) {
                    this.f120460n.binding.f120240i.setText((CharSequence) this.f120461o.invoke(((TranslatorEffect.ShowAiError) translatorEffect).getE()));
                } else {
                    if (!(translatorEffect instanceof TranslatorEffect.ShowAiResponse)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.f120460n.binding.f120240i.setText(((TranslatorEffect.ShowAiResponse) translatorEffect).getCom.ironsource.cr.n java.lang.String());
                }
                return Unit.f175455a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C159554(Flow flow, AiContextTranslationHolder aiContextTranslationHolder, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.f120455m = flow;
            this.f120456n = aiContextTranslationHolder;
            this.f120457o = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C159554(this.f120455m, this.f120456n, this.f120457o, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C159554) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f120454l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Flow flow = this.f120455m;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f120456n, this.f120457o, null);
                this.f120454l = 1;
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
    public AiContextTranslationHolder(ViewGroup parent, TextPreferences textPreferences, TextPreferences textPreferences2, final CoroutineScope coroutineScope, Flow effects, Function0 synonyms, Function0 examples, Function0 definitions, Function0 translatedDefinitions, Function0 transcription, Function0 explanation, Function0 initialForm, Function0 grammar, Function0 etymology, Function0 translatedEtymology, final StringResource stringResource, final NetworkManager networkManager, final RemoteConfig remoteConfig, final UpdatesManager updatesManager, final EncrDataImpl encrData, final Router router, Colors colors, Preferences prefs) {
        TextPreferences textPreferencesM108910b;
        super(LayoutInflater.from(parent.getContext()).inflate(R.layout.f119852i, parent, false));
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(coroutineScope, "coroutineScope");
        Intrinsics.m151744j(effects, "effects");
        Intrinsics.m151744j(synonyms, "synonyms");
        Intrinsics.m151744j(examples, "examples");
        Intrinsics.m151744j(definitions, "definitions");
        Intrinsics.m151744j(translatedDefinitions, "translatedDefinitions");
        Intrinsics.m151744j(transcription, "transcription");
        Intrinsics.m151744j(explanation, "explanation");
        Intrinsics.m151744j(initialForm, "initialForm");
        Intrinsics.m151744j(grammar, "grammar");
        Intrinsics.m151744j(etymology, "etymology");
        Intrinsics.m151744j(translatedEtymology, "translatedEtymology");
        Intrinsics.m151744j(stringResource, "stringResource");
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(updatesManager, "updatesManager");
        Intrinsics.m151744j(encrData, "encrData");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(prefs, "prefs");
        this.prefs = prefs;
        ItemContextAiBinding itemContextAiBindingM110238a = ItemContextAiBinding.m110238a(this.itemView);
        Intrinsics.m151743i(itemContextAiBindingM110238a, "bind(...)");
        this.binding = itemContextAiBindingM110238a;
        this.json = JsonKt.m160446b(null, new Function1() { // from class: com.kursx.smartbook.translation.holder.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AiContextTranslationHolder.m110482n((JsonBuilder) obj);
            }
        }, 1, null);
        SBKey.AI_BUTTONS_CLICKS ai_buttons_clicks = SBKey.AI_BUTTONS_CLICKS.f112568c;
        Type typeM87432d = new TypeToken<HashMap<String, Integer>>() { // from class: com.kursx.smartbook.translation.holder.AiContextTranslationHolder$special$$inlined$getJson$1
        }.m87432d();
        String strM104958u = prefs.m104958u(ai_buttons_clicks);
        HashMap map = (HashMap) (strM104958u != null ? new Gson().m87083n(strM104958u, typeM87432d) : null);
        this.clicks = map == null ? new HashMap() : map;
        TextView translation = itemContextAiBindingM110238a.f120245n;
        Intrinsics.m151743i(translation, "translation");
        TextPreferencesKt.m108915a(translation, textPreferences);
        TextView translations = itemContextAiBindingM110238a.f120246o;
        Intrinsics.m151743i(translations, "translations");
        if (textPreferences2 != null) {
            Float size = textPreferences2.getSize();
            textPreferencesM108910b = TextPreferences.m108910b(textPreferences2, null, null, size != null ? Float.valueOf(size.floatValue() * 0.8f) : null, 3, null);
        } else {
            textPreferencesM108910b = null;
        }
        TextPreferencesKt.m108915a(translations, textPreferencesM108910b);
        TextView response = itemContextAiBindingM110238a.f120240i;
        Intrinsics.m151743i(response, "response");
        TextPreferencesKt.m108915a(response, textPreferences);
        List<Triple> listK1 = ArraysKt.m150985k1(new Triple[]{new Triple(itemContextAiBindingM110238a.f120241j, synonyms, "synonyms"), new Triple(itemContextAiBindingM110238a.f120235d, examples, "examples"), new Triple(itemContextAiBindingM110238a.f120233b, definitions, "definition"), new Triple(itemContextAiBindingM110238a.f120243l, translatedDefinitions, "translated_definition"), new Triple(itemContextAiBindingM110238a.f120242k, transcription, "transcription"), new Triple(itemContextAiBindingM110238a.f120236e, explanation, "explanation"), new Triple(itemContextAiBindingM110238a.f120238g, initialForm, "initial_form"), new Triple(itemContextAiBindingM110238a.f120237f, grammar, "grammar"), new Triple(itemContextAiBindingM110238a.f120234c, etymology, "etymology"), new Triple(itemContextAiBindingM110238a.f120244m, translatedEtymology, "translated_etymology")}, new Comparator() { // from class: com.kursx.smartbook.translation.holder.AiContextTranslationHolder$special$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                Integer num = (Integer) this.f120467b.clicks.get(((Triple) obj).m150703i());
                Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : 0);
                Integer num2 = (Integer) this.f120467b.clicks.get(((Triple) obj2).m150703i());
                return ComparisonsKt.m151394d(numValueOf, Integer.valueOf(num2 != null ? num2.intValue() : 0));
            }
        });
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listK1, 10));
        for (Triple triple : listK1) {
            Object first = triple.getFirst();
            Intrinsics.m151743i(first, "component1(...)");
            Button button = (Button) first;
            final Function0 function0 = (Function0) triple.getSecond();
            final String str = (String) triple.getThird();
            ViewParent parent2 = button.getParent();
            Intrinsics.m151742h(parent2, "null cannot be cast to non-null type android.widget.LinearLayout");
            LinearLayout linearLayout = (LinearLayout) parent2;
            linearLayout.removeView(button);
            linearLayout.addView(button, 0);
            button.setTextColor(colors.m108899c(ViewExtensionsKt.m108792m(this)));
            button.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.translation.holder.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AiContextTranslationHolder.m110483o(this.f120549b, str, function0, view);
                }
            });
            arrayList.add(button);
        }
        this.buttons = arrayList;
        BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new C159554(effects, this, new Function1() { // from class: com.kursx.smartbook.translation.holder.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AiContextTranslationHolder.m110479i(stringResource, networkManager, remoteConfig, coroutineScope, encrData, updatesManager, router, (Throwable) obj);
            }
        }, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final String m110479i(StringResource stringResource, NetworkManager networkManager, RemoteConfig remoteConfig, CoroutineScope coroutineScope, EncrDataImpl encrDataImpl, UpdatesManager updatesManager, Router router, Throwable e3) {
        Intrinsics.m151744j(e3, "e");
        if (e3 instanceof IOException) {
            return IOExtensionsKt.m106298u((IOException) e3, stringResource, networkManager, remoteConfig);
        }
        if (!(e3 instanceof HttpException)) {
            String message = e3.getMessage();
            return message == null ? stringResource.invoke(com.kursx.smartbook.shared.R.string.f117566L7, new Object[0]) : message;
        }
        HttpException httpException = (HttpException) e3;
        Expects_androidKt.m101041c(new SmartBookHttpException(httpException, "ChatGptContextTranslationHolder"), null, 2, null);
        if (ServerImplKt.m106107d(httpException)) {
            BuildersKt__Builders_commonKt.m158294d(coroutineScope, null, null, new AiContextTranslationHolder$failureHandler$1$1(e3, encrDataImpl, updatesManager, router, null), 3, null);
        }
        return "Server error: " + httpException.m165455a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final Unit m110482n(JsonBuilder Json) {
        Intrinsics.m151744j(Json, "$this$Json");
        Json.m160385f(true);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final void m110483o(AiContextTranslationHolder aiContextTranslationHolder, String str, Function0 function0, View view) {
        HashMap map = aiContextTranslationHolder.clicks;
        map.put(str, Integer.valueOf(KotlinExtensionsKt.m108753h((Integer) map.get(str)) + 1));
        Preferences preferences = aiContextTranslationHolder.prefs;
        SBKey.AI_BUTTONS_CLICKS ai_buttons_clicks = SBKey.AI_BUTTONS_CLICKS.f112568c;
        Json json = aiContextTranslationHolder.json;
        HashMap map2 = aiContextTranslationHolder.clicks;
        json.getSerializersModule();
        preferences.m104931C(ai_buttons_clicks, json.mo159884c(new HashMapSerializer(StringSerializer.f182747a, IntSerializer.f182680a), map2));
        aiContextTranslationHolder.m110485m(false);
        function0.invoke();
    }

    /* JADX INFO: renamed from: l */
    public final void m110484l(String text, String translation, String translations, Set transcriptions, String initialForm, String context, boolean isShort) {
        String string;
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(translation, "translation");
        Intrinsics.m151744j(translations, "translations");
        if (Intrinsics.m151739e(StringsKt.m158044o1(translation).toString(), StringsKt.m158044o1(translations).toString()) || translations.length() == 0) {
            TextView translations2 = this.binding.f120246o;
            Intrinsics.m151743i(translations2, "translations");
            ViewExtensionsKt.m108795p(translations2);
        } else {
            TextView translations3 = this.binding.f120246o;
            Intrinsics.m151743i(translations3, "translations");
            ViewExtensionsKt.m108797r(translations3);
        }
        this.binding.f120246o.setText(StringExtensionsKt.m108767f(translations));
        this.binding.f120245n.setText(StringExtensionsKt.m108767f(translation));
        Button transcription = this.binding.f120242k;
        Intrinsics.m151743i(transcription, "transcription");
        Set set = transcriptions;
        boolean z2 = true;
        transcription.setVisibility((set == null || set.isEmpty()) && StringsKt.m157995O0(text, new String[]{" "}, false, 0, 6, null).size() <= 5 ? 0 : 8);
        Button initialForm2 = this.binding.f120238g;
        Intrinsics.m151743i(initialForm2, "initialForm");
        initialForm2.setVisibility((initialForm == null || !isShort) && StringExtensions_androidKt.m101054a(text) ? 0 : 8);
        Button synonyms = this.binding.f120241j;
        Intrinsics.m151743i(synonyms, "synonyms");
        synonyms.setVisibility(StringExtensions_androidKt.m101054a(text) ? 0 : 8);
        Button etymology = this.binding.f120234c;
        Intrinsics.m151743i(etymology, "etymology");
        etymology.setVisibility(StringExtensions_androidKt.m101054a(text) ? 0 : 8);
        Button translatedEtymology = this.binding.f120244m;
        Intrinsics.m151743i(translatedEtymology, "translatedEtymology");
        translatedEtymology.setVisibility(StringExtensions_androidKt.m101054a(text) ? 0 : 8);
        Button explanation = this.binding.f120236e;
        Intrinsics.m151743i(explanation, "explanation");
        explanation.setVisibility(!(context == null || context.length() == 0) ? 0 : 8);
        Button grammar = this.binding.f120237f;
        Intrinsics.m151743i(grammar, "grammar");
        Character chB1 = StringsKt.m158066B1(text);
        if (KotlinExtensionsKt.m108754i((chB1 == null || (string = chB1.toString()) == null) ? null : Boolean.valueOf(new Regex("\\p{L}").m157911i(string))) && StringsKt.m157995O0(text, new String[]{" "}, false, 0, 6, null).size() <= 3) {
            z2 = false;
        }
        grammar.setVisibility(z2 ? 0 : 8);
    }

    /* JADX INFO: renamed from: m */
    public final void m110485m(boolean isEnabled) {
        if (!isEnabled) {
            this.binding.f120240i.setText("");
        }
        ProgressBar progress = this.binding.f120239h;
        Intrinsics.m151743i(progress, "progress");
        progress.setVisibility(!isEnabled ? 0 : 8);
        TextView response = this.binding.f120240i;
        Intrinsics.m151743i(response, "response");
        response.setVisibility(isEnabled ? 0 : 8);
        Iterator it = this.buttons.iterator();
        while (it.hasNext()) {
            ((Button) it.next()).setEnabled(isEnabled);
        }
    }
}
