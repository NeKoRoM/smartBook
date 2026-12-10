package com.kursx.smartbook.reader;

import android.app.Dialog;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleEventObserver;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.p504lifecycle.ViewModelLazy;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.customview.DialogCustomViewExtKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.ads.Ads;
import com.kursx.smartbook.ads.banner.BannerAds;
import com.kursx.smartbook.ads.video.VideoAdsManager;
import com.kursx.smartbook.colors.ColorPreferences;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.common.files.FileExtensionsKt;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.NextChapterPathKt;
import com.kursx.smartbook.p211db.book.ChapterModel;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.reader.controllers.ReaderViewController;
import com.kursx.smartbook.reader.holder.ParagraphHolder;
import com.kursx.smartbook.reader.holder.ReaderHolder;
import com.kursx.smartbook.reader.pager.ReaderPages;
import com.kursx.smartbook.reader.provider.reader_model.ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.p218vm.ReaderVMEvent;
import com.kursx.smartbook.reader.provider.reader_model.p218vm.ReaderViewModel;
import com.kursx.smartbook.shared.ASCIISecrets;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.DialogBuilder;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.InjectingSavedStateViewModelFactory;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.ReaderShitStub;
import com.kursx.smartbook.shared.SoftKeysPanel;
import com.kursx.smartbook.shared.UpdatesManager;
import com.kursx.smartbook.shared.UserBackgroundDrawer;
import com.kursx.smartbook.shared.Util;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import com.kursx.smartbook.shared.extensions.AndroidExtensionsKt;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.kursx.smartbook.shared.files.Files;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.strings.StringRes;
import com.kursx.smartbook.strings.StringResKt;
import com.kursx.smartbook.translation.BottomTranslationLayout;
import com.kursx.smartbook.translation.SharedTranslationTextReceiver;
import com.kursx.smartbook.words.count.WordsCountViewModel;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.services.UnityAdsConstants;
import dagger.hilt.android.AndroidEntryPoint;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000À\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u001b\u0010\u0017\u001a\u00020\u00042\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u000f\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0003J\u001b\u0010\u001b\u001a\u00020\u00042\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u0018J\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010!\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u001cH\u0002¢\u0006\u0004\b!\u0010\"J\u0013\u0010$\u001a\u00020\u0004*\u00020#H\u0002¢\u0006\u0004\b$\u0010%J'\u0010*\u001a\u00020\u00042\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&2\u0006\u0010)\u001a\u00020\u001cH\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b,\u0010\u000eJ\u0013\u0010-\u001a\u00020\u0004*\u00020#H\u0002¢\u0006\u0004\b-\u0010%J\u0019\u00100\u001a\u00020\u00042\b\u0010/\u001a\u0004\u0018\u00010.H\u0014¢\u0006\u0004\b0\u00101J\u0019\u00104\u001a\u00020\u00042\b\u00103\u001a\u0004\u0018\u000102H\u0014¢\u0006\u0004\b4\u00105J\u0017\u00108\u001a\u00020\u001c2\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J\u0017\u0010<\u001a\u00020\u001c2\u0006\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\u0004H\u0016¢\u0006\u0004\b>\u0010\u0003J!\u0010B\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020\u000b2\b\u0010A\u001a\u0004\u0018\u00010@H\u0016¢\u0006\u0004\bB\u0010CJ\u0017\u0010D\u001a\u00020\u001c2\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bD\u0010EJ\r\u0010F\u001a\u00020\u0004¢\u0006\u0004\bF\u0010\u0003J\r\u0010G\u001a\u00020\u0004¢\u0006\u0004\bG\u0010\u0003R(\u0010P\u001a\b\u0012\u0004\u0012\u00020I0H8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR(\u0010W\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\bQ\u0010R\u0012\u0004\bV\u0010\u0003\u001a\u0004\bS\u0010T\"\u0004\bU\u0010%R\"\u0010_\u001a\u00020X8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\"\u0010g\u001a\u00020`8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\"\u0010o\u001a\u00020h8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR\"\u0010w\u001a\u00020p8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\"\u0010\u007f\u001a\u00020x8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R*\u0010\u0087\u0001\u001a\u00030\u0080\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R*\u0010\u008f\u0001\u001a\u00030\u0088\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R*\u0010\u0097\u0001\u001a\u00030\u0090\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R*\u0010\u009f\u0001\u001a\u00030\u0098\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001R*\u0010§\u0001\u001a\u00030 \u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R*\u0010¯\u0001\u001a\u00030¨\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R*\u0010·\u0001\u001a\u00030°\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b±\u0001\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001\"\u0006\bµ\u0001\u0010¶\u0001R*\u0010¿\u0001\u001a\u00030¸\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¹\u0001\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001\"\u0006\b½\u0001\u0010¾\u0001R*\u0010Ç\u0001\u001a\u00030À\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÁ\u0001\u0010Â\u0001\u001a\u0006\bÃ\u0001\u0010Ä\u0001\"\u0006\bÅ\u0001\u0010Æ\u0001R*\u0010Ï\u0001\u001a\u00030È\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÉ\u0001\u0010Ê\u0001\u001a\u0006\bË\u0001\u0010Ì\u0001\"\u0006\bÍ\u0001\u0010Î\u0001R*\u0010×\u0001\u001a\u00030Ð\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÑ\u0001\u0010Ò\u0001\u001a\u0006\bÓ\u0001\u0010Ô\u0001\"\u0006\bÕ\u0001\u0010Ö\u0001R*\u0010ß\u0001\u001a\u00030Ø\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÙ\u0001\u0010Ú\u0001\u001a\u0006\bÛ\u0001\u0010Ü\u0001\"\u0006\bÝ\u0001\u0010Þ\u0001R*\u0010ç\u0001\u001a\u00030à\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bá\u0001\u0010â\u0001\u001a\u0006\bã\u0001\u0010ä\u0001\"\u0006\bå\u0001\u0010æ\u0001R!\u0010í\u0001\u001a\u00030è\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bé\u0001\u0010ê\u0001\u001a\u0006\bë\u0001\u0010ì\u0001R!\u0010ò\u0001\u001a\u00030î\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bï\u0001\u0010ê\u0001\u001a\u0006\bð\u0001\u0010ñ\u0001R\u001c\u0010ö\u0001\u001a\u0005\u0018\u00010ó\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bô\u0001\u0010õ\u0001R\u0019\u0010ù\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b÷\u0001\u0010ø\u0001R,\u0010\u0081\u0002\u001a\u0005\u0018\u00010ú\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bû\u0001\u0010ü\u0001\u001a\u0006\bý\u0001\u0010þ\u0001\"\u0006\bÿ\u0001\u0010\u0080\u0002R\u001c\u0010\u0085\u0002\u001a\u0005\u0018\u00010\u0082\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0002\u0010\u0084\u0002R\u0018\u0010\u0089\u0002\u001a\u00030\u0086\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0087\u0002\u0010\u0088\u0002¨\u0006\u008a\u0002"}, m150671d2 = {"Lcom/kursx/smartbook/reader/ReaderActivity;", "Lcom/kursx/smartbook/shared/BaseActivity;", "<init>", "()V", "", "H1", "q1", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$ShowErrorDialog;", "effect", "F1", "(Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel$ReaderVMEffect$ShowErrorDialog;)V", "", C14170v8.h.f104147L, "D1", "(I)V", "m1", "Lcom/kursx/smartbook/db/book/ChapterModel;", "chapterModel", "y1", "(Lcom/kursx/smartbook/db/book/ChapterModel;)V", "x1", "Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;", "readerUIState", "z1", "(Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;)V", "J1", "n1", "p1", "", "B1", "()Z", "gravity", "reversed", "Q0", "(IZ)V", "Lkotlinx/coroutines/CoroutineScope;", "w1", "(Lkotlinx/coroutines/CoroutineScope;)V", "", "word", "context", "isWord", "L1", "(Ljava/lang/String;Ljava/lang/String;Z)V", "C1", "v1", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/Menu;", "menu", "onCreateOptionsMenu", "(Landroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "j0", "keyCode", "Landroid/view/KeyEvent;", NotificationCompat.CATEGORY_EVENT, "onKeyDown", "(ILandroid/view/KeyEvent;)Z", "dispatchKeyEvent", "(Landroid/view/KeyEvent;)Z", "E1", "o1", "Ldagger/Lazy;", "Lcom/kursx/smartbook/shared/InjectingSavedStateViewModelFactory;", "j", "Ldagger/Lazy;", "X0", "()Ldagger/Lazy;", "setDefaultViewModelFactory", "(Ldagger/Lazy;)V", "defaultViewModelFactory", CampaignEx.JSON_KEY_AD_K, "Lkotlinx/coroutines/CoroutineScope;", "T0", "()Lkotlinx/coroutines/CoroutineScope;", "setApplicationScope", "getApplicationScope$annotations", "applicationScope", "Lcom/kursx/smartbook/ads/banner/BannerAds;", "l", "Lcom/kursx/smartbook/ads/banner/BannerAds;", "U0", "()Lcom/kursx/smartbook/ads/banner/BannerAds;", "setBannerAds", "(Lcom/kursx/smartbook/ads/banner/BannerAds;)V", "bannerAds", "Lcom/kursx/smartbook/colors/ColorPreferences;", "m", "Lcom/kursx/smartbook/colors/ColorPreferences;", "getColorPreferences", "()Lcom/kursx/smartbook/colors/ColorPreferences;", "setColorPreferences", "(Lcom/kursx/smartbook/colors/ColorPreferences;)V", "colorPreferences", "Lcom/kursx/smartbook/shared/PurchasesChecker;", C13832nb.f102296q, "Lcom/kursx/smartbook/shared/PurchasesChecker;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/kursx/smartbook/shared/PurchasesChecker;", "setPurchasesChecker", "(Lcom/kursx/smartbook/shared/PurchasesChecker;)V", "purchasesChecker", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "o", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "c1", "()Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "setRemoteConfig", "(Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;)V", "remoteConfig", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "b1", "()Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "setRecommendationsRepository", "(Lcom/kursx/smartbook/db/repository/RecommendationsRepository;)V", "recommendationsRepository", "Lcom/kursx/smartbook/db/DatabaseHelper;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/db/DatabaseHelper;", "W0", "()Lcom/kursx/smartbook/db/DatabaseHelper;", "setDbHelper", "(Lcom/kursx/smartbook/db/DatabaseHelper;)V", "dbHelper", "Lcom/kursx/smartbook/prefs/Preferences;", "r", "Lcom/kursx/smartbook/prefs/Preferences;", "a1", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "s", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "S0", "()Lcom/kursx/smartbook/shared/AnalyticsImpl;", "setAnalytics", "(Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "analytics", "Lcom/kursx/smartbook/ads/video/VideoAdsManager;", "t", "Lcom/kursx/smartbook/ads/video/VideoAdsManager;", "h1", "()Lcom/kursx/smartbook/ads/video/VideoAdsManager;", "setVideoAdsManager", "(Lcom/kursx/smartbook/ads/video/VideoAdsManager;)V", "videoAdsManager", "Lcom/kursx/smartbook/translation/SharedTranslationTextReceiver;", "u", "Lcom/kursx/smartbook/translation/SharedTranslationTextReceiver;", "e1", "()Lcom/kursx/smartbook/translation/SharedTranslationTextReceiver;", "setSharedTranslationTextReceiver", "(Lcom/kursx/smartbook/translation/SharedTranslationTextReceiver;)V", "sharedTranslationTextReceiver", "Lcom/kursx/smartbook/shared/routing/Router;", "v", "Lcom/kursx/smartbook/shared/routing/Router;", "d1", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/shared/ReaderShitStub;", "w", "Lcom/kursx/smartbook/shared/ReaderShitStub;", "f1", "()Lcom/kursx/smartbook/shared/ReaderShitStub;", "setShitStub", "(Lcom/kursx/smartbook/shared/ReaderShitStub;)V", "shitStub", "Lcom/kursx/smartbook/ads/Ads;", "x", "Lcom/kursx/smartbook/ads/Ads;", "R0", "()Lcom/kursx/smartbook/ads/Ads;", "setAds", "(Lcom/kursx/smartbook/ads/Ads;)V", AbstractC16378b.JSON_KEY_ADS, "Lcom/kursx/smartbook/common/files/FilesManager;", "y", "Lcom/kursx/smartbook/common/files/FilesManager;", "Z0", "()Lcom/kursx/smartbook/common/files/FilesManager;", "setFilesManager", "(Lcom/kursx/smartbook/common/files/FilesManager;)V", "filesManager", "Lcom/kursx/smartbook/shared/preferences/Colors;", "z", "Lcom/kursx/smartbook/shared/preferences/Colors;", "V0", "()Lcom/kursx/smartbook/shared/preferences/Colors;", "setColors", "(Lcom/kursx/smartbook/shared/preferences/Colors;)V", "colors", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "A", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "Y0", "()Lcom/kursx/smartbook/shared/EncrDataImpl;", "setEncrData", "(Lcom/kursx/smartbook/shared/EncrDataImpl;)V", "encrData", "Lcom/kursx/smartbook/shared/UpdatesManager;", "B", "Lcom/kursx/smartbook/shared/UpdatesManager;", "g1", "()Lcom/kursx/smartbook/shared/UpdatesManager;", "setUpdatesManager", "(Lcom/kursx/smartbook/shared/UpdatesManager;)V", "updatesManager", "Lcom/kursx/smartbook/reader/controllers/ReaderViewController$Factory;", "C", "Lcom/kursx/smartbook/reader/controllers/ReaderViewController$Factory;", "j1", "()Lcom/kursx/smartbook/reader/controllers/ReaderViewController$Factory;", "setViewControllerFactory", "(Lcom/kursx/smartbook/reader/controllers/ReaderViewController$Factory;)V", "viewControllerFactory", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel;", "D", "Lkotlin/Lazy;", "k1", "()Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel;", "viewModel", "Lcom/kursx/smartbook/words/count/WordsCountViewModel;", "E", "l1", "()Lcom/kursx/smartbook/words/count/WordsCountViewModel;", "wordsCountViewModel", "Landroid/app/Dialog;", "F", "Landroid/app/Dialog;", "dialog", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "Z", "fullScreen", "Lcom/kursx/smartbook/reader/controllers/ReaderViewController;", "H", "Lcom/kursx/smartbook/reader/controllers/ReaderViewController;", "i1", "()Lcom/kursx/smartbook/reader/controllers/ReaderViewController;", "setViewController", "(Lcom/kursx/smartbook/reader/controllers/ReaderViewController;)V", "viewController", "Lkotlinx/coroutines/Job;", "I", "Lkotlinx/coroutines/Job;", "translationJob", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getDefaultViewModelProviderFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "defaultViewModelProviderFactory", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class ReaderActivity extends Hilt_ReaderActivity {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public EncrDataImpl encrData;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public UpdatesManager updatesManager;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public ReaderViewController.Factory viewControllerFactory;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final Lazy wordsCountViewModel;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private Dialog dialog;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private boolean fullScreen;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private ReaderViewController viewController;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private Job translationJob;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public dagger.Lazy defaultViewModelFactory;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public CoroutineScope applicationScope;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public BannerAds bannerAds;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public ColorPreferences colorPreferences;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public RecommendationsRepository recommendationsRepository;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public DatabaseHelper dbHelper;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public AnalyticsImpl analytics;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public VideoAdsManager videoAdsManager;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public SharedTranslationTextReceiver sharedTranslationTextReceiver;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public ReaderShitStub shitStub;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public Ads ads;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public FilesManager filesManager;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public Colors colors;

    /* JADX INFO: renamed from: com.kursx.smartbook.reader.ReaderActivity$onCreate$1 */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.reader.ReaderActivity$onCreate$1", m151441f = "ReaderActivity.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C151391 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f112916l;

        /* JADX INFO: renamed from: m */
        private /* synthetic */ Object f112917m;

        C151391(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C151391 c151391 = ReaderActivity.this.new C151391(continuation);
            c151391.f112917m = obj;
            return c151391;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C151391) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            if (this.f112916l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.f112917m;
            ReaderActivity.this.m105090w1(coroutineScope);
            ReaderActivity.this.m105088v1(coroutineScope);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.kursx.smartbook.reader.ReaderActivity$onCreate$2 */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, m150671d2 = {"com/kursx/smartbook/reader/ReaderActivity$onCreate$2", "Landroidx/lifecycle/LifecycleEventObserver;", "onStateChanged", "", "source", "Landroidx/lifecycle/LifecycleOwner;", NotificationCompat.CATEGORY_EVENT, "Landroidx/lifecycle/Lifecycle$Event;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class C151402 implements LifecycleEventObserver {

        /* JADX INFO: renamed from: com.kursx.smartbook.reader.ReaderActivity$onCreate$2$WhenMappings */
        @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
        public /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f112920a;

            static {
                int[] iArr = new int[Lifecycle.Event.values().length];
                try {
                    iArr[Lifecycle.Event.ON_START.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Lifecycle.Event.ON_STOP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f112920a = iArr;
            }
        }

        C151402() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final Unit m105120c(ReaderActivity readerActivity, String text) {
            Intrinsics.m151744j(text, "text");
            readerActivity.m105069L1(text, "", StringUtil.f107087a.m101065h(text));
            return Unit.f175455a;
        }

        @Override // androidx.p504lifecycle.LifecycleEventObserver
        public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
            Intrinsics.m151744j(source, "source");
            Intrinsics.m151744j(event, "event");
            int i3 = WhenMappings.f112920a[event.ordinal()];
            if (i3 == 1) {
                SharedTranslationTextReceiver sharedTranslationTextReceiverM105112e1 = ReaderActivity.this.m105112e1();
                final ReaderActivity readerActivity = ReaderActivity.this;
                sharedTranslationTextReceiverM105112e1.m110049b(new Function1() { // from class: com.kursx.smartbook.reader.t
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ReaderActivity.C151402.m105120c(readerActivity, (String) obj);
                    }
                });
            } else {
                if (i3 == 2) {
                    ReaderActivity.this.m105112e1().m110049b(null);
                    return;
                }
                if (i3 == 3) {
                    ReaderActivity.this.m105080q1();
                    ReaderActivity.this.m105075k1().m108184l(ReaderVMEvent.ScheduleTimer.f113867a);
                } else {
                    if (i3 != 4) {
                        return;
                    }
                    BuildersKt__Builders_commonKt.m158294d(ReaderActivity.this.m105100T0(), Dispatchers.m158454b(), null, new ReaderActivity$onCreate$2$onStateChanged$2(ReaderActivity.this, null), 2, null);
                    ReaderActivity.this.m105075k1().m108184l(ReaderVMEvent.PauseTimer.f113862a);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.kursx.smartbook.reader.ReaderActivity$onCreate$3 */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.reader.ReaderActivity$onCreate$3", m151441f = "ReaderActivity.kt", m151442l = {243}, m151443m = "invokeSuspend")
    static final class C151413 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f112923l;

        C151413(Continuation continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m105122i(ReaderActivity readerActivity) {
            readerActivity.m105061H1();
            return Unit.f175455a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ReaderActivity.this.new C151413(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C151413) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f112923l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                UpdatesManager updatesManagerM105114g1 = ReaderActivity.this.m105114g1();
                this.f112923l = 1;
                obj = updatesManagerM105114g1.m108565i(this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                UpdatesManager updatesManagerM105114g2 = ReaderActivity.this.m105114g1();
                final ReaderActivity readerActivity = ReaderActivity.this;
                updatesManagerM105114g2.m108568p(new Function0() { // from class: com.kursx.smartbook.reader.u
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ReaderActivity.C151413.m105122i(readerActivity);
                    }
                });
            } else {
                ReaderActivity.this.m105061H1();
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.kursx.smartbook.reader.ReaderActivity$onOptionsItemSelected$1 */
    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.reader.ReaderActivity$onOptionsItemSelected$1", m151441f = "ReaderActivity.kt", m151442l = {303, 321}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    static final class C151421 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f112941l;

        /* JADX INFO: renamed from: com.kursx.smartbook.reader.ReaderActivity$onOptionsItemSelected$1$1, reason: invalid class name */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "com.kursx.smartbook.reader.ReaderActivity$onOptionsItemSelected$1$1", m151441f = "ReaderActivity.kt", m151442l = {}, m151443m = "invokeSuspend")
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            int f112943l;

            /* JADX INFO: renamed from: m */
            final /* synthetic */ ReaderActivity f112944m;

            /* JADX INFO: renamed from: n */
            final /* synthetic */ Uri f112945n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ReaderActivity readerActivity, Uri uri, Continuation continuation) {
                super(2, continuation);
                this.f112944m = readerActivity;
                this.f112945n = uri;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.f112944m, this.f112945n, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.m151432f();
                if (this.f112943l != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
                this.f112944m.m105078n1();
                try {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("text/plain");
                    intent.putExtra("android.intent.extra.STREAM", this.f112945n);
                    ReaderActivity readerActivity = this.f112944m;
                    readerActivity.startActivity(Intent.createChooser(intent, readerActivity.getString(com.kursx.smartbook.shared.R.string.f117684Z)));
                } catch (ActivityNotFoundException unused) {
                    this.f112944m.mo102079B(com.kursx.smartbook.shared.R.string.f117814n);
                }
                return Unit.f175455a;
            }
        }

        /* JADX INFO: renamed from: com.kursx.smartbook.reader.ReaderActivity$onOptionsItemSelected$1$2, reason: invalid class name */
        /* JADX INFO: loaded from: classes4.dex */
        @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "com.kursx.smartbook.reader.ReaderActivity$onOptionsItemSelected$1$2", m151441f = "ReaderActivity.kt", m151442l = {}, m151443m = "invokeSuspend")
        static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            int f112946l;

            /* JADX INFO: renamed from: m */
            final /* synthetic */ ReaderActivity f112947m;

            /* JADX INFO: renamed from: n */
            final /* synthetic */ String f112948n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(ReaderActivity readerActivity, String str, Continuation continuation) {
                super(2, continuation);
                this.f112947m = readerActivity;
                this.f112948n = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.f112947m, this.f112948n, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.m151432f();
                if (this.f112946l != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
                Util.f118038a.m108588c(this.f112947m, this.f112948n);
                this.f112947m.m105078n1();
                return Unit.f175455a;
            }
        }

        C151421(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ReaderActivity.this.new C151421(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C151421) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f112941l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                ReaderUIState readerUIStateM105770C0 = ReaderActivity.this.m105075k1().m105770C0();
                int iM105815f = readerUIStateM105770C0.m105677v().m105815f();
                StringBuilder sb = new StringBuilder();
                for (int i4 = 0; i4 < iM105815f; i4++) {
                    sb.append(readerUIStateM105770C0.m105677v().m105816g(i4));
                    sb.append("\n\n");
                }
                if (sb.length() > 50000) {
                    ChapterModel chapterModelM105664i = readerUIStateM105770C0.getChapterModel();
                    String strM101702e = chapterModelM105664i.getBookEntity().m101702e(chapterModelM105664i.getBookmark().m101751d());
                    Uri uriM101104a = FileExtensionsKt.m101104a(Files.f118226a.m108816i(sb, StringUtil.f107087a.m101068k(strM101702e) + ".txt", ReaderActivity.this, readerUIStateM105770C0.getChapterModel().getBookEntity().getEncoding()), ReaderActivity.this);
                    MainCoroutineDispatcher mainCoroutineDispatcherM158455c = Dispatchers.m158455c();
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(ReaderActivity.this, uriM101104a, null);
                    this.f112941l = 1;
                    if (BuildersKt.m158288g(mainCoroutineDispatcherM158455c, anonymousClass1, this) == objF) {
                        return objF;
                    }
                } else {
                    String string = sb.toString();
                    Intrinsics.m151743i(string, "toString(...)");
                    MainCoroutineDispatcher mainCoroutineDispatcherM158455c2 = Dispatchers.m158455c();
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(ReaderActivity.this, string, null);
                    this.f112941l = 2;
                    if (BuildersKt.m158288g(mainCoroutineDispatcherM158455c2, anonymousClass2, this) == objF) {
                        return objF;
                    }
                }
            } else {
                if (i3 != 1 && i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    public ReaderActivity() {
        final Function0 function0 = null;
        this.viewModel = new ViewModelLazy(Reflection.m151767b(ReaderViewModel.class), new Function0<ViewModelStore>() { // from class: com.kursx.smartbook.reader.ReaderActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.kursx.smartbook.reader.ReaderActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.kursx.smartbook.reader.ReaderActivity$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function1 = function0;
                return (function1 == null || (creationExtras = (CreationExtras) function1.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
        this.wordsCountViewModel = new ViewModelLazy(Reflection.m151767b(WordsCountViewModel.class), new Function0<ViewModelStore>() { // from class: com.kursx.smartbook.reader.ReaderActivity$special$$inlined$viewModels$default$5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.kursx.smartbook.reader.ReaderActivity$special$$inlined$viewModels$default$4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return this.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.kursx.smartbook.reader.ReaderActivity$special$$inlined$viewModels$default$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function1 = function0;
                return (function1 == null || (creationExtras = (CreationExtras) function1.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A1 */
    public static final Unit m105048A1(ReaderActivity readerActivity, MaterialDialog it) {
        Intrinsics.m151744j(it, "it");
        readerActivity.finish();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: B1 */
    private final boolean m105050B1() {
        ReaderViewController readerViewController = this.viewController;
        if (readerViewController == null) {
            return false;
        }
        if (!((Boolean) readerViewController.getTranslationLayout().getVisible().getValue()).booleanValue()) {
            return readerViewController.m105324B0();
        }
        m105075k1().m108184l(ReaderVMEvent.HideTranslationLayout.f113857a);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C1 */
    public final void m105052C1(int position) {
        ReaderViewController readerViewController = this.viewController;
        RecyclerView.ViewHolder viewHolderM105334T = readerViewController != null ? readerViewController.m105334T(position) : null;
        ParagraphHolder paragraphHolder = viewHolderM105334T instanceof ParagraphHolder ? (ParagraphHolder) viewHolderM105334T : null;
        if (paragraphHolder != null) {
            paragraphHolder.m105527r0();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D1 */
    public final void m105054D1(int position) {
        ReaderPages readerPagesM105338e0;
        ReaderViewController readerViewController = this.viewController;
        RecyclerView.ViewHolder viewHolderM105334T = readerViewController != null ? readerViewController.m105334T(position) : null;
        ReaderHolder readerHolder = viewHolderM105334T instanceof ReaderHolder ? (ReaderHolder) viewHolderM105334T : null;
        if (readerHolder != null) {
            readerHolder.mo105521d();
        }
        ReaderViewController readerViewController2 = this.viewController;
        if (readerViewController2 == null || (readerPagesM105338e0 = readerViewController2.m105338e0()) == null) {
            return;
        }
        readerPagesM105338e0.m105634c(position);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F1 */
    public final void m105057F1(ReaderViewModel.ReaderVMEffect.ShowErrorDialog effect) {
        MaterialDialog materialDialogM43403v;
        try {
            MaterialDialog materialDialogM108236g = DialogBuilder.f117290a.m108236g(this, effect.getE().getErrorMessage());
            if (materialDialogM108236g == null || (materialDialogM43403v = MaterialDialog.m43403v(materialDialogM108236g, Integer.valueOf(android.R.string.ok), null, new Function1() { // from class: com.kursx.smartbook.reader.s
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReaderActivity.m105059G1(this.f114089b, (MaterialDialog) obj);
                }
            }, 2, null)) == null) {
                return;
            }
            materialDialogM43403v.show();
        } catch (WindowManager.BadTokenException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G1 */
    public static final Unit m105059G1(ReaderActivity readerActivity, MaterialDialog it) {
        Intrinsics.m151744j(it, "it");
        readerActivity.finish();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H1 */
    public final void m105061H1() {
        String strMo101051a = m105109c1().mo101051a("backend_url");
        ASCIISecrets aSCIISecrets = ASCIISecrets.f117213a;
        String str = strMo101051a + aSCIISecrets.m108133b();
        AnalyticsImpl.m108162g(m105099S0(), aSCIISecrets.m108132a(), null, 2, null);
        MaterialDialog materialDialogM108236g = DialogBuilder.f117290a.m108236g(this, StringResKt.m109984b(StringRes.update_application, new Object[0]) + "\n" + str);
        if (materialDialogM108236g != null) {
            materialDialogM108236g.m43406a(false);
            MaterialDialog.m43403v(materialDialogM108236g, null, null, new Function1() { // from class: com.kursx.smartbook.reader.q
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReaderActivity.m105063I1(this.f114088b, (MaterialDialog) obj);
                }
            }, 3, null);
            materialDialogM108236g.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I1 */
    public static final Unit m105063I1(ReaderActivity readerActivity, MaterialDialog it) {
        Intrinsics.m151744j(it, "it");
        readerActivity.finish();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: J1 */
    private final void m105065J1() {
        if (this.dialog == null) {
            MaterialDialog materialDialogM43403v = MaterialDialog.m43403v(DialogCustomViewExtKt.m43438b(MaterialDialog.m43405y(DialogBuilder.f117290a.m108233d(this), Integer.valueOf(com.kursx.smartbook.shared.R.string.f117847q5), null, 2, null), null, new ProgressBar(this), false, false, false, false, 61, null).m43406a(false), Integer.valueOf(com.kursx.smartbook.shared.R.string.f117724d0), null, new Function1() { // from class: com.kursx.smartbook.reader.o
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReaderActivity.m105067K1(this.f113640b, (MaterialDialog) obj);
                }
            }, 2, null);
            materialDialogM43403v.show();
            this.dialog = materialDialogM43403v;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K1 */
    public static final Unit m105067K1(ReaderActivity readerActivity, MaterialDialog it) {
        Intrinsics.m151744j(it, "it");
        readerActivity.finish();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L1 */
    public final void m105069L1(String word, String context, boolean isWord) {
        BottomTranslationLayout bottomTranslationLayoutM105340g0;
        Job job = this.translationJob;
        Job jobMo110029a = null;
        if (job != null) {
            Job.DefaultImpls.m158513a(job, null, 1, null);
        }
        ReaderViewController readerViewController = this.viewController;
        if (readerViewController != null && (bottomTranslationLayoutM105340g0 = readerViewController.getTranslationLayout()) != null) {
            jobMo110029a = bottomTranslationLayoutM105340g0.mo110029a(word, context, isWord);
        }
        this.translationJob = jobMo110029a;
    }

    /* JADX INFO: renamed from: Q0 */
    private final void m105074Q0(int gravity, boolean reversed) {
        Object next;
        List listM30943B0 = getSupportFragmentManager().m30943B0();
        Intrinsics.m151743i(listM30943B0, "getFragments(...)");
        Iterator it = listM30943B0.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((Fragment) next) instanceof ReaderBackClickFragment));
        if (next != null) {
            finish();
            return;
        }
        List listN0 = CollectionsKt.m151134n0(m105075k1().m105771d0().getBookmark().m101751d(), 1);
        ViewGroup.LayoutParams layoutParams = ActivityExtensionsKt.m108698e(this, R.id.f112846r).getLayoutParams();
        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        ((CoordinatorLayout.LayoutParams) layoutParams).f34926c = gravity;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.m151743i(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction fragmentTransactionM31024q = supportFragmentManager.m31024q();
        Intrinsics.m151743i(fragmentTransactionM31024q, "beginTransaction()");
        fragmentTransactionM31024q.m31141s(R.id.f112846r, ReaderBackClickFragment.INSTANCE.m105180a(m105075k1().m105771d0().getBookEntity().getFilename(), m105075k1().m105771d0().getBookEntity().m101713r(), listN0, reversed));
        fragmentTransactionM31024q.mo30758j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k1 */
    public final ReaderViewModel m105075k1() {
        return (ReaderViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l1 */
    public final WordsCountViewModel m105076l1() {
        return (WordsCountViewModel) this.wordsCountViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m1 */
    public final void m105077m1(int position) {
        ReaderViewController readerViewController = this.viewController;
        RecyclerView.ViewHolder viewHolderM105334T = readerViewController != null ? readerViewController.m105334T(position) : null;
        ReaderHolder readerHolder = viewHolderM105334T instanceof ReaderHolder ? (ReaderHolder) viewHolderM105334T : null;
        if (readerHolder != null) {
            readerHolder.mo105518b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n1 */
    public final void m105078n1() {
        Dialog dialog = this.dialog;
        if (dialog != null) {
            dialog.dismiss();
        }
        this.dialog = null;
    }

    /* JADX INFO: renamed from: p1 */
    private final void m105079p1(ReaderUIState readerUIState) {
        ChapterModel chapterModelM105664i = readerUIState.getChapterModel();
        BookEntity bookEntityM101400b = chapterModelM105664i.getBookEntity();
        m105099S0().mo101014a("BOOK_OPENED", TuplesKt.m150704a("direction", chapterModelM105664i.m101399a().getValue()), TuplesKt.m150704a("name", bookEntityM101400b.m101713r()), TuplesKt.m150704a("format", bookEntityM101400b.getIsWrapped() ? "sb2" : (String) CollectionsKt.m151093G0(StringsKt.m157995O0(bookEntityM101400b.getFilename(), new String[]{"."}, false, 0, 6, null))));
        ReaderViewController readerViewControllerMo99547a = m105117j1().mo99547a(this, m105075k1(), chapterModelM105664i);
        readerViewControllerMo99547a.m105331O(readerUIState, LifecycleOwnerKt.m31350a(this));
        this.viewController = readerViewControllerMo99547a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q1 */
    public final void m105080q1() {
        SoftKeysPanel.f117961a.m108478n(this, new Function1() { // from class: com.kursx.smartbook.reader.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReaderActivity.m105081r1(this.f113622b, ((Integer) obj).intValue());
            }
        }, new Function1() { // from class: com.kursx.smartbook.reader.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReaderActivity.m105082s1(this.f113623b, ((Integer) obj).intValue());
            }
        }, new Function1() { // from class: com.kursx.smartbook.reader.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReaderActivity.m105084t1(this.f113638b, ((Integer) obj).intValue());
            }
        }, new Function1() { // from class: com.kursx.smartbook.reader.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReaderActivity.m105086u1(this.f113639b, ((Integer) obj).intValue());
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r1 */
    public static final Unit m105081r1(ReaderActivity readerActivity, int i3) {
        if (!readerActivity.fullScreen) {
            View viewFindViewById = readerActivity.findViewById(R.id.f112808R);
            Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
            viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), viewFindViewById.getPaddingTop(), viewFindViewById.getPaddingRight(), i3);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s1 */
    public static final Unit m105082s1(ReaderActivity readerActivity, int i3) {
        if (!readerActivity.fullScreen) {
            View viewFindViewById = readerActivity.findViewById(R.id.f112831h);
            Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
            viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), i3, viewFindViewById.getPaddingRight(), viewFindViewById.getPaddingBottom());
            View viewFindViewById2 = readerActivity.findViewById(R.id.f112846r);
            Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
            viewFindViewById2.setPadding(viewFindViewById2.getPaddingLeft(), i3 + AndroidExtensionsKt.m108711c(50), viewFindViewById2.getPaddingRight(), viewFindViewById2.getPaddingBottom());
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t1 */
    public static final Unit m105084t1(ReaderActivity readerActivity, int i3) {
        if (!readerActivity.fullScreen) {
            View viewFindViewById = readerActivity.findViewById(R.id.f112820b0);
            Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
            viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), viewFindViewById.getPaddingTop(), i3, viewFindViewById.getPaddingBottom());
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u1 */
    public static final Unit m105086u1(ReaderActivity readerActivity, int i3) {
        if (!readerActivity.fullScreen) {
            View viewFindViewById = readerActivity.findViewById(R.id.f112820b0);
            Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
            viewFindViewById.setPadding(i3, viewFindViewById.getPaddingTop(), viewFindViewById.getPaddingRight(), viewFindViewById.getPaddingBottom());
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v1 */
    public final void m105088v1(CoroutineScope coroutineScope) {
        BuildersKt__Builders_commonKt.m158294d(coroutineScope, EmptyCoroutineContext.f175698b, null, new C15137x43b78cc1(m105075k1().getEffects(), null, this), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w1 */
    public final void m105090w1(CoroutineScope coroutineScope) {
        BuildersKt__Builders_commonKt.m158294d(coroutineScope, EmptyCoroutineContext.f175698b, null, new ReaderActivity$observeState$$inlined$launchAndCollect$default$1(m105075k1().getUiState(), null, this), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x1 */
    public final void m105092x1(ChapterModel chapterModel) {
        List listM101402d = chapterModel.m101402d();
        if (listM101402d != null) {
            BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new ReaderActivity$openNextChapter$1$1(this, chapterModel, listM101402d, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y1 */
    public final void m105094y1(ChapterModel chapterModel) {
        List listM101372b = NextChapterPathKt.m101372b(chapterModel);
        if (listM101372b != null) {
            finish();
            Intent intent = new Intent(this, (Class<?>) ReaderActivity.class);
            intent.putExtra("BOOKMARK_EXTRA", BookmarksDao.DefaultImpls.m101423a(m105103W0().getBookmarksDao(), chapterModel.getBookEntity().getFilename(), StringUtil.f107087a.m101060c(listM101372b, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH), 0L, 4, null).getId());
            startActivity(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z1 */
    public final void m105096z1(ReaderUIState readerUIState) {
        if (!LanguageStorage.INSTANCE.m108350a().contains(readerUIState.getChapterModel().m101399a().getFrom())) {
            m105078n1();
            MaterialDialog.m43403v(MaterialDialog.m43405y(DialogBuilder.f117290a.m108233d(this), null, getString(com.kursx.smartbook.shared.R.string.f117575M7, readerUIState.getChapterModel().m101399a().getFrom()), 1, null).m43406a(false), Integer.valueOf(com.kursx.smartbook.shared.R.string.f117724d0), null, new Function1() { // from class: com.kursx.smartbook.reader.p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReaderActivity.m105048A1(this.f113641b, (MaterialDialog) obj);
                }
            }, 2, null).show();
            return;
        }
        m105065J1();
        m105079p1(readerUIState);
        if (m105098R0().m100073f() && m105107a1().m104947h(SBKey.LAST_ADS_OFFER_DATE.f112608c, "").compareTo(ExtensionsKt.m108731c(new Date())) < 0) {
            m105115h1().m100122d();
            BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), EmptyCoroutineContext.f175698b, null, new ReaderActivity$processBookModel$$inlined$awaitFirst$default$1(m105115h1().getVideoAvailable(), null, this), 2, null);
        }
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new ReaderActivity$processBookModel$3(this, readerUIState, null), 3, null);
    }

    /* JADX INFO: renamed from: E1 */
    public final void m105097E1() {
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new ReaderActivity$showDemoTranslationPanel$1(this, null), 3, null);
    }

    /* JADX INFO: renamed from: R0 */
    public final Ads m105098R0() {
        Ads ads = this.ads;
        if (ads != null) {
            return ads;
        }
        Intrinsics.m151734B(AbstractC16378b.JSON_KEY_ADS);
        return null;
    }

    /* JADX INFO: renamed from: S0 */
    public final AnalyticsImpl m105099S0() {
        AnalyticsImpl analyticsImpl = this.analytics;
        if (analyticsImpl != null) {
            return analyticsImpl;
        }
        Intrinsics.m151734B("analytics");
        return null;
    }

    /* JADX INFO: renamed from: T0 */
    public final CoroutineScope m105100T0() {
        CoroutineScope coroutineScope = this.applicationScope;
        if (coroutineScope != null) {
            return coroutineScope;
        }
        Intrinsics.m151734B("applicationScope");
        return null;
    }

    /* JADX INFO: renamed from: U0 */
    public final BannerAds m105101U0() {
        BannerAds bannerAds = this.bannerAds;
        if (bannerAds != null) {
            return bannerAds;
        }
        Intrinsics.m151734B("bannerAds");
        return null;
    }

    /* JADX INFO: renamed from: V0 */
    public final Colors m105102V0() {
        Colors colors = this.colors;
        if (colors != null) {
            return colors;
        }
        Intrinsics.m151734B("colors");
        return null;
    }

    /* JADX INFO: renamed from: W0 */
    public final DatabaseHelper m105103W0() {
        DatabaseHelper databaseHelper = this.dbHelper;
        if (databaseHelper != null) {
            return databaseHelper;
        }
        Intrinsics.m151734B("dbHelper");
        return null;
    }

    /* JADX INFO: renamed from: X0 */
    public final dagger.Lazy m105104X0() {
        dagger.Lazy lazy = this.defaultViewModelFactory;
        if (lazy != null) {
            return lazy;
        }
        Intrinsics.m151734B("defaultViewModelFactory");
        return null;
    }

    /* JADX INFO: renamed from: Y0 */
    public final EncrDataImpl m105105Y0() {
        EncrDataImpl encrDataImpl = this.encrData;
        if (encrDataImpl != null) {
            return encrDataImpl;
        }
        Intrinsics.m151734B("encrData");
        return null;
    }

    /* JADX INFO: renamed from: Z0 */
    public final FilesManager m105106Z0() {
        FilesManager filesManager = this.filesManager;
        if (filesManager != null) {
            return filesManager;
        }
        Intrinsics.m151734B("filesManager");
        return null;
    }

    /* JADX INFO: renamed from: a1 */
    public final Preferences m105107a1() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    /* JADX INFO: renamed from: b1 */
    public final RecommendationsRepository m105108b1() {
        RecommendationsRepository recommendationsRepository = this.recommendationsRepository;
        if (recommendationsRepository != null) {
            return recommendationsRepository;
        }
        Intrinsics.m151734B("recommendationsRepository");
        return null;
    }

    /* JADX INFO: renamed from: c1 */
    public final FirebaseRemoteConfig m105109c1() {
        FirebaseRemoteConfig firebaseRemoteConfig = this.remoteConfig;
        if (firebaseRemoteConfig != null) {
            return firebaseRemoteConfig;
        }
        Intrinsics.m151734B("remoteConfig");
        return null;
    }

    /* JADX INFO: renamed from: d */
    public final PurchasesChecker m105110d() {
        PurchasesChecker purchasesChecker = this.purchasesChecker;
        if (purchasesChecker != null) {
            return purchasesChecker;
        }
        Intrinsics.m151734B("purchasesChecker");
        return null;
    }

    /* JADX INFO: renamed from: d1 */
    public final Router m105111d1() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent event) {
        Intrinsics.m151744j(event, "event");
        ReaderViewController readerViewController = this.viewController;
        if (readerViewController == null) {
            return false;
        }
        if (event.getAction() != 1) {
            int keyCode = event.getKeyCode();
            if (keyCode == 4 || keyCode == 62 || keyCode == 66 || keyCode == 92 || keyCode == 93) {
                return true;
            }
            switch (keyCode) {
                case 280:
                case 281:
                case 282:
                case 283:
                    return true;
                default:
                    return super.dispatchKeyEvent(event);
            }
        }
        int keyCode2 = event.getKeyCode();
        if (keyCode2 == 4) {
            mo100492j0();
            return true;
        }
        if (keyCode2 == 62) {
            readerViewController.getSpeakingController().pause();
            return true;
        }
        if (keyCode2 == 66) {
            return readerViewController.m105326E0();
        }
        if (keyCode2 != 92) {
            if (keyCode2 != 93) {
                switch (keyCode2) {
                    case 280:
                    case 282:
                        break;
                    case 281:
                    case 283:
                        break;
                    default:
                        return super.dispatchKeyEvent(event);
                }
            }
            return m105050B1();
        }
        return readerViewController.m105344z0();
    }

    /* JADX INFO: renamed from: e1 */
    public final SharedTranslationTextReceiver m105112e1() {
        SharedTranslationTextReceiver sharedTranslationTextReceiver = this.sharedTranslationTextReceiver;
        if (sharedTranslationTextReceiver != null) {
            return sharedTranslationTextReceiver;
        }
        Intrinsics.m151734B("sharedTranslationTextReceiver");
        return null;
    }

    /* JADX INFO: renamed from: f1 */
    public final ReaderShitStub m105113f1() {
        ReaderShitStub readerShitStub = this.shitStub;
        if (readerShitStub != null) {
            return readerShitStub;
        }
        Intrinsics.m151734B("shitStub");
        return null;
    }

    /* JADX INFO: renamed from: g1 */
    public final UpdatesManager m105114g1() {
        UpdatesManager updatesManager = this.updatesManager;
        if (updatesManager != null) {
            return updatesManager;
        }
        Intrinsics.m151734B("updatesManager");
        return null;
    }

    @Override // com.kursx.smartbook.reader.Hilt_ReaderActivity, androidx.view.ComponentActivity, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return ((InjectingSavedStateViewModelFactory) m105104X0().get()).m108307c(this, getIntent().getExtras());
    }

    /* JADX INFO: renamed from: h1 */
    public final VideoAdsManager m105115h1() {
        VideoAdsManager videoAdsManager = this.videoAdsManager;
        if (videoAdsManager != null) {
            return videoAdsManager;
        }
        Intrinsics.m151734B("videoAdsManager");
        return null;
    }

    /* JADX INFO: renamed from: i1, reason: from getter */
    public final ReaderViewController getViewController() {
        return this.viewController;
    }

    @Override // com.kursx.smartbook.shared.BaseActivity
    /* JADX INFO: renamed from: j0 */
    public void mo100492j0() {
        ReaderViewController readerViewController = this.viewController;
        if (readerViewController == null) {
            return;
        }
        try {
            if (((Boolean) readerViewController.getTranslationLayout().getVisible().getValue()).booleanValue()) {
                m105075k1().m108184l(ReaderVMEvent.HideTranslationLayout.f113857a);
                return;
            }
            if (((Boolean) readerViewController.getTranslationLayout().getVisible().getValue()).booleanValue()) {
                m105075k1().m108184l(ReaderVMEvent.HideTranslationLayout.f113857a);
            } else {
                if (!this.fullScreen) {
                    m105074Q0(8388691, true);
                    return;
                }
                this.fullScreen = false;
                readerViewController.m105333S(this);
                m105080q1();
            }
        } catch (UninitializedPropertyAccessException e3) {
            e3.printStackTrace();
            finish();
        }
    }

    /* JADX INFO: renamed from: j1 */
    public final ReaderViewController.Factory m105117j1() {
        ReaderViewController.Factory factory = this.viewControllerFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.m151734B("viewControllerFactory");
        return null;
    }

    /* JADX INFO: renamed from: o1 */
    public final void m105118o1() {
        BottomTranslationLayout bottomTranslationLayoutM105340g0;
        ReaderViewController readerViewController = this.viewController;
        if (readerViewController == null || (bottomTranslationLayoutM105340g0 = readerViewController.getTranslationLayout()) == null) {
            return;
        }
        bottomTranslationLayoutM105340g0.mo110030b();
    }

    @Override // com.kursx.smartbook.reader.Hilt_ReaderActivity, com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.f112855a);
        AppCompatDelegate.m602R(true);
        getDelegate().mo631W(false);
        m105113f1().mo106753a(this);
        BannerAds bannerAdsM105101U0 = m105101U0();
        View viewFindViewById = findViewById(com.kursx.smartbook.ads.R.id.f105692a);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        BannerAds.m100091e(bannerAdsM105101U0, (FrameLayout) viewFindViewById, false, 2, null);
        m105065J1();
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new C151391(null), 3, null);
        getLifecycle().mo31327a(new C151402());
        UserBackgroundDrawer.f118037a.m108581b(ActivityExtensionsKt.m108698e(this, R.id.f112820b0), m105106Z0(), m105107a1(), m105102V0());
        getWindow().addFlags(128);
        EncrDataImpl encrDataImplM105105Y0 = m105105Y0();
        if (encrDataImplM105105Y0.getPreferences().m119169q(ASCIISecrets.f117213a.m108155x(), 0) == ContextExtensionsKt.m101035g(encrDataImplM105105Y0.getContext())) {
            BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new C151413(null), 3, null);
        }
    }

    @Override // com.kursx.smartbook.shared.BaseActivity, android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        Intrinsics.m151744j(menu, "menu");
        ReaderViewController readerViewController = this.viewController;
        if (readerViewController == null) {
            return true;
        }
        MenuInflater menuInflater = getMenuInflater();
        Intrinsics.m151743i(menuInflater, "getMenuInflater(...)");
        readerViewController.m105342r0(menu, menuInflater, this);
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        ReaderViewController readerViewController = this.viewController;
        if (readerViewController == null) {
            return false;
        }
        Integer numValueOf = event != null ? Integer.valueOf(event.getKeyCode()) : null;
        if (numValueOf != null && numValueOf.intValue() == 25) {
            if (m105107a1().m104949j(KeyValue.INSTANCE.m104910j())) {
                return m105050B1();
            }
            return false;
        }
        if (numValueOf == null || numValueOf.intValue() != 24) {
            return super.onKeyDown(keyCode, event);
        }
        if (m105107a1().m104949j(KeyValue.INSTANCE.m104910j())) {
            return readerViewController.m105344z0();
        }
        return false;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        Bundle extras;
        super.onNewIntent(intent);
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        m105075k1().m105774x0(extras.getInt("BOOKMARK_EXTRA", -1));
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:52:0x0122  */
    /* JADX WARN: Code duplicated, block: B:62:0x0166  */
    @Override // com.kursx.smartbook.shared.BaseActivity, android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        Bundle bundle;
        boolean zAfter;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String subscriptionEnd;
        String email;
        Intrinsics.m151744j(item, "item");
        ReaderViewController readerViewController = this.viewController;
        if (readerViewController == null) {
            return false;
        }
        int itemId = item.getItemId();
        if (itemId == R.id.f112819b) {
            PurchasesChecker purchasesCheckerM105110d = m105110d();
            Profile profile = purchasesCheckerM105110d.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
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
            if (zAfter) {
                z2 = true;
            } else {
                final Product product = Product.SUBSCRIPTION;
                final EncrDataImpl encrDataImplMo108403b = purchasesCheckerM105110d.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.ReaderActivity$onOptionsItemSelected$$inlined$isPremium$1
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                    }
                }.invoke(purchasesCheckerM105110d)).booleanValue()) {
                    z2 = true;
                } else {
                    final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b2 = purchasesCheckerM105110d.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.ReaderActivity$onOptionsItemSelected$$inlined$isPremium$2
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                        }
                    }.invoke(purchasesCheckerM105110d)).booleanValue()) {
                        z2 = true;
                    } else {
                        final Product product3 = Product.YEAR_SUBSCRIPTION;
                        final EncrDataImpl encrDataImplMo108403b3 = purchasesCheckerM105110d.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.ReaderActivity$onOptionsItemSelected$$inlined$isPremium$3
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                            }
                        }.invoke(purchasesCheckerM105110d)).booleanValue()) {
                            z2 = true;
                        } else {
                            final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                            final EncrDataImpl encrDataImplMo108403b4 = purchasesCheckerM105110d.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.ReaderActivity$onOptionsItemSelected$$inlined$isPremium$4
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                    Intrinsics.m151744j(purchasesChecker, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
                                }
                            }.invoke(purchasesCheckerM105110d)).booleanValue()) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        }
                    }
                }
            }
            if (!z2) {
                final Product product5 = Product.PREMIUM;
                Product product6 = Product.OFFLINE;
                if (product5 == product6 && purchasesCheckerM105110d.getRegionManager().m108431m()) {
                    z4 = true;
                } else {
                    final EncrDataImpl encrDataImplMo108403b5 = purchasesCheckerM105110d.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.ReaderActivity$onOptionsItemSelected$$inlined$isPremium$5
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b5.getPreferences().m119168p(product5.mo108387e(), false));
                        }
                    }.invoke(purchasesCheckerM105110d)).booleanValue() || ((Boolean) purchasesCheckerM105110d.getSecretPrefs().m108259n(product5).invoke(purchasesCheckerM105110d)).booleanValue()) {
                        z4 = true;
                    } else {
                        final Profile profile2 = purchasesCheckerM105110d.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.ReaderActivity$onOptionsItemSelected$$inlined$isPremium$6
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                String purchases;
                                List listO0;
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                UserDto userDto3 = (UserDto) profile2.getUser().getValue();
                                return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product5.mo108386d()));
                            }
                        }.invoke(purchasesCheckerM105110d)).booleanValue()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                }
                if (!z4) {
                    final Product product7 = Product.REWORD_PREMIUM;
                    if (product7 == product6 && purchasesCheckerM105110d.getRegionManager().m108431m()) {
                        z5 = true;
                    } else {
                        final EncrDataImpl encrDataImplMo108403b6 = purchasesCheckerM105110d.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.ReaderActivity$onOptionsItemSelected$$inlined$isPremium$7
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b6.getPreferences().m119168p(product7.mo108387e(), false));
                            }
                        }.invoke(purchasesCheckerM105110d)).booleanValue() || ((Boolean) purchasesCheckerM105110d.getSecretPrefs().m108259n(product7).invoke(purchasesCheckerM105110d)).booleanValue()) {
                            z5 = true;
                        } else {
                            final Profile profile3 = purchasesCheckerM105110d.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.reader.ReaderActivity$onOptionsItemSelected$$inlined$isPremium$8
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                    String purchases;
                                    List listO0;
                                    Intrinsics.m151744j(purchasesChecker, "<this>");
                                    UserDto userDto3 = (UserDto) profile3.getUser().getValue();
                                    return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product7.mo108386d()));
                                }
                            }.invoke(purchasesCheckerM105110d)).booleanValue()) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                        }
                    }
                    z3 = z5;
                }
            }
            if (!z3) {
                Router.DefaultImpls.m108934c(m105111d1(), new DestinationActivity.Store(Product.EXPORT), null, false, false, null, 30, null);
                return true;
            }
            m105065J1();
            BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), Dispatchers.m158454b(), null, new C151421(null), 2, null);
        } else if (itemId == R.id.f112823d) {
            readerViewController.getTranslationLayout().mo110030b();
            Router.DefaultImpls.m108935d(m105111d1(), new Router.BottomSheet.QuickSettings(m105075k1().m105771d0().getBookEntity().getFilename()), null, 2, null);
        } else if (itemId == R.id.f112817a) {
            Router routerM105111d1 = m105111d1();
            DestinationActivity.BookSettings bookSettings = DestinationActivity.BookSettings.f117272b;
            Bundle extras = getIntent().getExtras();
            if (extras != null) {
                extras.putString("FILE_NAME", m105075k1().m105771d0().getBookEntity().getFilename());
                extras.putBoolean("IS_TRANSLATABLE", m105075k1().m105771d0().m101405g());
                Unit unit = Unit.f175455a;
                bundle = extras;
            } else {
                bundle = null;
            }
            Router.DefaultImpls.m108934c(routerM105111d1, bookSettings, bundle, true, false, null, 24, null);
        } else if (itemId == 16908332) {
            m105074Q0(8388659, false);
        } else if (itemId == R.id.f112829g) {
            Preferences preferencesM105107a1 = m105107a1();
            SBKey.EXPAND_MENU_BUTTON_CLICKS expand_menu_button_clicks = SBKey.EXPAND_MENU_BUTTON_CLICKS.f112595c;
            m105107a1().m104929A(expand_menu_button_clicks, preferencesM105107a1.m104943d(new KeyValue(expand_menu_button_clicks, 0)) + 1);
            readerViewController.m105332R(this);
            this.fullScreen = true;
        } else if (itemId == R.id.f112821c) {
            m105075k1().m108184l(ReaderVMEvent.ShowTutors.f113873a);
        } else {
            if (itemId != R.id.f112825e) {
                return super.onOptionsItemSelected(item);
            }
            Router.DefaultImpls.m108935d(m105111d1(), Router.BottomSheet.Search.f118307a, null, 2, null);
        }
        return true;
    }
}
