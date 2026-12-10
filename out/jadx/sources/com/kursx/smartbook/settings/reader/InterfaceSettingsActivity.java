package com.kursx.smartbook.settings.reader;

import android.os.Bundle;
import android.view.Menu;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.p504lifecycle.LifecycleCoroutineScope;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.p507navigation.NavController;
import androidx.p507navigation.NavDestination;
import androidx.p507navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.ComponentActivity;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.ActivityViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.json.C13832nb;
import com.json.C14330zk;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.p211db.dao.WordSelector;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.reader.holder.ParagraphConfigurator;
import com.kursx.smartbook.reader.provider.translation.OnlineTranslationProvider;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.TranslateInspector;
import com.kursx.smartbook.settings.R;
import com.kursx.smartbook.settings.databinding.ActivityInterfaceSettingsBinding;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.SoftKeysPanel;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.TTS;
import com.kursx.smartbook.shared.UserBackgroundDrawer;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.translation.TranslationManager;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.AndroidEntryPoint;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0010\u001a\u00020\u00148\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\"\u0010\u001e\u001a\u00020\u00178\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010&\u001a\u00020\u001f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010.\u001a\u00020'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\"\u0010>\u001a\u0002078\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\"\u0010F\u001a\u00020?8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER\"\u0010N\u001a\u00020G8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\"\u0010V\u001a\u00020O8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\"\u0010^\u001a\u00020W8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bX\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010f\u001a\u00020_8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\"\u0010n\u001a\u00020g8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\"\u0010v\u001a\u00020o8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR\"\u0010~\u001a\u00020w8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R)\u0010\u0086\u0001\u001a\u00020\u007f8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R1\u0010\u008f\u0001\u001a\n\u0012\u0005\u0012\u00030\u0088\u00010\u0087\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R*\u0010\u0097\u0001\u001a\u00030\u0090\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R*\u0010\u009f\u0001\u001a\u00030\u0098\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001R*\u0010§\u0001\u001a\u00030 \u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R*\u0010¯\u0001\u001a\u00030¨\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R\u001a\u0010³\u0001\u001a\u00030°\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R!\u0010¹\u0001\u001a\u00030´\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bµ\u0001\u0010¶\u0001\u001a\u0006\b·\u0001\u0010¸\u0001¨\u0006º\u0001"}, m150671d2 = {"Lcom/kursx/smartbook/settings/reader/InterfaceSettingsActivity;", "Lcom/kursx/smartbook/shared/BaseActivity;", "<init>", "()V", "", "M0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "u0", "", "label", "v0", "(Ljava/lang/String;)V", "Landroid/view/Menu;", "menu", "", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/widget/LinearLayout;", "j", "Landroid/widget/LinearLayout;", "Lcom/kursx/smartbook/prefs/Preferences;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/prefs/Preferences;", "B0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/common/files/FilesManager;", "l", "Lcom/kursx/smartbook/common/files/FilesManager;", "x0", "()Lcom/kursx/smartbook/common/files/FilesManager;", "setFilesManager", "(Lcom/kursx/smartbook/common/files/FilesManager;)V", "filesManager", "Lcom/kursx/smartbook/shared/TTS;", "m", "Lcom/kursx/smartbook/shared/TTS;", "K0", "()Lcom/kursx/smartbook/shared/TTS;", "setTts", "(Lcom/kursx/smartbook/shared/TTS;)V", "tts", "Lcom/kursx/smartbook/server/Server;", C13832nb.f102296q, "Lcom/kursx/smartbook/server/Server;", "F0", "()Lcom/kursx/smartbook/server/Server;", "setServer", "(Lcom/kursx/smartbook/server/Server;)V", C14330zk.f104882a, "Lcom/kursx/smartbook/shared/preferences/Colors;", "o", "Lcom/kursx/smartbook/shared/preferences/Colors;", "w0", "()Lcom/kursx/smartbook/shared/preferences/Colors;", "setColors", "(Lcom/kursx/smartbook/shared/preferences/Colors;)V", "colors", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "D0", "()Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "setRemoteConfig", "(Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;)V", "remoteConfig", "Lcom/kursx/smartbook/server/TranslateInspector;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/server/TranslateInspector;", "I0", "()Lcom/kursx/smartbook/server/TranslateInspector;", "setTranslateInspector", "(Lcom/kursx/smartbook/server/TranslateInspector;)V", "translateInspector", "Lcom/kursx/smartbook/reader/provider/translation/OnlineTranslationProvider;", "r", "Lcom/kursx/smartbook/reader/provider/translation/OnlineTranslationProvider;", "z0", "()Lcom/kursx/smartbook/reader/provider/translation/OnlineTranslationProvider;", "setOnlineTranslationProvider", "(Lcom/kursx/smartbook/reader/provider/translation/OnlineTranslationProvider;)V", "onlineTranslationProvider", "Lcom/kursx/smartbook/shared/ABTesting;", "s", "Lcom/kursx/smartbook/shared/ABTesting;", "G0", "()Lcom/kursx/smartbook/shared/ABTesting;", "setSettings", "(Lcom/kursx/smartbook/shared/ABTesting;)V", "settings", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "t", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "getPurchasesChecker", "()Lcom/kursx/smartbook/shared/PurchasesChecker;", "setPurchasesChecker", "(Lcom/kursx/smartbook/shared/PurchasesChecker;)V", "purchasesChecker", "Lcom/kursx/smartbook/db/dao/WordSelector;", "u", "Lcom/kursx/smartbook/db/dao/WordSelector;", "getWordSelector", "()Lcom/kursx/smartbook/db/dao/WordSelector;", "setWordSelector", "(Lcom/kursx/smartbook/db/dao/WordSelector;)V", "wordSelector", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "v", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "getRecommendationsRepository", "()Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "setRecommendationsRepository", "(Lcom/kursx/smartbook/db/repository/RecommendationsRepository;)V", "recommendationsRepository", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "w", "Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "getKnownWordsRepository", "()Lcom/kursx/smartbook/database/repository/KnownWordsRepository;", "setKnownWordsRepository", "(Lcom/kursx/smartbook/database/repository/KnownWordsRepository;)V", "knownWordsRepository", "Lcom/kursx/smartbook/translation/TranslationManager;", "x", "Lcom/kursx/smartbook/translation/TranslationManager;", "J0", "()Lcom/kursx/smartbook/translation/TranslationManager;", "setTranslationManager", "(Lcom/kursx/smartbook/translation/TranslationManager;)V", "translationManager", "Ljavax/inject/Provider;", "Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;", "y", "Ljavax/inject/Provider;", "A0", "()Ljavax/inject/Provider;", "setParagraphConfigurator", "(Ljavax/inject/Provider;)V", "paragraphConfigurator", "Lcom/kursx/smartbook/shared/routing/Router;", "z", "Lcom/kursx/smartbook/shared/routing/Router;", "E0", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/shared/StringResource;", "A", "Lcom/kursx/smartbook/shared/StringResource;", "H0", "()Lcom/kursx/smartbook/shared/StringResource;", "setStringResource", "(Lcom/kursx/smartbook/shared/StringResource;)V", "stringResource", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "B", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "C0", "()Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "setReadingTimeRepository", "(Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;)V", "readingTimeRepository", "Lcom/kursx/smartbook/shared/NetworkManager;", "C", "Lcom/kursx/smartbook/shared/NetworkManager;", "y0", "()Lcom/kursx/smartbook/shared/NetworkManager;", "setNetworkManager", "(Lcom/kursx/smartbook/shared/NetworkManager;)V", "networkManager", "Landroidx/navigation/NavController;", "D", "Landroidx/navigation/NavController;", "navigationController", "Lcom/kursx/smartbook/settings/databinding/ActivityInterfaceSettingsBinding;", "E", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "L0", "()Lcom/kursx/smartbook/settings/databinding/ActivityInterfaceSettingsBinding;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class InterfaceSettingsActivity extends Hilt_InterfaceSettingsActivity {

    /* JADX INFO: renamed from: F */
    static final /* synthetic */ KProperty[] f116399F = {Reflection.m151775j(new PropertyReference1Impl(InterfaceSettingsActivity.class, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "getView()Lcom/kursx/smartbook/settings/databinding/ActivityInterfaceSettingsBinding;", 0))};

    /* JADX INFO: renamed from: G */
    public static final int f116400G = 8;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public StringResource stringResource;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public ReadingTimeRepository readingTimeRepository;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public NetworkManager networkManager;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private NavController navigationController;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final ViewBindingProperty view = ActivityViewBindings.m42689a(this, UtilsKt.m42738a(), new Function1<InterfaceSettingsActivity, ActivityInterfaceSettingsBinding>() { // from class: com.kursx.smartbook.settings.reader.InterfaceSettingsActivity$special$$inlined$viewBindingActivity$default$1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ViewBinding invoke(ComponentActivity activity) {
            Intrinsics.m151744j(activity, "activity");
            return ActivityInterfaceSettingsBinding.m107190a(UtilsKt.m42739b(activity));
        }
    });

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private LinearLayout menu;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public FilesManager filesManager;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public TTS tts;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public Server server;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Colors colors;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public TranslateInspector translateInspector;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public OnlineTranslationProvider onlineTranslationProvider;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public ABTesting settings;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public WordSelector wordSelector;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public RecommendationsRepository recommendationsRepository;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public KnownWordsRepository knownWordsRepository;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public TranslationManager translationManager;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public Provider paragraphConfigurator;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N0 */
    public static final void m107474N0(InterfaceSettingsActivity interfaceSettingsActivity, View view) {
        NavController navController = interfaceSettingsActivity.navigationController;
        if (navController == null) {
            Intrinsics.m151734B("navigationController");
            navController = null;
        }
        if (navController.m38631X()) {
            interfaceSettingsActivity.m107489u0();
        } else {
            interfaceSettingsActivity.finish();
        }
    }

    /* JADX INFO: renamed from: A0 */
    public final Provider m107476A0() {
        Provider provider = this.paragraphConfigurator;
        if (provider != null) {
            return provider;
        }
        Intrinsics.m151734B("paragraphConfigurator");
        return null;
    }

    /* JADX INFO: renamed from: B0 */
    public final Preferences m107477B0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    /* JADX INFO: renamed from: C0 */
    public final ReadingTimeRepository m107478C0() {
        ReadingTimeRepository readingTimeRepository = this.readingTimeRepository;
        if (readingTimeRepository != null) {
            return readingTimeRepository;
        }
        Intrinsics.m151734B("readingTimeRepository");
        return null;
    }

    /* JADX INFO: renamed from: D0 */
    public final FirebaseRemoteConfig m107479D0() {
        FirebaseRemoteConfig firebaseRemoteConfig = this.remoteConfig;
        if (firebaseRemoteConfig != null) {
            return firebaseRemoteConfig;
        }
        Intrinsics.m151734B("remoteConfig");
        return null;
    }

    /* JADX INFO: renamed from: E0 */
    public final Router m107480E0() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    /* JADX INFO: renamed from: F0 */
    public final Server m107481F0() {
        Server server = this.server;
        if (server != null) {
            return server;
        }
        Intrinsics.m151734B(C14330zk.f104882a);
        return null;
    }

    /* JADX INFO: renamed from: G0 */
    public final ABTesting m107482G0() {
        ABTesting aBTesting = this.settings;
        if (aBTesting != null) {
            return aBTesting;
        }
        Intrinsics.m151734B("settings");
        return null;
    }

    /* JADX INFO: renamed from: H0 */
    public final StringResource m107483H0() {
        StringResource stringResource = this.stringResource;
        if (stringResource != null) {
            return stringResource;
        }
        Intrinsics.m151734B("stringResource");
        return null;
    }

    /* JADX INFO: renamed from: I0 */
    public final TranslateInspector m107484I0() {
        TranslateInspector translateInspector = this.translateInspector;
        if (translateInspector != null) {
            return translateInspector;
        }
        Intrinsics.m151734B("translateInspector");
        return null;
    }

    /* JADX INFO: renamed from: J0 */
    public final TranslationManager m107485J0() {
        TranslationManager translationManager = this.translationManager;
        if (translationManager != null) {
            return translationManager;
        }
        Intrinsics.m151734B("translationManager");
        return null;
    }

    /* JADX INFO: renamed from: K0 */
    public final TTS m107486K0() {
        TTS tts = this.tts;
        if (tts != null) {
            return tts;
        }
        Intrinsics.m151734B("tts");
        return null;
    }

    /* JADX INFO: renamed from: L0 */
    public final ActivityInterfaceSettingsBinding m107487L0() {
        return (ActivityInterfaceSettingsBinding) this.view.getValue(this, f116399F[0]);
    }

    /* JADX INFO: renamed from: M0 */
    public final void m107488M0() {
        MutableSharedFlow mutableSharedFlowM159283b = SharedFlowKt.m159283b(0, 0, null, 7, null);
        FirebaseRemoteConfig firebaseRemoteConfigM107479D0 = m107479D0();
        Server serverM107481F0 = m107481F0();
        Preferences preferencesM107477B0 = m107477B0();
        Colors colorsM107491w0 = m107491w0();
        FilesManager filesManagerM107492x0 = m107492x0();
        TTS ttsM107486K0 = m107486K0();
        LifecycleCoroutineScope lifecycleCoroutineScopeM31350a = LifecycleOwnerKt.m31350a(this);
        Object obj = m107476A0().get();
        Intrinsics.m151743i(obj, "get(...)");
        RecyclerView recyclerView = m107487L0().f116017e;
        Intrinsics.m151743i(recyclerView, "recyclerView");
        TranslateInspector translateInspectorM107484I0 = m107484I0();
        OnlineTranslationProvider onlineTranslationProviderM107494z0 = m107494z0();
        NetworkManager networkManagerM107493y0 = m107493y0();
        ABTesting aBTestingM107482G0 = m107482G0();
        TranslationManager translationManagerM107485J0 = m107485J0();
        Router routerM107480E0 = m107480E0();
        ReadingTimeRepository readingTimeRepositoryM107478C0 = m107478C0();
        StringResource stringResourceM107483H0 = m107483H0();
        RecyclerView.RecycledViewPool recycledViewPool = m107487L0().f116017e.getRecycledViewPool();
        Intrinsics.m151743i(recycledViewPool, "getRecycledViewPool(...)");
        try {
            m107487L0().f116017e.setAdapter(new ReaderUIStateStub(mutableSharedFlowM159283b, this, firebaseRemoteConfigM107479D0, serverM107481F0, preferencesM107477B0, colorsM107491w0, filesManagerM107492x0, ttsM107486K0, lifecycleCoroutineScopeM31350a, (ParagraphConfigurator) obj, recyclerView, translateInspectorM107484I0, onlineTranslationProviderM107494z0, networkManagerM107493y0, aBTestingM107482G0, translationManagerM107485J0, routerM107480E0, readingTimeRepositoryM107478C0, stringResourceM107483H0, recycledViewPool).getAdapter());
        } catch (IndexOutOfBoundsException e3) {
            e3.printStackTrace();
        }
        UserBackgroundDrawer userBackgroundDrawer = UserBackgroundDrawer.f118037a;
        RelativeLayout relativeLayoutM107191b = m107487L0().getRoot();
        Intrinsics.m151743i(relativeLayoutM107191b, "getRoot(...)");
        userBackgroundDrawer.m108581b(relativeLayoutM107191b, m107492x0(), m107477B0(), m107491w0());
        SoftKeysPanel.m108463o(SoftKeysPanel.f117961a, this, R.id.f115382p, R.id.f115372k1, 0, 8, null);
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new InterfaceSettingsActivity$initParagraph$1(mutableSharedFlowM159283b, this, null), 3, null);
    }

    @Override // com.kursx.smartbook.settings.reader.Hilt_InterfaceSettingsActivity, com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.f115414a);
        this.menu = (LinearLayout) findViewById(R.id.f115355f);
        this.navigationController = Navigation.m38971b(this, R.id.f115326T);
        m107487L0().f116017e.setLayoutManager(new LinearLayoutManager(this));
        LinearLayout linearLayout = this.menu;
        NavController navController = null;
        if (linearLayout == null) {
            Intrinsics.m151734B("menu");
            linearLayout = null;
        }
        linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.settings.reader.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                InterfaceSettingsActivity.m107474N0(this.f116530b, view);
            }
        });
        m107488M0();
        if (getIntent().hasExtra("FONT")) {
            NavController navController2 = this.navigationController;
            if (navController2 == null) {
                Intrinsics.m151734B("navigationController");
            } else {
                navController = navController2;
            }
            navController.m38627Q(R.id.f115304I);
        }
    }

    @Override // com.kursx.smartbook.shared.BaseActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        Intrinsics.m151744j(menu, "menu");
        return false;
    }

    /* JADX INFO: renamed from: u0 */
    public final void m107489u0() {
        CharSequence label;
        NavController navController = this.navigationController;
        String string = null;
        if (navController == null) {
            Intrinsics.m151734B("navigationController");
            navController = null;
        }
        NavDestination navDestinationM38621E = navController.m38621E();
        if (navDestinationM38621E != null && (label = navDestinationM38621E.getLabel()) != null) {
            string = label.toString();
        }
        m107490v0(string);
    }

    /* JADX INFO: renamed from: v0 */
    public final void m107490v0(String label) {
        TextView textView = (TextView) findViewById(R.id.f115328U);
        if (textView != null) {
            textView.setText(label);
        }
    }

    /* JADX INFO: renamed from: w0 */
    public final Colors m107491w0() {
        Colors colors = this.colors;
        if (colors != null) {
            return colors;
        }
        Intrinsics.m151734B("colors");
        return null;
    }

    /* JADX INFO: renamed from: x0 */
    public final FilesManager m107492x0() {
        FilesManager filesManager = this.filesManager;
        if (filesManager != null) {
            return filesManager;
        }
        Intrinsics.m151734B("filesManager");
        return null;
    }

    /* JADX INFO: renamed from: y0 */
    public final NetworkManager m107493y0() {
        NetworkManager networkManager = this.networkManager;
        if (networkManager != null) {
            return networkManager;
        }
        Intrinsics.m151734B("networkManager");
        return null;
    }

    /* JADX INFO: renamed from: z0 */
    public final OnlineTranslationProvider m107494z0() {
        OnlineTranslationProvider onlineTranslationProvider = this.onlineTranslationProvider;
        if (onlineTranslationProvider != null) {
            return onlineTranslationProvider;
        }
        Intrinsics.m151734B("onlineTranslationProvider");
        return null;
    }
}
