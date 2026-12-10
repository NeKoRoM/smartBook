package com.kursx.smartbook.settings.translators;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.Fragment;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.p507navigation.fragment.FragmentKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.afollestad.materialdialogs.MaterialDialog;
import com.json.C13832nb;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.AutomaticTextTranslatorKt;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.settings.databinding.FragmentTranslatorsBinding;
import com.kursx.smartbook.settings.translators.p221vm.TranslatorsViewModel;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.DialogBuilder;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.QuestionLinksImpl;
import com.kursx.smartbook.shared.extensions.KotlinExtensionsKt;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.translation.TranslatorExtensionsKt;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.ads.metadata.InAppPurchaseMetaData;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000e\u0010\u0003J!\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\"\u0010\u001c\u001a\u00020\u00158\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u00104\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010<\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010D\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001b\u0010J\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\"\u0010R\u001a\u00020K8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u001b\u0010X\u001a\u00020S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W¨\u0006Y"}, m150671d2 = {"Lcom/kursx/smartbook/settings/translators/TranslatorsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "n0", "", "withDialog", "u0", "(Z)V", "", InAppPurchaseMetaData.KEY_PRODUCT_ID, "t0", "(Ljava/lang/String;)V", "m0", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/settings/translators/TranslatorsAdapter;", "h", "Lcom/kursx/smartbook/settings/translators/TranslatorsAdapter;", "e0", "()Lcom/kursx/smartbook/settings/translators/TranslatorsAdapter;", "setAdapter", "(Lcom/kursx/smartbook/settings/translators/TranslatorsAdapter;)V", "adapter", "Lcom/kursx/smartbook/shared/routing/Router;", "i", "Lcom/kursx/smartbook/shared/routing/Router;", "k0", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/shared/QuestionLinksImpl;", "j", "Lcom/kursx/smartbook/shared/QuestionLinksImpl;", "j0", "()Lcom/kursx/smartbook/shared/QuestionLinksImpl;", "setQuestionLinks", "(Lcom/kursx/smartbook/shared/QuestionLinksImpl;)V", "questionLinks", "Lcom/kursx/smartbook/prefs/Preferences;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/prefs/Preferences;", "i0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPreferences", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "preferences", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "l", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "g0", "()Lcom/kursx/smartbook/shared/EncrDataImpl;", "setEncrData", "(Lcom/kursx/smartbook/shared/EncrDataImpl;)V", "encrData", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "m", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "getPurchasesChecker", "()Lcom/kursx/smartbook/shared/PurchasesChecker;", "setPurchasesChecker", "(Lcom/kursx/smartbook/shared/PurchasesChecker;)V", "purchasesChecker", "Lcom/kursx/smartbook/settings/databinding/FragmentTranslatorsBinding;", C13832nb.f102296q, "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "f0", "()Lcom/kursx/smartbook/settings/databinding/FragmentTranslatorsBinding;", "binding", "Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModel$Factory;", "o", "Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModel$Factory;", "h0", "()Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModel$Factory;", "setFactory", "(Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModel$Factory;)V", "factory", "Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModel;", TtmlNode.TAG_P, "Lkotlin/Lazy;", "l0", "()Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModel;", "viewModel", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class TranslatorsFragment extends Hilt_TranslatorsFragment {

    /* JADX INFO: renamed from: q */
    static final /* synthetic */ KProperty[] f116661q = {Reflection.m151775j(new PropertyReference1Impl(TranslatorsFragment.class, "binding", "getBinding()Lcom/kursx/smartbook/settings/databinding/FragmentTranslatorsBinding;", 0))};

    /* JADX INFO: renamed from: r */
    public static final int f116662r = 8;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public TranslatorsAdapter adapter;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public QuestionLinksImpl questionLinks;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Preferences preferences;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public EncrDataImpl encrData;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public TranslatorsViewModel.Factory factory;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final Lazy viewModel;

    public TranslatorsFragment() {
        super(R.layout.f115434u);
        this.binding = FragmentViewBindings.m42712e(this, new Function1<TranslatorsFragment, FragmentTranslatorsBinding>() { // from class: com.kursx.smartbook.settings.translators.TranslatorsFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return FragmentTranslatorsBinding.m107226a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
        this.viewModel = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.settings.translators.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TranslatorsFragment.m107783w0(this.f116855b);
            }
        });
    }

    /* JADX INFO: renamed from: f0 */
    private final FragmentTranslatorsBinding m107771f0() {
        return (FragmentTranslatorsBinding) this.binding.getValue(this, f116661q[0]);
    }

    /* JADX INFO: renamed from: l0 */
    private final TranslatorsViewModel m107772l0() {
        return (TranslatorsViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public final void m107773m0() {
        m107784e0().notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: n0 */
    private final void m107774n0() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(viewLifecycleOwner), EmptyCoroutineContext.f175698b, null, new C15560x5e1bad8a(m107772l0().getEffects(), null, this), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public static final boolean m107775o0(TranslatorsFragment translatorsFragment, MenuItem it) {
        Intrinsics.m151744j(it, "it");
        translatorsFragment.m107784e0().m107756l(!translatorsFragment.m107784e0().getSetting());
        translatorsFragment.m107773m0();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p0 */
    public static final void m107776p0(TranslatorsFragment translatorsFragment, View view) {
        if (FragmentKt.m39021a(translatorsFragment).m38631X()) {
            return;
        }
        translatorsFragment.requireActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q0 */
    public static final void m107777q0(TranslatorsFragment translatorsFragment, View view) {
        FragmentKt.m39021a(translatorsFragment).m38627Q(R.id.f115346c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public static final void m107778r0(TranslatorsFragment translatorsFragment, View view) {
        ClipData.Item itemAt;
        CharSequence text;
        Object systemService = translatorsFragment.requireContext().getSystemService("clipboard");
        Intrinsics.m151742h(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipData primaryClip = ((ClipboardManager) systemService).getPrimaryClip();
        if (primaryClip == null || (itemAt = primaryClip.getItemAt(0)) == null || (text = itemAt.getText()) == null) {
            return;
        }
        translatorsFragment.m107771f0().f116100i.setText(text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s0 */
    public static final void m107779s0(TranslatorsFragment translatorsFragment, View view) {
        ClipData.Item itemAt;
        CharSequence text;
        Object systemService = translatorsFragment.requireContext().getSystemService("clipboard");
        Intrinsics.m151742h(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ClipData primaryClip = ((ClipboardManager) systemService).getPrimaryClip();
        if (primaryClip == null || (itemAt = primaryClip.getItemAt(0)) == null || (text = itemAt.getText()) == null) {
            return;
        }
        translatorsFragment.m107771f0().f116096e.setText(text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t0 */
    public final void m107780t0(String productId) {
        Router.DefaultImpls.m108934c(m107789k0(), new DestinationActivity.Store(productId), null, requireActivity() instanceof TranslatorsActivity, false, null, 26, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u0 */
    public final void m107781u0(boolean withDialog) {
        String id;
        String str;
        MaterialDialog materialDialogM43401q;
        String strM108249d = m107785g0().m108249d();
        String str2 = null;
        final Translator translatorM102627a = strM108249d != null ? Translator.INSTANCE.m102627a(strM108249d) : null;
        Preferences preferencesM107787i0 = m107787i0();
        if (translatorM102627a == null || (id = translatorM102627a.getId()) == null) {
            id = TextTranslator.Text.getId();
        }
        Pair pairM106029a = AutomaticTextTranslatorKt.m106029a(preferencesM107787i0, id);
        String str3 = (String) pairM106029a.getFirst();
        String str4 = (String) pairM106029a.getSecond();
        m107771f0().f116100i.setText(str3);
        m107771f0().f116096e.setText(str4);
        Translator.Companion companion = Translator.INSTANCE;
        boolean zJ0 = CollectionsKt.m151126j0(companion.m102632f(), translatorM102627a);
        boolean zJ1 = CollectionsKt.m151126j0(SetsKt.m151248k(companion.m102632f(), TextTranslator.DeepL), translatorM102627a);
        EditText token = m107771f0().f116100i;
        Intrinsics.m151743i(token, "token");
        token.setVisibility(zJ0 ? 0 : 8);
        EditText model = m107771f0().f116096e;
        Intrinsics.m151743i(model, "model");
        model.setVisibility(zJ1 ? 0 : 8);
        ImageView pasteToken = m107771f0().f116098g;
        Intrinsics.m151743i(pasteToken, "pasteToken");
        pasteToken.setVisibility(zJ0 ? 0 : 8);
        ImageView pasteModel = m107771f0().f116097f;
        Intrinsics.m151743i(pasteModel, "pasteModel");
        pasteModel.setVisibility(zJ1 ? 0 : 8);
        EditText editText = m107771f0().f116100i;
        if (translatorM102627a != null) {
            str = getString(TranslatorExtensionsKt.m110173b(translatorM102627a)) + " API Token";
        } else {
            str = null;
        }
        editText.setHint(str);
        EditText editText2 = m107771f0().f116096e;
        if (translatorM102627a != null) {
            str2 = getString(TranslatorExtensionsKt.m110173b(translatorM102627a)) + " Model";
        }
        editText2.setHint(str2);
        if (!withDialog || translatorM102627a == null) {
            return;
        }
        String str5 = "To use this translation feature, you should get an API token from the " + getString(TranslatorExtensionsKt.m110173b(translatorM102627a)) + " website. ";
        DialogBuilder dialogBuilder = DialogBuilder.f117290a;
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        MaterialDialog materialDialogM108236g = dialogBuilder.m108236g(contextRequireContext, str5);
        if (materialDialogM108236g == null || (materialDialogM43401q = MaterialDialog.m43401q(materialDialogM108236g, Integer.valueOf(com.kursx.smartbook.shared.R.string.f117780j1), null, new Function1() { // from class: com.kursx.smartbook.settings.translators.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TranslatorsFragment.m107782v0(translatorM102627a, this, (MaterialDialog) obj);
            }
        }, 2, null)) == null) {
            return;
        }
        materialDialogM43401q.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v0 */
    public static final Unit m107782v0(Translator translator, TranslatorsFragment translatorsFragment, MaterialDialog it) {
        String strMo101049a;
        Intrinsics.m151744j(it, "it");
        if (translator == TextTranslator.DeepL) {
            strMo101049a = translatorsFragment.m107788j0().mo101049a("deepl_token");
            if (strMo101049a == null) {
                strMo101049a = "https://www.deepl.com/en/pro-api#api-pricing";
            }
        } else if (translator == TextTranslator.ChatGpt) {
            strMo101049a = translatorsFragment.m107788j0().mo101049a("chat_gpt_token");
            if (strMo101049a == null) {
                strMo101049a = "https://platform.openai.com/api-keys";
            }
        } else if (translator == TextTranslator.Claude) {
            strMo101049a = translatorsFragment.m107788j0().mo101049a("claude_token");
            if (strMo101049a == null) {
                strMo101049a = "https://console.anthropic.com/settings/keys";
            }
        } else {
            if (translator != TextTranslator.OpenRouter) {
                throw new IllegalArgumentException("Unknown auto translator " + translator);
            }
            strMo101049a = translatorsFragment.m107788j0().mo101049a("open_router_token");
            if (strMo101049a == null) {
                strMo101049a = "https://openrouter.ai/settings/keys";
            }
        }
        Router.DefaultImpls.m108933b(translatorsFragment.m107789k0(), strMo101049a, null, 2, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w0 */
    public static final TranslatorsViewModel m107783w0(TranslatorsFragment translatorsFragment) {
        return translatorsFragment.m107786h0().mo99714a();
    }

    /* JADX INFO: renamed from: e0 */
    public final TranslatorsAdapter m107784e0() {
        TranslatorsAdapter translatorsAdapter = this.adapter;
        if (translatorsAdapter != null) {
            return translatorsAdapter;
        }
        Intrinsics.m151734B("adapter");
        return null;
    }

    /* JADX INFO: renamed from: g0 */
    public final EncrDataImpl m107785g0() {
        EncrDataImpl encrDataImpl = this.encrData;
        if (encrDataImpl != null) {
            return encrDataImpl;
        }
        Intrinsics.m151734B("encrData");
        return null;
    }

    /* JADX INFO: renamed from: h0 */
    public final TranslatorsViewModel.Factory m107786h0() {
        TranslatorsViewModel.Factory factory = this.factory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.m151734B("factory");
        return null;
    }

    /* JADX INFO: renamed from: i0 */
    public final Preferences m107787i0() {
        Preferences preferences = this.preferences;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("preferences");
        return null;
    }

    /* JADX INFO: renamed from: j0 */
    public final QuestionLinksImpl m107788j0() {
        QuestionLinksImpl questionLinksImpl = this.questionLinks;
        if (questionLinksImpl != null) {
            return questionLinksImpl;
        }
        Intrinsics.m151734B("questionLinks");
        return null;
    }

    /* JADX INFO: renamed from: k0 */
    public final Router m107789k0() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        m107771f0().f116101j.getMenu().findItem(R.id.f115340a).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.kursx.smartbook.settings.translators.b
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return TranslatorsFragment.m107775o0(this.f116682a, menuItem);
            }
        });
        m107771f0().f116098g.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.settings.translators.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TranslatorsFragment.m107778r0(this.f116683b, view2);
            }
        });
        m107771f0().f116097f.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.settings.translators.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TranslatorsFragment.m107779s0(this.f116850b, view2);
            }
        });
        EditText token = m107771f0().f116100i;
        Intrinsics.m151743i(token, "token");
        token.addTextChangedListener(new TextWatcher() { // from class: com.kursx.smartbook.settings.translators.TranslatorsFragment$onViewCreated$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s2) {
                String strM108249d = this.f116678b.m107785g0().m108249d();
                if (strM108249d != null) {
                    AutomaticTextTranslatorKt.m106031c(this.f116678b.m107787i0(), strM108249d, StringsKt.m158044o1(String.valueOf(s2)).toString());
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }
        });
        EditText model = m107771f0().f116096e;
        Intrinsics.m151743i(model, "model");
        model.addTextChangedListener(new TextWatcher() { // from class: com.kursx.smartbook.settings.translators.TranslatorsFragment$onViewCreated$$inlined$addTextChangedListener$default$2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s2) {
                String strM108249d = this.f116679b.m107785g0().m108249d();
                if (strM108249d != null) {
                    AutomaticTextTranslatorKt.m106030b(this.f116679b.m107787i0(), strM108249d, StringsKt.m158044o1(String.valueOf(s2)).toString());
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }
        });
        m107781u0(false);
        m107784e0().m107757m(m107772l0().getItems());
        m107771f0().f116101j.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.settings.translators.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TranslatorsFragment.m107776p0(this.f116851b, view2);
            }
        });
        m107771f0().f116099h.setLayoutManager(new LinearLayoutManager(requireContext()));
        m107771f0().f116099h.setAdapter(m107784e0());
        m107771f0().f116095d.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.settings.translators.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TranslatorsFragment.m107777q0(this.f116852b, view2);
            }
        });
        Intent intent = requireActivity().getIntent();
        if (KotlinExtensionsKt.m108754i(intent != null ? Boolean.valueOf(intent.getBooleanExtra("AUTO_TRANSLATOR", false)) : null)) {
            m107771f0().f116099h.scrollToPosition(m107772l0().getItems().size() - 1);
            List items = m107772l0().getItems();
            List items2 = m107772l0().getItems();
            ListIterator listIterator = items2.listIterator(items2.size());
            while (listIterator.hasPrevious()) {
                Object objPrevious = listIterator.previous();
                if (((TranslatorItem) objPrevious) instanceof TranslatorItem.Parent) {
                    m107784e0().m107758n(RangesKt.m151920u(items.indexOf(objPrevious) + 1, m107772l0().getItems().size()));
                }
            }
            throw new NoSuchElementException("List contains no element matching the predicate.");
        }
        m107774n0();
    }
}
