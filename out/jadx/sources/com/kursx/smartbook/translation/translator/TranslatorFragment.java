package com.kursx.smartbook.translation.translator;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.compose.foundation.text.input.internal.AbstractC0900h1;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentResultListener;
import androidx.fragment.app.FragmentTransaction;
import androidx.p504lifecycle.LifecycleCoroutineScope;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.gson.Gson;
import com.google.mlkit.p202nl.languageid.LanguageIdentification;
import com.google.mlkit.p202nl.languageid.LanguageIdentifier;
import com.json.C12918ad;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.common.PreferredLanguage;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.server.p220ai.AiResponse;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.Animator;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LanguageSpinnerAdapter;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.Util;
import com.kursx.smartbook.shared.dto.TranslationResponse;
import com.kursx.smartbook.shared.extensions.BundleExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.shared.view.DropDown;
import com.kursx.smartbook.shared.view.LastTranslationLanguagesView;
import com.kursx.smartbook.translation.R;
import com.kursx.smartbook.translation.WordCardManagerButtonController;
import com.kursx.smartbook.translation.databinding.FragmentTranslatorBinding;
import com.kursx.smartbook.translation.fragment.TranslationFragment;
import com.kursx.smartbook.translation.handler.TranslationResponseHandlerKt;
import com.kursx.smartbook.translation.picker.TranslationMvpView;
import com.kursx.smartbook.translation.picker.TranslationPresenter;
import com.kursx.smartbook.translation.screen.BottomTranslatorHolder;
import com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.Lazy;
import dagger.hilt.android.AndroidEntryPoint;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000À\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u0000 \u009f\u00012\u00020\u00012\u00020\u0002:\u0002 \u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\u0004J\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ \u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0082@¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ \u0010\u001c\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u001c\u0010\u0015J\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\bH\u0016¢\u0006\u0004\b \u0010\u0004R(\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010H\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR(\u0010Q\u001a\b\u0012\u0004\u0012\u00020J0I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR(\u0010V\u001a\b\u0012\u0004\u0012\u00020R0I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bS\u0010L\u001a\u0004\bT\u0010N\"\u0004\bU\u0010PR\"\u0010^\u001a\u00020W8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010f\u001a\u00020_8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\"\u0010n\u001a\u00020g8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\"\u0010v\u001a\u00020o8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\"\u0010}\u001a\u00020w8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R+\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020~0I8\u0006@\u0006X\u0087.¢\u0006\u0014\n\u0004\b\u007f\u0010L\u001a\u0005\b\u0080\u0001\u0010N\"\u0005\b\u0081\u0001\u0010PR\u001c\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001b\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R!\u0010\u008f\u0001\u001a\u00030\u008a\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008b\u0001\u0010\u008c\u0001\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001R\"\u0010\u0094\u0001\u001a\u0004\u0018\u00010\u00058BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R\"\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u00058BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u0091\u0001\u001a\u0006\b\u0096\u0001\u0010\u0093\u0001R\"\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u00058BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0098\u0001\u0010\u0091\u0001\u001a\u0006\b\u0099\u0001\u0010\u0093\u0001R\u0017\u0010\u009c\u0001\u001a\u00020\u00058BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u009b\u0001\u0010\u0093\u0001R\u0017\u0010\u009e\u0001\u001a\u00020\u00058BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u009d\u0001\u0010\u0093\u0001¨\u0006¡\u0001"}, m150671d2 = {"Lcom/kursx/smartbook/translation/translator/TranslatorFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/kursx/smartbook/translation/picker/TranslationMvpView;", "<init>", "()V", "", "from", "to", "", "X0", "(Ljava/lang/String;Ljava/lang/String;)V", "o1", "c1", "transcription", "m1", "(Ljava/lang/String;)V", "Lcom/kursx/smartbook/server/ServerTranslation;", "translation", "Lcom/kursx/smartbook/entities/Direction;", "direction", "t1", "(Lcom/kursx/smartbook/server/ServerTranslation;Lcom/kursx/smartbook/entities/Direction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "f", "Landroidx/fragment/app/FragmentActivity;", "s", "()Landroidx/fragment/app/FragmentActivity;", C14170v8.h.f104203u0, "Lcom/kursx/smartbook/translation/picker/TranslationPresenter;", "h", "Lcom/kursx/smartbook/translation/picker/TranslationPresenter;", "P0", "()Lcom/kursx/smartbook/translation/picker/TranslationPresenter;", "setPresenter", "(Lcom/kursx/smartbook/translation/picker/TranslationPresenter;)V", "presenter", "Lcom/kursx/smartbook/prefs/Preferences;", "i", "Lcom/kursx/smartbook/prefs/Preferences;", "O0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "j", "Lcom/kursx/smartbook/shared/PurchasesChecker;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/kursx/smartbook/shared/PurchasesChecker;", "setPurchasesChecker", "(Lcom/kursx/smartbook/shared/PurchasesChecker;)V", "purchasesChecker", "Lcom/kursx/smartbook/shared/LanguageStorage;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/LanguageStorage;", "M0", "()Lcom/kursx/smartbook/shared/LanguageStorage;", "setLanguageStorage", "(Lcom/kursx/smartbook/shared/LanguageStorage;)V", "languageStorage", "Lcom/kursx/smartbook/common/PreferredLanguage;", "l", "Lcom/kursx/smartbook/common/PreferredLanguage;", "N0", "()Lcom/kursx/smartbook/common/PreferredLanguage;", "setPreferredLanguage", "(Lcom/kursx/smartbook/common/PreferredLanguage;)V", "preferredLanguage", "Ldagger/Lazy;", "Lcom/kursx/smartbook/translation/TranslationManager;", "m", "Ldagger/Lazy;", "U0", "()Ldagger/Lazy;", "setTranslationManager", "(Ldagger/Lazy;)V", "translationManager", "Lcom/kursx/smartbook/translation/WordCardManagerButtonController;", C13832nb.f102296q, "V0", "setWordCardManagerButtonController", "wordCardManagerButtonController", "Lcom/kursx/smartbook/shared/routing/Router;", "o", "Lcom/kursx/smartbook/shared/routing/Router;", "R0", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/shared/Profile;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/shared/Profile;", "Q0", "()Lcom/kursx/smartbook/shared/Profile;", "setProfile", "(Lcom/kursx/smartbook/shared/Profile;)V", Scopes.PROFILE, "Lcom/kursx/smartbook/shared/preferences/Colors;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/shared/preferences/Colors;", "J0", "()Lcom/kursx/smartbook/shared/preferences/Colors;", "setColors", "(Lcom/kursx/smartbook/shared/preferences/Colors;)V", "colors", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "r", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "K0", "()Lcom/kursx/smartbook/shared/EncrDataImpl;", "setEncrData", "(Lcom/kursx/smartbook/shared/EncrDataImpl;)V", "encrData", "Lcom/kursx/smartbook/shared/ABTesting;", "Lcom/kursx/smartbook/shared/ABTesting;", "F0", "()Lcom/kursx/smartbook/shared/ABTesting;", "setAbTesting", "(Lcom/kursx/smartbook/shared/ABTesting;)V", "abTesting", "Lcom/kursx/smartbook/server/google/GoogleWordTranslator;", "t", "L0", "setGoogleWordTranslator", "googleWordTranslator", "Lkotlinx/coroutines/Job;", "u", "Lkotlinx/coroutines/Job;", "translationJob", "v", "Lcom/kursx/smartbook/server/ServerTranslation;", "lastTranslation", "Lcom/kursx/smartbook/translation/databinding/FragmentTranslatorBinding;", "w", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "G0", "()Lcom/kursx/smartbook/translation/databinding/FragmentTranslatorBinding;", "binding", "x", "Lkotlin/Lazy;", "W0", "()Ljava/lang/String;", "wordContext", "y", "H0", "bookName", "z", "I0", "chapterName", "S0", "sourceLanguage", "T0", "translationLanguage", "A", "Companion", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class TranslatorFragment extends Hilt_TranslatorFragment implements TranslationMvpView {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public TranslationPresenter presenter;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public LanguageStorage languageStorage;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public PreferredLanguage preferredLanguage;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public Lazy translationManager;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public Lazy wordCardManagerButtonController;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public Profile profile;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public Colors colors;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public EncrDataImpl encrData;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public ABTesting abTesting;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public Lazy googleWordTranslator;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private Job translationJob;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private ServerTranslation lastTranslation;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final kotlin.Lazy wordContext;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final kotlin.Lazy bookName;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final kotlin.Lazy chapterName;

    /* JADX INFO: renamed from: B */
    static final /* synthetic */ KProperty[] f120837B = {Reflection.m151775j(new PropertyReference1Impl(TranslatorFragment.class, "binding", "getBinding()Lcom/kursx/smartbook/translation/databinding/FragmentTranslatorBinding;", 0))};

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JB\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0086\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/translation/translator/TranslatorFragment$Companion;", "", "<init>", "()V", "", C12918ad.f95477p, "text", "book", "chapterName", "context", "Lcom/kursx/smartbook/translation/translator/TranslatorFragment;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/kursx/smartbook/translation/translator/TranslatorFragment;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final TranslatorFragment m110757a(String lang, String text, String book, String chapterName, String context) {
            TranslatorFragment translatorFragment = new TranslatorFragment();
            translatorFragment.setArguments(BundleKt.m27422b(TuplesKt.m150704a("TEXT", text), TuplesKt.m150704a("CONTEXT_EXTRA", context), TuplesKt.m150704a("BOOK_EXTRA", book), TuplesKt.m150704a("CHAPTER_EXTRA", chapterName), TuplesKt.m150704a("LANG_EXTRA", lang)));
            return translatorFragment;
        }
    }

    /* JADX INFO: renamed from: com.kursx.smartbook.translation.translator.TranslatorFragment$onResume$1 */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.translation.translator.TranslatorFragment$onResume$1", m151441f = "TranslatorFragment.kt", m151442l = {531}, m151443m = "invokeSuspend")
    static final class C160121 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f120864l;

        C160121(Continuation continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public static final Unit m110760k(String str) {
            return Unit.f175455a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o */
        public static final Unit m110761o() {
            return Unit.f175455a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return TranslatorFragment.this.new C160121(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C160121) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f120864l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                WordCardManagerButtonController wordCardManagerButtonController = (WordCardManagerButtonController) TranslatorFragment.this.m110755V0().get();
                EditText text = TranslatorFragment.this.m110680G0().f120220m;
                Intrinsics.m151743i(text, "text");
                String strM108775H = ViewExtensionsKt.m108775H(text);
                ProgressBar progress = TranslatorFragment.this.m110680G0().f120216i;
                Intrinsics.m151743i(progress, "progress");
                FloatingActionButton add = TranslatorFragment.this.m110680G0().f120210c;
                Intrinsics.m151743i(add, "add");
                RecyclerView translators = TranslatorFragment.this.m110680G0().f120224q;
                Intrinsics.m151743i(translators, "translators");
                Function1 function1 = new Function1() { // from class: com.kursx.smartbook.translation.translator.a0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return TranslatorFragment.C160121.m110760k((String) obj2);
                    }
                };
                Function0 function0 = new Function0() { // from class: com.kursx.smartbook.translation.translator.b0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TranslatorFragment.C160121.m110761o();
                    }
                };
                this.f120864l = 1;
                if (wordCardManagerButtonController.mo100632a(false, strM108775H, null, progress, add, translators, function1, function0, true, this) == objF) {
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

    public TranslatorFragment() {
        super(R.layout.f119846c);
        this.binding = FragmentViewBindings.m42712e(this, new Function1<TranslatorFragment, FragmentTranslatorBinding>() { // from class: com.kursx.smartbook.translation.translator.TranslatorFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return FragmentTranslatorBinding.m110230a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
        this.wordContext = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.translation.translator.v
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TranslatorFragment.m110740w1(this.f120918b);
            }
        });
        this.bookName = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.translation.translator.w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TranslatorFragment.m110676B0(this.f120919b);
            }
        });
        this.chapterName = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.translation.translator.x
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TranslatorFragment.m110677C0(this.f120920b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B0 */
    public static final String m110676B0(TranslatorFragment translatorFragment) {
        Bundle arguments = translatorFragment.getArguments();
        if (arguments != null) {
            return arguments.getString("BOOK_EXTRA");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C0 */
    public static final String m110677C0(TranslatorFragment translatorFragment) {
        Bundle arguments = translatorFragment.getArguments();
        if (arguments != null) {
            return arguments.getString("CHAPTER_EXTRA");
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D0 */
    public static final void m110678D0(TranslatorFragment translatorFragment, ServerTranslation serverTranslation, Direction direction, String str, Bundle bundle) {
        Intrinsics.m151744j(str, "<unused var>");
        Intrinsics.m151744j(bundle, "bundle");
        TranslationPresenter translationPresenterM110751P0 = translatorFragment.m110751P0();
        LifecycleCoroutineScope lifecycleCoroutineScopeM31350a = LifecycleOwnerKt.m31350a(translatorFragment);
        Context contextRequireContext = translatorFragment.requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        translationPresenterM110751P0.m110541A(lifecycleCoroutineScopeM31350a, contextRequireContext, serverTranslation.getText(), translatorFragment.m110683S0(), null, Translator.INSTANCE.m102627a(BundleExtensionsKt.m108713b(bundle, "TRANSLATOR")), false, direction);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E0 */
    public static final Unit m110679E0(TranslatorFragment translatorFragment, ServerTranslation serverTranslation, Direction direction, BottomTranslatorHolder holder, Translator nextTranslator) {
        Intrinsics.m151744j(holder, "holder");
        Intrinsics.m151744j(nextTranslator, "nextTranslator");
        TranslationPresenter translationPresenterM110751P0 = translatorFragment.m110751P0();
        LifecycleCoroutineScope lifecycleCoroutineScopeM31350a = LifecycleOwnerKt.m31350a(translatorFragment);
        Context contextRequireContext = translatorFragment.requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        translationPresenterM110751P0.m110541A(lifecycleCoroutineScopeM31350a, contextRequireContext, serverTranslation.getText(), translatorFragment.m110683S0(), holder, nextTranslator, false, direction);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G0 */
    public final FragmentTranslatorBinding m110680G0() {
        return (FragmentTranslatorBinding) this.binding.getValue(this, f120837B[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H0 */
    public final String m110681H0() {
        return (String) this.bookName.getValue();
    }

    /* JADX INFO: renamed from: I0 */
    private final String m110682I0() {
        return (String) this.chapterName.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S0 */
    public final String m110683S0() {
        return m110748M0().m108349q(m110680G0().f120217j.getSpinner());
    }

    /* JADX INFO: renamed from: T0 */
    private final String m110684T0() {
        return m110748M0().m108349q(m110680G0().f120223p.getSpinner());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W0 */
    public final String m110688W0() {
        return (String) this.wordContext.getValue();
    }

    /* JADX INFO: renamed from: X0 */
    private final void m110690X0(String from, String to) {
        LanguageSpinnerAdapter.Companion companion = LanguageSpinnerAdapter.INSTANCE;
        Router routerM110753R0 = m110753R0();
        DropDown sourceLanguage = m110680G0().f120217j;
        Intrinsics.m151743i(sourceLanguage, "sourceLanguage");
        companion.m108330l(routerM110753R0, sourceLanguage, from, m110748M0(), R.layout.f119855l, new Function1() { // from class: com.kursx.smartbook.translation.translator.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TranslatorFragment.m110692Y0(this.f120901b, (String) obj);
            }
        });
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f175969b = to;
        Router routerM110753R1 = m110753R0();
        DropDown translationLanguage = m110680G0().f120223p;
        Intrinsics.m151743i(translationLanguage, "translationLanguage");
        companion.m108330l(routerM110753R1, translationLanguage, to, m110748M0(), R.layout.f119855l, new Function1() { // from class: com.kursx.smartbook.translation.translator.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TranslatorFragment.m110694Z0(this.f120903b, objectRef, (String) obj);
            }
        });
        if (Build.VERSION.SDK_INT >= 24) {
            EditText editText = m110680G0().f120220m;
            AbstractC16015a.m110778a();
            editText.setImeHintLocales(AbstractC0900h1.m8105a(new Locale[]{new Locale(m110683S0())}));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y0 */
    public static final Unit m110692Y0(TranslatorFragment translatorFragment, String language) {
        Intrinsics.m151744j(language, "language");
        translatorFragment.m110700c1();
        translatorFragment.m110724o1();
        translatorFragment.m110750O0().m104931C(SBKey.LAST_TRANSLATION_LANGUAGE.f112614c, language);
        if (Build.VERSION.SDK_INT >= 24) {
            EditText editText = translatorFragment.m110680G0().f120220m;
            AbstractC16015a.m110778a();
            editText.setImeHintLocales(AbstractC0900h1.m8105a(new Locale[]{new Locale(language)}));
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z0 */
    public static final Unit m110694Z0(final TranslatorFragment translatorFragment, final Ref.ObjectRef objectRef, final String newLanguage) {
        Intrinsics.m151744j(newLanguage, "newLanguage");
        translatorFragment.m110700c1();
        translatorFragment.m110724o1();
        LastTranslationLanguagesView previousTranslationLanguages = translatorFragment.m110680G0().f120215h;
        Intrinsics.m151743i(previousTranslationLanguages, "previousTranslationLanguages");
        ViewExtensionsKt.m108797r(previousTranslationLanguages);
        translatorFragment.m110680G0().f120215h.m108951c(translatorFragment.m110745J0(), translatorFragment.m110750O0(), (String) objectRef.f175969b, new Function0() { // from class: com.kursx.smartbook.translation.translator.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TranslatorFragment.m110696a1(this.f120909b);
            }
        }, new Function1() { // from class: com.kursx.smartbook.translation.translator.r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TranslatorFragment.m110698b1(this.f120910b, objectRef, newLanguage, (String) obj);
            }
        });
        List listG1 = CollectionsKt.m151121g1(CollectionsKt.m151107U0(Preferences.m104928r(translatorFragment.m110750O0(), SBKey.TRANSLATION_LANGUAGE_SELECTION_HISTORY.f112731c, null, 2, null), newLanguage), 5);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listG1.iterator();
        while (it.hasNext()) {
            linkedHashSet.add((String) it.next());
        }
        translatorFragment.m110750O0().m104931C(SBKey.TRANSLATION_LANGUAGE_SELECTION_HISTORY.f112731c, CollectionsKt.m151091E0(linkedHashSet, StringUtils.COMMA, null, null, 0, null, null, 62, null));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a1 */
    public static final String m110696a1(TranslatorFragment translatorFragment) {
        return translatorFragment.m110684T0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b1 */
    public static final Unit m110698b1(TranslatorFragment translatorFragment, Ref.ObjectRef objectRef, String str, String language) {
        Intrinsics.m151744j(language, "language");
        translatorFragment.m110690X0(translatorFragment.m110683S0(), language);
        translatorFragment.m110724o1();
        objectRef.f175969b = str;
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: c1 */
    private final void m110700c1() {
        m110680G0().f120224q.setAdapter(new BottomTranslatorsAdapter(m110745J0(), m110744F0(), m110752Q0(), m110753R0(), m110750O0(), m110756d(), m110748M0(), new Function0() { // from class: com.kursx.smartbook.translation.translator.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TranslatorFragment.m110702d1(this.f120905b);
            }
        }, new Function0() { // from class: com.kursx.smartbook.translation.translator.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TranslatorFragment.m110704e1(this.f120906b);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d1 */
    public static final Unit m110702d1(TranslatorFragment translatorFragment) {
        Router.DefaultImpls.m108934c(translatorFragment.m110753R0(), new DestinationActivity.Translators(false, 1, null), null, false, false, null, 30, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e1 */
    public static final Direction m110704e1(TranslatorFragment translatorFragment) {
        return new Direction(translatorFragment.m110683S0(), translatorFragment.m110684T0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f1 */
    public static final void m110706f1(TranslatorFragment translatorFragment, View view) {
        Animator animator = Animator.f117235a;
        Context context = view.getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        int i3 = com.kursx.smartbook.shared.R.anim.f117411c;
        Intrinsics.m151741g(view);
        Animator.m108170d(animator, context, i3, view, null, 8, null);
        TranslationPresenter translationPresenterM110751P0 = translatorFragment.m110751P0();
        EditText text = translatorFragment.m110680G0().f120220m;
        Intrinsics.m151743i(text, "text");
        translationPresenterM110751P0.m110542B(ViewExtensionsKt.m108775H(text), translatorFragment.m110683S0(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g1 */
    public static final String m110708g1(TranslatorFragment translatorFragment) {
        return translatorFragment.m110684T0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h1 */
    public static final Unit m110710h1(TranslatorFragment translatorFragment, String language) {
        Intrinsics.m151744j(language, "language");
        translatorFragment.m110690X0(translatorFragment.m110683S0(), language);
        translatorFragment.m110724o1();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i1 */
    public static final void m110712i1(TranslatorFragment translatorFragment, View view) {
        translatorFragment.requireActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j1 */
    public static final void m110714j1(TranslatorFragment translatorFragment, View view) {
        translatorFragment.lastTranslation = null;
        translatorFragment.m110680G0().f120220m.setText("");
        translatorFragment.m110720m1(null);
        Util util = Util.f118038a;
        EditText text = translatorFragment.m110680G0().f120220m;
        Intrinsics.m151743i(text, "text");
        util.m108597m(text);
        FragmentManager childFragmentManager = translatorFragment.getChildFragmentManager();
        Intrinsics.m151743i(childFragmentManager, "getChildFragmentManager(...)");
        FragmentTransaction fragmentTransactionM31024q = childFragmentManager.m31024q();
        Intrinsics.m151743i(fragmentTransactionM31024q, "beginTransaction()");
        fragmentTransactionM31024q.m31141s(R.id.f119790a, new Fragment());
        fragmentTransactionM31024q.mo30759k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k1 */
    public static final void m110716k1(TranslatorFragment translatorFragment, View view) {
        ServerTranslation serverTranslation;
        TranslationResponse translationResponseM106111b;
        List listMo106150a;
        translatorFragment.m110690X0(translatorFragment.m110684T0(), translatorFragment.m110683S0());
        EditText text = translatorFragment.m110680G0().f120220m;
        Intrinsics.m151743i(text, "text");
        if (ViewExtensionsKt.m108775H(text).length() > 0 && (serverTranslation = translatorFragment.lastTranslation) != null) {
            ArrayList arrayList = null;
            TranslationResponse translationResponseM106111b2 = serverTranslation != null ? serverTranslation.m106111b() : null;
            if (translationResponseM106111b2 instanceof AiResponse) {
                translatorFragment.m110680G0().f120220m.setText(((AiResponse) translationResponseM106111b2).getTranslation());
            } else {
                ServerTranslation serverTranslation2 = translatorFragment.lastTranslation;
                if (serverTranslation2 != null && (translationResponseM106111b = serverTranslation2.m106111b()) != null && (listMo106150a = translationResponseM106111b.mo106150a()) != null) {
                    arrayList = (ArrayList) CollectionsKt.m151152w0(listMo106150a);
                }
                if (arrayList != null && arrayList.size() == 1) {
                    translatorFragment.m110680G0().f120220m.setText((CharSequence) CollectionsKt.m151152w0(arrayList));
                }
            }
        }
        translatorFragment.m110724o1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l1 */
    public static final void m110718l1(ClipboardManager clipboardManager, TranslatorFragment translatorFragment, View view) {
        ClipData.Item itemAt;
        CharSequence text;
        ClipData primaryClip = clipboardManager.getPrimaryClip();
        if (primaryClip == null || (itemAt = primaryClip.getItemAt(0)) == null || (text = itemAt.getText()) == null) {
            return;
        }
        translatorFragment.m110680G0().f120220m.setText(text);
        translatorFragment.m110680G0().f120220m.setSelection(text.length());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m1 */
    public final void m110720m1(String transcription) {
        m110680G0().f120222o.setMaxLines(1);
        m110680G0().f120222o.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.translation.translator.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TranslatorFragment.m110722n1(this.f120917b, view);
            }
        });
        if (transcription == null || transcription.length() == 0) {
            TextView transcription2 = m110680G0().f120222o;
            Intrinsics.m151743i(transcription2, "transcription");
            ViewExtensionsKt.m108796q(transcription2);
        } else {
            TextView transcription3 = m110680G0().f120222o;
            Intrinsics.m151743i(transcription3, "transcription");
            ViewExtensionsKt.m108797r(transcription3);
            m110680G0().f120222o.setText(transcription);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n1 */
    public static final void m110722n1(TranslatorFragment translatorFragment, View view) {
        translatorFragment.m110680G0().f120222o.setMaxLines(translatorFragment.m110680G0().f120222o.getMaxLines() == 1 ? Integer.MAX_VALUE : 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o1 */
    public final void m110724o1() {
        EditText text = m110680G0().f120220m;
        Intrinsics.m151743i(text, "text");
        final String string = StringsKt.m158044o1(ViewExtensionsKt.m108775H(text)).toString();
        FloatingActionButton add = m110680G0().f120210c;
        Intrinsics.m151743i(add, "add");
        ViewExtensionsKt.m108795p(add);
        Job job = this.translationJob;
        if (job != null) {
            Job.DefaultImpls.m158513a(job, null, 1, null);
        }
        ProgressBar progress = m110680G0().f120216i;
        Intrinsics.m151743i(progress, "progress");
        ViewExtensionsKt.m108795p(progress);
        TextView autoLanguage = m110680G0().f120212e;
        Intrinsics.m151743i(autoLanguage, "autoLanguage");
        ViewExtensionsKt.m108795p(autoLanguage);
        if (string.length() == 0) {
            return;
        }
        LanguageIdentifier languageIdentifierM87852a = LanguageIdentification.m87852a();
        Intrinsics.m151743i(languageIdentifierM87852a, "getClient(...)");
        Task taskMo87856E0 = languageIdentifierM87852a.mo87856E0(string);
        final Function1 function1 = new Function1() { // from class: com.kursx.smartbook.translation.translator.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TranslatorFragment.m110726p1(this.f120902b, (String) obj);
            }
        };
        taskMo87856E0.addOnSuccessListener(new OnSuccessListener() { // from class: com.kursx.smartbook.translation.translator.s
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                TranslatorFragment.m110730r1(function1, obj);
            }
        });
        final Direction direction = new Direction(m110683S0(), m110684T0());
        RecyclerView.Adapter adapter = m110680G0().f120224q.getAdapter();
        Intrinsics.m151742h(adapter, "null cannot be cast to non-null type com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter");
        ((BottomTranslatorsAdapter) adapter).m110629o(string, null, new Function2() { // from class: com.kursx.smartbook.translation.translator.t
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TranslatorFragment.m110732s1(this.f120914b, string, direction, (BottomTranslatorHolder) obj, (Translator) obj2);
            }
        });
        this.translationJob = BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new TranslatorFragment$startTranslation$3(this, string, direction, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p1 */
    public static final Unit m110726p1(final TranslatorFragment translatorFragment, final String str) {
        if (Intrinsics.m151739e(str, "he")) {
            str = "iw";
        }
        LanguageStorage languageStorageM110748M0 = translatorFragment.m110748M0();
        Intrinsics.m151741g(str);
        String strM108343h = languageStorageM110748M0.m108343h(str);
        if (strM108343h != null && !Intrinsics.m151739e(str, translatorFragment.m110683S0())) {
            translatorFragment.m110680G0().f120212e.setText(strM108343h);
            TextView autoLanguage = translatorFragment.m110680G0().f120212e;
            Intrinsics.m151743i(autoLanguage, "autoLanguage");
            ViewExtensionsKt.m108797r(autoLanguage);
            translatorFragment.m110680G0().f120212e.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.translation.translator.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TranslatorFragment.m110728q1(this.f120907b, str, view);
                }
            });
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q1 */
    public static final void m110728q1(TranslatorFragment translatorFragment, String str, View view) {
        TextView autoLanguage = translatorFragment.m110680G0().f120212e;
        Intrinsics.m151743i(autoLanguage, "autoLanguage");
        ViewExtensionsKt.m108795p(autoLanguage);
        Intrinsics.m151741g(str);
        translatorFragment.m110690X0(str, translatorFragment.m110684T0());
        translatorFragment.m110724o1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r1 */
    public static final void m110730r1(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s1 */
    public static final Unit m110732s1(TranslatorFragment translatorFragment, String str, Direction direction, BottomTranslatorHolder holder, Translator nextTranslator) {
        Intrinsics.m151744j(holder, "holder");
        Intrinsics.m151744j(nextTranslator, "nextTranslator");
        TranslationPresenter translationPresenterM110751P0 = translatorFragment.m110751P0();
        LifecycleCoroutineScope lifecycleCoroutineScopeM31350a = LifecycleOwnerKt.m31350a(translatorFragment);
        Context contextRequireContext = translatorFragment.requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        translationPresenterM110751P0.m110541A(lifecycleCoroutineScopeM31350a, contextRequireContext, str, translatorFragment.m110683S0(), holder, nextTranslator, false, direction);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX INFO: renamed from: t1 */
    public final Object m110734t1(ServerTranslation serverTranslation, Direction direction, Continuation continuation) {
        TranslatorFragment$updateScreen$1 translatorFragment$updateScreen$1;
        TranslatorFragment translatorFragment;
        ServerTranslation serverTranslation2;
        String str;
        Direction direction2;
        if (continuation instanceof TranslatorFragment$updateScreen$1) {
            translatorFragment$updateScreen$1 = (TranslatorFragment$updateScreen$1) continuation;
            int i3 = translatorFragment$updateScreen$1.f120878r;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                translatorFragment$updateScreen$1.f120878r = i3 - Integer.MIN_VALUE;
            } else {
                translatorFragment$updateScreen$1 = new TranslatorFragment$updateScreen$1(this, continuation);
            }
        } else {
            translatorFragment$updateScreen$1 = new TranslatorFragment$updateScreen$1(this, continuation);
        }
        Object obj = translatorFragment$updateScreen$1.f120876p;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = translatorFragment$updateScreen$1.f120878r;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            String strMo110457b = TranslationResponseHandlerKt.m110472a(Translator.INSTANCE.m102627a(serverTranslation.getTranslator())).mo110457b(serverTranslation);
            if (strMo110457b == null) {
                strMo110457b = "";
            }
            m110720m1(strMo110457b);
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.m151743i(childFragmentManager, "getChildFragmentManager(...)");
            FragmentTransaction fragmentTransactionM31024q = childFragmentManager.m31024q();
            Intrinsics.m151743i(fragmentTransactionM31024q, "beginTransaction()");
            TranslationFragment translationFragmentM110544a = TranslationPresenter.INSTANCE.m110544a(serverTranslation, false);
            translationFragmentM110544a.setArguments(BundleKt.m27422b(TuplesKt.m150704a("RESPONSE", new Gson().m87090v(serverTranslation)), TuplesKt.m150704a("LANG_EXTRA", m110683S0()), TuplesKt.m150704a("VISIBLE", Boxing.m151433a(true))));
            fragmentTransactionM31024q.m31141s(R.id.f119790a, translationFragmentM110544a);
            fragmentTransactionM31024q.mo30759k();
            ((WordCardManagerButtonController) m110755V0().get()).mo100633b(m110683S0(), m110681H0(), m110682I0());
            ((WordCardManagerButtonController) m110755V0().get()).mo100634c(m110688W0(), serverTranslation.m106111b());
            WordCardManagerButtonController wordCardManagerButtonController = (WordCardManagerButtonController) m110755V0().get();
            String strM106110a = serverTranslation.getText();
            ProgressBar progress = m110680G0().f120216i;
            Intrinsics.m151743i(progress, "progress");
            FloatingActionButton add = m110680G0().f120210c;
            Intrinsics.m151743i(add, "add");
            RecyclerView translators = m110680G0().f120224q;
            Intrinsics.m151743i(translators, "translators");
            Function1 function1 = new Function1() { // from class: com.kursx.smartbook.translation.translator.y
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return TranslatorFragment.m110736u1((String) obj2);
                }
            };
            Function0 function0 = new Function0() { // from class: com.kursx.smartbook.translation.translator.z
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TranslatorFragment.m110738v1();
                }
            };
            translatorFragment$updateScreen$1.f120872l = this;
            translatorFragment$updateScreen$1.f120873m = serverTranslation;
            translatorFragment$updateScreen$1.f120874n = direction;
            translatorFragment$updateScreen$1.f120875o = strMo110457b;
            translatorFragment$updateScreen$1.f120878r = 1;
            if (wordCardManagerButtonController.mo100632a(false, strM106110a, null, progress, add, translators, function1, function0, true, translatorFragment$updateScreen$1) == objF) {
                return objF;
            }
            translatorFragment = this;
            serverTranslation2 = serverTranslation;
            str = strMo110457b;
            direction2 = direction;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str2 = (String) translatorFragment$updateScreen$1.f120875o;
            Direction direction3 = (Direction) translatorFragment$updateScreen$1.f120874n;
            ServerTranslation serverTranslation3 = (ServerTranslation) translatorFragment$updateScreen$1.f120873m;
            TranslatorFragment translatorFragment2 = (TranslatorFragment) translatorFragment$updateScreen$1.f120872l;
            ResultKt.m150695b(obj);
            str = str2;
            direction2 = direction3;
            serverTranslation2 = serverTranslation3;
            translatorFragment = translatorFragment2;
        }
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(translatorFragment), null, null, new TranslatorFragment$updateScreen$5(str, translatorFragment, serverTranslation2, direction2, null), 3, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u1 */
    public static final Unit m110736u1(String it) {
        Intrinsics.m151744j(it, "it");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v1 */
    public static final Unit m110738v1() {
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w1 */
    public static final String m110740w1(TranslatorFragment translatorFragment) {
        Bundle arguments = translatorFragment.getArguments();
        if (arguments != null) {
            return arguments.getString("CONTEXT_EXTRA");
        }
        return null;
    }

    @Override // com.kursx.smartbook.shared.mvp.MvpView
    /* JADX INFO: renamed from: B */
    public void mo102079B(int i3) {
        TranslationMvpView.DefaultImpls.m110538b(this, i3);
    }

    /* JADX INFO: renamed from: F0 */
    public final ABTesting m110744F0() {
        ABTesting aBTesting = this.abTesting;
        if (aBTesting != null) {
            return aBTesting;
        }
        Intrinsics.m151734B("abTesting");
        return null;
    }

    /* JADX INFO: renamed from: J0 */
    public final Colors m110745J0() {
        Colors colors = this.colors;
        if (colors != null) {
            return colors;
        }
        Intrinsics.m151734B("colors");
        return null;
    }

    /* JADX INFO: renamed from: K0 */
    public final EncrDataImpl m110746K0() {
        EncrDataImpl encrDataImpl = this.encrData;
        if (encrDataImpl != null) {
            return encrDataImpl;
        }
        Intrinsics.m151734B("encrData");
        return null;
    }

    /* JADX INFO: renamed from: L0 */
    public final Lazy m110747L0() {
        Lazy lazy = this.googleWordTranslator;
        if (lazy != null) {
            return lazy;
        }
        Intrinsics.m151734B("googleWordTranslator");
        return null;
    }

    /* JADX INFO: renamed from: M0 */
    public final LanguageStorage m110748M0() {
        LanguageStorage languageStorage = this.languageStorage;
        if (languageStorage != null) {
            return languageStorage;
        }
        Intrinsics.m151734B("languageStorage");
        return null;
    }

    /* JADX INFO: renamed from: N0 */
    public final PreferredLanguage m110749N0() {
        PreferredLanguage preferredLanguage = this.preferredLanguage;
        if (preferredLanguage != null) {
            return preferredLanguage;
        }
        Intrinsics.m151734B("preferredLanguage");
        return null;
    }

    /* JADX INFO: renamed from: O0 */
    public final Preferences m110750O0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    /* JADX INFO: renamed from: P0 */
    public final TranslationPresenter m110751P0() {
        TranslationPresenter translationPresenter = this.presenter;
        if (translationPresenter != null) {
            return translationPresenter;
        }
        Intrinsics.m151734B("presenter");
        return null;
    }

    /* JADX INFO: renamed from: Q0 */
    public final Profile m110752Q0() {
        Profile profile = this.profile;
        if (profile != null) {
            return profile;
        }
        Intrinsics.m151734B(Scopes.PROFILE);
        return null;
    }

    /* JADX INFO: renamed from: R0 */
    public final Router m110753R0() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    /* JADX INFO: renamed from: U0 */
    public final Lazy m110754U0() {
        Lazy lazy = this.translationManager;
        if (lazy != null) {
            return lazy;
        }
        Intrinsics.m151734B("translationManager");
        return null;
    }

    /* JADX INFO: renamed from: V0 */
    public final Lazy m110755V0() {
        Lazy lazy = this.wordCardManagerButtonController;
        if (lazy != null) {
            return lazy;
        }
        Intrinsics.m151734B("wordCardManagerButtonController");
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final PurchasesChecker m110756d() {
        PurchasesChecker purchasesChecker = this.purchasesChecker;
        if (purchasesChecker != null) {
            return purchasesChecker;
        }
        Intrinsics.m151734B("purchasesChecker");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.kursx.smartbook.translation.picker.TranslationMvpView
    /* JADX INFO: renamed from: f */
    public Object mo110536f(final ServerTranslation serverTranslation, final Direction direction, Continuation continuation) {
        TranslatorFragment$drawServerTranslation$1 translatorFragment$drawServerTranslation$1;
        Translator translatorM102627a;
        final TranslatorFragment translatorFragment;
        if (continuation instanceof TranslatorFragment$drawServerTranslation$1) {
            translatorFragment$drawServerTranslation$1 = (TranslatorFragment$drawServerTranslation$1) continuation;
            int i3 = translatorFragment$drawServerTranslation$1.f120863r;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                translatorFragment$drawServerTranslation$1.f120863r = i3 - Integer.MIN_VALUE;
            } else {
                translatorFragment$drawServerTranslation$1 = new TranslatorFragment$drawServerTranslation$1(this, continuation);
            }
        } else {
            translatorFragment$drawServerTranslation$1 = new TranslatorFragment$drawServerTranslation$1(this, continuation);
        }
        Object obj = translatorFragment$drawServerTranslation$1.f120861p;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = translatorFragment$drawServerTranslation$1.f120863r;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            translatorM102627a = Translator.INSTANCE.m102627a(serverTranslation.getTranslator());
            requireActivity().getSupportFragmentManager().m30965I1("RESPONSE", getViewLifecycleOwner(), new FragmentResultListener() { // from class: com.kursx.smartbook.translation.translator.b
                @Override // androidx.fragment.app.FragmentResultListener
                /* JADX INFO: renamed from: a */
                public final void mo31049a(String str, Bundle bundle) {
                    TranslatorFragment.m110678D0(this.f120884a, serverTranslation, direction, str, bundle);
                }
            });
            translatorFragment$drawServerTranslation$1.f120857l = this;
            translatorFragment$drawServerTranslation$1.f120858m = serverTranslation;
            translatorFragment$drawServerTranslation$1.f120859n = direction;
            translatorFragment$drawServerTranslation$1.f120860o = translatorM102627a;
            translatorFragment$drawServerTranslation$1.f120863r = 1;
            if (m110734t1(serverTranslation, direction, translatorFragment$drawServerTranslation$1) == objF) {
                return objF;
            }
            translatorFragment = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Translator translator = (Translator) translatorFragment$drawServerTranslation$1.f120860o;
            direction = (Direction) translatorFragment$drawServerTranslation$1.f120859n;
            ServerTranslation serverTranslation2 = (ServerTranslation) translatorFragment$drawServerTranslation$1.f120858m;
            translatorFragment = (TranslatorFragment) translatorFragment$drawServerTranslation$1.f120857l;
            ResultKt.m150695b(obj);
            translatorM102627a = translator;
            serverTranslation = serverTranslation2;
        }
        RecyclerView.Adapter adapter = translatorFragment.m110680G0().f120224q.getAdapter();
        Intrinsics.m151742h(adapter, "null cannot be cast to non-null type com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter");
        ((BottomTranslatorsAdapter) adapter).m110629o(serverTranslation.getText(), translatorM102627a, new Function2() { // from class: com.kursx.smartbook.translation.translator.c
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                return TranslatorFragment.m110679E0(this.f120887b, serverTranslation, direction, (BottomTranslatorHolder) obj2, (Translator) obj3);
            }
        });
        return Unit.f175455a;
    }

    @Override // com.kursx.smartbook.shared.mvp.MvpView
    /* JADX INFO: renamed from: j */
    public Job mo102095j(Function2 function2, Function1 function1, boolean z2) {
        return TranslationMvpView.DefaultImpls.m110537a(this, function2, function1, z2);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        EditText text = m110680G0().f120220m;
        Intrinsics.m151743i(text, "text");
        if (ViewExtensionsKt.m108775H(text).length() > 0) {
            BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new C160121(null), 3, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String strM104958u;
        Intrinsics.m151744j(view, "view");
        m110751P0().mo108886l(this);
        if (requireActivity() instanceof ExternalTranslatorActivity) {
            m110680G0().f120221n.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.translation.translator.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TranslatorFragment.m110712i1(this.f120893b, view2);
                }
            });
            m110680G0().f120221n.setNavigationIcon(com.kursx.smartbook.res.R.drawable.f114243c);
        }
        m110680G0().f120213f.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.translation.translator.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TranslatorFragment.m110714j1(this.f120894b, view2);
            }
        });
        RecyclerView recyclerView = m110680G0().f120224q;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireContext());
        linearLayoutManager.setOrientation(0);
        recyclerView.setLayoutManager(linearLayoutManager);
        m110680G0().f120219l.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.translation.translator.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TranslatorFragment.m110716k1(this.f120895b, view2);
            }
        });
        Bundle arguments = getArguments();
        if ((arguments == null || (strM104958u = arguments.getString("LANG_EXTRA")) == null) && (strM104958u = m110750O0().m104958u(SBKey.LAST_TRANSLATION_LANGUAGE.f112614c)) == null) {
            strM104958u = (String) m110749N0().invoke();
        }
        m110690X0(strM104958u, m110750O0().m104959v());
        m110700c1();
        Object systemService = requireContext().getSystemService("clipboard");
        Intrinsics.m151742h(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        final ClipboardManager clipboardManager = (ClipboardManager) systemService;
        m110680G0().f120214g.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.translation.translator.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TranslatorFragment.m110718l1(clipboardManager, this, view2);
            }
        });
        EditText text = m110680G0().f120220m;
        Intrinsics.m151743i(text, "text");
        text.addTextChangedListener(new TextWatcher() { // from class: com.kursx.smartbook.translation.translator.TranslatorFragment$onViewCreated$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s2) {
                boolean z2 = s2 == null || s2.length() == 0;
                TextView paste = this.f120866b.m110680G0().f120214g;
                Intrinsics.m151743i(paste, "paste");
                paste.setVisibility(z2 ? 0 : 8);
                if (z2) {
                    this.f120866b.m110680G0().f120222o.setText("");
                }
                this.f120866b.m110724o1();
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text2, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text2, int start, int before, int count) {
            }
        });
        m110680G0().f120218k.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.translation.translator.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TranslatorFragment.m110706f1(this.f120898b, view2);
            }
        });
        Bundle arguments2 = getArguments();
        String string = arguments2 != null ? arguments2.getString("TEXT") : null;
        m110680G0().f120220m.setText(string);
        if ((string == null || string.length() == 0) && (requireActivity() instanceof ExternalTranslatorActivity)) {
            Util util = Util.f118038a;
            EditText text2 = m110680G0().f120220m;
            Intrinsics.m151743i(text2, "text");
            util.m108597m(text2);
        }
        for (String str : CollectionsKt.m151103Q0(CollectionsKt.m151103Q0(Preferences.m104928r(m110750O0(), SBKey.TRANSLATION_LANGUAGE_SELECTION_HISTORY.f112731c, null, 2, null), m110750O0().m104959v()), strM104958u)) {
            LastTranslationLanguagesView previousTranslationLanguages = m110680G0().f120215h;
            Intrinsics.m151743i(previousTranslationLanguages, "previousTranslationLanguages");
            ViewExtensionsKt.m108797r(previousTranslationLanguages);
            m110680G0().f120215h.m108951c(m110745J0(), m110750O0(), str, new Function0() { // from class: com.kursx.smartbook.translation.translator.i
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TranslatorFragment.m110708g1(this.f120899b);
                }
            }, new Function1() { // from class: com.kursx.smartbook.translation.translator.j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TranslatorFragment.m110710h1(this.f120900b, (String) obj);
                }
            });
        }
    }

    @Override // com.kursx.smartbook.shared.mvp.MvpView
    /* JADX INFO: renamed from: r */
    public void mo102099r(String str) {
        TranslationMvpView.DefaultImpls.m110539c(this, str);
    }

    @Override // com.kursx.smartbook.shared.mvp.MvpView
    /* JADX INFO: renamed from: s */
    public FragmentActivity mo102100s() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity(...)");
        return fragmentActivityRequireActivity;
    }
}
