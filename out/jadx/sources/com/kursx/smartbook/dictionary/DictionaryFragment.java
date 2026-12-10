package com.kursx.smartbook.dictionary;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import androidx.cardview.widget.CardView;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentResultListener;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultLauncher;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.afollestad.materialdialogs.MaterialDialog;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.json.C13832nb;
import com.json.C14170v8;
import com.json.C14330zk;
import com.kursx.smartbook.cards.CardCreatorContract;
import com.kursx.smartbook.cards.CardEditorContract;
import com.kursx.smartbook.common.PreferredLanguage;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.dictionary.adapters.RecommendationsAdapter;
import com.kursx.smartbook.dictionary.adapters.WordCardsAdapter;
import com.kursx.smartbook.dictionary.databinding.FragmentDictionaryBinding;
import com.kursx.smartbook.export.CursorSwapper;
import com.kursx.smartbook.export.anki.AnkiApi;
import com.kursx.smartbook.export.anki.AnkiCardsDao;
import com.kursx.smartbook.export.reword.ReWordDao;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.SynchronizationApp;
import com.kursx.smartbook.p211db.dao.WordSelector;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.p211db.dao.p213sd.SDWordsDao;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.p211db.table.RecommendationEntity;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.DialogBuilder;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.SBResources;
import com.kursx.smartbook.shared.SharedViewModel;
import com.kursx.smartbook.shared.SynchronizationPossibilities;
import com.kursx.smartbook.shared.TTS;
import com.kursx.smartbook.shared.dto.CardCreatorContractDto;
import com.kursx.smartbook.shared.dto.CardEditorContractDto;
import com.kursx.smartbook.shared.dto.WordCard;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.AndroidEntryPoint;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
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
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000¼\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0005J!\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\b2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0005J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001f\u0010\u001aJ\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b \u0010\u001aJ\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020\b2\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020$H\u0016¢\u0006\u0004\b)\u0010'R\"\u00101\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00109\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010A\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R(\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010P\u001a\u00020J8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001d\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010X\u001a\u00020Q8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010`\u001a\u00020Y8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010g\u001a\u00020a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\"\u0010o\u001a\u00020h8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\"\u0010w\u001a\u00020p8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\"\u0010\u007f\u001a\u00020x8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R)\u0010\u0086\u0001\u001a\u00030\u0080\u00018\u0006@\u0006X\u0087.¢\u0006\u0017\n\u0005\b\"\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R*\u0010\u008e\u0001\u001a\u00030\u0087\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R)\u0010\u0095\u0001\u001a\u00030\u008f\u00018\u0006@\u0006X\u0087.¢\u0006\u0017\n\u0005\b\u0019\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R)\u0010\u009c\u0001\u001a\u00030\u0096\u00018\u0006@\u0006X\u0087.¢\u0006\u0017\n\u0005\b\u001b\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u0006\b\u009a\u0001\u0010\u009b\u0001R*\u0010¤\u0001\u001a\u00030\u009d\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001\"\u0006\b¢\u0001\u0010£\u0001R*\u0010¬\u0001\u001a\u00030¥\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¦\u0001\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R*\u0010´\u0001\u001a\u00030\u00ad\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001\"\u0006\b²\u0001\u0010³\u0001R*\u0010¼\u0001\u001a\u00030µ\u00018\u0016@\u0016X\u0097.¢\u0006\u0018\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001\"\u0006\bº\u0001\u0010»\u0001R)\u0010Ã\u0001\u001a\u00030½\u00018\u0006@\u0006X\u0087.¢\u0006\u0017\n\u0005\b \u0010¾\u0001\u001a\u0006\b¿\u0001\u0010À\u0001\"\u0006\bÁ\u0001\u0010Â\u0001R*\u0010Ë\u0001\u001a\u00030Ä\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÅ\u0001\u0010Æ\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001\"\u0006\bÉ\u0001\u0010Ê\u0001R!\u0010Ñ\u0001\u001a\u00030Ì\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÍ\u0001\u0010Î\u0001\u001a\u0006\bÏ\u0001\u0010Ð\u0001R(\u0010×\u0001\u001a\u00030Ò\u00018\u0016@\u0016X\u0097.¢\u0006\u0016\n\u0005\b\u0016\u0010Ó\u0001\u001a\u0005\bC\u0010Ô\u0001\"\u0006\bÕ\u0001\u0010Ö\u0001R!\u0010Ý\u0001\u001a\u00030Ø\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÙ\u0001\u0010Ú\u0001\u001a\u0006\bÛ\u0001\u0010Ü\u0001R\u001a\u0010á\u0001\u001a\u00030Þ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0001\u0010à\u0001R\u001e\u0010å\u0001\u001a\u0007\u0012\u0002\b\u00030â\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bã\u0001\u0010ä\u0001R(\u0010ê\u0001\u001a\u0014\u0012\u000f\u0012\r è\u0001*\u0005\u0018\u00010ç\u00010ç\u00010æ\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b&\u0010é\u0001R)\u0010í\u0001\u001a\u0014\u0012\u000f\u0012\r è\u0001*\u0005\u0018\u00010ë\u00010ë\u00010æ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bì\u0001\u0010é\u0001¨\u0006î\u0001"}, m150671d2 = {"Lcom/kursx/smartbook/dictionary/DictionaryFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/kursx/smartbook/dictionary/DictionaryMvpView;", "Lcom/kursx/smartbook/export/CursorSwapper;", "<init>", "()V", "Landroid/view/Menu;", "menu", "", "J0", "(Landroid/view/Menu;)V", "p0", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lkotlin/Function0;", "scroller", "Y0", "(Lkotlin/jvm/functions/Function0;)V", "D", "", C14170v8.h.f104147L, "u", "(I)V", "v", "Lkotlinx/coroutines/Job;", "l", "(I)Lkotlinx/coroutines/Job;", "o", "A", "Landroidx/fragment/app/FragmentActivity;", "s", "()Landroidx/fragment/app/FragmentActivity;", "", "cursorEmpty", "H", "(Z)V", "force", "b1", "Lcom/kursx/smartbook/shared/TTS;", "h", "Lcom/kursx/smartbook/shared/TTS;", "getTts", "()Lcom/kursx/smartbook/shared/TTS;", "setTts", "(Lcom/kursx/smartbook/shared/TTS;)V", "tts", "Lcom/kursx/smartbook/dictionary/adapters/RecommendationsAdapter;", "i", "Lcom/kursx/smartbook/dictionary/adapters/RecommendationsAdapter;", "B0", "()Lcom/kursx/smartbook/dictionary/adapters/RecommendationsAdapter;", "setRecommendationsAdapter", "(Lcom/kursx/smartbook/dictionary/adapters/RecommendationsAdapter;)V", "recommendationsAdapter", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "j", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "getDirectoriesManager", "()Lcom/kursx/smartbook/common/files/DirectoriesManager;", "setDirectoriesManager", "(Lcom/kursx/smartbook/common/files/DirectoriesManager;)V", "directoriesManager", "Lcom/kursx/smartbook/dictionary/DictionaryMvpPresenter;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/dictionary/DictionaryMvpPresenter;", "z0", "()Lcom/kursx/smartbook/dictionary/DictionaryMvpPresenter;", "setPresenter", "(Lcom/kursx/smartbook/dictionary/DictionaryMvpPresenter;)V", "presenter", "Lcom/kursx/smartbook/dictionary/adapters/WordCardsAdapter;", "Lcom/kursx/smartbook/dictionary/adapters/WordCardsAdapter;", "s0", "()Lcom/kursx/smartbook/dictionary/adapters/WordCardsAdapter;", "V0", "(Lcom/kursx/smartbook/dictionary/adapters/WordCardsAdapter;)V", "adapter", "Lcom/kursx/smartbook/dictionary/SDSynchronization;", "m", "Lcom/kursx/smartbook/dictionary/SDSynchronization;", "E0", "()Lcom/kursx/smartbook/dictionary/SDSynchronization;", "setSdSynchronization", "(Lcom/kursx/smartbook/dictionary/SDSynchronization;)V", "sdSynchronization", "Lcom/kursx/smartbook/db/dao/WordsDao;", C13832nb.f102296q, "Lcom/kursx/smartbook/db/dao/WordsDao;", "I0", "()Lcom/kursx/smartbook/db/dao/WordsDao;", "X0", "(Lcom/kursx/smartbook/db/dao/WordsDao;)V", "wordsDao", "Lcom/kursx/smartbook/server/Server;", "Lcom/kursx/smartbook/server/Server;", "getServer", "()Lcom/kursx/smartbook/server/Server;", "setServer", "(Lcom/kursx/smartbook/server/Server;)V", C14330zk.f104882a, "Lcom/kursx/smartbook/db/DatabaseHelper;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/db/DatabaseHelper;", "w0", "()Lcom/kursx/smartbook/db/DatabaseHelper;", "setDbHelper", "(Lcom/kursx/smartbook/db/DatabaseHelper;)V", "dbHelper", "Lcom/kursx/smartbook/prefs/Preferences;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/prefs/Preferences;", "y0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/export/anki/AnkiCardsDao;", "r", "Lcom/kursx/smartbook/export/anki/AnkiCardsDao;", "t0", "()Lcom/kursx/smartbook/export/anki/AnkiCardsDao;", "setAnkiCardsDao", "(Lcom/kursx/smartbook/export/anki/AnkiCardsDao;)V", "ankiCardsDao", "Lcom/kursx/smartbook/db/dao/sd/SDWordsDao;", "Lcom/kursx/smartbook/db/dao/sd/SDWordsDao;", "F0", "()Lcom/kursx/smartbook/db/dao/sd/SDWordsDao;", "setSdWordsDao", "(Lcom/kursx/smartbook/db/dao/sd/SDWordsDao;)V", "sdWordsDao", "Lcom/kursx/smartbook/export/reword/ReWordDao;", "t", "Lcom/kursx/smartbook/export/reword/ReWordDao;", "A0", "()Lcom/kursx/smartbook/export/reword/ReWordDao;", "setReWordDao", "(Lcom/kursx/smartbook/export/reword/ReWordDao;)V", "reWordDao", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "getAnalytics", "()Lcom/kursx/smartbook/shared/AnalyticsImpl;", "setAnalytics", "(Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "analytics", "Lcom/kursx/smartbook/export/anki/AnkiApi;", "Lcom/kursx/smartbook/export/anki/AnkiApi;", "getAnkiApi", "()Lcom/kursx/smartbook/export/anki/AnkiApi;", "setAnkiApi", "(Lcom/kursx/smartbook/export/anki/AnkiApi;)V", "ankiApi", "Lcom/kursx/smartbook/db/dao/WordSelector;", "w", "Lcom/kursx/smartbook/db/dao/WordSelector;", "H0", "()Lcom/kursx/smartbook/db/dao/WordSelector;", "setWordSelector", "(Lcom/kursx/smartbook/db/dao/WordSelector;)V", "wordSelector", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "x", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "C0", "()Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "setRecommendationsManager", "(Lcom/kursx/smartbook/db/repository/RecommendationsRepository;)V", "recommendationsManager", "Lcom/kursx/smartbook/common/PreferredLanguage;", "y", "Lcom/kursx/smartbook/common/PreferredLanguage;", "x0", "()Lcom/kursx/smartbook/common/PreferredLanguage;", "setPreferredLanguage", "(Lcom/kursx/smartbook/common/PreferredLanguage;)V", "preferredLanguage", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "z", "Lcom/kursx/smartbook/shared/PurchasesChecker;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/kursx/smartbook/shared/PurchasesChecker;", "setPurchasesChecker", "(Lcom/kursx/smartbook/shared/PurchasesChecker;)V", "purchasesChecker", "Lcom/kursx/smartbook/shared/preferences/Colors;", "Lcom/kursx/smartbook/shared/preferences/Colors;", "v0", "()Lcom/kursx/smartbook/shared/preferences/Colors;", "setColors", "(Lcom/kursx/smartbook/shared/preferences/Colors;)V", "colors", "Lcom/kursx/smartbook/shared/routing/Router;", "B", "Lcom/kursx/smartbook/shared/routing/Router;", "D0", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/shared/SharedViewModel;", "C", "Lkotlin/Lazy;", "G0", "()Lcom/kursx/smartbook/shared/SharedViewModel;", "sharedViewModel", "Lcom/kursx/smartbook/shared/SynchronizationPossibilities;", "Lcom/kursx/smartbook/shared/SynchronizationPossibilities;", "()Lcom/kursx/smartbook/shared/SynchronizationPossibilities;", "W0", "(Lcom/kursx/smartbook/shared/SynchronizationPossibilities;)V", "synchronizationPossibilities", "Lcom/kursx/smartbook/dictionary/databinding/FragmentDictionaryBinding;", "E", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "u0", "()Lcom/kursx/smartbook/dictionary/databinding/FragmentDictionaryBinding;", "binding", "Lcom/kursx/smartbook/db/SynchronizationApp;", "F", "Lcom/kursx/smartbook/db/SynchronizationApp;", "synchronizationApp", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "bottomSheetBehavior", "Landroidx/activity/result/ActivityResultLauncher;", "Lcom/kursx/smartbook/shared/dto/CardEditorContractDto;", "kotlin.jvm.PlatformType", "Landroidx/activity/result/ActivityResultLauncher;", "wordEditor", "Lcom/kursx/smartbook/shared/dto/CardCreatorContractDto;", "I", "wordCreator", "dictionary_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class DictionaryFragment extends Hilt_DictionaryFragment implements DictionaryMvpView, CursorSwapper {

    /* JADX INFO: renamed from: J */
    static final /* synthetic */ KProperty[] f108460J = {Reflection.m151775j(new PropertyReference1Impl(DictionaryFragment.class, "binding", "getBinding()Lcom/kursx/smartbook/dictionary/databinding/FragmentDictionaryBinding;", 0))};

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public Colors colors;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final Lazy sharedViewModel;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public SynchronizationPossibilities synchronizationPossibilities;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private SynchronizationApp synchronizationApp;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private BottomSheetBehavior bottomSheetBehavior;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final ActivityResultLauncher wordEditor;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final ActivityResultLauncher wordCreator;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public TTS tts;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public RecommendationsAdapter recommendationsAdapter;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public DirectoriesManager directoriesManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public DictionaryMvpPresenter presenter;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public WordCardsAdapter adapter;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public SDSynchronization sdSynchronization;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public WordsDao wordsDao;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Server server;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public DatabaseHelper dbHelper;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public AnkiCardsDao ankiCardsDao;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public SDWordsDao sdWordsDao;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public ReWordDao reWordDao;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public AnalyticsImpl analytics;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public AnkiApi ankiApi;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public WordSelector wordSelector;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public RecommendationsRepository recommendationsManager;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public PreferredLanguage preferredLanguage;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public PurchasesChecker purchasesChecker;

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f108489a;

        static {
            int[] iArr = new int[SynchronizationApp.values().length];
            try {
                iArr[SynchronizationApp.ReWord.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SynchronizationApp.Anki.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SynchronizationApp.SmartDictionary.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f108489a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.kursx.smartbook.dictionary.DictionaryFragment$onViewCreated$8 */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.dictionary.DictionaryFragment$onViewCreated$8", m151441f = "DictionaryFragment.kt", m151442l = {234}, m151443m = "invokeSuspend")
    static final class C146088 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f108503l;

        /* JADX INFO: renamed from: com.kursx.smartbook.dictionary.DictionaryFragment$onViewCreated$8$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0016\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005H\n"}, m150671d2 = {"<anonymous>", "", "recommendations", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/db/table/RecommendationEntity;", "Lkotlin/collections/ArrayList;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "com.kursx.smartbook.dictionary.DictionaryFragment$onViewCreated$8$1", m151441f = "DictionaryFragment.kt", m151442l = {}, m151443m = "invokeSuspend")
        static final class AnonymousClass1 extends SuspendLambda implements Function2<ArrayList<RecommendationEntity>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            int f108505l;

            /* JADX INFO: renamed from: m */
            /* synthetic */ Object f108506m;

            /* JADX INFO: renamed from: n */
            final /* synthetic */ DictionaryFragment f108507n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(DictionaryFragment dictionaryFragment, Continuation continuation) {
                super(2, continuation);
                this.f108507n = dictionaryFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f108507n, continuation);
                anonymousClass1.f108506m = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
            public final Object invoke(ArrayList arrayList, Continuation continuation) {
                return ((AnonymousClass1) create(arrayList, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.m151432f();
                if (this.f108505l != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
                ArrayList arrayList = (ArrayList) this.f108506m;
                if (this.f108507n.m102080B0().getWords().isEmpty() && !arrayList.isEmpty()) {
                    BottomSheetBehavior bottomSheetBehavior = this.f108507n.bottomSheetBehavior;
                    if (bottomSheetBehavior == null) {
                        Intrinsics.m151734B("bottomSheetBehavior");
                        bottomSheetBehavior = null;
                    }
                    bottomSheetBehavior.m75251f(4);
                }
                this.f108507n.m102080B0().m102299k(arrayList);
                this.f108507n.m102080B0().notifyDataSetChanged();
                if (arrayList.isEmpty()) {
                    TextView bottomSheetDescription = this.f108507n.m102076u0().f108823c.f108793c;
                    Intrinsics.m151743i(bottomSheetDescription, "bottomSheetDescription");
                    ViewExtensionsKt.m108797r(bottomSheetDescription);
                    this.f108507n.m102076u0().f108823c.f108796f.setText(this.f108507n.getString(com.kursx.smartbook.shared.R.string.f117664W6));
                } else {
                    TextView bottomSheetDescription2 = this.f108507n.m102076u0().f108823c.f108793c;
                    Intrinsics.m151743i(bottomSheetDescription2, "bottomSheetDescription");
                    ViewExtensionsKt.m108795p(bottomSheetDescription2);
                    this.f108507n.m102076u0().f108823c.f108796f.setText(this.f108507n.getString(com.kursx.smartbook.shared.R.string.f117664W6) + " (" + arrayList.size() + ")");
                }
                return Unit.f175455a;
            }
        }

        C146088(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DictionaryFragment.this.new C146088(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C146088) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f108503l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Flow flowMo102155o = DictionaryFragment.this.m102109z0().getRecommendations();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(DictionaryFragment.this, null);
                this.f108503l = 1;
                if (FlowKt.m159110k(flowMo102155o, anonymousClass1, this) == objF) {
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

    /* JADX INFO: renamed from: com.kursx.smartbook.dictionary.DictionaryFragment$onViewCreated$9 */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.dictionary.DictionaryFragment$onViewCreated$9", m151441f = "DictionaryFragment.kt", m151442l = {256}, m151443m = "invokeSuspend")
    static final class C146099 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f108508l;

        /* JADX INFO: renamed from: com.kursx.smartbook.dictionary.DictionaryFragment$onViewCreated$9$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes2.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m150671d2 = {"<anonymous>", "", "it", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "com.kursx.smartbook.dictionary.DictionaryFragment$onViewCreated$9$1", m151441f = "DictionaryFragment.kt", m151442l = {}, m151443m = "invokeSuspend")
        static final class AnonymousClass1 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            int f108510l;

            /* JADX INFO: renamed from: m */
            final /* synthetic */ DictionaryFragment f108511m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(DictionaryFragment dictionaryFragment, Continuation continuation) {
                super(2, continuation);
                this.f108511m = dictionaryFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.f108511m, continuation);
            }

            public final Object invoke(int i3, Continuation continuation) {
                return ((AnonymousClass1) create(Integer.valueOf(i3), continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                return invoke(((Number) obj).intValue(), (Continuation) obj2);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.m151432f();
                if (this.f108510l != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
                DictionaryFragment.m102052Z0(this.f108511m, null, 1, null);
                return Unit.f175455a;
            }
        }

        C146099(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DictionaryFragment.this.new C146099(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C146099) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f108508l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                StateFlow stateFlowM108451g = DictionaryFragment.this.m102033G0().getSwapDictionaryCursorFlow();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(DictionaryFragment.this, null);
                this.f108508l = 1;
                if (FlowKt.m159110k(stateFlowM108451g, anonymousClass1, this) == objF) {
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

    public DictionaryFragment() {
        super(R.layout.f108680c);
        final Function0 function0 = null;
        this.sharedViewModel = FragmentViewModelLazyKt.m31182c(this, Reflection.m151767b(SharedViewModel.class), new Function0<ViewModelStore>() { // from class: com.kursx.smartbook.dictionary.DictionaryFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.m151743i(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<CreationExtras>() { // from class: com.kursx.smartbook.dictionary.DictionaryFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function1 = function0;
                if (function1 != null && (creationExtras = (CreationExtras) function1.invoke()) != null) {
                    return creationExtras;
                }
                CreationExtras defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.m151743i(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.kursx.smartbook.dictionary.DictionaryFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = this.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.m151743i(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
        this.binding = FragmentViewBindings.m42712e(this, new Function1<DictionaryFragment, FragmentDictionaryBinding>() { // from class: com.kursx.smartbook.dictionary.DictionaryFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return FragmentDictionaryBinding.m102311a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
        this.synchronizationApp = SynchronizationApp.SmartBook;
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = registerForActivityResult(new CardEditorContract(false), new ActivityResultCallback() { // from class: com.kursx.smartbook.dictionary.s
            @Override // androidx.view.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                DictionaryFragment.m102061e1(this.f108970b, (String) obj);
            }
        });
        Intrinsics.m151743i(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.wordEditor = activityResultLauncherRegisterForActivityResult;
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult2 = registerForActivityResult(new CardCreatorContract(false), new ActivityResultCallback() { // from class: com.kursx.smartbook.dictionary.b
            @Override // androidx.view.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                DictionaryFragment.m102057c1(this.f108783b, (String) obj);
            }
        });
        Intrinsics.m151743i(activityResultLauncherRegisterForActivityResult2, "registerForActivityResult(...)");
        this.wordCreator = activityResultLauncherRegisterForActivityResult2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G0 */
    public final SharedViewModel m102033G0() {
        return (SharedViewModel) this.sharedViewModel.getValue();
    }

    /* JADX INFO: renamed from: J0 */
    private final void m102034J0(Menu menu) {
        menu.findItem(R.id.f108670s).setVisible(mo102096k().getSettings());
        menu.findItem(R.id.f108664m).setVisible(mo102096k().getClear());
        menu.findItem(R.id.f108670s).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.kursx.smartbook.dictionary.e
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return DictionaryFragment.m102035K0(this.f108853a, menuItem);
            }
        });
        menu.findItem(R.id.f108664m).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.kursx.smartbook.dictionary.f
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return DictionaryFragment.m102036L0(this.f108944a, menuItem);
            }
        });
        MenuItem menuItemFindItem = menu.findItem(R.id.f108652a);
        if (!mo102096k().getCom.applovin.sdk.AppLovinEventTypes.USER_EXECUTED_SEARCH java.lang.String()) {
            menuItemFindItem.setVisible(false);
            return;
        }
        View actionView = menuItemFindItem.getActionView();
        SearchView searchView = actionView instanceof SearchView ? (SearchView) actionView : null;
        if (searchView != null) {
            searchView.setOnCloseListener(new SearchView.OnCloseListener() { // from class: com.kursx.smartbook.dictionary.g
                @Override // androidx.appcompat.widget.SearchView.OnCloseListener
                /* JADX INFO: renamed from: a */
                public final boolean mo1759a() {
                    return DictionaryFragment.m102037M0(this.f108946a);
                }
            });
        }
        if (m102109z0().getFilter().length() > 0 && searchView != null) {
            searchView.m1750L(m102109z0().getFilter(), true);
        }
        if (searchView != null) {
            searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: com.kursx.smartbook.dictionary.DictionaryFragment$onCreateOptionsMenu$4
                @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
                /* JADX INFO: renamed from: a */
                public boolean mo1760a(String newText) {
                    Intrinsics.m151744j(newText, "newText");
                    this.f108496a.m102109z0().mo102156q(StringExtensionsKt.m108765d(newText));
                    DictionaryFragment.m102052Z0(this.f108496a, null, 1, null);
                    return true;
                }

                @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
                /* JADX INFO: renamed from: b */
                public boolean mo1761b(String query) {
                    Intrinsics.m151744j(query, "query");
                    return false;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K0 */
    public static final boolean m102035K0(DictionaryFragment dictionaryFragment, MenuItem it) {
        Intrinsics.m151744j(it, "it");
        Router.DefaultImpls.m108935d(dictionaryFragment.m102083D0(), Router.BottomSheet.DictionarySettings.f118295a, null, 2, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L0 */
    public static final boolean m102036L0(DictionaryFragment dictionaryFragment, MenuItem it) {
        Intrinsics.m151744j(it, "it");
        dictionaryFragment.m102073p0();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M0 */
    public static final boolean m102037M0(DictionaryFragment dictionaryFragment) {
        m102052Z0(dictionaryFragment, null, 1, null);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N0 */
    public static final void m102038N0(DictionaryFragment dictionaryFragment, View view) {
        dictionaryFragment.requireActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O0 */
    public static final void m102039O0(DictionaryFragment dictionaryFragment, View view) {
        dictionaryFragment.wordCreator.m420a(new CardCreatorContractDto("", (String) dictionaryFragment.m102107x0().invoke(), null, null, null, null, null, null, 252, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P0 */
    public static final void m102040P0(DictionaryFragment dictionaryFragment, View view) {
        Router.DefaultImpls.m108935d(dictionaryFragment.m102083D0(), new Router.BottomSheet.Export(dictionaryFragment.m102109z0().mo102154n()), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q0 */
    public static final void m102041Q0(DictionaryFragment dictionaryFragment, View view) {
        Router routerM102083D0 = dictionaryFragment.m102083D0();
        String string = dictionaryFragment.getString(com.kursx.smartbook.shared.R.string.f117664W6);
        Intrinsics.m151743i(string, "getString(...)");
        String string2 = dictionaryFragment.getString(com.kursx.smartbook.shared.R.string.f117502E6);
        Intrinsics.m151743i(string2, "getString(...)");
        Router.DefaultImpls.m108935d(routerM102083D0, new Router.BottomSheet.StoreVideo(string, string2, "recommendations.mp4"), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R0 */
    public static final void m102042R0(DictionaryFragment dictionaryFragment, View view) {
        BottomSheetBehavior bottomSheetBehavior = dictionaryFragment.bottomSheetBehavior;
        BottomSheetBehavior bottomSheetBehavior2 = null;
        if (bottomSheetBehavior == null) {
            Intrinsics.m151734B("bottomSheetBehavior");
            bottomSheetBehavior = null;
        }
        if (bottomSheetBehavior.getState() == 4) {
            BottomSheetBehavior bottomSheetBehavior3 = dictionaryFragment.bottomSheetBehavior;
            if (bottomSheetBehavior3 == null) {
                Intrinsics.m151734B("bottomSheetBehavior");
            } else {
                bottomSheetBehavior2 = bottomSheetBehavior3;
            }
            bottomSheetBehavior2.m75251f(3);
            return;
        }
        BottomSheetBehavior bottomSheetBehavior4 = dictionaryFragment.bottomSheetBehavior;
        if (bottomSheetBehavior4 == null) {
            Intrinsics.m151734B("bottomSheetBehavior");
            bottomSheetBehavior4 = null;
        }
        if (bottomSheetBehavior4.getState() == 3) {
            BottomSheetBehavior bottomSheetBehavior5 = dictionaryFragment.bottomSheetBehavior;
            if (bottomSheetBehavior5 == null) {
                Intrinsics.m151734B("bottomSheetBehavior");
            } else {
                bottomSheetBehavior2 = bottomSheetBehavior5;
            }
            bottomSheetBehavior2.m75251f(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S0 */
    public static final void m102043S0(DictionaryFragment dictionaryFragment, View view) {
        Router.DefaultImpls.m108935d(dictionaryFragment.m102083D0(), new Router.BottomSheet.ColorPicker("RECOMMENDATIONS"), null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:30:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:50:0x010d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0154  */
    /* JADX INFO: renamed from: T0 */
    public static final void m102044T0(DictionaryFragment dictionaryFragment, CompoundButton compoundButton, boolean z2) {
        boolean zAfter;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        String subscriptionEnd;
        String email;
        if (z2) {
            PurchasesChecker purchasesCheckerMo102094d = dictionaryFragment.mo102094d();
            Profile profile = purchasesCheckerMo102094d.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
            UserDto userDto = (UserDto) profile.getUser().getValue();
            if (userDto == null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
                zAfter = false;
            } else {
                try {
                    zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                } catch (NumberFormatException e3) {
                    UserDto userDto2 = (UserDto) profile.getUser().getValue();
                    if (userDto2 == null || (email = userDto2.getEmail()) == null) {
                        email = "email";
                    }
                    LoggerKt.m108355b(e3, email);
                    zAfter = false;
                }
            }
            boolean z7 = true;
            if (zAfter) {
                z3 = true;
            } else {
                final Product product = Product.SUBSCRIPTION;
                final EncrDataImpl encrDataImplMo108403b = purchasesCheckerMo102094d.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.DictionaryFragment$onViewCreated$lambda$6$$inlined$isPremium$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                    }
                }.invoke(purchasesCheckerMo102094d)).booleanValue()) {
                    z3 = true;
                } else {
                    final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b2 = purchasesCheckerMo102094d.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.DictionaryFragment$onViewCreated$lambda$6$$inlined$isPremium$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                        }
                    }.invoke(purchasesCheckerMo102094d)).booleanValue()) {
                        z3 = true;
                    } else {
                        final Product product3 = Product.YEAR_SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b3 = purchasesCheckerMo102094d.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.DictionaryFragment$onViewCreated$lambda$6$$inlined$isPremium$3
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                            }
                        }.invoke(purchasesCheckerMo102094d)).booleanValue()) {
                            z3 = true;
                        } else {
                            final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                            final EncrDataImpl encrDataImplMo108403b4 = purchasesCheckerMo102094d.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.DictionaryFragment$onViewCreated$lambda$6$$inlined$isPremium$4
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                    Intrinsics.m151744j(purchasesChecker, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
                                }
                            }.invoke(purchasesCheckerMo102094d)).booleanValue()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        }
                    }
                }
            }
            if (z3) {
                z4 = true;
            } else {
                final Product product5 = Product.PREMIUM;
                Product product6 = Product.OFFLINE;
                if (product5 == product6 && purchasesCheckerMo102094d.getRegionManager().m108431m()) {
                    z5 = true;
                } else {
                    final EncrDataImpl encrDataImplMo108403b5 = purchasesCheckerMo102094d.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.DictionaryFragment$onViewCreated$lambda$6$$inlined$isPremium$5
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b5.getPreferences().m119168p(product5.mo108387e(), false));
                        }
                    }.invoke(purchasesCheckerMo102094d)).booleanValue() || ((Boolean) purchasesCheckerMo102094d.getSecretPrefs().m108259n(product5).invoke(purchasesCheckerMo102094d)).booleanValue()) {
                        z5 = true;
                    } else {
                        final Profile profile2 = purchasesCheckerMo102094d.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.DictionaryFragment$onViewCreated$lambda$6$$inlined$isPremium$6
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                String purchases;
                                List listO0;
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                UserDto userDto3 = (UserDto) profile2.getUser().getValue();
                                return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product5.mo108386d()));
                            }
                        }.invoke(purchasesCheckerMo102094d)).booleanValue()) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                    }
                }
                if (z5) {
                    z4 = true;
                } else {
                    final Product product7 = Product.REWORD_PREMIUM;
                    if (product7 == product6 && purchasesCheckerMo102094d.getRegionManager().m108431m()) {
                        z6 = true;
                    } else {
                        final EncrDataImpl encrDataImplMo108403b6 = purchasesCheckerMo102094d.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.DictionaryFragment$onViewCreated$lambda$6$$inlined$isPremium$7
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b6.getPreferences().m119168p(product7.mo108387e(), false));
                            }
                        }.invoke(purchasesCheckerMo102094d)).booleanValue() || ((Boolean) purchasesCheckerMo102094d.getSecretPrefs().m108259n(product7).invoke(purchasesCheckerMo102094d)).booleanValue()) {
                            z6 = true;
                        } else {
                            final Profile profile3 = purchasesCheckerMo102094d.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.DictionaryFragment$onViewCreated$lambda$6$$inlined$isPremium$8
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                    String purchases;
                                    List listO0;
                                    Intrinsics.m151744j(purchasesChecker, "<this>");
                                    UserDto userDto3 = (UserDto) profile3.getUser().getValue();
                                    return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product7.mo108386d()));
                                }
                            }.invoke(purchasesCheckerMo102094d)).booleanValue()) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                        }
                    }
                    if (z6) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
            }
            if (!z4) {
                PurchasesChecker purchasesCheckerMo102094d2 = dictionaryFragment.mo102094d();
                final Product product8 = Product.RECOMMENDATIONS;
                if (product8 != Product.OFFLINE || !purchasesCheckerMo102094d2.getRegionManager().m108431m()) {
                    final EncrDataImpl encrDataImplMo108403b7 = purchasesCheckerMo102094d2.getSecretPrefs();
                    if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.DictionaryFragment$onViewCreated$lambda$6$$inlined$hasAccess$1
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b7.getPreferences().m119168p(product8.mo108387e(), false));
                        }
                    }.invoke(purchasesCheckerMo102094d2)).booleanValue() && !((Boolean) purchasesCheckerMo102094d2.getSecretPrefs().m108259n(product8).invoke(purchasesCheckerMo102094d2)).booleanValue()) {
                        final Profile profile4 = purchasesCheckerMo102094d2.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                        if (!((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.dictionary.DictionaryFragment$onViewCreated$lambda$6$$inlined$hasAccess$2
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                String purchases;
                                List listO0;
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                UserDto userDto3 = (UserDto) profile4.getUser().getValue();
                                return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product8.mo108386d()));
                            }
                        }.invoke(purchasesCheckerMo102094d2)).booleanValue()) {
                            z7 = false;
                        }
                    }
                }
                if (!z7) {
                    Router.DefaultImpls.m108934c(dictionaryFragment.m102083D0(), new DestinationActivity.Store(product8), null, false, false, null, 30, null);
                    compoundButton.setChecked(false);
                    return;
                }
            }
        }
        CardView color = dictionaryFragment.m102076u0().f108823c.f108797g;
        Intrinsics.m151743i(color, "color");
        color.setVisibility(z2 ? 0 : 8);
        dictionaryFragment.m102081C0().mo101621e(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U0 */
    public static final void m102046U0(DictionaryFragment dictionaryFragment, String str, Bundle bundle) {
        Intrinsics.m151744j(str, "<unused var>");
        Intrinsics.m151744j(bundle, "bundle");
        if (bundle.containsKey("COLOR")) {
            int i3 = bundle.getInt("COLOR");
            Preferences preferencesM102108y0 = dictionaryFragment.m102108y0();
            SBResources sBResources = SBResources.f117956a;
            Resources resources = dictionaryFragment.getResources();
            Intrinsics.m151743i(resources, "getResources(...)");
            preferencesM102108y0.m104929A(sBResources.m108448i(resources) ? SBKey.NIGHT_RECOMMENDATIONS_COLOR.f112628c : SBKey.RECOMMENDATIONS_COLOR.f112655c, i3);
            CardView cardView = dictionaryFragment.m102076u0().f108823c.f108797g;
            Colors colorsM102105v0 = dictionaryFragment.m102105v0();
            Context contextRequireContext = dictionaryFragment.requireContext();
            Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
            cardView.setCardBackgroundColor(colorsM102105v0.m108903h(contextRequireContext));
        }
    }

    /* JADX INFO: renamed from: Z0 */
    public static /* synthetic */ void m102052Z0(DictionaryFragment dictionaryFragment, Function0 function0, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            function0 = new Function0() { // from class: com.kursx.smartbook.dictionary.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DictionaryFragment.m102054a1();
                }
            };
        }
        dictionaryFragment.m102092Y0(function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a1 */
    public static final Unit m102054a1() {
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c1 */
    public static final void m102057c1(DictionaryFragment dictionaryFragment, String str) {
        if (str != null) {
            RecyclerView.LayoutManager layoutManager = dictionaryFragment.m102076u0().f108826f.getLayoutManager();
            Intrinsics.m151742h(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager");
            final StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            final int[] iArrM40201Z = staggeredGridLayoutManager.m40201Z(null);
            dictionaryFragment.m102092Y0(new Function0() { // from class: com.kursx.smartbook.dictionary.h
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DictionaryFragment.m102059d1(staggeredGridLayoutManager, iArrM40201Z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d1 */
    public static final Unit m102059d1(StaggeredGridLayoutManager staggeredGridLayoutManager, int[] iArr) {
        Intrinsics.m151741g(iArr);
        staggeredGridLayoutManager.scrollToPosition(ArraysKt.m150948N0(iArr));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e1 */
    public static final void m102061e1(DictionaryFragment dictionaryFragment, String str) {
        RecyclerView.LayoutManager layoutManager = dictionaryFragment.m102076u0().f108826f.getLayoutManager();
        Intrinsics.m151742h(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.StaggeredGridLayoutManager");
        final StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
        final int[] iArrM40201Z = staggeredGridLayoutManager.m40201Z(null);
        dictionaryFragment.m102092Y0(new Function0() { // from class: com.kursx.smartbook.dictionary.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DictionaryFragment.m102063f1(staggeredGridLayoutManager, iArrM40201Z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f1 */
    public static final Unit m102063f1(StaggeredGridLayoutManager staggeredGridLayoutManager, int[] iArr) {
        Intrinsics.m151741g(iArr);
        staggeredGridLayoutManager.scrollToPosition(ArraysKt.m150948N0(iArr));
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: p0 */
    private final void m102073p0() {
        DialogBuilder dialogBuilder = DialogBuilder.f117290a;
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        MaterialDialog.m43403v(dialogBuilder.m108235f(contextRequireContext, getString(com.kursx.smartbook.shared.R.string.f117887v0) + "?", com.kursx.smartbook.shared.R.string.f117832p), Integer.valueOf(android.R.string.ok), null, new Function1() { // from class: com.kursx.smartbook.dictionary.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DictionaryFragment.m102074q0(this.f108955b, (MaterialDialog) obj);
            }
        }, 2, null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q0 */
    public static final Unit m102074q0(DictionaryFragment dictionaryFragment, MaterialDialog it) {
        Intrinsics.m151744j(it, "it");
        dictionaryFragment.m102109z0().mo102151f();
        dictionaryFragment.m102087H0().mo101476f();
        m102052Z0(dictionaryFragment, null, 1, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public static final Unit m102075r0(DictionaryFragment dictionaryFragment, int i3, MaterialDialog it) {
        Intrinsics.m151744j(it, "it");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(dictionaryFragment), null, null, new DictionaryFragment$deleteWord$1$1(dictionaryFragment, i3, null), 3, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u0 */
    public final FragmentDictionaryBinding m102076u0() {
        return (FragmentDictionaryBinding) this.binding.getValue(this, f108460J[0]);
    }

    @Override // com.kursx.smartbook.dictionary.DictionaryMvpView
    /* JADX INFO: renamed from: A */
    public void mo102077A(int position) {
        WordCard wordCardMo102281p = m102101s0().mo102281p(position);
        if (wordCardMo102281p == null) {
            return;
        }
        m102109z0().mo102153i(wordCardMo102281p.getText(), wordCardMo102281p.getLang());
    }

    /* JADX INFO: renamed from: A0 */
    public final ReWordDao m102078A0() {
        ReWordDao reWordDao = this.reWordDao;
        if (reWordDao != null) {
            return reWordDao;
        }
        Intrinsics.m151734B("reWordDao");
        return null;
    }

    @Override // com.kursx.smartbook.shared.mvp.MvpView
    /* JADX INFO: renamed from: B */
    public void mo102079B(int i3) {
        DictionaryMvpView.DefaultImpls.m102159b(this, i3);
    }

    /* JADX INFO: renamed from: B0 */
    public final RecommendationsAdapter m102080B0() {
        RecommendationsAdapter recommendationsAdapter = this.recommendationsAdapter;
        if (recommendationsAdapter != null) {
            return recommendationsAdapter;
        }
        Intrinsics.m151734B("recommendationsAdapter");
        return null;
    }

    /* JADX INFO: renamed from: C0 */
    public final RecommendationsRepository m102081C0() {
        RecommendationsRepository recommendationsRepository = this.recommendationsManager;
        if (recommendationsRepository != null) {
            return recommendationsRepository;
        }
        Intrinsics.m151734B("recommendationsManager");
        return null;
    }

    @Override // com.kursx.smartbook.dictionary.DictionaryMvpView
    /* JADX INFO: renamed from: D */
    public void mo102082D() {
        Router.DefaultImpls.m108934c(m102083D0(), new DestinationActivity.Store(Product.RECOMMENDATIONS), null, false, false, null, 30, null);
    }

    /* JADX INFO: renamed from: D0 */
    public final Router m102083D0() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    /* JADX INFO: renamed from: E0 */
    public final SDSynchronization m102084E0() {
        SDSynchronization sDSynchronization = this.sdSynchronization;
        if (sDSynchronization != null) {
            return sDSynchronization;
        }
        Intrinsics.m151734B("sdSynchronization");
        return null;
    }

    /* JADX INFO: renamed from: F0 */
    public final SDWordsDao m102085F0() {
        SDWordsDao sDWordsDao = this.sdWordsDao;
        if (sDWordsDao != null) {
            return sDWordsDao;
        }
        Intrinsics.m151734B("sdWordsDao");
        return null;
    }

    @Override // com.kursx.smartbook.dictionary.DictionaryMvpView
    /* JADX INFO: renamed from: H */
    public void mo102086H(boolean cursorEmpty) {
        if (cursorEmpty) {
            TextView dictionaryHint = m102076u0().f108825e;
            Intrinsics.m151743i(dictionaryHint, "dictionaryHint");
            ViewExtensionsKt.m108797r(dictionaryHint);
            m102076u0().f108829i.setText("");
            BottomSheetBehavior bottomSheetBehavior = this.bottomSheetBehavior;
            if (bottomSheetBehavior == null) {
                Intrinsics.m151734B("bottomSheetBehavior");
                bottomSheetBehavior = null;
            }
            bottomSheetBehavior.m75251f(4);
        } else {
            TextView dictionaryHint2 = m102076u0().f108825e;
            Intrinsics.m151743i(dictionaryHint2, "dictionaryHint");
            ViewExtensionsKt.m108795p(dictionaryHint2);
            TextView textView = m102076u0().f108829i;
            SynchronizationPossibilities synchronizationPossibilitiesMo102096k = mo102096k();
            Context contextRequireContext = requireContext();
            Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
            textView.setText(synchronizationPossibilitiesMo102096k.mo102729h(contextRequireContext));
        }
        CharSequence text = m102076u0().f108829i.getText();
        Intrinsics.m151743i(text, "getText(...)");
        if (text.length() == 0) {
            TextView title = m102076u0().f108829i;
            Intrinsics.m151743i(title, "title");
            ViewExtensionsKt.m108795p(title);
        } else {
            TextView title2 = m102076u0().f108829i;
            Intrinsics.m151743i(title2, "title");
            ViewExtensionsKt.m108797r(title2);
        }
        TextView textView2 = m102076u0().f108825e;
        SynchronizationPossibilities synchronizationPossibilitiesMo102096k2 = mo102096k();
        Context contextRequireContext2 = requireContext();
        Intrinsics.m151743i(contextRequireContext2, "requireContext(...)");
        textView2.setText(synchronizationPossibilitiesMo102096k2.mo102730i(contextRequireContext2));
    }

    /* JADX INFO: renamed from: H0 */
    public final WordSelector m102087H0() {
        WordSelector wordSelector = this.wordSelector;
        if (wordSelector != null) {
            return wordSelector;
        }
        Intrinsics.m151734B("wordSelector");
        return null;
    }

    /* JADX INFO: renamed from: I0 */
    public final WordsDao m102088I0() {
        WordsDao wordsDao = this.wordsDao;
        if (wordsDao != null) {
            return wordsDao;
        }
        Intrinsics.m151734B("wordsDao");
        return null;
    }

    /* JADX INFO: renamed from: V0 */
    public final void m102089V0(WordCardsAdapter wordCardsAdapter) {
        Intrinsics.m151744j(wordCardsAdapter, "<set-?>");
        this.adapter = wordCardsAdapter;
    }

    /* JADX INFO: renamed from: W0 */
    public void m102090W0(SynchronizationPossibilities synchronizationPossibilities) {
        Intrinsics.m151744j(synchronizationPossibilities, "<set-?>");
        this.synchronizationPossibilities = synchronizationPossibilities;
    }

    /* JADX INFO: renamed from: X0 */
    public final void m102091X0(WordsDao wordsDao) {
        Intrinsics.m151744j(wordsDao, "<set-?>");
        this.wordsDao = wordsDao;
    }

    /* JADX INFO: renamed from: Y0 */
    public final void m102092Y0(Function0 scroller) {
        Intrinsics.m151744j(scroller, "scroller");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new DictionaryFragment$swapCursor$2(this, scroller, null), 3, null);
    }

    /* JADX INFO: renamed from: b1 */
    public void m102093b1(boolean force) {
        WordsDao wordsDaoM102078A0;
        SynchronizationApp synchronizationAppM102270a = SynchronizationModule.f108744a.m102270a(m102108y0(), m102084E0());
        if (force || this.synchronizationApp.getId() != synchronizationAppM102270a.getId()) {
            this.synchronizationApp = synchronizationAppM102270a;
            int i3 = WhenMappings.f108489a[synchronizationAppM102270a.ordinal()];
            if (i3 == 1) {
                wordsDaoM102078A0 = m102078A0();
            } else if (i3 != 2) {
                wordsDaoM102078A0 = i3 != 3 ? m102106w0().getSbWordsDao() : m102085F0();
            } else {
                wordsDaoM102078A0 = m102102t0();
            }
            m102091X0(wordsDaoM102078A0);
            m102109z0().mo102150c(m102088I0());
            DictionaryModule dictionaryModule = DictionaryModule.f108539a;
            m102089V0(dictionaryModule.m102144a(m102108y0(), m102109z0(), m102106w0(), m102102t0(), m102078A0(), m102088I0(), m102084E0()));
            m102090W0(dictionaryModule.m102145b(m102108y0(), m102084E0()));
            m102076u0().f108830j.getMenu().findItem(R.id.f108670s).setVisible(mo102096k().getSettings());
            m102076u0().f108830j.getMenu().findItem(R.id.f108664m).setVisible(mo102096k().getClear());
            m102076u0().f108826f.setAdapter(m102101s0());
            m102101s0().notifyDataSetChanged();
            m102052Z0(this, null, 1, null);
        }
    }

    @Override // com.kursx.smartbook.dictionary.DictionaryMvpView
    /* JADX INFO: renamed from: d */
    public PurchasesChecker mo102094d() {
        PurchasesChecker purchasesChecker = this.purchasesChecker;
        if (purchasesChecker != null) {
            return purchasesChecker;
        }
        Intrinsics.m151734B("purchasesChecker");
        return null;
    }

    @Override // com.kursx.smartbook.shared.mvp.MvpView
    /* JADX INFO: renamed from: j */
    public Job mo102095j(Function2 function2, Function1 function1, boolean z2) {
        return DictionaryMvpView.DefaultImpls.m102158a(this, function2, function1, z2);
    }

    @Override // com.kursx.smartbook.dictionary.DictionaryMvpView
    /* JADX INFO: renamed from: k */
    public SynchronizationPossibilities mo102096k() {
        SynchronizationPossibilities synchronizationPossibilities = this.synchronizationPossibilities;
        if (synchronizationPossibilities != null) {
            return synchronizationPossibilities;
        }
        Intrinsics.m151734B("synchronizationPossibilities");
        return null;
    }

    @Override // com.kursx.smartbook.dictionary.DictionaryMvpView
    /* JADX INFO: renamed from: l */
    public Job mo102097l(int position) {
        return BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new DictionaryFragment$deleteRecommendation$1(this, position, null), 3, null);
    }

    @Override // com.kursx.smartbook.dictionary.DictionaryMvpView
    /* JADX INFO: renamed from: o */
    public void mo102098o(final int position) {
        DialogBuilder dialogBuilder = DialogBuilder.f117290a;
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        MaterialDialog.m43403v(dialogBuilder.m108234e(contextRequireContext, com.kursx.smartbook.shared.R.string.f117905x0, com.kursx.smartbook.shared.R.string.f117832p), Integer.valueOf(android.R.string.ok), null, new Function1() { // from class: com.kursx.smartbook.dictionary.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DictionaryFragment.m102075r0(this.f108785b, position, (MaterialDialog) obj);
            }
        }, 2, null).show();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        m102076u0().f108830j.mo1895x(R.menu.f108686a);
        Menu menu = m102076u0().f108830j.getMenu();
        Intrinsics.m151743i(menu, "getMenu(...)");
        m102034J0(menu);
        m102076u0().f108830j.setTitle(com.kursx.smartbook.shared.R.string.f117923z0);
        if (getActivity() instanceof DictionaryActivity) {
            m102076u0().f108830j.setNavigationIcon(com.kursx.smartbook.res.R.drawable.f114243c);
            m102076u0().f108830j.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.dictionary.j
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DictionaryFragment.m102038N0(this.f108958b, view2);
                }
            });
        }
        this.synchronizationApp = SynchronizationModule.f108744a.m102270a(m102108y0(), m102084E0());
        m102109z0().mo108886l(this);
        m102076u0().f108824d.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.dictionary.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DictionaryFragment.m102039O0(this.f108961b, view2);
            }
        });
        m102076u0().f108826f.setLayoutManager(new StaggeredGridLayoutManager(getResources().getInteger(com.kursx.smartbook.res.R.integer.f114268b), 1));
        BottomSheetBehavior bottomSheetBehaviorM75218s0 = BottomSheetBehavior.m75218s0(m102076u0().f108823c.f108792b);
        this.bottomSheetBehavior = bottomSheetBehaviorM75218s0;
        if (bottomSheetBehaviorM75218s0 == null) {
            Intrinsics.m151734B("bottomSheetBehavior");
            bottomSheetBehaviorM75218s0 = null;
        }
        bottomSheetBehaviorM75218s0.m75249e0(new BottomSheetBehavior.BottomSheetCallback() { // from class: com.kursx.smartbook.dictionary.DictionaryFragment.onViewCreated.3
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public void onSlide(View bottomSheet, float slideOffset) {
                Intrinsics.m151744j(bottomSheet, "bottomSheet");
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public void onStateChanged(View bottomSheet, int newState) {
                Intrinsics.m151744j(bottomSheet, "bottomSheet");
                if (1 == newState || 3 == newState) {
                    DictionaryFragment.this.m102076u0().f108824d.animate().scaleX(0.0f).scaleY(0.0f).setDuration(300L).start();
                } else if (4 == newState) {
                    DictionaryFragment.this.m102076u0().f108824d.animate().scaleX(1.0f).scaleY(1.0f).setDuration(300L).start();
                }
                if (newState == 3) {
                    DictionaryFragment.this.m102076u0().f108823c.f108794d.setImageResource(R.drawable.f108627d);
                } else {
                    if (newState != 4) {
                        return;
                    }
                    DictionaryFragment.this.m102076u0().f108823c.f108794d.setImageResource(R.drawable.f108626c);
                }
            }
        });
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        m102076u0().f108826f.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.kursx.smartbook.dictionary.DictionaryFragment.onViewCreated.4
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                Intrinsics.m151744j(recyclerView, "recyclerView");
                Job job = (Job) objectRef.f175969b;
                if (job != null) {
                    Job.DefaultImpls.m158513a(job, null, 1, null);
                }
                Ref.ObjectRef objectRef2 = objectRef;
                LifecycleOwner viewLifecycleOwner = this.getViewLifecycleOwner();
                Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                objectRef2.f175969b = BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(viewLifecycleOwner), null, null, new DictionaryFragment$onViewCreated$4$onScrolled$1(this, dy, null), 3, null);
            }
        });
        m102076u0().f108828h.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.dictionary.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DictionaryFragment.m102040P0(this.f108964b, view2);
            }
        });
        m102076u0().f108823c.f108798h.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.dictionary.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DictionaryFragment.m102041Q0(this.f108965b, view2);
            }
        });
        m102076u0().f108823c.f108796f.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.dictionary.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DictionaryFragment.m102042R0(this.f108966b, view2);
            }
        });
        m102076u0().f108823c.f108795e.setAdapter(m102080B0());
        m102076u0().f108823c.f108795e.setLayoutManager(new LinearLayoutManager(requireContext()));
        BottomSheetBehavior bottomSheetBehavior = this.bottomSheetBehavior;
        if (bottomSheetBehavior == null) {
            Intrinsics.m151734B("bottomSheetBehavior");
            bottomSheetBehavior = null;
        }
        bottomSheetBehavior.m75251f(5);
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new C146088(null), 3, null);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(viewLifecycleOwner), null, null, new C146099(null), 3, null);
        boolean zM104950k = m102108y0().m104950k(SBKey.SETTING_SHOW_RECOMMENDATIONS.f112718c, false);
        CardView cardView = m102076u0().f108823c.f108797g;
        Colors colorsM102105v0 = m102105v0();
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        cardView.setCardBackgroundColor(colorsM102105v0.m108903h(contextRequireContext));
        m102076u0().f108823c.f108802l.setChecked(zM104950k);
        CardView color = m102076u0().f108823c.f108797g;
        Intrinsics.m151743i(color, "color");
        color.setVisibility(zM104950k ? 0 : 8);
        m102076u0().f108823c.f108797g.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.dictionary.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DictionaryFragment.m102043S0(this.f108967b, view2);
            }
        });
        m102076u0().f108823c.f108802l.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.kursx.smartbook.dictionary.p
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                DictionaryFragment.m102044T0(this.f108968a, compoundButton, z2);
            }
        });
        requireActivity().getSupportFragmentManager().m30965I1("COLOR", requireActivity(), new FragmentResultListener() { // from class: com.kursx.smartbook.dictionary.q
            @Override // androidx.fragment.app.FragmentResultListener
            /* JADX INFO: renamed from: a */
            public final void mo31049a(String str, Bundle bundle) {
                DictionaryFragment.m102046U0(this.f108969a, str, bundle);
            }
        });
    }

    @Override // com.kursx.smartbook.shared.mvp.MvpView
    /* JADX INFO: renamed from: r */
    public void mo102099r(String str) {
        DictionaryMvpView.DefaultImpls.m102160c(this, str);
    }

    @Override // com.kursx.smartbook.shared.mvp.MvpView
    /* JADX INFO: renamed from: s */
    public FragmentActivity mo102100s() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity(...)");
        return fragmentActivityRequireActivity;
    }

    /* JADX INFO: renamed from: s0 */
    public final WordCardsAdapter m102101s0() {
        WordCardsAdapter wordCardsAdapter = this.adapter;
        if (wordCardsAdapter != null) {
            return wordCardsAdapter;
        }
        Intrinsics.m151734B("adapter");
        return null;
    }

    /* JADX INFO: renamed from: t0 */
    public final AnkiCardsDao m102102t0() {
        AnkiCardsDao ankiCardsDao = this.ankiCardsDao;
        if (ankiCardsDao != null) {
            return ankiCardsDao;
        }
        Intrinsics.m151734B("ankiCardsDao");
        return null;
    }

    @Override // com.kursx.smartbook.dictionary.DictionaryMvpView
    /* JADX INFO: renamed from: u */
    public void mo102103u(int position) {
        Object obj = m102080B0().getWords().get(position);
        Intrinsics.m151743i(obj, "get(...)");
        RecommendationEntity recommendationEntity = (RecommendationEntity) obj;
        Router.DefaultImpls.m108934c(m102083D0(), DestinationActivity.ExternalTranslator.f117278b, BundleKt.m27422b(TuplesKt.m150704a("TEXT", recommendationEntity.getWord()), TuplesKt.m150704a("LANG_EXTRA", recommendationEntity.getLanguage())), false, false, null, 28, null);
    }

    @Override // com.kursx.smartbook.dictionary.DictionaryMvpView
    /* JADX INFO: renamed from: v */
    public void mo102104v(int position) {
        WordCard wordCardMo102281p = m102101s0().mo102281p(position);
        if (wordCardMo102281p != null) {
            this.wordEditor.m420a(new CardEditorContractDto(wordCardMo102281p, null, null, null, null, null, 62, null));
        }
    }

    /* JADX INFO: renamed from: v0 */
    public final Colors m102105v0() {
        Colors colors = this.colors;
        if (colors != null) {
            return colors;
        }
        Intrinsics.m151734B("colors");
        return null;
    }

    /* JADX INFO: renamed from: w0 */
    public final DatabaseHelper m102106w0() {
        DatabaseHelper databaseHelper = this.dbHelper;
        if (databaseHelper != null) {
            return databaseHelper;
        }
        Intrinsics.m151734B("dbHelper");
        return null;
    }

    /* JADX INFO: renamed from: x0 */
    public final PreferredLanguage m102107x0() {
        PreferredLanguage preferredLanguage = this.preferredLanguage;
        if (preferredLanguage != null) {
            return preferredLanguage;
        }
        Intrinsics.m151734B("preferredLanguage");
        return null;
    }

    /* JADX INFO: renamed from: y0 */
    public final Preferences m102108y0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    /* JADX INFO: renamed from: z0 */
    public final DictionaryMvpPresenter m102109z0() {
        DictionaryMvpPresenter dictionaryMvpPresenter = this.presenter;
        if (dictionaryMvpPresenter != null) {
            return dictionaryMvpPresenter;
        }
        Intrinsics.m151734B("presenter");
        return null;
    }
}
