package com.kursx.smartbook.cards;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.gson.Gson;
import com.json.C13832nb;
import com.json.C14170v8;
import com.json.C14330zk;
import com.kursx.smartbook.ads.interstitial.IronSourceInterstitialAds;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.DisplayManager;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LanguageSpinnerAdapter;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.SynchronizationPossibilities;
import com.kursx.smartbook.shared.TTS;
import com.kursx.smartbook.shared.UserBackgroundDrawer;
import com.kursx.smartbook.shared.Util;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.mvp.MvpView;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.shared.view.DropDown;
import com.kursx.smartbook.shared.view.SwipeBackLayout;
import com.kursx.smartbook.translation.TranslationManager;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.AndroidEntryPoint;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0017\u0018\u0000 Ñ\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002Ò\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0005J\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0010\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\u0010\u0010\nJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0018\u0010\u0005J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0004¢\u0006\u0004\b\u0019\u0010\u0017J\u000f\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0011H\u0004¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\"\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\bH\u0016¢\u0006\u0004\b$\u0010\u0005J\u0017\u0010%\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b%\u0010&R(\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00030'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010F\u001a\u00020?8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010N\u001a\u00020G8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010V\u001a\u00020O8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010^\u001a\u00020W8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010e\u001a\u00020_8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\b(\u0010b\"\u0004\bc\u0010dR\"\u0010m\u001a\u00020f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\"\u0010t\u001a\u00020n8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b%\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\"\u0010|\u001a\u00020u8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R'\u0010\u0084\u0001\u001a\u00020}8\u0006@\u0006X\u0087.¢\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R*\u0010\u008c\u0001\u001a\u00030\u0085\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R*\u0010\u0094\u0001\u001a\u00030\u008d\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R!\u0010\u009a\u0001\u001a\u00030\u0095\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R!\u0010\u009f\u0001\u001a\u00030\u009b\u00018DX\u0084\u0084\u0002¢\u0006\u0010\n\u0006\b\u009c\u0001\u0010\u0097\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R!\u0010¢\u0001\u001a\u00030\u009b\u00018DX\u0084\u0084\u0002¢\u0006\u0010\n\u0006\b \u0001\u0010\u0097\u0001\u001a\u0006\b¡\u0001\u0010\u009e\u0001R!\u0010§\u0001\u001a\u00030£\u00018DX\u0084\u0084\u0002¢\u0006\u0010\n\u0006\b¤\u0001\u0010\u0097\u0001\u001a\u0006\b¥\u0001\u0010¦\u0001R!\u0010¬\u0001\u001a\u00030¨\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b©\u0001\u0010\u0097\u0001\u001a\u0006\bª\u0001\u0010«\u0001R!\u0010±\u0001\u001a\u00030\u00ad\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b®\u0001\u0010\u0097\u0001\u001a\u0006\b¯\u0001\u0010°\u0001RM\u0010¸\u0001\u001a/\u0012\u000f\u0012\r ´\u0001*\u0005\u0018\u00010³\u00010³\u0001 ´\u0001*\u0016\u0012\u0011\b\u0001\u0012\r ´\u0001*\u0005\u0018\u00010³\u00010³\u00010²\u00010²\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bµ\u0001\u0010\u0097\u0001\u001a\u0006\b¶\u0001\u0010·\u0001R)\u0010¿\u0001\u001a\u00030¹\u00018\u0004@\u0004X\u0084.¢\u0006\u0017\n\u0005\b$\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001\"\u0006\b½\u0001\u0010¾\u0001R*\u0010Æ\u0001\u001a\u00030³\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bÀ\u0001\u0010Á\u0001\u001a\u0006\bÂ\u0001\u0010Ã\u0001\"\u0006\bÄ\u0001\u0010Å\u0001R\u001c\u0010È\u0001\u001a\u0005\u0018\u00010³\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010Á\u0001R\u001c\u0010Ê\u0001\u001a\u0005\u0018\u00010³\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÉ\u0001\u0010Á\u0001R\u001a\u0010Ì\u0001\u001a\u00030³\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bË\u0001\u0010Á\u0001R\u0018\u0010Î\u0001\u001a\u00030³\u00018TX\u0094\u0004¢\u0006\b\u001a\u0006\bÍ\u0001\u0010Ã\u0001R\u0016\u0010Ð\u0001\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÏ\u0001\u0010\u001e¨\u0006Ó\u0001"}, m150671d2 = {"Lcom/kursx/smartbook/cards/WordCreatingActivity;", "Lcom/kursx/smartbook/shared/BottomActivity;", "Landroid/view/View$OnClickListener;", "Lcom/kursx/smartbook/cards/WordCreatingMvpView;", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "f1", "(Landroid/content/Intent;)V", "Z0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onNewIntent", "", "b1", "(Landroid/content/Intent;)Z", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onClick", "(Landroid/view/View;)V", "a1", "i1", "Lkotlinx/coroutines/Job;", "g1", "()Lkotlinx/coroutines/Job;", "k1", "()Z", "", C14170v8.h.f104147L, "checked", "h", "(IZ)V", "F", "t", "(I)V", "Lcom/kursx/smartbook/cards/WordCreatingPresenter;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/cards/WordCreatingPresenter;", "R0", "()Lcom/kursx/smartbook/cards/WordCreatingPresenter;", "setPresenter", "(Lcom/kursx/smartbook/cards/WordCreatingPresenter;)V", "presenter", "Lcom/kursx/smartbook/shared/TTS;", "l", "Lcom/kursx/smartbook/shared/TTS;", "getTts", "()Lcom/kursx/smartbook/shared/TTS;", "setTts", "(Lcom/kursx/smartbook/shared/TTS;)V", "tts", "Lcom/kursx/smartbook/shared/LanguageStorage;", "m", "Lcom/kursx/smartbook/shared/LanguageStorage;", "O0", "()Lcom/kursx/smartbook/shared/LanguageStorage;", "setLanguageStorage", "(Lcom/kursx/smartbook/shared/LanguageStorage;)V", "languageStorage", "Lcom/kursx/smartbook/shared/NetworkManager;", C13832nb.f102296q, "Lcom/kursx/smartbook/shared/NetworkManager;", "getNetworkManager", "()Lcom/kursx/smartbook/shared/NetworkManager;", "setNetworkManager", "(Lcom/kursx/smartbook/shared/NetworkManager;)V", "networkManager", "Lcom/kursx/smartbook/server/Server;", "o", "Lcom/kursx/smartbook/server/Server;", "getServer", "()Lcom/kursx/smartbook/server/Server;", "setServer", "(Lcom/kursx/smartbook/server/Server;)V", C14330zk.f104882a, "Lcom/kursx/smartbook/prefs/Preferences;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/prefs/Preferences;", "Q0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/shared/routing/Router;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/shared/routing/Router;", "T0", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/shared/SynchronizationPossibilities;", "r", "Lcom/kursx/smartbook/shared/SynchronizationPossibilities;", "()Lcom/kursx/smartbook/shared/SynchronizationPossibilities;", "setSynchronizationPossibilities", "(Lcom/kursx/smartbook/shared/SynchronizationPossibilities;)V", "synchronizationPossibilities", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "s", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "getRemoteConfig", "()Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "setRemoteConfig", "(Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;)V", "remoteConfig", "Lcom/kursx/smartbook/common/files/FilesManager;", "Lcom/kursx/smartbook/common/files/FilesManager;", "K0", "()Lcom/kursx/smartbook/common/files/FilesManager;", "setFilesManager", "(Lcom/kursx/smartbook/common/files/FilesManager;)V", "filesManager", "Lcom/kursx/smartbook/shared/preferences/Colors;", "u", "Lcom/kursx/smartbook/shared/preferences/Colors;", "I0", "()Lcom/kursx/smartbook/shared/preferences/Colors;", "setColors", "(Lcom/kursx/smartbook/shared/preferences/Colors;)V", "colors", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "v", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "getRecommendationsRepository", "()Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "setRecommendationsRepository", "(Lcom/kursx/smartbook/db/repository/RecommendationsRepository;)V", "recommendationsRepository", "Lcom/kursx/smartbook/translation/TranslationManager;", "w", "Lcom/kursx/smartbook/translation/TranslationManager;", "X0", "()Lcom/kursx/smartbook/translation/TranslationManager;", "setTranslationManager", "(Lcom/kursx/smartbook/translation/TranslationManager;)V", "translationManager", "Lcom/kursx/smartbook/ads/interstitial/IronSourceInterstitialAds;", "x", "Lcom/kursx/smartbook/ads/interstitial/IronSourceInterstitialAds;", "L0", "()Lcom/kursx/smartbook/ads/interstitial/IronSourceInterstitialAds;", "setIronSourceInterstitialAds", "(Lcom/kursx/smartbook/ads/interstitial/IronSourceInterstitialAds;)V", "ironSourceInterstitialAds", "Landroid/widget/TextView;", "y", "Lkotlin/Lazy;", "W0", "()Landroid/widget/TextView;", "transcriptionText", "Lcom/kursx/smartbook/shared/view/DropDown;", "z", "U0", "()Lcom/kursx/smartbook/shared/view/DropDown;", "textTypeDropDown", "A", "M0", "langDropDown", "Landroid/widget/EditText;", "B", "Y0", "()Landroid/widget/EditText;", "wordEdit", "Landroidx/recyclerview/widget/RecyclerView;", "C", "S0", "()Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Landroid/widget/CheckBox;", "D", "H0", "()Landroid/widget/CheckBox;", "allCheckBox", "", "", "kotlin.jvm.PlatformType", "E", "P0", "()[Ljava/lang/String;", "partOfSpeechOptions", "Lcom/kursx/smartbook/cards/WordEditingAdapter;", "Lcom/kursx/smartbook/cards/WordEditingAdapter;", "G0", "()Lcom/kursx/smartbook/cards/WordEditingAdapter;", "h1", "(Lcom/kursx/smartbook/cards/WordEditingAdapter;)V", "adapter", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "Ljava/lang/String;", "V0", "()Ljava/lang/String;", "setTranscription", "(Ljava/lang/String;)V", "transcription", "H", "bookExtra", "I", "chapterExtra", "J", "contextExtra", "N0", "language", "J0", "editable", "K", "Companion", "cards_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public class WordCreatingActivity extends Hilt_WordCreatingActivity implements View.OnClickListener, WordCreatingMvpView {

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    protected WordEditingAdapter adapter;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private String bookExtra;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private String chapterExtra;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public WordCreatingPresenter presenter;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public TTS tts;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public LanguageStorage languageStorage;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public NetworkManager networkManager;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Server server;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public SynchronizationPossibilities synchronizationPossibilities;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public FilesManager filesManager;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public Colors colors;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public RecommendationsRepository recommendationsRepository;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public TranslationManager translationManager;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public IronSourceInterstitialAds ironSourceInterstitialAds;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final Lazy transcriptionText = ViewExtensionsKt.m108776I(this, R.id.f106411v);

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final Lazy textTypeDropDown = ViewExtensionsKt.m108776I(this, R.id.f106407r);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final Lazy langDropDown = ViewExtensionsKt.m108776I(this, R.id.f106404o);

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final Lazy wordEdit = ViewExtensionsKt.m108776I(this, R.id.f106410u);

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final Lazy recyclerView = ViewExtensionsKt.m108776I(this, R.id.f106409t);

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final Lazy allCheckBox = ViewExtensionsKt.m108776I(this, R.id.f106391b);

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final Lazy partOfSpeechOptions = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.cards.l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WordCreatingActivity.m100654e1(this.f106633b);
        }
    });

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private String transcription = "";

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private String contextExtra = "";

    /* JADX INFO: renamed from: H0 */
    private final CheckBox m100647H0() {
        return (CheckBox) this.allCheckBox.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P0 */
    public final String[] m100648P0() {
        return (String[]) this.partOfSpeechOptions.getValue();
    }

    /* JADX INFO: renamed from: S0 */
    private final RecyclerView m100649S0() {
        return (RecyclerView) this.recyclerView.getValue();
    }

    /* JADX INFO: renamed from: W0 */
    private final TextView m100650W0() {
        return (TextView) this.transcriptionText.getValue();
    }

    /* JADX INFO: renamed from: Z0 */
    private final void m100651Z0() {
        ActivityExtensionsKt.m108698e(this, R.id.f106401l).setOnClickListener(this);
        ActivityExtensionsKt.m108698e(this, R.id.f106405p).setOnClickListener(this);
        ActivityExtensionsKt.m108698e(this, R.id.f106400k).setOnClickListener(this);
        ActivityExtensionsKt.m108698e(this, R.id.f106408s).setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c1 */
    public static final Unit m100652c1(WordCreatingActivity wordCreatingActivity, View it) {
        Intrinsics.m151744j(it, "it");
        wordCreatingActivity.finish();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d1 */
    public static final void m100653d1(WordCreatingActivity wordCreatingActivity, CompoundButton compoundButton, boolean z2) {
        int i3 = 0;
        for (Object obj : wordCreatingActivity.m100668R0().mo100710j().getTranslations()) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            WordEditingAdapter.TranslationItem translationItem = (WordEditingAdapter.TranslationItem) obj;
            if (translationItem.getChecked() != z2) {
                translationItem.m100739d(z2);
                wordCreatingActivity.m100659G0().notifyItemChanged(i3);
            }
            i3 = i4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e1 */
    public static final String[] m100654e1(WordCreatingActivity wordCreatingActivity) {
        return wordCreatingActivity.getResources().getStringArray(com.kursx.smartbook.shared.R.array.f117415d);
    }

    /* JADX INFO: renamed from: f1 */
    private final void m100655f1(Intent intent) {
        this.bookExtra = intent.getStringExtra("BOOK_EXTRA");
        this.chapterExtra = intent.getStringExtra("CHAPTER_EXTRA");
        String stringExtra = intent.getStringExtra("CONTEXT_EXTRA");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.contextExtra = stringExtra;
        if (!mo100675b1(intent)) {
            finish();
            return;
        }
        m100678h1(new WordEditingAdapter(m100668R0(), intent.hasExtra("RECOLOR"), m100660I0(), mo100661J0()));
        m100649S0().setAdapter(m100659G0());
        m100673Y0().setText(m100668R0().mo100710j().getText());
        if (m100668R0().mo100710j().getTranscription().length() > 0) {
            this.transcription = m100668R0().mo100710j().getTranscription();
            m100650W0().setText(C14170v8.i.f104246d + StringsKt.m157963J(this.transcription, StringUtils.COMMA, "], [", false, 4, null) + C14170v8.i.f104248e);
            ViewExtensionsKt.m108797r(m100650W0());
        }
        m100670U0().setSelection(m100668R0().mo100710j().getPartOfSpeech());
        CheckBox checkBoxM100647H0 = m100647H0();
        ArrayList translations = m100668R0().mo100710j().getTranslations();
        boolean z2 = true;
        if (!(translations instanceof Collection) || !translations.isEmpty()) {
            Iterator it = translations.iterator();
            while (it.hasNext()) {
                if (!((WordEditingAdapter.TranslationItem) it.next()).getChecked()) {
                    z2 = false;
                    break;
                }
            }
        }
        checkBoxM100647H0.setChecked(z2);
        if (ViewExtensionsKt.m108775H(m100673Y0()).length() == 0) {
            Util.f118038a.m108597m(m100673Y0());
        } else {
            Util.f118038a.m108592g(m100673Y0());
        }
        if (intent.hasExtra("RECOLOR")) {
            UserBackgroundDrawer.f118037a.m108581b(ActivityExtensionsKt.m108698e(this, R.id.f106390a), m100662K0(), m100667Q0(), m100660I0());
            m100673Y0().setTextColor(m100660I0().m108900d(this));
            m100650W0().setTextColor(m100660I0().m108905j(this));
            m100670U0().getName().setTextColor(m100660I0().m108905j(this));
            m100664M0().getName().setTextColor(m100660I0().m108905j(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j1 */
    public static final Unit m100656j1(View view, WordCreatingActivity wordCreatingActivity, String str, ServerTranslation serverTranslation) {
        ViewExtensionsKt.m108797r(view);
        if (serverTranslation == null) {
            wordCreatingActivity.mo102079B(com.kursx.smartbook.shared.R.string.f117894v7);
        } else {
            wordCreatingActivity.setResult(-1, wordCreatingActivity.getIntent());
            Bundle bundle = new Bundle();
            bundle.putString("TEXT", ViewExtensionsKt.m108775H(wordCreatingActivity.m100673Y0()));
            bundle.putString("RESPONSE", new Gson().m87090v(serverTranslation));
            bundle.putString("CONTEXT_EXTRA", str);
            bundle.putString("BOOK_EXTRA", wordCreatingActivity.bookExtra);
            bundle.putString("CHAPTER_EXTRA", wordCreatingActivity.chapterExtra);
            bundle.putString("LANG_EXTRA", wordCreatingActivity.m100665N0());
            Router.DefaultImpls.m108934c(wordCreatingActivity.m100669T0(), DestinationActivity.ExternalTranslator.f117278b, bundle, false, false, null, 28, null);
        }
        return Unit.f175455a;
    }

    @Override // com.kursx.smartbook.cards.WordCreatingMvpView
    /* JADX INFO: renamed from: F */
    public void mo100658F() {
        Iterator it = m100668R0().mo100710j().getTranslations().iterator();
        while (it.hasNext()) {
            ((WordEditingAdapter.TranslationItem) it.next()).m100739d(false);
        }
        m100659G0().notifyDataSetChanged();
    }

    /* JADX INFO: renamed from: G0 */
    protected final WordEditingAdapter m100659G0() {
        WordEditingAdapter wordEditingAdapter = this.adapter;
        if (wordEditingAdapter != null) {
            return wordEditingAdapter;
        }
        Intrinsics.m151734B("adapter");
        return null;
    }

    /* JADX INFO: renamed from: I0 */
    public final Colors m100660I0() {
        Colors colors = this.colors;
        if (colors != null) {
            return colors;
        }
        Intrinsics.m151734B("colors");
        return null;
    }

    /* JADX INFO: renamed from: J0 */
    public boolean mo100661J0() {
        return true;
    }

    /* JADX INFO: renamed from: K0 */
    public final FilesManager m100662K0() {
        FilesManager filesManager = this.filesManager;
        if (filesManager != null) {
            return filesManager;
        }
        Intrinsics.m151734B("filesManager");
        return null;
    }

    /* JADX INFO: renamed from: L0 */
    public final IronSourceInterstitialAds m100663L0() {
        IronSourceInterstitialAds ironSourceInterstitialAds = this.ironSourceInterstitialAds;
        if (ironSourceInterstitialAds != null) {
            return ironSourceInterstitialAds;
        }
        Intrinsics.m151734B("ironSourceInterstitialAds");
        return null;
    }

    /* JADX INFO: renamed from: M0 */
    protected final DropDown m100664M0() {
        return (DropDown) this.langDropDown.getValue();
    }

    /* JADX INFO: renamed from: N0 */
    protected String m100665N0() {
        return m100666O0().m108349q(m100664M0().getSpinner());
    }

    /* JADX INFO: renamed from: O0 */
    public final LanguageStorage m100666O0() {
        LanguageStorage languageStorage = this.languageStorage;
        if (languageStorage != null) {
            return languageStorage;
        }
        Intrinsics.m151734B("languageStorage");
        return null;
    }

    /* JADX INFO: renamed from: Q0 */
    public final Preferences m100667Q0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    /* JADX INFO: renamed from: R0 */
    public final WordCreatingPresenter m100668R0() {
        WordCreatingPresenter wordCreatingPresenter = this.presenter;
        if (wordCreatingPresenter != null) {
            return wordCreatingPresenter;
        }
        Intrinsics.m151734B("presenter");
        return null;
    }

    /* JADX INFO: renamed from: T0 */
    public final Router m100669T0() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    /* JADX INFO: renamed from: U0 */
    protected final DropDown m100670U0() {
        return (DropDown) this.textTypeDropDown.getValue();
    }

    /* JADX INFO: renamed from: V0, reason: from getter */
    protected final String getTranscription() {
        return this.transcription;
    }

    /* JADX INFO: renamed from: X0 */
    public final TranslationManager m100672X0() {
        TranslationManager translationManager = this.translationManager;
        if (translationManager != null) {
            return translationManager;
        }
        Intrinsics.m151734B("translationManager");
        return null;
    }

    /* JADX INFO: renamed from: Y0 */
    protected final EditText m100673Y0() {
        return (EditText) this.wordEdit.getValue();
    }

    /* JADX INFO: renamed from: a1 */
    protected void mo100674a1() {
        LanguageSpinnerAdapter.Companion.m108321m(LanguageSpinnerAdapter.INSTANCE, m100669T0(), m100664M0(), getIntent().getStringExtra("LANG_EXTRA"), m100666O0(), 0, null, 48, null);
        if (this.bookExtra != null) {
            ViewExtensionsKt.m108795p(m100664M0());
            ViewGroup.LayoutParams layoutParams = m100670U0().getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.leftMargin = DisplayManager.f117298a.m108240b(16);
            }
            ViewGroup.LayoutParams layoutParams3 = m100670U0().getLayoutParams();
            ConstraintLayout.LayoutParams layoutParams4 = layoutParams3 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams3 : null;
            if (layoutParams4 != null) {
                ((ViewGroup.MarginLayoutParams) layoutParams4).leftMargin = DisplayManager.f117298a.m108240b(16);
            }
        }
    }

    /* JADX INFO: renamed from: b1 */
    public boolean mo100675b1(Intent intent) {
        Intrinsics.m151744j(intent, "intent");
        m100668R0().m100718F(intent);
        return true;
    }

    /* JADX INFO: renamed from: g1 */
    protected Job mo100676g1() {
        return BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new WordCreatingActivity$save$1(this, null), 3, null);
    }

    @Override // com.kursx.smartbook.cards.WordCreatingMvpView
    /* JADX INFO: renamed from: h */
    public void mo100677h(int position, boolean checked) {
        m100668R0().m100716D(position, checked);
    }

    /* JADX INFO: renamed from: h1 */
    protected final void m100678h1(WordEditingAdapter wordEditingAdapter) {
        Intrinsics.m151744j(wordEditingAdapter, "<set-?>");
        this.adapter = wordEditingAdapter;
    }

    /* JADX INFO: renamed from: i1 */
    protected final void m100679i1(final View view) {
        Intrinsics.m151744j(view, "view");
        ViewExtensionsKt.m108796q(view);
        final String str = this.contextExtra;
        if (!Intrinsics.m151739e(ViewExtensionsKt.m108775H(m100673Y0()), m100668R0().mo100710j().getText())) {
            str = null;
        }
        MvpView.DefaultImpls.m108891d(this, new WordCreatingActivity$translate$1(this, str, null), new Function1() { // from class: com.kursx.smartbook.cards.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WordCreatingActivity.m100656j1(view, this, str, (ServerTranslation) obj);
            }
        }, false, 4, null);
    }

    /* JADX INFO: renamed from: k */
    public final SynchronizationPossibilities m100680k() {
        SynchronizationPossibilities synchronizationPossibilities = this.synchronizationPossibilities;
        if (synchronizationPossibilities != null) {
            return synchronizationPossibilities;
        }
        Intrinsics.m151734B("synchronizationPossibilities");
        return null;
    }

    /* JADX INFO: renamed from: k1 */
    protected final boolean m100681k1() {
        return ViewExtensionsKt.m108775H(m100673Y0()).length() > 0 && m100659G0().m100733i();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View view) {
        Intrinsics.m151744j(view, "view");
        int id = view.getId();
        if (id == R.id.f106406q) {
            m100668R0().m100723i(ViewExtensionsKt.m108775H(m100673Y0()), m100665N0());
            return;
        }
        if (id == R.id.f106408s) {
            m100679i1(view);
            return;
        }
        if (id == R.id.f106405p) {
            mo100676g1();
        } else if (id == R.id.f106400k) {
            int iM100732h = m100659G0().m100732h("", true, "");
            m100659G0().notifyItemInserted(iM100732h);
            m100649S0().smoothScrollToPosition(iM100732h);
            mo100682t(0);
        }
    }

    @Override // com.kursx.smartbook.cards.Hilt_WordCreatingActivity, com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        super.setContentView(View.inflate(this, R.layout.f106412a, null));
        m100668R0().mo108886l(this);
        ActivityExtensionsKt.m108700g(this, com.kursx.smartbook.shared.R.id.f117423g, new Function1() { // from class: com.kursx.smartbook.cards.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WordCreatingActivity.m100652c1(this.f106637b, (View) obj);
            }
        });
        m100673Y0().addTextChangedListener(new TextWatcher() { // from class: com.kursx.smartbook.cards.WordCreatingActivity$onCreate$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s2) {
                int iD0 = ArraysKt.m150928D0(this.f106505b.m100648P0(), this.f106505b.getString(com.kursx.smartbook.shared.R.string.f117741e7));
                int iD1 = ArraysKt.m150928D0(this.f106505b.m100648P0(), this.f106505b.getString(com.kursx.smartbook.shared.R.string.f117629S7));
                int selectedItemPosition = this.f106505b.m100670U0().getSelectedItemPosition();
                StringUtil stringUtil = StringUtil.f107087a;
                if (stringUtil.m101065h(String.valueOf(s2)) && selectedItemPosition == iD0) {
                    this.f106505b.m100670U0().setSelection(iD1);
                } else {
                    if (stringUtil.m101065h(String.valueOf(s2)) || selectedItemPosition != iD1) {
                        return;
                    }
                    this.f106505b.m100670U0().setSelection(iD0);
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }
        });
        m100670U0().getSpinner().setAdapter((SpinnerAdapter) new ArrayAdapter(this, com.kursx.smartbook.shared.R.layout.f117454m, m100648P0()));
        Intent intent = getIntent();
        Intrinsics.m151743i(intent, "getIntent(...)");
        m100655f1(intent);
        mo100674a1();
        ActivityExtensionsKt.m108698e(this, R.id.f106406q).setOnClickListener(this);
        m100649S0().setLayoutManager(new LinearLayoutManager(this));
        View viewFindViewById = findViewById(R.id.f106392c);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        ((SwipeBackLayout) viewFindViewById).setScrollChild(m100649S0());
        m100651Z0();
        ViewExtensionsKt.m108795p(ActivityExtensionsKt.m108698e(this, R.id.f106401l));
        m100647H0().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.kursx.smartbook.cards.o
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                WordCreatingActivity.m100653d1(this.f106638a, compoundButton, z2);
            }
        });
        m100663L0().m100104b(50);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent != null) {
            m100655f1(intent);
        }
    }

    @Override // com.kursx.smartbook.cards.WordCreatingMvpView
    /* JADX INFO: renamed from: t */
    public void mo100682t(int position) {
        TranslationDialog translationDialog = TranslationDialog.f106415a;
        Object obj = m100668R0().mo100710j().getTranslations().get(position);
        Intrinsics.m151743i(obj, "get(...)");
        translationDialog.m100595d(this, (WordEditingAdapter.TranslationItem) obj, this.contextExtra, m100659G0(), position, mo100661J0());
    }
}
