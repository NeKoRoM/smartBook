package com.kursx.smartbook.home.p216vm;

import android.content.Context;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.p504lifecycle.ViewModelKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.Scopes;
import com.json.C13467f5;
import com.json.C13832nb;
import com.json.C14170v8;
import com.json.InterfaceC13347c3;
import com.kursx.smartbook.ads.Ads;
import com.kursx.smartbook.auth.UserEmailProvider;
import com.kursx.smartbook.common.RegionManager;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.entities.SubscriptionDetails;
import com.kursx.smartbook.export.reword.ReWord;
import com.kursx.smartbook.home.RatingManager;
import com.kursx.smartbook.home.ShortcutManagerController;
import com.kursx.smartbook.home.adapter.HomeAdapter;
import com.kursx.smartbook.home.adapter.HomeAdapterItem;
import com.kursx.smartbook.home.p216vm.mapper.BookExampleItemMapper;
import com.kursx.smartbook.home.p216vm.mapper.BookmarkItemMapper;
import com.kursx.smartbook.home.p216vm.mapper.InnovationItemMapper;
import com.kursx.smartbook.home.p216vm.mapper.NotificationItemMapper;
import com.kursx.smartbook.home.p216vm.mapper.RaffleItemMapper;
import com.kursx.smartbook.home.p216vm.processor.RafflesProcessor;
import com.kursx.smartbook.load.DefaultBooks;
import com.kursx.smartbook.news.UpdatesPrefs;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.repository.NotificationsRepository;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.p211db.table.Bookmark;
import com.kursx.smartbook.p211db.table.NotificationEntity;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.server.Backends;
import com.kursx.smartbook.server.exception.IOExtensionsKt;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.BaseViewModel;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.DeepLinkFlow;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.UpdatesManager;
import com.kursx.smartbook.shared.Util;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.kursx.smartbook.shared.extensions.KotlinExtensionsKt;
import com.kursx.smartbook.shared.model.C15665SB;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.store.PurchasesCheckerImpl;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import dagger.assisted.AssistedFactory;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function11;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import retrofit2.HttpException;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000ê\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0003\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b<\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002â\u0001Bó\u0001\b\u0007\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200\u0012\u0006\u00103\u001a\u000202\u0012\u0006\u00105\u001a\u000204\u0012\u0006\u00107\u001a\u000206\u0012\u0006\u00109\u001a\u000208\u0012\u0006\u0010;\u001a\u00020:\u0012\u0006\u0010=\u001a\u00020<¢\u0006\u0004\b>\u0010?J\u001d\u0010C\u001a\u0010\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020B\u0018\u00010@H\u0002¢\u0006\u0004\bC\u0010DJ\u000f\u0010F\u001a\u00020EH\u0002¢\u0006\u0004\bF\u0010GJ\u000f\u0010I\u001a\u00020HH\u0002¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u00020HH\u0002¢\u0006\u0004\bK\u0010JJ\u0017\u0010N\u001a\u00020H2\u0006\u0010M\u001a\u00020LH\u0002¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020HH\u0002¢\u0006\u0004\bP\u0010JJ\u000f\u0010Q\u001a\u00020EH\u0002¢\u0006\u0004\bQ\u0010GJ3\u0010U\u001a\b\u0012\u0004\u0012\u00020T0R2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020L0R2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020HH\u0002¢\u0006\u0004\bW\u0010JJ\u0017\u0010Z\u001a\u00020H2\u0006\u0010Y\u001a\u00020XH\u0002¢\u0006\u0004\bZ\u0010[J\u001f\u0010^\u001a\u00020H2\u0006\u0010\\\u001a\u00020L2\u0006\u0010]\u001a\u00020LH\u0002¢\u0006\u0004\b^\u0010_J\u0017\u0010`\u001a\u00020H2\u0006\u0010\\\u001a\u00020LH\u0002¢\u0006\u0004\b`\u0010OJ\u0017\u0010c\u001a\u00020H2\u0006\u0010b\u001a\u00020aH\u0002¢\u0006\u0004\bc\u0010dJ\u0017\u0010e\u001a\u00020H2\u0006\u0010b\u001a\u00020aH\u0002¢\u0006\u0004\be\u0010dJ\u0017\u0010g\u001a\u00020E2\u0006\u0010f\u001a\u00020TH\u0002¢\u0006\u0004\bg\u0010hJ\u0017\u0010j\u001a\u00020H2\u0006\u0010i\u001a\u00020LH\u0002¢\u0006\u0004\bj\u0010OJ\u0017\u0010m\u001a\u00020H2\u0006\u0010l\u001a\u00020kH\u0002¢\u0006\u0004\bm\u0010nJ\u000f\u0010o\u001a\u00020HH\u0002¢\u0006\u0004\bo\u0010JJ\u000f\u0010p\u001a\u00020HH\u0002¢\u0006\u0004\bp\u0010JJ\u000f\u0010q\u001a\u00020HH\u0002¢\u0006\u0004\bq\u0010JJ\u000f\u0010r\u001a\u00020HH\u0002¢\u0006\u0004\br\u0010JJ\u000f\u0010s\u001a\u00020HH\u0002¢\u0006\u0004\bs\u0010JJ\u000f\u0010t\u001a\u00020HH\u0002¢\u0006\u0004\bt\u0010JJ\u0017\u0010v\u001a\u00020H2\u0006\u0010u\u001a\u00020AH\u0002¢\u0006\u0004\bv\u0010wJ\u000f\u0010x\u001a\u00020HH\u0002¢\u0006\u0004\bx\u0010JJ\u000f\u0010y\u001a\u00020HH\u0002¢\u0006\u0004\by\u0010JJ\u000f\u0010z\u001a\u00020HH\u0002¢\u0006\u0004\bz\u0010JJ\u000f\u0010{\u001a\u00020HH\u0002¢\u0006\u0004\b{\u0010JJ\u0017\u0010~\u001a\u00020H2\u0006\u0010}\u001a\u00020|H\u0002¢\u0006\u0004\b~\u0010\u007fJ\u001b\u0010\u0081\u0001\u001a\u00020H2\u0007\u0010\u0080\u0001\u001a\u00020\u0002H\u0016¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0016\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0016\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0016\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u0016\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R\u0016\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0016\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0016\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0016\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0016\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0016\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0016\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0016\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0016\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u0016\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R\u0016\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u0016\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¥\u0001\u0010¦\u0001R\u0016\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u0016\u0010+\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b©\u0001\u0010ª\u0001R\u0016\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R\u0016\u0010/\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u0016\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u0016\u00103\u001a\u0002028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u0016\u00105\u001a\u0002048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u0016\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\u0016\u00109\u001a\u0002088\u0002X\u0082\u0004¢\u0006\b\n\u0006\b·\u0001\u0010¸\u0001R\u001a\u0010¼\u0001\u001a\u00030¹\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u0018\u0010À\u0001\u001a\u00030½\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u0018\u0010Ä\u0001\u001a\u00030Á\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R\u0018\u0010È\u0001\u001a\u00030Å\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÆ\u0001\u0010Ç\u0001R'\u0010Í\u0001\u001a\u0012\u0012\r\u0012\u000b\u0012\u0005\u0012\u00030Ê\u0001\u0018\u00010R0É\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bË\u0001\u0010Ì\u0001R$\u0010Ï\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020T0R0É\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÎ\u0001\u0010Ì\u0001R1\u0010Ò\u0001\u001a\u001c\u0012\u0017\u0012\u0015\u0012\u0011\u0012\u000f\u0012\u0005\u0012\u00030Ð\u0001\u0012\u0004\u0012\u00020L0@0R0É\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÑ\u0001\u0010Ì\u0001R$\u0010Ö\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020X0R0Ó\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÔ\u0001\u0010Õ\u0001R%\u0010Ù\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030×\u00010R0É\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bØ\u0001\u0010Ì\u0001R!\u0010Ü\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010Ú\u00010É\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÛ\u0001\u0010Ì\u0001R\u001f\u0010ß\u0001\u001a\n\u0012\u0005\u0012\u00030Ý\u00010É\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÞ\u0001\u0010Ì\u0001R\u001a\u0010á\u0001\u001a\u00030¹\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bà\u0001\u0010»\u0001¨\u0006ä\u0001²\u0006\u000e\u0010ã\u0001\u001a\u00030¹\u00018\nX\u008a\u0084\u0002"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModel;", "Lcom/kursx/smartbook/shared/BaseViewModel;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;", "Lcom/kursx/smartbook/home/vm/HomeViewModelEffect;", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "bookmarksDao", "Lcom/kursx/smartbook/db/dao/BooksDao;", "booksDao", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "readingTimeRepository", "Lcom/kursx/smartbook/home/adapter/HomeAdapter;", "adapter", "Lcom/kursx/smartbook/load/DefaultBooks;", "defaultBooks", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "Lcom/kursx/smartbook/db/DatabaseHelper;", "databaseHelper", "Lcom/kursx/smartbook/db/repository/NotificationsRepository;", "notificationsRepository", "Lcom/kursx/smartbook/news/UpdatesPrefs;", "updatesPrefs", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/server/Backends;", "backends", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/shared/UpdatesManager;", "updatesManager", "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/auth/UserEmailProvider;", "userEmailProvider", "Lcom/kursx/smartbook/ads/Ads;", AbstractC16378b.JSON_KEY_ADS, "Lcom/kursx/smartbook/home/ShortcutManagerController;", "shortcutManager", "Lcom/kursx/smartbook/home/vm/mapper/BookmarkItemMapper;", "mapBookmark", "Lcom/kursx/smartbook/home/vm/mapper/InnovationItemMapper;", "innovationItemMapper", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "bookStatisticsRepository", "Lcom/kursx/smartbook/home/RatingManager;", "ratingManager", "Lcom/kursx/smartbook/home/vm/processor/RafflesProcessor;", "rafflesProcessor", "Lcom/kursx/smartbook/common/RegionManager;", "regionManager", "Lcom/kursx/smartbook/shared/Profile;", Scopes.PROFILE, "Lcom/kursx/smartbook/shared/DeepLinkFlow;", "deepLinkFlow", "<init>", "(Landroid/content/Context;Lcom/kursx/smartbook/db/dao/BookmarksDao;Lcom/kursx/smartbook/db/dao/BooksDao;Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;Lcom/kursx/smartbook/home/adapter/HomeAdapter;Lcom/kursx/smartbook/load/DefaultBooks;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/shared/StringResource;Lcom/kursx/smartbook/db/DatabaseHelper;Lcom/kursx/smartbook/db/repository/NotificationsRepository;Lcom/kursx/smartbook/news/UpdatesPrefs;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/server/Backends;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/shared/UpdatesManager;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/auth/UserEmailProvider;Lcom/kursx/smartbook/ads/Ads;Lcom/kursx/smartbook/home/ShortcutManagerController;Lcom/kursx/smartbook/home/vm/mapper/BookmarkItemMapper;Lcom/kursx/smartbook/home/vm/mapper/InnovationItemMapper;Lcom/kursx/smartbook/shared/AnalyticsImpl;Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;Lcom/kursx/smartbook/home/RatingManager;Lcom/kursx/smartbook/home/vm/processor/RafflesProcessor;Lcom/kursx/smartbook/common/RegionManager;Lcom/kursx/smartbook/shared/Profile;Lcom/kursx/smartbook/shared/DeepLinkFlow;)V", "Lkotlin/Pair;", "", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$PushPermission;", "S0", "()Lkotlin/Pair;", "Lkotlinx/coroutines/Job;", "E0", "()Lkotlinx/coroutines/Job;", "", "G0", "()V", "D0", "", HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, "m0", "(Ljava/lang/String;)V", "M0", "F0", "", "languages", "Lcom/kursx/smartbook/shared/model/SB;", "v0", "(Lcom/kursx/smartbook/load/DefaultBooks;Ljava/util/List;Lcom/kursx/smartbook/prefs/Preferences;)Ljava/util/List;", "U0", "Lcom/kursx/smartbook/db/table/NotificationEntity;", "notificationEntity", "q0", "(Lcom/kursx/smartbook/db/table/NotificationEntity;)V", C14170v8.h.f104159W, "url", "L0", "(Ljava/lang/String;Ljava/lang/String;)V", "p0", "Lcom/kursx/smartbook/db/table/Bookmark;", "bookmark", "I0", "(Lcom/kursx/smartbook/db/table/Bookmark;)V", "H0", "sb", "N0", "(Lcom/kursx/smartbook/shared/model/SB;)Lkotlinx/coroutines/Job;", "filename", "W0", "", "e", "O0", "(Ljava/lang/Throwable;)V", "o0", "Z0", "r0", "s0", "X0", "V0", "rate", "T0", "(I)V", "n0", "J0", "u0", "K0", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Raffle;", "raffle", "t0", "(Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Raffle;)V", NotificationCompat.CATEGORY_EVENT, "w0", "(Lcom/kursx/smartbook/home/vm/HomeViewModelEvent;)V", "g", "Landroid/content/Context;", "h", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "i", "Lcom/kursx/smartbook/db/dao/BooksDao;", "j", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/home/adapter/HomeAdapter;", "l", "Lcom/kursx/smartbook/load/DefaultBooks;", "m", "Lcom/kursx/smartbook/prefs/Preferences;", C13832nb.f102296q, "Lcom/kursx/smartbook/shared/routing/Router;", "o", "Lcom/kursx/smartbook/shared/StringResource;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/db/DatabaseHelper;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/db/repository/NotificationsRepository;", "r", "Lcom/kursx/smartbook/news/UpdatesPrefs;", "s", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "t", "Lcom/kursx/smartbook/server/Backends;", "u", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "v", "Lcom/kursx/smartbook/shared/UpdatesManager;", "w", "Lcom/kursx/smartbook/shared/NetworkManager;", "x", "Lcom/kursx/smartbook/auth/UserEmailProvider;", "y", "Lcom/kursx/smartbook/ads/Ads;", "z", "Lcom/kursx/smartbook/home/ShortcutManagerController;", "A", "Lcom/kursx/smartbook/home/vm/mapper/BookmarkItemMapper;", "B", "Lcom/kursx/smartbook/home/vm/mapper/InnovationItemMapper;", "C", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "D", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "E", "Lcom/kursx/smartbook/home/RatingManager;", "F", "Lcom/kursx/smartbook/home/vm/processor/RafflesProcessor;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "Lcom/kursx/smartbook/common/RegionManager;", "", "H", "Z", "recommendationsExpanded", "Lcom/kursx/smartbook/home/vm/mapper/RaffleItemMapper;", "I", "Lcom/kursx/smartbook/home/vm/mapper/RaffleItemMapper;", "raffleItemMapper", "Lcom/kursx/smartbook/home/vm/mapper/NotificationItemMapper;", "J", "Lcom/kursx/smartbook/home/vm/mapper/NotificationItemMapper;", "notificationItemMapper", "Lcom/kursx/smartbook/home/vm/mapper/BookExampleItemMapper;", "K", "Lcom/kursx/smartbook/home/vm/mapper/BookExampleItemMapper;", "bookExampleItemMapper", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$BookmarkItem;", "L", "Lkotlinx/coroutines/flow/MutableStateFlow;", "bookmarkItemFlow", "M", "recommendationsFlow", "Lcom/kursx/smartbook/news/InnovationItem;", "N", "updatesFlow", "Lkotlinx/coroutines/flow/Flow;", "O", "Lkotlinx/coroutines/flow/Flow;", "notificationsFlow", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$App;", "P", "appsFlow", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$AppUpdate;", "Q", "updateFlow", "", "R", "refreshFlow", "S", "firstTrialEventSent", "Factory", "demoPeriodEnded", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class HomeViewModel extends BaseViewModel<HomeViewModelEvent, HomeViewModelEffect> {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final BookmarkItemMapper mapBookmark;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final InnovationItemMapper innovationItemMapper;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final BookStatisticsRepository bookStatisticsRepository;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final RatingManager ratingManager;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final RafflesProcessor rafflesProcessor;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final RegionManager regionManager;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private boolean recommendationsExpanded;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final RaffleItemMapper raffleItemMapper;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final NotificationItemMapper notificationItemMapper;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private final BookExampleItemMapper bookExampleItemMapper;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final MutableStateFlow bookmarkItemFlow;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final MutableStateFlow recommendationsFlow;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private final MutableStateFlow updatesFlow;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private final Flow notificationsFlow;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final MutableStateFlow appsFlow;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private final MutableStateFlow updateFlow;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private final MutableStateFlow refreshFlow;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    private boolean firstTrialEventSent;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final BookmarksDao bookmarksDao;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final BooksDao booksDao;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final ReadingTimeRepository readingTimeRepository;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final HomeAdapter adapter;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final DefaultBooks defaultBooks;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Router router;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final StringResource stringResource;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final DatabaseHelper databaseHelper;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final NotificationsRepository notificationsRepository;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final UpdatesPrefs updatesPrefs;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final Backends backends;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final UpdatesManager updatesManager;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final UserEmailProvider userEmailProvider;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final Ads ads;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final ShortcutManagerController shortcutManager;

    /* JADX INFO: renamed from: com.kursx.smartbook.home.vm.HomeViewModel$5 */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000N\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\t2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\t2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\n"}, m150671d2 = {"<anonymous>", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem;", "Lkotlin/collections/ArrayList;", "firstDayTrial", "Lcom/kursx/smartbook/entities/SubscriptionDetails;", "<unused var>", "", "bookmarks", "", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$BookmarkItem;", "recommendations", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$BookExample;", "updates", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Innovation;", C13467f5.f100136w, "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Notification;", "apps", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$App;", "update", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$AppUpdate;", "raffles", "Lcom/kursx/smartbook/home/adapter/HomeAdapterItem$Raffle;", "user", "Lcom/kursx/smartbook/common/UserDto;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.home.vm.HomeViewModel$5", m151441f = "HomeViewModel.kt", m151442l = {InterfaceC13347c3.c.b.INSTANCE_LOAD_FAILED}, m151443m = "invokeSuspend")
    @SourceDebugExtension
    static final class C148165 extends SuspendLambda implements Function11<SubscriptionDetails, Long, List<? extends HomeAdapterItem.BookmarkItem>, List<? extends HomeAdapterItem.BookExample>, List<? extends HomeAdapterItem.Innovation>, List<? extends HomeAdapterItem.Notification>, List<? extends HomeAdapterItem.App>, HomeAdapterItem.AppUpdate, List<? extends HomeAdapterItem.Raffle>, UserDto, Continuation<? super ArrayList<HomeAdapterItem>>, Object> {

        /* JADX INFO: renamed from: l */
        Object f110165l;

        /* JADX INFO: renamed from: m */
        Object f110166m;

        /* JADX INFO: renamed from: n */
        Object f110167n;

        /* JADX INFO: renamed from: o */
        int f110168o;

        /* JADX INFO: renamed from: p */
        /* synthetic */ Object f110169p;

        /* JADX INFO: renamed from: q */
        /* synthetic */ Object f110170q;

        /* JADX INFO: renamed from: r */
        /* synthetic */ Object f110171r;

        /* JADX INFO: renamed from: s */
        /* synthetic */ Object f110172s;

        /* JADX INFO: renamed from: t */
        /* synthetic */ Object f110173t;

        /* JADX INFO: renamed from: u */
        /* synthetic */ Object f110174u;

        /* JADX INFO: renamed from: v */
        /* synthetic */ Object f110175v;

        /* JADX INFO: renamed from: w */
        /* synthetic */ Object f110176w;

        /* JADX INFO: renamed from: x */
        /* synthetic */ Object f110177x;

        /* JADX INFO: renamed from: com.kursx.smartbook.home.vm.HomeViewModel$5$12, reason: invalid class name */
        /* JADX INFO: loaded from: classes6.dex */
        @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
        /* synthetic */ class AnonymousClass12 extends FunctionReferenceImpl implements Function1<HomeViewModelEvent, Unit> {
            AnonymousClass12(Object obj) {
                super(1, obj, HomeViewModel.class, "sendEvent", "sendEvent(Lcom/kursx/smartbook/shared/UiEvent;)V", 0);
            }

            /* JADX INFO: renamed from: M */
            public final void m103469M(HomeViewModelEvent p2) {
                Intrinsics.m151744j(p2, "p0");
                ((HomeViewModel) this.receiver).m108184l(p2);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m103469M((HomeViewModelEvent) obj);
                return Unit.f175455a;
            }
        }

        /* JADX INFO: renamed from: com.kursx.smartbook.home.vm.HomeViewModel$5$5, reason: invalid class name */
        /* JADX INFO: loaded from: classes13.dex */
        @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
        /* synthetic */ class AnonymousClass5 extends FunctionReferenceImpl implements Function1<HomeViewModelEvent, Unit> {
            AnonymousClass5(Object obj) {
                super(1, obj, HomeViewModel.class, "sendEvent", "sendEvent(Lcom/kursx/smartbook/shared/UiEvent;)V", 0);
            }

            /* JADX INFO: renamed from: M */
            public final void m103470M(HomeViewModelEvent p2) {
                Intrinsics.m151744j(p2, "p0");
                ((HomeViewModel) this.receiver).m108184l(p2);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m103470M((HomeViewModelEvent) obj);
                return Unit.f175455a;
            }
        }

        /* JADX INFO: renamed from: com.kursx.smartbook.home.vm.HomeViewModel$5$6, reason: invalid class name */
        /* JADX INFO: loaded from: classes3.dex */
        @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
        /* synthetic */ class AnonymousClass6 extends FunctionReferenceImpl implements Function1<HomeViewModelEvent, Unit> {
            AnonymousClass6(Object obj) {
                super(1, obj, HomeViewModel.class, "sendEvent", "sendEvent(Lcom/kursx/smartbook/shared/UiEvent;)V", 0);
            }

            /* JADX INFO: renamed from: M */
            public final void m103471M(HomeViewModelEvent p2) {
                Intrinsics.m151744j(p2, "p0");
                ((HomeViewModel) this.receiver).m108184l(p2);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m103471M((HomeViewModelEvent) obj);
                return Unit.f175455a;
            }
        }

        /* JADX INFO: renamed from: com.kursx.smartbook.home.vm.HomeViewModel$5$7, reason: invalid class name */
        /* JADX INFO: loaded from: classes4.dex */
        @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
        /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements Function1<HomeViewModelEvent, Unit> {
            AnonymousClass7(Object obj) {
                super(1, obj, HomeViewModel.class, "sendEvent", "sendEvent(Lcom/kursx/smartbook/shared/UiEvent;)V", 0);
            }

            /* JADX INFO: renamed from: M */
            public final void m103472M(HomeViewModelEvent p2) {
                Intrinsics.m151744j(p2, "p0");
                ((HomeViewModel) this.receiver).m108184l(p2);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m103472M((HomeViewModelEvent) obj);
                return Unit.f175455a;
            }
        }

        C148165(Continuation continuation) {
            super(11, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: A */
        public static final HomeViewModelEffect m103459A() {
            return HomeViewModelEffect.ShowLogin.f110300a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: C */
        public static final boolean m103460C(HomeViewModel homeViewModel) {
            int iMo101052b = homeViewModel.remoteConfig.mo101052b("demonstration_days");
            DateTime dateTime = DateTime.f117260a;
            return ExtensionsKt.m108729a(dateTime.m108206f(homeViewModel.prefs), new Date()) == iMo101052b && !dateTime.m108208h(homeViewModel.prefs, homeViewModel.remoteConfig);
        }

        /* JADX INFO: renamed from: G */
        private static final boolean m103461G(Lazy lazy) {
            return ((Boolean) lazy.getValue()).booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: R */
        public static final Unit m103462R(HomeViewModel homeViewModel) {
            homeViewModel.m108184l(HomeViewModelEvent.OnClickAddButton.f110305a);
            return Unit.f175455a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: u */
        public static final Unit m103467u(HomeViewModel homeViewModel) {
            homeViewModel.m108183k(new Function0() { // from class: com.kursx.smartbook.home.vm.n
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HomeViewModel.C148165.m103459A();
                }
            });
            return Unit.f175455a;
        }

        @Override // kotlin.jvm.functions.Function11
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ Object mo16473a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, Object obj11) {
            return m103468t((SubscriptionDetails) obj, ((Number) obj2).longValue(), (List) obj3, (List) obj4, (List) obj5, (List) obj6, (List) obj7, (HomeAdapterItem.AppUpdate) obj8, (List) obj9, (UserDto) obj10, (Continuation) obj11);
        }

        /* JADX WARN: Code duplicated, block: B:185:0x0602  */
        /* JADX WARN: Code duplicated, block: B:191:0x0615  */
        /* JADX WARN: Code duplicated, block: B:19:0x00dc  */
        /* JADX WARN: Code duplicated, block: B:205:0x0667  */
        /* JADX WARN: Code duplicated, block: B:217:0x06ae  */
        /* JADX WARN: Code duplicated, block: B:24:0x010f  */
        /* JADX WARN: Code duplicated, block: B:255:0x0795  */
        /* JADX WARN: Code duplicated, block: B:28:0x011d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x012a -> B:39:0x016a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0169 -> B:39:0x016a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final java.lang.Object invokeSuspend(java.lang.Object r20) {
            /*
                Method dump skipped, instruction units count: 2196
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kursx.smartbook.home.p216vm.HomeViewModel.C148165.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: renamed from: t */
        public final Object m103468t(SubscriptionDetails subscriptionDetails, long j3, List list, List list2, List list3, List list4, List list5, HomeAdapterItem.AppUpdate appUpdate, List list6, UserDto userDto, Continuation continuation) {
            C148165 c148165 = HomeViewModel.this.new C148165(continuation);
            c148165.f110169p = subscriptionDetails;
            c148165.f110170q = list;
            c148165.f110171r = list2;
            c148165.f110172s = list3;
            c148165.f110173t = list4;
            c148165.f110174u = list5;
            c148165.f110175v = appUpdate;
            c148165.f110176w = list6;
            c148165.f110177x = userDto;
            return c148165.invokeSuspend(Unit.f175455a);
        }
    }

    /* JADX INFO: renamed from: com.kursx.smartbook.home.vm.HomeViewModel$7 */
    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.home.vm.HomeViewModel$7", m151441f = "HomeViewModel.kt", m151442l = {375}, m151443m = "invokeSuspend")
    static final class C148187 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f110209l;

        C148187(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return HomeViewModel.this.new C148187(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C148187) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f110209l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                RafflesProcessor rafflesProcessor = HomeViewModel.this.rafflesProcessor;
                this.f110209l = 1;
                if (rafflesProcessor.m103543g(this) == objF) {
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

    /* JADX INFO: loaded from: classes.dex */
    @AssistedFactory
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m150671d2 = {"Lcom/kursx/smartbook/home/vm/HomeViewModel$Factory;", "", "Lcom/kursx/smartbook/home/vm/HomeViewModel;", "a", "()Lcom/kursx/smartbook/home/vm/HomeViewModel;", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public interface Factory {
        /* JADX INFO: renamed from: a */
        HomeViewModel mo99722a();
    }

    public HomeViewModel(Context context, BookmarksDao bookmarksDao, BooksDao booksDao, ReadingTimeRepository readingTimeRepository, HomeAdapter adapter, DefaultBooks defaultBooks, Preferences prefs, Router router, StringResource stringResource, DatabaseHelper databaseHelper, NotificationsRepository notificationsRepository, UpdatesPrefs updatesPrefs, FirebaseRemoteConfig remoteConfig, Backends backends, PurchasesChecker purchasesChecker, UpdatesManager updatesManager, NetworkManager networkManager, UserEmailProvider userEmailProvider, Ads ads, ShortcutManagerController shortcutManager, BookmarkItemMapper mapBookmark, InnovationItemMapper innovationItemMapper, AnalyticsImpl analytics, BookStatisticsRepository bookStatisticsRepository, RatingManager ratingManager, RafflesProcessor rafflesProcessor, RegionManager regionManager, Profile profile, DeepLinkFlow deepLinkFlow) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(bookmarksDao, "bookmarksDao");
        Intrinsics.m151744j(booksDao, "booksDao");
        Intrinsics.m151744j(readingTimeRepository, "readingTimeRepository");
        Intrinsics.m151744j(adapter, "adapter");
        Intrinsics.m151744j(defaultBooks, "defaultBooks");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(stringResource, "stringResource");
        Intrinsics.m151744j(databaseHelper, "databaseHelper");
        Intrinsics.m151744j(notificationsRepository, "notificationsRepository");
        Intrinsics.m151744j(updatesPrefs, "updatesPrefs");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(backends, "backends");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(updatesManager, "updatesManager");
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(userEmailProvider, "userEmailProvider");
        Intrinsics.m151744j(ads, "ads");
        Intrinsics.m151744j(shortcutManager, "shortcutManager");
        Intrinsics.m151744j(mapBookmark, "mapBookmark");
        Intrinsics.m151744j(innovationItemMapper, "innovationItemMapper");
        Intrinsics.m151744j(analytics, "analytics");
        Intrinsics.m151744j(bookStatisticsRepository, "bookStatisticsRepository");
        Intrinsics.m151744j(ratingManager, "ratingManager");
        Intrinsics.m151744j(rafflesProcessor, "rafflesProcessor");
        Intrinsics.m151744j(regionManager, "regionManager");
        Intrinsics.m151744j(profile, "profile");
        Intrinsics.m151744j(deepLinkFlow, "deepLinkFlow");
        this.context = context;
        this.bookmarksDao = bookmarksDao;
        this.booksDao = booksDao;
        this.readingTimeRepository = readingTimeRepository;
        this.adapter = adapter;
        this.defaultBooks = defaultBooks;
        this.prefs = prefs;
        this.router = router;
        this.stringResource = stringResource;
        this.databaseHelper = databaseHelper;
        this.notificationsRepository = notificationsRepository;
        this.updatesPrefs = updatesPrefs;
        this.remoteConfig = remoteConfig;
        this.backends = backends;
        this.purchasesChecker = purchasesChecker;
        this.updatesManager = updatesManager;
        this.networkManager = networkManager;
        this.userEmailProvider = userEmailProvider;
        this.ads = ads;
        this.shortcutManager = shortcutManager;
        this.mapBookmark = mapBookmark;
        this.innovationItemMapper = innovationItemMapper;
        this.analytics = analytics;
        this.bookStatisticsRepository = bookStatisticsRepository;
        this.ratingManager = ratingManager;
        this.rafflesProcessor = rafflesProcessor;
        this.regionManager = regionManager;
        this.recommendationsExpanded = ExtensionsKt.m108736h();
        this.raffleItemMapper = new RaffleItemMapper(new HomeViewModel$raffleItemMapper$1(this));
        this.notificationItemMapper = new NotificationItemMapper(new HomeViewModel$notificationItemMapper$1(this));
        this.bookExampleItemMapper = new BookExampleItemMapper(new HomeViewModel$bookExampleItemMapper$1(this));
        MutableStateFlow mutableStateFlowM159308a = StateFlowKt.m159308a(null);
        this.bookmarkItemFlow = mutableStateFlowM159308a;
        final MutableStateFlow mutableStateFlowM159308a2 = StateFlowKt.m159308a(CollectionsKt.m151042n());
        this.recommendationsFlow = mutableStateFlowM159308a2;
        final MutableStateFlow mutableStateFlowM159308a3 = StateFlowKt.m159308a(updatesPrefs.m104164b());
        this.updatesFlow = mutableStateFlowM159308a3;
        final Flow flowM101590b = notificationsRepository.m101590b();
        this.notificationsFlow = flowM101590b;
        MutableStateFlow mutableStateFlowM159308a4 = StateFlowKt.m159308a(CollectionsKt.m151042n());
        this.appsFlow = mutableStateFlowM159308a4;
        MutableStateFlow mutableStateFlowM159308a5 = StateFlowKt.m159308a(null);
        this.updateFlow = mutableStateFlowM159308a5;
        MutableStateFlow mutableStateFlowM159308a6 = StateFlowKt.m159308a(0L);
        this.refreshFlow = mutableStateFlowM159308a6;
        Intrinsics.m151742h(purchasesChecker, "null cannot be cast to non-null type com.kursx.smartbook.store.PurchasesCheckerImpl");
        Flow firstDayTrialDetails = ((PurchasesCheckerImpl) purchasesChecker).getFirstDayTrialDetails();
        Flow<List<? extends HomeAdapterItem.BookExample>> flow = new Flow<List<? extends HomeAdapterItem.BookExample>>() { // from class: com.kursx.smartbook.home.vm.HomeViewModel$special$$inlined$map$1

            /* JADX INFO: renamed from: com.kursx.smartbook.home.vm.HomeViewModel$special$$inlined$map$1$2 */
            /* JADX INFO: loaded from: classes9.dex */
            @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
            @SourceDebugExtension
            public static final class C148272<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                final /* synthetic */ FlowCollector f110266b;

                /* JADX INFO: renamed from: c */
                final /* synthetic */ HomeViewModel f110267c;

                /* JADX INFO: renamed from: com.kursx.smartbook.home.vm.HomeViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
                /* JADX INFO: loaded from: classes2.dex */
                @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "com.kursx.smartbook.home.vm.HomeViewModel$special$$inlined$map$1$2", m151441f = "HomeViewModel.kt", m151442l = {50}, m151443m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl {

                    /* JADX INFO: renamed from: l */
                    /* synthetic */ Object f110268l;

                    /* JADX INFO: renamed from: m */
                    int f110269m;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f110268l = obj;
                        this.f110269m |= Integer.MIN_VALUE;
                        return C148272.this.emit(null, this);
                    }
                }

                public C148272(FlowCollector flowCollector, HomeViewModel homeViewModel) {
                    this.f110266b = flowCollector;
                    this.f110267c = homeViewModel;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i3 = anonymousClass1.f110269m;
                        if ((i3 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f110269m = i3 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.f110268l;
                    Object objF = IntrinsicsKt.m151432f();
                    int i4 = anonymousClass1.f110269m;
                    if (i4 == 0) {
                        ResultKt.m150695b(obj2);
                        FlowCollector flowCollector = this.f110266b;
                        List list = (List) obj;
                        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(this.f110267c.bookExampleItemMapper.invoke((C15665SB) it.next()));
                        }
                        anonymousClass1.f110269m = 1;
                        if (flowCollector.emit(arrayList, anonymousClass1) == objF) {
                            return objF;
                        }
                    } else {
                        if (i4 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m150695b(obj2);
                    }
                    return Unit.f175455a;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object objCollect = mutableStateFlowM159308a2.collect(new C148272(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
            }
        };
        Flow<List<? extends HomeAdapterItem.Innovation>> flow2 = new Flow<List<? extends HomeAdapterItem.Innovation>>() { // from class: com.kursx.smartbook.home.vm.HomeViewModel$special$$inlined$map$2

            /* JADX INFO: renamed from: com.kursx.smartbook.home.vm.HomeViewModel$special$$inlined$map$2$2 */
            /* JADX INFO: loaded from: classes3.dex */
            @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
            @SourceDebugExtension
            public static final class C148282<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                final /* synthetic */ FlowCollector f110273b;

                /* JADX INFO: renamed from: c */
                final /* synthetic */ HomeViewModel f110274c;

                /* JADX INFO: renamed from: com.kursx.smartbook.home.vm.HomeViewModel$special$$inlined$map$2$2$1, reason: invalid class name */
                /* JADX INFO: loaded from: classes13.dex */
                @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "com.kursx.smartbook.home.vm.HomeViewModel$special$$inlined$map$2$2", m151441f = "HomeViewModel.kt", m151442l = {50}, m151443m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl {

                    /* JADX INFO: renamed from: l */
                    /* synthetic */ Object f110275l;

                    /* JADX INFO: renamed from: m */
                    int f110276m;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f110275l = obj;
                        this.f110276m |= Integer.MIN_VALUE;
                        return C148282.this.emit(null, this);
                    }
                }

                public C148282(FlowCollector flowCollector, HomeViewModel homeViewModel) {
                    this.f110273b = flowCollector;
                    this.f110274c = homeViewModel;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i3 = anonymousClass1.f110276m;
                        if ((i3 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f110276m = i3 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.f110275l;
                    Object objF = IntrinsicsKt.m151432f();
                    int i4 = anonymousClass1.f110276m;
                    if (i4 == 0) {
                        ResultKt.m150695b(obj2);
                        FlowCollector flowCollector = this.f110273b;
                        List list = (List) obj;
                        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(this.f110274c.innovationItemMapper.invoke((Pair) it.next(), new HomeViewModel$2$1$1(this.f110274c)));
                        }
                        anonymousClass1.f110276m = 1;
                        if (flowCollector.emit(arrayList, anonymousClass1) == objF) {
                            return objF;
                        }
                    } else {
                        if (i4 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m150695b(obj2);
                    }
                    return Unit.f175455a;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object objCollect = mutableStateFlowM159308a3.collect(new C148282(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
            }
        };
        Flow<List<? extends HomeAdapterItem.Notification>> flow3 = new Flow<List<? extends HomeAdapterItem.Notification>>() { // from class: com.kursx.smartbook.home.vm.HomeViewModel$special$$inlined$map$3

            /* JADX INFO: renamed from: com.kursx.smartbook.home.vm.HomeViewModel$special$$inlined$map$3$2 */
            /* JADX INFO: loaded from: classes2.dex */
            @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
            @SourceDebugExtension
            public static final class C148292<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                final /* synthetic */ FlowCollector f110280b;

                /* JADX INFO: renamed from: c */
                final /* synthetic */ HomeViewModel f110281c;

                /* JADX INFO: renamed from: com.kursx.smartbook.home.vm.HomeViewModel$special$$inlined$map$3$2$1, reason: invalid class name */
                /* JADX INFO: loaded from: classes13.dex */
                @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "com.kursx.smartbook.home.vm.HomeViewModel$special$$inlined$map$3$2", m151441f = "HomeViewModel.kt", m151442l = {50}, m151443m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl {

                    /* JADX INFO: renamed from: l */
                    /* synthetic */ Object f110282l;

                    /* JADX INFO: renamed from: m */
                    int f110283m;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f110282l = obj;
                        this.f110283m |= Integer.MIN_VALUE;
                        return C148292.this.emit(null, this);
                    }
                }

                public C148292(FlowCollector flowCollector, HomeViewModel homeViewModel) {
                    this.f110280b = flowCollector;
                    this.f110281c = homeViewModel;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i3 = anonymousClass1.f110283m;
                        if ((i3 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f110283m = i3 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.f110282l;
                    Object objF = IntrinsicsKt.m151432f();
                    int i4 = anonymousClass1.f110283m;
                    if (i4 == 0) {
                        ResultKt.m150695b(obj2);
                        FlowCollector flowCollector = this.f110280b;
                        List list = (List) obj;
                        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(this.f110281c.notificationItemMapper.invoke((NotificationEntity) it.next()));
                        }
                        anonymousClass1.f110283m = 1;
                        if (flowCollector.emit(arrayList, anonymousClass1) == objF) {
                            return objF;
                        }
                    } else {
                        if (i4 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m150695b(obj2);
                    }
                    return Unit.f175455a;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object objCollect = flowM101590b.collect(new C148292(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
            }
        };
        final StateFlow rafflesFlow = rafflesProcessor.getRafflesFlow();
        BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), null, null, new HomeViewModel$6$1(KotlinExtensionsKt.m108749d(firstDayTrialDetails, mutableStateFlowM159308a6, mutableStateFlowM159308a, flow, flow2, flow3, mutableStateFlowM159308a4, mutableStateFlowM159308a5, new Flow<List<? extends HomeAdapterItem.Raffle>>() { // from class: com.kursx.smartbook.home.vm.HomeViewModel$special$$inlined$map$4

            /* JADX INFO: renamed from: com.kursx.smartbook.home.vm.HomeViewModel$special$$inlined$map$4$2 */
            /* JADX INFO: loaded from: classes14.dex */
            @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
            @SourceDebugExtension
            public static final class C148302<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                final /* synthetic */ FlowCollector f110287b;

                /* JADX INFO: renamed from: c */
                final /* synthetic */ HomeViewModel f110288c;

                /* JADX INFO: renamed from: com.kursx.smartbook.home.vm.HomeViewModel$special$$inlined$map$4$2$1, reason: invalid class name */
                @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "com.kursx.smartbook.home.vm.HomeViewModel$special$$inlined$map$4$2", m151441f = "HomeViewModel.kt", m151442l = {50}, m151443m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl {

                    /* JADX INFO: renamed from: l */
                    /* synthetic */ Object f110289l;

                    /* JADX INFO: renamed from: m */
                    int f110290m;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f110289l = obj;
                        this.f110290m |= Integer.MIN_VALUE;
                        return C148302.this.emit(null, this);
                    }
                }

                public C148302(FlowCollector flowCollector, HomeViewModel homeViewModel) {
                    this.f110287b = flowCollector;
                    this.f110288c = homeViewModel;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i3 = anonymousClass1.f110290m;
                        if ((i3 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f110290m = i3 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.f110289l;
                    Object objF = IntrinsicsKt.m151432f();
                    int i4 = anonymousClass1.f110290m;
                    if (i4 == 0) {
                        ResultKt.m150695b(obj2);
                        FlowCollector flowCollector = this.f110287b;
                        List list = (List) obj;
                        RaffleItemMapper raffleItemMapper = this.f110288c.raffleItemMapper;
                        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(raffleItemMapper.invoke(it.next()));
                        }
                        anonymousClass1.f110290m = 1;
                        if (flowCollector.emit(arrayList, anonymousClass1) == objF) {
                            return objF;
                        }
                    } else {
                        if (i4 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m150695b(obj2);
                    }
                    return Unit.f175455a;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object objCollect = rafflesFlow.collect(new C148302(flowCollector, this), continuation);
                return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
            }
        }, profile.getUser(), new C148165(null)), this, null), 3, null);
        m103377F0();
        m103373D0();
        m103379G0();
        BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), Dispatchers.m158454b(), null, new C148187(null), 2, null);
        BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), Dispatchers.m158455c(), null, new HomeViewModel$special$$inlined$launchAndCollect$1(deepLinkFlow.getInputIntent(), null, this), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0 */
    public static final HomeViewModelEffect m103367A0() {
        return HomeViewModelEffect.AddBookDialog.f110292a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B0 */
    public static final HomeViewModelEffect m103369B0() {
        return HomeViewModelEffect.OpenStore.f110298a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C0 */
    public static final HomeViewModelEffect m103371C0() {
        return HomeViewModelEffect.BuyFirstDayTrial.f110293a;
    }

    /* JADX INFO: renamed from: D0 */
    private final void m103373D0() {
        if (ExtensionsKt.m108736h()) {
            return;
        }
        ArrayList<String> arrayListM108742n = ExtensionsKt.m108742n(Preferences.m104928r(this.prefs, SBKey.PREFERRED_LANGUAGES.f112642c, null, 2, null));
        if (arrayListM108742n.contains("pt") && arrayListM108742n.contains("pt_br")) {
            arrayListM108742n.remove("pt");
        } else if (arrayListM108742n.contains("pt_br")) {
            arrayListM108742n.remove("pt_br");
            arrayListM108742n.add(TtmlNode.TAG_BR);
        }
        MutableStateFlow mutableStateFlow = this.appsFlow;
        List arrayList = new ArrayList();
        for (String str : arrayListM108742n) {
            String str2 = (String) ReWord.f109353a.m102750k().get(str);
            Pair pairM150704a = str2 != null ? TuplesKt.m150704a(str, str2) : null;
            if (pairM150704a != null) {
                arrayList.add(pairM150704a);
            }
        }
        if (!DateTime.f117260a.m108209j(this.prefs) && arrayListM108742n.contains("en")) {
            arrayList = CollectionsKt.m151107U0(arrayList, TuplesKt.m150704a("memeglish", this.stringResource.invoke(R.string.f117464A4, new Object[0])));
        }
        if (this.ads.m100073f()) {
            arrayList = CollectionsKt.m151107U0(arrayList, TuplesKt.m150704a("alcogram", this.stringResource.invoke(R.string.f117751g, new Object[0])));
        }
        ArrayList<Pair> arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            String str3 = (String) ((Pair) obj).getSecond();
            if (!this.prefs.m104950k(SBKey.APP_DISSMISSED.f112571c.m104992b(str3), false)) {
                if (!Util.f118038a.m108593h(this.context, str3, "content://" + str3 + ".info/app_version") && ReWord.f109353a.m102743c(str3, this.prefs, this.stringResource)) {
                    arrayList2.add(obj);
                }
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(arrayList2, 10));
        for (Pair pair : arrayList2) {
            arrayList3.add(new HomeAdapterItem.App((String) pair.getSecond(), (String) pair.getFirst(), new HomeViewModel$initApps$5$1(this)));
        }
        mutableStateFlow.setValue(arrayList3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E0 */
    public final Job m103375E0() {
        return BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), Dispatchers.m158454b(), null, new HomeViewModel$initBookData$1(this, null), 2, null);
    }

    /* JADX INFO: renamed from: F0 */
    private final Job m103377F0() {
        return BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), Dispatchers.m158454b(), null, new HomeViewModel$initRecommendations$1(this, null), 2, null);
    }

    /* JADX INFO: renamed from: G0 */
    private final void m103379G0() {
        int iMo101052b = this.remoteConfig.mo101052b("actual_version_code");
        List listM108299i = this.remoteConfig.m108299i("actual_version");
        Pair pairM108569v = this.updatesManager.m108569v();
        boolean zBooleanValue = ((Boolean) pairM108569v.getFirst()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) pairM108569v.getSecond()).booleanValue();
        if (zBooleanValue2 || zBooleanValue) {
            BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), null, null, new HomeViewModel$initUpdate$1(zBooleanValue2, this, listM108299i, iMo101052b, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: H0 */
    private final void m103381H0(Bookmark bookmark) {
        Router.DefaultImpls.m108932a(this.router, bookmark.getBookFilename(), false, false, CollectionsKt.m151042n(), null, 18, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I0 */
    public final void m103383I0(Bookmark bookmark) {
        Router.DefaultImpls.m108932a(this.router, bookmark.getBookFilename(), false, true, bookmark.m101751d(), null, 18, null);
    }

    /* JADX INFO: renamed from: J0 */
    private final void m103385J0() {
        this.prefs.m104932D(SBKey.BOOKS_SCREEN_OPENED.f112581c, true);
        Router.DefaultImpls.m108934c(this.router, DestinationActivity.Books.f117273b, null, false, false, null, 30, null);
    }

    /* JADX INFO: renamed from: K0 */
    private final void m103387K0() {
        m108184l(new HomeViewModelEvent.OnClickOpenUrl(this.remoteConfig.m108300j(this.backends.m106045n(), this.purchasesChecker, this.prefs)));
    }

    /* JADX INFO: renamed from: L0 */
    private final void m103389L0(String key, String url) {
        this.updatesPrefs.m104165c(key);
        Router.DefaultImpls.m108933b(this.router, url, null, 2, null);
        BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), null, null, new HomeViewModel$openInnovation$1(this, null), 3, null);
    }

    /* JADX INFO: renamed from: M0 */
    private final void m103391M0() {
        CoroutineScope coroutineScopeM31475a = ViewModelKt.m31475a(this);
        final MutableStateFlow mutableStateFlow = this.bookmarkItemFlow;
        BuildersKt__Builders_commonKt.m158294d(coroutineScopeM31475a, EmptyCoroutineContext.f175698b, null, new HomeViewModel$openLastBookmark$$inlined$awaitFirst$default$1(FlowKt.m159125z(new Flow<HomeAdapterItem.BookmarkItem>() { // from class: com.kursx.smartbook.home.vm.HomeViewModel$openLastBookmark$$inlined$map$1

            /* JADX INFO: renamed from: com.kursx.smartbook.home.vm.HomeViewModel$openLastBookmark$$inlined$map$1$2 */
            /* JADX INFO: loaded from: classes8.dex */
            @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
            @SourceDebugExtension
            public static final class C148242<T> implements FlowCollector {

                /* JADX INFO: renamed from: b */
                final /* synthetic */ FlowCollector f110247b;

                /* JADX INFO: renamed from: com.kursx.smartbook.home.vm.HomeViewModel$openLastBookmark$$inlined$map$1$2$1, reason: invalid class name */
                /* JADX INFO: loaded from: classes6.dex */
                @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
                @DebugMetadata(m151440c = "com.kursx.smartbook.home.vm.HomeViewModel$openLastBookmark$$inlined$map$1$2", m151441f = "HomeViewModel.kt", m151442l = {50}, m151443m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl {

                    /* JADX INFO: renamed from: l */
                    /* synthetic */ Object f110248l;

                    /* JADX INFO: renamed from: m */
                    int f110249m;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f110248l = obj;
                        this.f110249m |= Integer.MIN_VALUE;
                        return C148242.this.emit(null, this);
                    }
                }

                public C148242(FlowCollector flowCollector) {
                    this.f110247b = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i3 = anonymousClass1.f110249m;
                        if ((i3 & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.f110249m = i3 - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.f110248l;
                    Object objF = IntrinsicsKt.m151432f();
                    int i4 = anonymousClass1.f110249m;
                    if (i4 == 0) {
                        ResultKt.m150695b(obj2);
                        FlowCollector flowCollector = this.f110247b;
                        List list = (List) obj;
                        HomeAdapterItem.BookmarkItem bookmarkItem = list != null ? (HomeAdapterItem.BookmarkItem) CollectionsKt.m151152w0(list) : null;
                        anonymousClass1.f110249m = 1;
                        if (flowCollector.emit(bookmarkItem, anonymousClass1) == objF) {
                            return objF;
                        }
                    } else {
                        if (i4 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m150695b(obj2);
                    }
                    return Unit.f175455a;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object objCollect = mutableStateFlow.collect(new C148242(flowCollector), continuation);
                return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
            }
        }), null, this), 2, null);
    }

    /* JADX INFO: renamed from: N0 */
    private final Job m103393N0(C15665SB sb) {
        return BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), null, null, new HomeViewModel$openRecommendation$1(this, sb, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O0 */
    public final void m103395O0(final Throwable e3) {
        if (!(e3 instanceof HttpException)) {
            if (e3 instanceof IOException) {
                m108183k(new Function0() { // from class: com.kursx.smartbook.home.vm.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return HomeViewModel.m103401R0(e3, this);
                    }
                });
            }
        } else if (((HttpException) e3).m165455a() == 403) {
            m108183k(new Function0() { // from class: com.kursx.smartbook.home.vm.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HomeViewModel.m103397P0();
                }
            });
        } else {
            m108183k(new Function0() { // from class: com.kursx.smartbook.home.vm.h
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HomeViewModel.m103399Q0(e3);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P0 */
    public static final HomeViewModelEffect m103397P0() {
        return new HomeViewModelEffect.Dialog("Forbidden");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q0 */
    public static final HomeViewModelEffect m103399Q0(Throwable th) {
        return new HomeViewModelEffect.Dialog("Server Error: " + ((HttpException) th).m165455a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R0 */
    public static final HomeViewModelEffect m103401R0(Throwable th, HomeViewModel homeViewModel) {
        return new HomeViewModelEffect.Dialog(IOExtensionsKt.m106298u((IOException) th, homeViewModel.stringResource, homeViewModel.networkManager, homeViewModel.remoteConfig));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S0 */
    public final Pair m103403S0() throws ParseException {
        boolean z2 = Build.VERSION.SDK_INT >= 33 && ContextCompat.checkSelfPermission(this.context, "android.permission.POST_NOTIFICATIONS") != 0;
        Preferences preferences = this.prefs;
        SBKey.PUSH_PERMISSION_HOME_DATE push_permission_home_date = SBKey.PUSH_PERMISSION_HOME_DATE.f112647c;
        String strM104958u = preferences.m104958u(push_permission_home_date);
        if (z2 && strM104958u == null) {
            strM104958u = ExtensionsKt.m108731c(new Date());
            this.prefs.m104931C(push_permission_home_date, strM104958u);
        }
        DateTime dateTime = DateTime.f117260a;
        if (dateTime.m108209j(this.prefs) || !z2 || strM104958u == null || strM104958u.length() == 0) {
            return null;
        }
        Date dateM108210k = dateTime.m108210k(strM104958u);
        Intrinsics.m151743i(dateM108210k, "parse(...)");
        return TuplesKt.m150704a(Integer.valueOf(ExtensionsKt.m108729a(dateM108210k, new Date())), new HomeAdapterItem.PushPermission(new HomeViewModel$pushPermissionItem$1(this)));
    }

    /* JADX INFO: renamed from: T0 */
    private final void m103405T0(int rate) {
        this.prefs.m104929A(SBKey.RATING_SCORE.f112650c, rate);
        this.analytics.mo101014a("RATING", TuplesKt.m150704a("grade", String.valueOf(rate)));
        m103409V0();
    }

    /* JADX INFO: renamed from: U0 */
    private final void m103407U0() {
        BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), Dispatchers.m158454b(), null, new HomeViewModel$refreshBookmarksData$1(this, null), 2, null);
    }

    /* JADX INFO: renamed from: V0 */
    private final void m103409V0() {
        this.refreshFlow.setValue(Long.valueOf(new Date().getTime()));
    }

    /* JADX INFO: renamed from: W0 */
    private final void m103411W0(String filename) {
        Preferences preferences = this.prefs;
        SBKey.CLOSED_BOOKS_RECOMMENDATIONS closed_books_recommendations = SBKey.CLOSED_BOOKS_RECOMMENDATIONS.f112586c;
        this.prefs.m104931C(closed_books_recommendations, CollectionsKt.m151091E0(CollectionsKt.m151107U0(Preferences.m104928r(preferences, closed_books_recommendations, null, 2, null), filename), StringUtils.COMMA, null, null, 0, null, null, 62, null));
        m103377F0();
    }

    /* JADX INFO: renamed from: X0 */
    private final void m103413X0() {
        this.prefs.m104937I(SBKey.PUSH_PERMISSION_HOME_DATE.f112647c);
        m108183k(new Function0() { // from class: com.kursx.smartbook.home.vm.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HomeViewModel.m103415Y0();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y0 */
    public static final HomeViewModelEffect m103415Y0() {
        return HomeViewModelEffect.ShowPushPermission.f110301a;
    }

    /* JADX INFO: renamed from: Z0 */
    private final void m103417Z0() {
        String strMo101051a = this.remoteConfig.mo101051a("actual_version");
        int iMo101052b = this.remoteConfig.mo101052b("actual_version_code");
        Pair pairM108569v = this.updatesManager.m108569v();
        boolean zBooleanValue = ((Boolean) pairM108569v.getFirst()).booleanValue();
        if (((Boolean) pairM108569v.getSecond()).booleanValue()) {
            this.prefs.m104931C(SBKey.NEW_VERSION_NAME.f112619c, strMo101051a);
        }
        if (zBooleanValue) {
            this.prefs.m104929A(SBKey.NEW_VERSION_CODE.f112618c, iMo101052b);
        }
        this.updateFlow.setValue(null);
    }

    /* JADX INFO: renamed from: m0 */
    private final void m103430m0(String packageName) {
        this.prefs.m104932D(SBKey.APP_DISSMISSED.f112571c.m104992b(packageName), true);
        m103373D0();
    }

    /* JADX INFO: renamed from: n0 */
    private final void m103432n0() {
        this.prefs.m104932D(SBKey.FIRST_DAY_TRIAL.f112597c, true);
        m103409V0();
    }

    /* JADX INFO: renamed from: o0 */
    private final void m103434o0() {
        this.prefs.m104963z(KeyValue.INSTANCE.m104924x(), true);
        m103409V0();
    }

    /* JADX INFO: renamed from: p0 */
    private final void m103436p0(String key) {
        this.updatesPrefs.m104165c(key);
        this.updatesFlow.setValue(this.updatesPrefs.m104164b());
    }

    /* JADX INFO: renamed from: q0 */
    private final void m103438q0(NotificationEntity notificationEntity) {
        BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), null, null, new HomeViewModel$closeNotification$1(this, notificationEntity, null), 3, null);
    }

    /* JADX INFO: renamed from: r0 */
    private final void m103440r0() {
        this.prefs.m104932D(SBKey.ONYX_CLOSED.f112638c, true);
        MutableStateFlow mutableStateFlow = this.bookmarkItemFlow;
        mutableStateFlow.setValue(mutableStateFlow.getValue());
    }

    /* JADX INFO: renamed from: s0 */
    private final void m103442s0() {
        this.prefs.m104931C(SBKey.PUSH_PERMISSION_HOME_DATE.f112647c, "");
        m108184l(HomeViewModelEvent.Refresh.f110335a);
    }

    /* JADX INFO: renamed from: t0 */
    private final void m103444t0(HomeAdapterItem.Raffle raffle) {
        BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), null, null, new HomeViewModel$closeRaffle$1(raffle, this, null), 3, null);
    }

    /* JADX INFO: renamed from: u0 */
    private final void m103446u0() {
        this.recommendationsExpanded = true;
        m103409V0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v0 */
    public final List m103448v0(DefaultBooks defaultBooks, List languages, Preferences prefs) {
        Object next;
        List listM103947h = defaultBooks.m103947h();
        ArrayList<C15665SB> arrayList = new ArrayList();
        for (Object obj : listM103947h) {
            if (languages.contains(((C15665SB) obj).m108860a().getFrom())) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            arrayList = new ArrayList();
            for (C15665SB c15665sb : defaultBooks.m103947h()) {
                if (CollectionsKt.m151045q("en", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "ru", "es", "fr", "ar", "it", "tr", "ja", "zh").contains(c15665sb.m108860a().getFrom())) {
                    Iterator it = arrayList.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.m151739e(((C15665SB) next).m108860a().getFrom(), c15665sb.m108860a().getFrom()));
                    if (next == null) {
                        arrayList.add(c15665sb);
                    }
                }
            }
        }
        for (C15665SB c15665sb2 : arrayList) {
            if (!Intrinsics.m151739e(prefs.m104959v(), "ru") && ArraysKt.m150978h0(defaultBooks.getOldGermanParallelBooks(), c15665sb2.getFilename())) {
                c15665sb2.m108877s(StringsKt.m157963J(c15665sb2.getFilename(), ".sb", ".epub", false, 4, null));
                c15665sb2.m108878t(c15665sb2.getFilename());
                c15665sb2.m108876r(null);
                c15665sb2.m108880v(false);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x0 */
    public static final HomeViewModelEffect m103451x0() {
        return HomeViewModelEffect.OpenImport.f110297a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y0 */
    public static final HomeViewModelEffect m103453y0() {
        return HomeViewModelEffect.UpdateApp.f110303a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z0 */
    public static final HomeViewModelEffect m103455z0(HomeViewModelEvent homeViewModelEvent) {
        return new HomeViewModelEffect.OpenApp(((HomeViewModelEvent.OnClickOpenApp) homeViewModelEvent).getCom.unity3d.ads.core.domain.HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME java.lang.String());
    }

    @Override // com.kursx.smartbook.shared.BaseViewModel
    /* JADX INFO: renamed from: w0, reason: merged with bridge method [inline-methods] */
    public void mo103456j(final HomeViewModelEvent event) {
        Intrinsics.m151744j(event, "event");
        if (event instanceof HomeViewModelEvent.OnClickImport) {
            m108183k(new Function0() { // from class: com.kursx.smartbook.home.vm.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HomeViewModel.m103451x0();
                }
            });
            return;
        }
        if (event instanceof HomeViewModelEvent.OnClickUpdateApp) {
            m108183k(new Function0() { // from class: com.kursx.smartbook.home.vm.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HomeViewModel.m103453y0();
                }
            });
            return;
        }
        if (event instanceof HomeViewModelEvent.OnClickOpenApp) {
            m108183k(new Function0() { // from class: com.kursx.smartbook.home.vm.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HomeViewModel.m103455z0(event);
                }
            });
            return;
        }
        if (event instanceof HomeViewModelEvent.OnClickAddButton) {
            m108183k(new Function0() { // from class: com.kursx.smartbook.home.vm.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HomeViewModel.m103367A0();
                }
            });
            return;
        }
        if (event instanceof HomeViewModelEvent.OnClickOpenStore) {
            m108183k(new Function0() { // from class: com.kursx.smartbook.home.vm.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HomeViewModel.m103369B0();
                }
            });
            return;
        }
        if (event instanceof HomeViewModelEvent.OnClickStartFirstDayTrial) {
            m108183k(new Function0() { // from class: com.kursx.smartbook.home.vm.f
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HomeViewModel.m103371C0();
                }
            });
            return;
        }
        if (event instanceof HomeViewModelEvent.OnClickOpenBook) {
            m103381H0(((HomeViewModelEvent.OnClickOpenBook) event).getBookmark());
            return;
        }
        if (event instanceof HomeViewModelEvent.OnClickOpenBookmark) {
            m103383I0(((HomeViewModelEvent.OnClickOpenBookmark) event).getBookmark());
            return;
        }
        if (event instanceof HomeViewModelEvent.RefreshBookmarksData) {
            m103407U0();
            return;
        }
        if (event instanceof HomeViewModelEvent.OpenLastBookmark) {
            m103391M0();
            return;
        }
        if (event instanceof HomeViewModelEvent.OnCloseImport) {
            m103434o0();
            return;
        }
        if (event instanceof HomeViewModelEvent.OnClickSkipUpdate) {
            m103417Z0();
            return;
        }
        if (event instanceof HomeViewModelEvent.OnClickRemoveRecommendation) {
            m103411W0(((HomeViewModelEvent.OnClickRemoveRecommendation) event).getFilename());
            return;
        }
        if (event instanceof HomeViewModelEvent.OnClickOpenRecommendation) {
            m103393N0(((HomeViewModelEvent.OnClickOpenRecommendation) event).getSb());
            return;
        }
        if (event instanceof HomeViewModelEvent.OnClickCloseApp) {
            m103430m0(((HomeViewModelEvent.OnClickCloseApp) event).getCom.unity3d.ads.core.domain.HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME java.lang.String());
            return;
        }
        if (event instanceof HomeViewModelEvent.OnClickCloseInnovation) {
            m103436p0(((HomeViewModelEvent.OnClickCloseInnovation) event).getCom.ironsource.v8.h.W java.lang.String());
            return;
        }
        if (event instanceof HomeViewModelEvent.OnClickCloseNotification) {
            m103438q0(((HomeViewModelEvent.OnClickCloseNotification) event).getNotification());
            return;
        }
        if (event instanceof HomeViewModelEvent.OnClickOpenInnovation) {
            HomeViewModelEvent.OnClickOpenInnovation onClickOpenInnovation = (HomeViewModelEvent.OnClickOpenInnovation) event;
            m103389L0(onClickOpenInnovation.getCom.ironsource.v8.h.W java.lang.String(), onClickOpenInnovation.getUrl());
            return;
        }
        if (event instanceof HomeViewModelEvent.ShowPushPermission) {
            m103413X0();
            return;
        }
        if (event instanceof HomeViewModelEvent.OnClickCloseOnyxBanner) {
            m103440r0();
            return;
        }
        if (event instanceof HomeViewModelEvent.ClosePushPermission) {
            m103442s0();
            return;
        }
        if (event instanceof HomeViewModelEvent.Refresh) {
            m103409V0();
            return;
        }
        if (event instanceof HomeViewModelEvent.OnClickRate) {
            m103405T0(((HomeViewModelEvent.OnClickRate) event).getStars());
            return;
        }
        if (event instanceof HomeViewModelEvent.OnClickCloseFirstDayTrial) {
            m103432n0();
            return;
        }
        if (event instanceof HomeViewModelEvent.OnClickOpenBooks) {
            m103385J0();
            return;
        }
        if (event instanceof HomeViewModelEvent.OnClickExpand) {
            m103446u0();
            return;
        }
        if (event instanceof HomeViewModelEvent.OnClickOpenBooksSite) {
            m103387K0();
            return;
        }
        if (event instanceof HomeViewModelEvent.OnClickCloseRaffle) {
            m103444t0(((HomeViewModelEvent.OnClickCloseRaffle) event).getRaffle());
            return;
        }
        if (event instanceof HomeViewModelEvent.OnClickOpenNew) {
            Router.DefaultImpls.m108935d(this.router, Router.BottomSheet.News.f118301a, null, 2, null);
            return;
        }
        if (event instanceof HomeViewModelEvent.OnClickOpenOnboarding) {
            Router.DefaultImpls.m108936e(this.router, Router.DestinationFragment.Onboarding, null, 2, null);
            return;
        }
        if (event instanceof HomeViewModelEvent.OnClickOpenUrl) {
            Router.DefaultImpls.m108933b(this.router, ((HomeViewModelEvent.OnClickOpenUrl) event).getLink(), null, 2, null);
        } else if (event instanceof HomeViewModelEvent.OnClickNotShowRaffles) {
            BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), null, null, new HomeViewModel$handleEvent$7(this, null), 3, null);
        } else {
            if (!(event instanceof HomeViewModelEvent.OnClickParticipateRaffle)) {
                throw new NoWhenBranchMatchedException();
            }
            BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), null, null, new HomeViewModel$handleEvent$8(this, event, null), 3, null);
        }
    }
}
