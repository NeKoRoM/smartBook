package com.kursx.smartbook.reader.controllers;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.p504lifecycle.ViewModelKt;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.Scopes;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.json.C13588if;
import com.json.C13832nb;
import com.json.C14170v8;
import com.json.C14330zk;
import com.kursx.smartbook.cards.WordCardManagerButtonControllerImpl;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.entities.PagesMode;
import com.kursx.smartbook.p211db.book.ChapterModel;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.PronunciationPreferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.reader.R;
import com.kursx.smartbook.reader.ReaderActivity;
import com.kursx.smartbook.reader.SameLanguagesDialog;
import com.kursx.smartbook.reader.adapter.ReaderAdapter;
import com.kursx.smartbook.reader.holder.ParagraphConfigurator;
import com.kursx.smartbook.reader.holder.ParagraphHolder;
import com.kursx.smartbook.reader.holder.ParagraphsCommonData;
import com.kursx.smartbook.reader.layout.manager.PagesLayoutManager;
import com.kursx.smartbook.reader.layout.manager.ScrollLayoutManager;
import com.kursx.smartbook.reader.pager.ReaderPages;
import com.kursx.smartbook.reader.provider.reader_model.ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.p218vm.ReaderVMEvent;
import com.kursx.smartbook.reader.provider.reader_model.p218vm.ReaderViewModel;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.TranslateInspector;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.IFonts;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.TTS;
import com.kursx.smartbook.shared.Util;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import com.kursx.smartbook.shared.extensions.ColorInt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.shared.view.LastTranslationLanguagesView;
import com.kursx.smartbook.translation.BottomTranslationLayout;
import com.kursx.smartbook.translation.TopTranslationLayout;
import com.kursx.smartbook.translation.TranslationManager;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.assisted.AssistedFactory;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000ö\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\ba\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0098\u0002Bß\u0001\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200\u0012\u0006\u00103\u001a\u000202\u0012\u0006\u00105\u001a\u000204¢\u0006\u0004\b6\u00107J\u001f\u0010;\u001a\u00020:2\u0006\u00109\u001a\u0002082\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020:H\u0002¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u00020:H\u0002¢\u0006\u0004\b?\u0010>J\u0017\u0010B\u001a\u00020:2\u0006\u0010A\u001a\u00020@H\u0002¢\u0006\u0004\bB\u0010CJ\u0015\u0010F\u001a\u00020:2\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bF\u0010GJ\r\u0010H\u001a\u00020:¢\u0006\u0004\bH\u0010>J!\u0010M\u001a\u00020:2\n\u0010J\u001a\u0006\u0012\u0002\b\u00030I2\u0006\u0010L\u001a\u00020K¢\u0006\u0004\bM\u0010NJ\r\u0010P\u001a\u00020O¢\u0006\u0004\bP\u0010QJ\u0017\u0010T\u001a\u0004\u0018\u00010S2\u0006\u0010R\u001a\u00020@¢\u0006\u0004\bT\u0010UJ\u0015\u0010W\u001a\u00020:2\u0006\u0010\u0003\u001a\u00020V¢\u0006\u0004\bW\u0010XJ\u0015\u0010Z\u001a\u00020:2\u0006\u0010\u0003\u001a\u00020Y¢\u0006\u0004\bZ\u0010[J\u0015\u0010]\u001a\u00020:2\u0006\u0010\\\u001a\u00020D¢\u0006\u0004\b]\u0010GJ%\u0010d\u001a\u00020:2\u0006\u0010_\u001a\u00020^2\u0006\u0010a\u001a\u00020`2\u0006\u0010c\u001a\u00020b¢\u0006\u0004\bd\u0010eJ\u0015\u0010f\u001a\u00020:2\u0006\u0010A\u001a\u00020@¢\u0006\u0004\bf\u0010CJ\r\u0010g\u001a\u00020O¢\u0006\u0004\bg\u0010QJ\r\u0010h\u001a\u00020O¢\u0006\u0004\bh\u0010QJ\u0015\u0010j\u001a\u00020:2\u0006\u0010i\u001a\u00020O¢\u0006\u0004\bj\u0010kR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bn\u0010o\u001a\u0004\bp\u0010qR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bv\u0010w\u001a\u0004\bx\u0010yR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}R\u0019\u0010\r\u001a\u00020\f8\u0006¢\u0006\u000e\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001b\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\u0010\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001b\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\u0010\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001b\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\u0010\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001b\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\u0010\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001b\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\u0010\n\u0006\b\u0092\u0001\u0010\u0093\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001b\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\u0010\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001b\u0010\u001d\u001a\u00020\u001c8\u0006¢\u0006\u0010\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001b\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\u0010\n\u0006\b\u009e\u0001\u0010\u009f\u0001\u001a\u0006\b \u0001\u0010¡\u0001R\u001b\u0010!\u001a\u00020 8\u0006¢\u0006\u0010\n\u0006\b¢\u0001\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001R\u001b\u0010#\u001a\u00020\"8\u0006¢\u0006\u0010\n\u0006\b¦\u0001\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001R\u001b\u0010%\u001a\u00020$8\u0006¢\u0006\u0010\n\u0006\bª\u0001\u0010«\u0001\u001a\u0006\b¬\u0001\u0010\u00ad\u0001R\u001b\u0010'\u001a\u00020&8\u0006¢\u0006\u0010\n\u0006\b®\u0001\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001R\u001b\u0010)\u001a\u00020(8\u0006¢\u0006\u0010\n\u0006\b²\u0001\u0010³\u0001\u001a\u0006\b´\u0001\u0010µ\u0001R\u001b\u0010+\u001a\u00020*8\u0006¢\u0006\u0010\n\u0006\b¶\u0001\u0010·\u0001\u001a\u0006\b¸\u0001\u0010¹\u0001R\u001b\u0010-\u001a\u00020,8\u0006¢\u0006\u0010\n\u0006\bº\u0001\u0010»\u0001\u001a\u0006\b¼\u0001\u0010½\u0001R\u0017\u0010À\u0001\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R\u0017\u0010Ã\u0001\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÁ\u0001\u0010Â\u0001R\u0018\u0010Ç\u0001\u001a\u00030Ä\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÅ\u0001\u0010Æ\u0001R\u0018\u0010Ë\u0001\u001a\u00030È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÉ\u0001\u0010Ê\u0001R\u0018\u0010Ï\u0001\u001a\u00030Ì\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÍ\u0001\u0010Î\u0001R\u0018\u0010Ñ\u0001\u001a\u00030È\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÐ\u0001\u0010Ê\u0001R!\u0010×\u0001\u001a\u00030Ò\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÓ\u0001\u0010Ô\u0001\u001a\u0006\bÕ\u0001\u0010Ö\u0001R\u0018\u0010Ù\u0001\u001a\u00030Ì\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bØ\u0001\u0010Î\u0001R#\u0010Ü\u0001\u001a\u0005\u0018\u00010È\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÚ\u0001\u0010Ô\u0001\u001a\u0006\bÂ\u0001\u0010Û\u0001R#\u0010á\u0001\u001a\u0005\u0018\u00010Ý\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÞ\u0001\u0010Ô\u0001\u001a\u0006\bß\u0001\u0010à\u0001R#\u0010æ\u0001\u001a\u0005\u0018\u00010â\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bã\u0001\u0010Ô\u0001\u001a\u0006\bä\u0001\u0010å\u0001R#\u0010é\u0001\u001a\u0005\u0018\u00010â\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bç\u0001\u0010Ô\u0001\u001a\u0006\bè\u0001\u0010å\u0001R#\u0010ì\u0001\u001a\u0005\u0018\u00010â\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bê\u0001\u0010Ô\u0001\u001a\u0006\bë\u0001\u0010å\u0001R\u0018\u0010ï\u0001\u001a\u00030í\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¿\u0001\u0010î\u0001R\"\u0010ñ\u0001\u001a\u0005\u0018\u00010â\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bF\u0010Ô\u0001\u001a\u0006\bð\u0001\u0010å\u0001R!\u0010ö\u0001\u001a\u00030ò\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bó\u0001\u0010Ô\u0001\u001a\u0006\bô\u0001\u0010õ\u0001R\u0018\u0010ú\u0001\u001a\u00030÷\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bø\u0001\u0010ù\u0001R\u001d\u0010\u0080\u0002\u001a\u00030û\u00018\u0006¢\u0006\u0010\n\u0006\bü\u0001\u0010ý\u0001\u001a\u0006\bþ\u0001\u0010ÿ\u0001R\u001c\u0010\u0085\u0002\u001a\u00030\u0081\u00028\u0006¢\u0006\u000f\n\u0005\b=\u0010\u0082\u0002\u001a\u0006\b\u0083\u0002\u0010\u0084\u0002R\u001a\u0010\u0087\u0002\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bM\u0010\u0086\u0002R&\u0010\u008b\u0002\u001a\u0011\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u00020:\u0018\u00010\u0088\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0089\u0002\u0010\u008a\u0002R'\u0010\u008f\u0002\u001a\u00020O8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\b\u008c\u0002\u0010Â\u0001\u001a\u0005\b\u008d\u0002\u0010Q\"\u0005\b\u008e\u0002\u0010kR\u001c\u0010\u0094\u0002\u001a\u00030\u0090\u00028\u0006¢\u0006\u000f\n\u0005\bZ\u0010\u0091\u0002\u001a\u0006\b\u0092\u0002\u0010\u0093\u0002R\u0017\u0010\u0097\u0002\u001a\u00030\u0095\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bW\u0010\u0096\u0002¨\u0006\u0099\u0002"}, m150671d2 = {"Lcom/kursx/smartbook/reader/controllers/ReaderViewController;", "", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel;", "viewModel", "Lcom/kursx/smartbook/db/book/ChapterModel;", "chapterModel", "Lcom/kursx/smartbook/shared/Profile;", Scopes.PROFILE, "Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;", "paragraphConfigurator", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/EncrDataImpl;", "encrData", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/shared/TTS;", "tts", "Lcom/kursx/smartbook/server/TranslateInspector;", "translateInspector", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/server/Server;", C14330zk.f104882a, "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "recommendationsRepository", "Lcom/kursx/smartbook/translation/TranslationManager;", "translationManager", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "Lcom/kursx/smartbook/shared/ABTesting;", "abTesting", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/shared/IFonts;", "fonts", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "bookmarksDao", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "Lcom/kursx/smartbook/db/dao/WordsDao;", "wordsDao", "Lcom/kursx/smartbook/reader/SameLanguagesDialog;", "sameLanguagesDialog", "Lcom/kursx/smartbook/cards/WordCardManagerButtonControllerImpl;", "wordCardManagerButtonController", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel;Lcom/kursx/smartbook/db/book/ChapterModel;Lcom/kursx/smartbook/shared/Profile;Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/EncrDataImpl;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/shared/TTS;Lcom/kursx/smartbook/server/TranslateInspector;Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/server/Server;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/shared/preferences/Colors;Lcom/kursx/smartbook/db/repository/RecommendationsRepository;Lcom/kursx/smartbook/translation/TranslationManager;Lcom/kursx/smartbook/shared/StringResource;Lcom/kursx/smartbook/shared/ABTesting;Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/shared/IFonts;Lcom/kursx/smartbook/db/dao/BookmarksDao;Lcom/kursx/smartbook/shared/LanguageStorage;Lcom/kursx/smartbook/db/dao/WordsDao;Lcom/kursx/smartbook/reader/SameLanguagesDialog;Lcom/kursx/smartbook/cards/WordCardManagerButtonControllerImpl;)V", "Lcom/kursx/smartbook/entities/PagesMode;", "pagesMode", "", "j0", "(Lcom/kursx/smartbook/entities/PagesMode;Landroidx/appcompat/app/AppCompatActivity;)V", "N", "()V", "p0", "", C14170v8.h.f104147L, "K0", "(I)V", "", "language", "J", "(Ljava/lang/String;)V", "I0", "Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;", "readerUIState", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "O", "(Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;Lkotlinx/coroutines/CoroutineScope;)V", "", "E0", "()Z", "absolutePosition", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "(I)Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Lcom/kursx/smartbook/reader/ReaderActivity;", "S", "(Lcom/kursx/smartbook/reader/ReaderActivity;)V", "Landroid/app/Activity;", "R", "(Landroid/app/Activity;)V", "word", "y0", "Landroid/view/Menu;", "menu", "Landroid/view/MenuInflater;", "menuInflater", "Landroid/content/Context;", "context", "r0", "(Landroid/view/Menu;Landroid/view/MenuInflater;Landroid/content/Context;)V", "D0", "B0", "z0", C13588if.f100689k, "H0", "(Z)V", "a", "Landroidx/appcompat/app/AppCompatActivity;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel;", "h0", "()Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel;", "c", "Lcom/kursx/smartbook/db/book/ChapterModel;", "V", "()Lcom/kursx/smartbook/db/book/ChapterModel;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/shared/Profile;", "getProfile", "()Lcom/kursx/smartbook/shared/Profile;", "e", "Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;", "getParagraphConfigurator", "()Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;", "f", "Lcom/kursx/smartbook/prefs/Preferences;", "c0", "()Lcom/kursx/smartbook/prefs/Preferences;", "g", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "getPurchasesChecker", "()Lcom/kursx/smartbook/shared/PurchasesChecker;", "h", "Lcom/kursx/smartbook/shared/TTS;", "getTts", "()Lcom/kursx/smartbook/shared/TTS;", "i", "Lcom/kursx/smartbook/server/TranslateInspector;", "getTranslateInspector", "()Lcom/kursx/smartbook/server/TranslateInspector;", "j", "Lcom/kursx/smartbook/common/files/FilesManager;", "getFilesManager", "()Lcom/kursx/smartbook/common/files/FilesManager;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/server/Server;", "getServer", "()Lcom/kursx/smartbook/server/Server;", "l", "Lcom/kursx/smartbook/shared/NetworkManager;", "getNetworkManager", "()Lcom/kursx/smartbook/shared/NetworkManager;", "m", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "getRemoteConfig", "()Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", C13832nb.f102296q, "Lcom/kursx/smartbook/shared/preferences/Colors;", "getColors", "()Lcom/kursx/smartbook/shared/preferences/Colors;", "o", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "getRecommendationsRepository", "()Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/translation/TranslationManager;", "getTranslationManager", "()Lcom/kursx/smartbook/translation/TranslationManager;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/shared/StringResource;", "getStringResource", "()Lcom/kursx/smartbook/shared/StringResource;", "r", "Lcom/kursx/smartbook/shared/ABTesting;", "getAbTesting", "()Lcom/kursx/smartbook/shared/ABTesting;", "s", "Lcom/kursx/smartbook/shared/routing/Router;", "getRouter", "()Lcom/kursx/smartbook/shared/routing/Router;", "t", "Lcom/kursx/smartbook/shared/IFonts;", "getFonts", "()Lcom/kursx/smartbook/shared/IFonts;", "u", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "getBookmarksDao", "()Lcom/kursx/smartbook/db/dao/BookmarksDao;", "v", "I", "screenWidth", "w", "Z", "isAutoBookmarkEnabled", "Lcom/kursx/smartbook/shared/view/LastTranslationLanguagesView;", "x", "Lcom/kursx/smartbook/shared/view/LastTranslationLanguagesView;", "previousLanguagesLayout", "Landroid/widget/TextView;", "y", "Landroid/widget/TextView;", "title", "Landroid/view/View;", "z", "Landroid/view/View;", "progressLine", "A", "subTitle", "Lcom/kursx/smartbook/reader/pager/ReaderPages;", "B", "Lkotlin/Lazy;", "e0", "()Lcom/kursx/smartbook/reader/pager/ReaderPages;", "readerPages", "C", "rootView", "D", "()Landroid/widget/TextView;", "page", "Landroid/widget/EditText;", "E", "a0", "()Landroid/widget/EditText;", "pageEdit", "Landroid/widget/ImageView;", "F", "Y", "()Landroid/widget/ImageView;", "next", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "d0", "prev", "H", "W", "closePageMode", "Landroidx/appcompat/widget/Toolbar;", "Landroidx/appcompat/widget/Toolbar;", "toolbar", "X", "hideTranslationLayout", "Lcom/airbnb/lottie/LottieAnimationView;", "K", "U", "()Lcom/airbnb/lottie/LottieAnimationView;", "bottomSheetSwipe", "Lcom/kursx/smartbook/prefs/PronunciationPreferences;", "L", "Lcom/kursx/smartbook/prefs/PronunciationPreferences;", "pronunciationPreferences", "Landroidx/recyclerview/widget/RecyclerView;", "M", "Landroidx/recyclerview/widget/RecyclerView;", "b0", "()Landroidx/recyclerview/widget/RecyclerView;", "pager", "Lcom/kursx/smartbook/reader/controllers/SpeakingControllerImpl;", "Lcom/kursx/smartbook/reader/controllers/SpeakingControllerImpl;", "f0", "()Lcom/kursx/smartbook/reader/controllers/SpeakingControllerImpl;", "speakingController", "Ljava/lang/Boolean;", "bottomSheetAnimationShown", "Lkotlin/Function1;", "P", "Lkotlin/jvm/functions/Function1;", "showBottomSheetAnimation", "Q", "getTutorsShown", "F0", "tutorsShown", "Lcom/kursx/smartbook/translation/BottomTranslationLayout;", "Lcom/kursx/smartbook/translation/BottomTranslationLayout;", "g0", "()Lcom/kursx/smartbook/translation/BottomTranslationLayout;", "translationLayout", "Lcom/kursx/smartbook/reader/controllers/TranslateButtonController;", "Lcom/kursx/smartbook/reader/controllers/TranslateButtonController;", "translateButtonController", "Factory", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ReaderViewController {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final TextView subTitle;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final Lazy readerPages;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final View rootView;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final Lazy page;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final Lazy pageEdit;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final Lazy next;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final Lazy prev;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final Lazy closePageMode;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final Toolbar toolbar;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final Lazy hideTranslationLayout;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private final Lazy bottomSheetSwipe;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final PronunciationPreferences pronunciationPreferences;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final RecyclerView pager;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private final SpeakingControllerImpl speakingController;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private Boolean bottomSheetAnimationShown;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private final Function1 showBottomSheetAnimation;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private boolean tutorsShown;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private final BottomTranslationLayout translationLayout;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    private final TranslateButtonController translateButtonController;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final AppCompatActivity activity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final ReaderViewModel viewModel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ChapterModel chapterModel;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Profile profile;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final ParagraphConfigurator paragraphConfigurator;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final TTS tts;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final TranslateInspector translateInspector;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final FilesManager filesManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Server server;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final Colors colors;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final RecommendationsRepository recommendationsRepository;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final TranslationManager translationManager;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final StringResource stringResource;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final ABTesting abTesting;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final Router router;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final IFonts fonts;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final BookmarksDao bookmarksDao;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final int screenWidth;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final boolean isAutoBookmarkEnabled;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final LastTranslationLanguagesView previousLanguagesLayout;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final TextView title;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final View progressLine;

    /* JADX INFO: loaded from: classes3.dex */
    @AssistedFactory
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m150671d2 = {"Lcom/kursx/smartbook/reader/controllers/ReaderViewController$Factory;", "", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel;", "viewModel", "Lcom/kursx/smartbook/db/book/ChapterModel;", "chapterModel", "Lcom/kursx/smartbook/reader/controllers/ReaderViewController;", "a", "(Landroidx/appcompat/app/AppCompatActivity;Lcom/kursx/smartbook/reader/provider/reader_model/vm/ReaderViewModel;Lcom/kursx/smartbook/db/book/ChapterModel;)Lcom/kursx/smartbook/reader/controllers/ReaderViewController;", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public interface Factory {
        /* JADX INFO: renamed from: a */
        ReaderViewController mo99547a(AppCompatActivity activity, ReaderViewModel viewModel, ChapterModel chapterModel);
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f113116a;

        static {
            int[] iArr = new int[PagesMode.values().length];
            try {
                iArr[PagesMode.Top.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PagesMode.Bottom.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PagesMode.Hide.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f113116a = iArr;
        }
    }

    public ReaderViewController(AppCompatActivity activity, ReaderViewModel viewModel, ChapterModel chapterModel, Profile profile, ParagraphConfigurator paragraphConfigurator, Preferences prefs, EncrDataImpl encrData, PurchasesChecker purchasesChecker, TTS tts, TranslateInspector translateInspector, FilesManager filesManager, Server server, NetworkManager networkManager, FirebaseRemoteConfig remoteConfig, Colors colors, RecommendationsRepository recommendationsRepository, TranslationManager translationManager, StringResource stringResource, ABTesting abTesting, Router router, IFonts fonts, BookmarksDao bookmarksDao, LanguageStorage languageStorage, WordsDao wordsDao, SameLanguagesDialog sameLanguagesDialog, WordCardManagerButtonControllerImpl wordCardManagerButtonController) {
        TextView textView;
        View view;
        TextView textView2;
        BottomTranslationLayout bottomTranslationLayout;
        String str;
        final ReaderViewController readerViewController;
        RecyclerView.LayoutManager scrollLayoutManager;
        Preferences preferences;
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(viewModel, "viewModel");
        Intrinsics.m151744j(chapterModel, "chapterModel");
        Intrinsics.m151744j(profile, "profile");
        Intrinsics.m151744j(paragraphConfigurator, "paragraphConfigurator");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(encrData, "encrData");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(tts, "tts");
        Intrinsics.m151744j(translateInspector, "translateInspector");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(server, "server");
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(recommendationsRepository, "recommendationsRepository");
        Intrinsics.m151744j(translationManager, "translationManager");
        Intrinsics.m151744j(stringResource, "stringResource");
        Intrinsics.m151744j(abTesting, "abTesting");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(fonts, "fonts");
        Intrinsics.m151744j(bookmarksDao, "bookmarksDao");
        Intrinsics.m151744j(languageStorage, "languageStorage");
        Intrinsics.m151744j(wordsDao, "wordsDao");
        Intrinsics.m151744j(sameLanguagesDialog, "sameLanguagesDialog");
        Intrinsics.m151744j(wordCardManagerButtonController, "wordCardManagerButtonController");
        this.activity = activity;
        this.viewModel = viewModel;
        this.chapterModel = chapterModel;
        this.profile = profile;
        this.paragraphConfigurator = paragraphConfigurator;
        this.prefs = prefs;
        this.purchasesChecker = purchasesChecker;
        this.tts = tts;
        this.translateInspector = translateInspector;
        this.filesManager = filesManager;
        this.server = server;
        this.networkManager = networkManager;
        this.remoteConfig = remoteConfig;
        this.colors = colors;
        this.recommendationsRepository = recommendationsRepository;
        this.translationManager = translationManager;
        this.stringResource = stringResource;
        this.abTesting = abTesting;
        this.router = router;
        this.fonts = fonts;
        this.bookmarksDao = bookmarksDao;
        this.screenWidth = ActivityExtensionsKt.m108702i(activity).width();
        this.isAutoBookmarkEnabled = prefs.m104949j(abTesting.getAutoBookmark());
        View viewFindViewById = activity.findViewById(R.id.f112805O);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        this.previousLanguagesLayout = (LastTranslationLanguagesView) viewFindViewById;
        View viewFindViewById2 = activity.findViewById(R.id.f112836j0);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById2;
        this.title = textView3;
        View viewFindViewById3 = activity.findViewById(R.id.f112806P);
        Intrinsics.m151743i(viewFindViewById3, "findViewById(...)");
        this.progressLine = viewFindViewById3;
        View viewFindViewById4 = activity.findViewById(R.id.f112832h0);
        Intrinsics.m151743i(viewFindViewById4, "findViewById(...)");
        TextView textView4 = (TextView) viewFindViewById4;
        this.subTitle = textView4;
        this.readerPages = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.reader.controllers.w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReaderViewController.m105321x0(this.f113312b);
            }
        });
        this.rootView = ActivityExtensionsKt.m108698e(activity, R.id.f112820b0);
        this.page = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.reader.controllers.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReaderViewController.m105317v0(this.f113281b);
            }
        });
        this.pageEdit = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.reader.controllers.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReaderViewController.m105315u0(this.f113284b);
            }
        });
        this.next = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.reader.controllers.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReaderViewController.m105308q0(this.f113286b);
            }
        });
        this.prev = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.reader.controllers.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReaderViewController.m105319w0(this.f113290b);
            }
        });
        this.closePageMode = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.reader.controllers.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReaderViewController.m105269M(this.f113291b);
            }
        });
        View viewFindViewById5 = activity.findViewById(R.id.f112822c0);
        Intrinsics.m151743i(viewFindViewById5, "findViewById(...)");
        Toolbar toolbar = (Toolbar) viewFindViewById5;
        this.toolbar = toolbar;
        this.hideTranslationLayout = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.reader.controllers.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReaderViewController.m105292i0(this.f113292b);
            }
        });
        this.bottomSheetSwipe = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.reader.controllers.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReaderViewController.m105267L(this.f113293b);
            }
        });
        this.pronunciationPreferences = new PronunciationPreferences(prefs, chapterModel.getBookEntity().getFilename());
        View viewFindViewById6 = activity.findViewById(R.id.f112816Z);
        Intrinsics.m151743i(viewFindViewById6, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById6;
        this.pager = recyclerView;
        this.speakingController = new SpeakingControllerImpl(prefs, chapterModel.getSourceLanguage(), tts, recyclerView, router, translationManager, purchasesChecker);
        this.bottomSheetAnimationShown = Boolean.FALSE;
        Function1 function1 = prefs.m104950k(SBKey.BOTTOM_PANEL_EXPANDED.f112583c, false) ? null : new Function1() { // from class: com.kursx.smartbook.reader.controllers.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReaderViewController.m105261G0(this.f113294b, ((Boolean) obj).booleanValue());
            }
        };
        this.showBottomSheetAnimation = function1;
        KeyValue.Companion companion = KeyValue.INSTANCE;
        if (prefs.m104949j(companion.m104920t())) {
            View viewFindViewById7 = activity.findViewById(R.id.f112826e0);
            Intrinsics.m151743i(viewFindViewById7, "findViewById(...)");
            ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) viewFindViewById7;
            View viewFindViewById8 = activity.findViewById(R.id.f112807Q);
            Intrinsics.m151743i(viewFindViewById8, "findViewById(...)");
            textView2 = textView4;
            view = viewFindViewById3;
            textView = textView3;
            bottomTranslationLayout = new TopTranslationLayout(profile, prefs, purchasesChecker, server, networkManager, extendedFloatingActionButton, (ViewGroup) viewFindViewById8, ActivityExtensionsKt.m108698e(activity, R.id.f112824d0), activity, chapterModel, filesManager, tts, translateInspector, R.id.f112816Z, wordsDao, remoteConfig, recommendationsRepository, translationManager, colors, abTesting, languageStorage, fonts, router, wordCardManagerButtonController, new ReaderViewController$translationLayout$1(this), new Function0() { // from class: com.kursx.smartbook.reader.controllers.j
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ReaderViewController.m105273O0(this.f113295b);
                }
            }, new Function0() { // from class: com.kursx.smartbook.reader.controllers.x
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ReaderViewController.m105268L0(this.f113313b);
                }
            }, function1);
            readerViewController = this;
            str = "findViewById(...)";
        } else {
            textView = textView3;
            view = viewFindViewById3;
            textView2 = textView4;
            View viewFindViewById9 = activity.findViewById(R.id.f112826e0);
            Intrinsics.m151743i(viewFindViewById9, "findViewById(...)");
            ExtendedFloatingActionButton extendedFloatingActionButton2 = (ExtendedFloatingActionButton) viewFindViewById9;
            View viewFindViewById10 = activity.findViewById(R.id.f112807Q);
            Intrinsics.m151743i(viewFindViewById10, "findViewById(...)");
            str = "findViewById(...)";
            readerViewController = this;
            bottomTranslationLayout = new BottomTranslationLayout(profile, prefs, purchasesChecker, server, networkManager, extendedFloatingActionButton2, (ViewGroup) viewFindViewById10, activity, chapterModel, tts, translateInspector, filesManager, R.id.f112816Z, wordsDao, remoteConfig, recommendationsRepository, translationManager, colors, abTesting, languageStorage, fonts, router, wordCardManagerButtonController, new ReaderViewController$translationLayout$4(this), new Function0() { // from class: com.kursx.smartbook.reader.controllers.y
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ReaderViewController.m105270M0(this.f113314b);
                }
            }, new Function0() { // from class: com.kursx.smartbook.reader.controllers.z
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ReaderViewController.m105272N0(this.f113315b);
                }
            }, function1);
        }
        readerViewController.translationLayout = bottomTranslationLayout;
        View viewFindViewById11 = activity.findViewById(R.id.f112826e0);
        Intrinsics.m151743i(viewFindViewById11, str);
        readerViewController.translateButtonController = new TranslateButtonController((ExtendedFloatingActionButton) viewFindViewById11, recyclerView, bottomTranslationLayout, colors, prefs, encrData);
        textView.setTextColor(colors.m108900d(activity));
        textView2.setTextColor(colors.m108905j(activity));
        view.setBackgroundColor(colors.m108901e(activity));
        activity.setSupportActionBar(toolbar);
        ActionBar supportActionBar = activity.getSupportActionBar();
        Intrinsics.m151741g(supportActionBar);
        supportActionBar.mo519r(true);
        if (chapterModel.m101404f()) {
            sameLanguagesDialog.m105201d(chapterModel.getBookEntity());
        } else {
            m105329I0();
        }
        PagesMode pagesModeM108122e = abTesting.m108122e();
        if (pagesModeM108122e != null) {
            readerViewController.m105294j0(pagesModeM108122e, activity);
        }
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(activity), EmptyCoroutineContext.f175698b, null, new ReaderViewController$special$$inlined$launchAndCollect$default$1(bottomTranslationLayout.getVisible(), null, readerViewController), 2, null);
        if (abTesting.m108122e() != null) {
            scrollLayoutManager = new PagesLayoutManager();
        } else {
            Context context = recyclerView.getContext();
            Intrinsics.m151743i(context, "getContext(...)");
            scrollLayoutManager = new ScrollLayoutManager(context);
        }
        recyclerView.setLayoutManager(scrollLayoutManager);
        if (scrollLayoutManager instanceof PagesLayoutManager) {
            recyclerView.setDescendantFocusability(131072);
            recyclerView.setScrollingTouchSlop(1);
            if (recyclerView.getOnFlingListener() == null) {
                new PagerSnapHelper().attachToRecyclerView(recyclerView);
            }
            PagesLayoutManager pagesLayoutManager = (PagesLayoutManager) scrollLayoutManager;
            pagesLayoutManager.m105615g0(new Function1() { // from class: com.kursx.smartbook.reader.controllers.a0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReaderViewController.m105255C(this.f113280b, ((Integer) obj).intValue());
                }
            });
            preferences = prefs;
            final ParagraphsCommonData paragraphsCommonData = new ParagraphsCommonData(preferences, chapterModel, abTesting, viewModel.m105770C0().m105679x());
            pagesLayoutManager.m105616h0(new Function2() { // from class: com.kursx.smartbook.reader.controllers.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ReaderViewController.m105257D(paragraphsCommonData, readerViewController, (PagesLayoutManager.Column) obj, (PagesLayoutManager.Column) obj2);
                }
            });
            if (preferences.m104949j(companion.m104916p()) && !preferences.m104949j(companion.m104920t())) {
                ViewExtensionsKt.m108768A(recyclerView, null, null, null, Integer.valueOf((int) (((double) ActivityExtensionsKt.m108702i(activity).height()) * 0.2d)), 7, null);
            }
        } else {
            preferences = prefs;
        }
        Iterator it = CollectionsKt.m151103Q0(CollectionsKt.m151103Q0(Preferences.m104928r(preferences, SBKey.TRANSLATION_LANGUAGE_SELECTION_HISTORY.f112731c, null, 2, null), prefs.m104959v()), viewModel.m105770C0().getChapterModel().getSourceLanguage()).iterator();
        while (it.hasNext()) {
            readerViewController.m105330J((String) it.next());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0 */
    public static final void m105253A0(ReaderViewController readerViewController) {
        RecyclerView.LayoutManager layoutManager = readerViewController.pager.getLayoutManager();
        if (layoutManager instanceof ScrollLayoutManager) {
            readerViewController.m105325D0(((ScrollLayoutManager) layoutManager).findLastCompletelyVisibleItemPosition() + 1);
            return;
        }
        if (layoutManager instanceof PagesLayoutManager) {
            PagesLayoutManager pagesLayoutManager = (PagesLayoutManager) layoutManager;
            if (pagesLayoutManager.m105612Z()) {
                readerViewController.viewModel.m108184l(ReaderVMEvent.PrevChapter.f113863a);
                return;
            }
            pagesLayoutManager.m105617i0(true);
            RecyclerView recyclerView = readerViewController.pager;
            recyclerView.smoothScrollBy(-recyclerView.getWidth(), 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static final Unit m105255C(ReaderViewController readerViewController, int i3) {
        readerViewController.viewModel.m108184l(ReaderVMEvent.HideTranslationLayout.f113857a);
        readerViewController.m105338e0().m105634c(i3);
        if (readerViewController.isAutoBookmarkEnabled || readerViewController.chapterModel.m101404f()) {
            ReaderViewModel readerViewModel = readerViewController.viewModel;
            readerViewModel.m108184l(new ReaderVMEvent.MoveBookmark(i3, i3 == readerViewModel.m105770C0().m105670o() - 1, true));
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C0 */
    public static final void m105256C0(ReaderViewController readerViewController) {
        RecyclerView.LayoutManager layoutManager = readerViewController.pager.getLayoutManager();
        if (layoutManager instanceof ScrollLayoutManager) {
            readerViewController.m105325D0(((ScrollLayoutManager) layoutManager).findFirstCompletelyVisibleItemPosition() - 1);
            return;
        }
        if (layoutManager instanceof PagesLayoutManager) {
            PagesLayoutManager pagesLayoutManager = (PagesLayoutManager) layoutManager;
            if (pagesLayoutManager.m105613a0()) {
                readerViewController.viewModel.m108184l(ReaderVMEvent.NextChapter.f113861a);
                return;
            }
            Integer numM105608U = pagesLayoutManager.m105608U();
            if (numM105608U != null) {
                readerViewController.m105325D0(numM105608U.intValue() + 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:10:0x0037 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:11:0x0039  */
    /* JADX INFO: renamed from: D */
    public static final Unit m105257D(ParagraphsCommonData paragraphsCommonData, ReaderViewController readerViewController, PagesLayoutManager.Column column, PagesLayoutManager.Column column2) {
        IntRange intRange;
        if (!paragraphsCommonData.getIsAutoTranslationEnabled()) {
            int i3 = readerViewController.viewModel.m105770C0().getChapterModel().getBookmark().getCom.ironsource.v8.h.L java.lang.String();
            if (column != null) {
                IntRange intRange2 = new IntRange(column.getFirstPositionIndex(), column.m105624g());
                int first = intRange2.getFirst();
                if (i3 <= intRange2.getLast() && first <= i3) {
                    readerViewController.m105344z0();
                } else if (column2 != null) {
                    intRange = new IntRange(column2.getFirstPositionIndex(), column2.m105624g());
                    int first2 = intRange.getFirst();
                    if (i3 <= intRange.getLast() && first2 <= i3) {
                        readerViewController.m105324B0();
                    }
                }
            } else if (column2 != null) {
                intRange = new IntRange(column2.getFirstPositionIndex(), column2.m105624g());
                int first3 = intRange.getFirst();
                if (i3 <= intRange.getLast()) {
                    readerViewController.m105324B0();
                }
            }
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G0 */
    public static final Unit m105261G0(ReaderViewController readerViewController, boolean z2) {
        if (readerViewController.tutorsShown && readerViewController.bottomSheetAnimationShown != null) {
            readerViewController.viewModel.m108184l(new ReaderVMEvent.ShowBottomSheetSwipeAnimation(z2));
            if (z2) {
                readerViewController.bottomSheetAnimationShown = Boolean.TRUE;
            } else {
                Boolean bool = readerViewController.bottomSheetAnimationShown;
                Intrinsics.m151741g(bool);
                if (bool.booleanValue()) {
                    readerViewController.viewModel.m108184l(new ReaderVMEvent.ShowBottomSheetSwipeAnimation(false));
                    readerViewController.bottomSheetAnimationShown = null;
                }
            }
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J0 */
    public static final void m105264J0(ReaderViewController readerViewController, View view, View view2) {
        readerViewController.prefs.m104932D(SBKey.READER_PROMPT.f112653c, false);
        ViewExtensionsKt.m108795p(view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final Unit m105265K(ReaderViewController readerViewController, String newLanguage) {
        Intrinsics.m151744j(newLanguage, "newLanguage");
        readerViewController.prefs.m104931C(SBKey.TO_LANGUAGE_NAME.f112726c, newLanguage);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K0 */
    public final void m105266K0(int position) {
        RecyclerView.LayoutManager layoutManager = this.pager.getLayoutManager();
        if (layoutManager != null) {
            layoutManager.smoothScrollToPosition(this.pager, new RecyclerView.State(), position);
        }
        m105338e0().m105637f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static final LottieAnimationView m105267L(ReaderViewController readerViewController) {
        return (LottieAnimationView) readerViewController.activity.findViewById(R.id.f112837k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L0 */
    public static final Unit m105268L0(ReaderViewController readerViewController) {
        readerViewController.speakingController.pause();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public static final ImageView m105269M(ReaderViewController readerViewController) {
        return (ImageView) readerViewController.activity.findViewById(R.id.f112813W);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M0 */
    public static final Unit m105270M0(ReaderViewController readerViewController) {
        readerViewController.viewModel.m108184l(ReaderVMEvent.ResetClickedSpan.f113864a);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: N */
    private final void m105271N() {
        ImageView imageViewM105278X;
        if (((Boolean) this.translationLayout.getVisible().getValue()).booleanValue() && (imageViewM105278X = m105278X()) != null) {
            ViewExtensionsKt.m108797r(imageViewM105278X);
        }
        EditText editTextM105282a0 = m105282a0();
        if (editTextM105282a0 != null) {
            ViewExtensionsKt.m108795p(editTextM105282a0);
        }
        ImageView imageViewM105279Y = m105279Y();
        if (imageViewM105279Y != null) {
            ViewExtensionsKt.m108797r(imageViewM105279Y);
        }
        ImageView imageViewM105286d0 = m105286d0();
        if (imageViewM105286d0 != null) {
            ViewExtensionsKt.m108797r(imageViewM105286d0);
        }
        ImageView imageViewM105277W = m105277W();
        if (imageViewM105277W != null) {
            ViewExtensionsKt.m108796q(imageViewM105277W);
        }
        EditText editTextM105282a1 = m105282a0();
        if (editTextM105282a1 != null) {
            Util.f118038a.m108592g(editTextM105282a1);
        }
        m105338e0().m105635d(false);
        m105338e0().m105637f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N0 */
    public static final Unit m105272N0(ReaderViewController readerViewController) {
        readerViewController.speakingController.pause();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O0 */
    public static final Unit m105273O0(ReaderViewController readerViewController) {
        readerViewController.viewModel.m108184l(ReaderVMEvent.ResetClickedSpan.f113864a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public static final void m105274P(RecyclerView.LayoutManager layoutManager, ReaderViewController readerViewController, ReaderAdapter readerAdapter) {
        int iFindLastVisibleItemPosition = (((ScrollLayoutManager) layoutManager).findLastVisibleItemPosition() * readerViewController.screenWidth) / (readerAdapter.m105236u() + 1);
        if (iFindLastVisibleItemPosition != readerViewController.progressLine.getLayoutParams().width) {
            readerViewController.progressLine.getLayoutParams().width = iFindLastVisibleItemPosition;
            ViewExtensionsKt.m108797r(readerViewController.progressLine);
            readerViewController.progressLine.requestLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public static final int m105275Q(SpeakingPosition it) {
        Intrinsics.m151744j(it, "it");
        return it.getAbsolutePosition();
    }

    /* JADX INFO: renamed from: U */
    private final LottieAnimationView m105276U() {
        Object value = this.bottomSheetSwipe.getValue();
        Intrinsics.m151743i(value, "getValue(...)");
        return (LottieAnimationView) value;
    }

    /* JADX INFO: renamed from: W */
    private final ImageView m105277W() {
        return (ImageView) this.closePageMode.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public final ImageView m105278X() {
        return (ImageView) this.hideTranslationLayout.getValue();
    }

    /* JADX INFO: renamed from: Y */
    private final ImageView m105279Y() {
        return (ImageView) this.next.getValue();
    }

    /* JADX INFO: renamed from: Z */
    private final TextView m105280Z() {
        return (TextView) this.page.getValue();
    }

    /* JADX INFO: renamed from: a0 */
    private final EditText m105282a0() {
        return (EditText) this.pageEdit.getValue();
    }

    /* JADX INFO: renamed from: d0 */
    private final ImageView m105286d0() {
        return (ImageView) this.prev.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public static final ImageView m105292i0(ReaderViewController readerViewController) {
        return (ImageView) readerViewController.activity.findViewById(R.id.f112815Y);
    }

    /* JADX INFO: renamed from: j0 */
    private final void m105294j0(PagesMode pagesMode, final AppCompatActivity activity) {
        TextView textViewM105280Z;
        ViewGroup.LayoutParams layoutParams = ((AppBarLayout) activity.findViewById(R.id.f112831h)).getLayoutParams();
        CoordinatorLayout.LayoutParams layoutParams2 = layoutParams instanceof CoordinatorLayout.LayoutParams ? (CoordinatorLayout.LayoutParams) layoutParams : null;
        CoordinatorLayout.Behavior behaviorM26304f = layoutParams2 != null ? layoutParams2.m26304f() : null;
        AppBarLayout.Behavior behavior = behaviorM26304f instanceof AppBarLayout.Behavior ? (AppBarLayout.Behavior) behaviorM26304f : null;
        if (behavior != null) {
            behavior.mo74793A0(new AppBarLayout.Behavior.DragCallback() { // from class: com.kursx.smartbook.reader.controllers.ReaderViewController$initPagesMode$1
                @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior.BaseDragCallback
                /* JADX INFO: renamed from: a */
                public boolean mo74815a(AppBarLayout appBarLayout) {
                    Intrinsics.m151744j(appBarLayout, "appBarLayout");
                    return false;
                }
            });
        }
        m105306p0();
        int i3 = WhenMappings.f113116a[pagesMode.ordinal()];
        if (i3 == 1) {
            View viewFindViewById = activity.findViewById(R.id.f112852x);
            Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
            LinearLayout linearLayout = (LinearLayout) viewFindViewById;
            linearLayout.removeAllViews();
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(linearLayout.getContext());
            layoutInflaterFrom.inflate(R.layout.f112858d, linearLayout);
            layoutInflaterFrom.inflate(com.kursx.smartbook.shared.R.layout.f117457p, linearLayout);
        } else if (i3 == 2) {
            View viewFindViewById2 = activity.findViewById(R.id.f112851w);
            Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
            LinearLayout linearLayout2 = (LinearLayout) viewFindViewById2;
            linearLayout2.removeAllViews();
            LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(linearLayout2.getContext());
            layoutInflaterFrom2.inflate(com.kursx.smartbook.shared.R.layout.f117457p, linearLayout2);
            layoutInflaterFrom2.inflate(R.layout.f112858d, linearLayout2);
            layoutInflaterFrom2.inflate(com.kursx.smartbook.shared.R.layout.f117457p, linearLayout2);
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            Unit unit = Unit.f175455a;
        }
        int iM108899c = this.colors.m108899c(activity);
        ImageView imageViewM105279Y = m105279Y();
        if (imageViewM105279Y != null) {
            ViewExtensionsKt.m108804y(imageViewM105279Y, ColorInt.m108714a(iM108899c));
        }
        ImageView imageViewM105279Y2 = m105279Y();
        if (imageViewM105279Y2 != null) {
            imageViewM105279Y2.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.reader.controllers.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ReaderViewController.m105296k0(this.f113302b, view);
                }
            });
        }
        ImageView imageViewM105286d0 = m105286d0();
        if (imageViewM105286d0 != null) {
            ViewExtensionsKt.m108804y(imageViewM105286d0, ColorInt.m108714a(iM108899c));
        }
        ImageView imageViewM105286d1 = m105286d0();
        if (imageViewM105286d1 != null) {
            imageViewM105286d1.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.reader.controllers.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ReaderViewController.m105298l0(this.f113303b, view);
                }
            });
        }
        ImageView imageViewM105278X = m105278X();
        if (imageViewM105278X != null) {
            ViewExtensionsKt.m108804y(imageViewM105278X, ColorInt.m108714a(iM108899c));
        }
        final EditText editTextM105282a0 = m105282a0();
        if (editTextM105282a0 == null || (textViewM105280Z = m105280Z()) == null) {
            return;
        }
        textViewM105280Z.setTextColor(iM108899c);
        ActivityExtensionsKt.m108700g(activity, R.id.f112813W, new Function1() { // from class: com.kursx.smartbook.reader.controllers.r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReaderViewController.m105300m0(this.f113304b, (View) obj);
            }
        });
        ActivityExtensionsKt.m108698e(activity, R.id.f112812V).setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.reader.controllers.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReaderViewController.m105302n0(editTextM105282a0, this, activity, view);
            }
        });
        ImageView imageViewM105278X2 = m105278X();
        if (imageViewM105278X2 != null) {
            imageViewM105278X2.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.reader.controllers.t
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ReaderViewController.m105304o0(this.f113308b, view);
                }
            });
        }
        textViewM105280Z.setTextColor(this.colors.m108905j(activity));
        editTextM105282a0.setTextColor(this.colors.m108905j(activity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public static final void m105296k0(ReaderViewController readerViewController, View view) {
        readerViewController.m105324B0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public static final void m105298l0(ReaderViewController readerViewController, View view) {
        readerViewController.m105344z0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public static final Unit m105300m0(ReaderViewController readerViewController, View it) {
        Intrinsics.m151744j(it, "it");
        readerViewController.m105271N();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public static final void m105302n0(EditText editText, ReaderViewController readerViewController, AppCompatActivity appCompatActivity, View view) {
        ViewExtensionsKt.m108797r(editText);
        ImageView imageViewM105278X = readerViewController.m105278X();
        if (imageViewM105278X != null) {
            ViewExtensionsKt.m108796q(imageViewM105278X);
        }
        ImageView imageViewM105279Y = readerViewController.m105279Y();
        if (imageViewM105279Y != null) {
            ViewExtensionsKt.m108795p(imageViewM105279Y);
        }
        ImageView imageViewM105286d0 = readerViewController.m105286d0();
        if (imageViewM105286d0 != null) {
            ViewExtensionsKt.m108795p(imageViewM105286d0);
        }
        ViewExtensionsKt.m108797r(ActivityExtensionsKt.m108698e(appCompatActivity, R.id.f112813W));
        Util.f118038a.m108597m(editText);
        readerViewController.m105338e0().m105635d(true);
        readerViewController.m105338e0().m105637f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public static final void m105304o0(ReaderViewController readerViewController, View view) {
        ImageView imageViewM105278X = readerViewController.m105278X();
        if (imageViewM105278X != null) {
            ViewExtensionsKt.m108796q(imageViewM105278X);
        }
        readerViewController.viewModel.m108184l(ReaderVMEvent.HideTranslationLayout.f113857a);
    }

    /* JADX INFO: renamed from: p0 */
    private final void m105306p0() {
        ViewGroup.LayoutParams layoutParams = this.toolbar.getLayoutParams();
        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
        ((AppBarLayout.LayoutParams) layoutParams).m74830g(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q0 */
    public static final ImageView m105308q0(ReaderViewController readerViewController) {
        return (ImageView) readerViewController.activity.findViewById(R.id.f112810T);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s0 */
    public static final void m105311s0(final ReaderViewController readerViewController) {
        View viewFindViewById = readerViewController.rootView.findViewById(R.id.f112829g);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        viewFindViewById.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.kursx.smartbook.reader.controllers.n
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                return ReaderViewController.m105313t0(this.f113300b, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t0 */
    public static final boolean m105313t0(ReaderViewController readerViewController, View view) {
        readerViewController.prefs.m104929A(SBKey.EXPAND_MENU_BUTTON_CLICKS.f112595c, 0);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u0 */
    public static final EditText m105315u0(ReaderViewController readerViewController) {
        return (EditText) readerViewController.activity.findViewById(R.id.f112814X);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v0 */
    public static final TextView m105317v0(ReaderViewController readerViewController) {
        return (TextView) readerViewController.activity.findViewById(R.id.f112811U);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w0 */
    public static final ImageView m105319w0(ReaderViewController readerViewController) {
        return (ImageView) readerViewController.activity.findViewById(R.id.f112818a0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x0 */
    public static final ReaderPages m105321x0(ReaderViewController readerViewController) {
        return new ReaderPages(readerViewController.m105280Z(), readerViewController.m105282a0());
    }

    /* JADX INFO: renamed from: B0 */
    public final boolean m105324B0() {
        this.viewModel.m108184l(ReaderVMEvent.HideTranslationLayout.f113857a);
        this.pager.post(new Runnable() { // from class: com.kursx.smartbook.reader.controllers.u
            @Override // java.lang.Runnable
            public final void run() {
                ReaderViewController.m105256C0(this.f113309b);
            }
        });
        return true;
    }

    /* JADX INFO: renamed from: D0 */
    public final void m105325D0(int position) {
        RecyclerView.LayoutManager layoutManager = this.pager.getLayoutManager();
        if (layoutManager instanceof ScrollLayoutManager) {
            ((ScrollLayoutManager) layoutManager).scrollToPositionWithOffset(position, 0);
        } else if (layoutManager instanceof PagesLayoutManager) {
            ((PagesLayoutManager) layoutManager).scrollToPosition(position);
        }
        m105338e0().m105637f();
    }

    /* JADX INFO: renamed from: E0 */
    public final boolean m105326E0() {
        String strM108775H;
        Integer numN;
        EditText editTextM105282a0 = m105282a0();
        if (editTextM105282a0 != null && (strM108775H = ViewExtensionsKt.m108775H(editTextM105282a0)) != null && (numN = StringsKt.m157950n(strM108775H)) != null) {
            int iIntValue = numN.intValue();
            m105271N();
            m105325D0(iIntValue - 1);
        }
        return false;
    }

    /* JADX INFO: renamed from: F0 */
    public final void m105327F0(boolean z2) {
        this.tutorsShown = z2;
    }

    /* JADX INFO: renamed from: H0 */
    public final void m105328H0(boolean isVisible) {
        m105276U().setVisibility(isVisible ? 0 : 8);
        if (isVisible) {
            m105276U().m43590E();
        } else {
            m105276U().m43594s();
        }
    }

    /* JADX INFO: renamed from: I0 */
    public final void m105329I0() {
        final View viewM108698e = ActivityExtensionsKt.m108698e(this.activity, R.id.f112809S);
        if (Intrinsics.m151739e(this.prefs.m104959v(), "ru") && this.chapterModel.getBookEntity().m101707k() && this.prefs.m104949j(new KeyValue(SBKey.READER_PROMPT.f112653c, Boolean.TRUE))) {
            ViewExtensionsKt.m108797r(viewM108698e);
            viewM108698e.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.reader.controllers.v
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ReaderViewController.m105264J0(this.f113310b, viewM108698e, view);
                }
            });
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m105330J(String language) {
        Intrinsics.m151744j(language, "language");
        this.previousLanguagesLayout.m108951c(this.colors, this.prefs, language, new ReaderViewController$addPreviousLanguage$1(this.prefs), new Function1() { // from class: com.kursx.smartbook.reader.controllers.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReaderViewController.m105265K(this.f113301b, (String) obj);
            }
        });
        List listG1 = CollectionsKt.m151121g1(CollectionsKt.m151107U0(Preferences.m104928r(this.prefs, SBKey.TRANSLATION_LANGUAGE_SELECTION_HISTORY.f112731c, null, 2, null), language), 5);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = listG1.iterator();
        while (it.hasNext()) {
            linkedHashSet.add((String) it.next());
        }
        this.prefs.m104931C(SBKey.TRANSLATION_LANGUAGE_SELECTION_HISTORY.f112731c, CollectionsKt.m151091E0(linkedHashSet, StringUtils.COMMA, null, null, 0, null, null, 62, null));
    }

    /* JADX INFO: renamed from: O */
    public final void m105331O(final ReaderUIState readerUIState, CoroutineScope coroutineScope) {
        Intrinsics.m151744j(readerUIState, "readerUIState");
        Intrinsics.m151744j(coroutineScope, "coroutineScope");
        m105338e0().m105636e(readerUIState.m105670o());
        BookEntity bookEntity = readerUIState.getChapterModel().getBookEntity();
        this.title.setText(bookEntity.m101702e(readerUIState.getChapterModel().getBookmark().m101751d()));
        this.subTitle.setText(bookEntity.m101709n(this.stringResource.invoke(com.kursx.smartbook.shared.R.string.f117907x2, new Object[0])));
        TranslateButtonController translateButtonController = this.translateButtonController;
        ReaderViewController$drawBookData$adapter$1 readerViewController$drawBookData$adapter$1 = new ReaderViewController$drawBookData$adapter$1(this.viewModel);
        SpeakingControllerImpl speakingControllerImpl = this.speakingController;
        RecyclerView.RecycledViewPool recycledViewPool = this.pager.getRecycledViewPool();
        Intrinsics.m151743i(recycledViewPool, "getRecycledViewPool(...)");
        final ReaderAdapter readerAdapterMo105642d = readerUIState.mo105642d(translateButtonController, readerViewController$drawBookData$adapter$1, speakingControllerImpl, recycledViewPool, this.paragraphConfigurator);
        this.pager.setAdapter(readerAdapterMo105642d);
        readerAdapterMo105642d.m105226F(this.pager);
        final RecyclerView.LayoutManager layoutManager = this.pager.getLayoutManager();
        if (layoutManager instanceof ScrollLayoutManager) {
            this.progressLine.post(new Runnable() { // from class: com.kursx.smartbook.reader.controllers.k
                @Override // java.lang.Runnable
                public final void run() {
                    ReaderViewController.m105274P(layoutManager, this, readerAdapterMo105642d);
                }
            });
            this.pager.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.kursx.smartbook.reader.controllers.ReaderViewController$drawBookData$3

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                private int y;

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                private int last;

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                    Intrinsics.m151744j(recyclerView, "recyclerView");
                    int iAbs = this.y + Math.abs(dy);
                    this.y = iAbs;
                    if (iAbs > 25) {
                        this.y = 0;
                        int iFindLastVisibleItemPosition = ((ScrollLayoutManager) layoutManager).findLastVisibleItemPosition();
                        this.progressLine.getLayoutParams().width = (this.screenWidth * iFindLastVisibleItemPosition) / readerAdapterMo105642d.m105236u();
                        this.progressLine.requestLayout();
                        if (iFindLastVisibleItemPosition > this.last) {
                            this.getViewModel().m108184l(ReaderVMEvent.HideTranslationLayout.f113857a);
                            if ((this.isAutoBookmarkEnabled || readerUIState.getChapterModel().m101404f()) && this.getPager().findViewHolderForAdapterPosition(readerUIState.getChapterModel().getBookmark().getCom.ironsource.v8.h.L java.lang.String()) == null) {
                                this.getViewModel().m108184l(new ReaderVMEvent.MoveBookmark(iFindLastVisibleItemPosition, iFindLastVisibleItemPosition == readerUIState.m105670o() - 1, true));
                            }
                            this.last = iFindLastVisibleItemPosition;
                        }
                    }
                }
            });
        }
        m105325D0(readerUIState.getChapterModel().getBookmark().getCom.ironsource.v8.h.L java.lang.String());
        if (this.pronunciationPreferences.m104972c()) {
            final Flow flowM159119t = FlowKt.m159119t(FlowKt.m159125z(this.speakingController.getSpeakingPosition()), new Function1() { // from class: com.kursx.smartbook.reader.controllers.m
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(ReaderViewController.m105275Q((SpeakingPosition) obj));
                }
            });
            BuildersKt__Builders_commonKt.m158294d(coroutineScope, EmptyCoroutineContext.f175698b, null, new C15161xa3b4a380(new Flow<Integer>() { // from class: com.kursx.smartbook.reader.controllers.ReaderViewController$drawBookData$$inlined$map$1

                /* JADX INFO: renamed from: com.kursx.smartbook.reader.controllers.ReaderViewController$drawBookData$$inlined$map$1$2 */
                /* JADX INFO: loaded from: classes2.dex */
                @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
                @SourceDebugExtension
                public static final class C151622<T> implements FlowCollector {

                    /* JADX INFO: renamed from: b */
                    final /* synthetic */ FlowCollector f113126b;

                    /* JADX INFO: renamed from: com.kursx.smartbook.reader.controllers.ReaderViewController$drawBookData$$inlined$map$1$2$1, reason: invalid class name */
                    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
                    @DebugMetadata(m151440c = "com.kursx.smartbook.reader.controllers.ReaderViewController$drawBookData$$inlined$map$1$2", m151441f = "ReaderViewController.kt", m151442l = {50}, m151443m = "emit")
                    public static final class AnonymousClass1 extends ContinuationImpl {

                        /* JADX INFO: renamed from: l */
                        /* synthetic */ Object f113127l;

                        /* JADX INFO: renamed from: m */
                        int f113128m;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.f113127l = obj;
                            this.f113128m |= Integer.MIN_VALUE;
                            return C151622.this.emit(null, this);
                        }
                    }

                    public C151622(FlowCollector flowCollector) {
                        this.f113126b = flowCollector;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i3 = anonymousClass1.f113128m;
                            if ((i3 & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.f113128m = i3 - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                        Object obj2 = anonymousClass1.f113127l;
                        Object objF = IntrinsicsKt.m151432f();
                        int i4 = anonymousClass1.f113128m;
                        if (i4 == 0) {
                            ResultKt.m150695b(obj2);
                            FlowCollector flowCollector = this.f113126b;
                            Integer numM151437e = Boxing.m151437e(((SpeakingPosition) obj).getAbsolutePosition());
                            anonymousClass1.f113128m = 1;
                            if (flowCollector.emit(numM151437e, anonymousClass1) == objF) {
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
                    Object objCollect = flowM159119t.collect(new C151622(flowCollector), continuation);
                    return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
                }
            }, null, layoutManager, this), 2, null);
        }
        BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this.viewModel), null, null, new ReaderViewController$drawBookData$7(this, null), 3, null);
    }

    /* JADX INFO: renamed from: R */
    public final void m105332R(Activity activity) {
        Intrinsics.m151744j(activity, "activity");
        if (Build.VERSION.SDK_INT >= 30) {
            WindowInsetsControllerCompat windowInsetsControllerCompat = new WindowInsetsControllerCompat(activity.getWindow(), activity.getWindow().getDecorView());
            windowInsetsControllerCompat.m28261a(WindowInsetsCompat.Type.m28255g() | WindowInsetsCompat.Type.m28254f());
            windowInsetsControllerCompat.m28265e(2);
        } else {
            activity.getWindow().setFlags(1024, 1024);
        }
        activity.getWindow().setStatusBarColor(ContextCompat.getColor(activity, com.kursx.smartbook.res.R.color.f114184I));
        m105306p0();
        this.toolbar.getLayoutParams().height = 0;
        View viewFindViewById = activity.findViewById(R.id.f112831h);
        if (viewFindViewById != null) {
            viewFindViewById.setPadding(0, 0, 0, 0);
        }
        View viewFindViewById2 = activity.findViewById(R.id.f112808R);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setPadding(0, 0, 0, 0);
        }
        View viewFindViewById3 = activity.findViewById(R.id.f112820b0);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setPadding(0, 0, 0, 0);
            viewFindViewById3.requestLayout();
        }
    }

    /* JADX INFO: renamed from: S */
    public final void m105333S(ReaderActivity activity) {
        Intrinsics.m151744j(activity, "activity");
        if (Build.VERSION.SDK_INT >= 30) {
            WindowInsetsControllerCompat windowInsetsControllerCompat = new WindowInsetsControllerCompat(activity.getWindow(), activity.getWindow().getDecorView());
            windowInsetsControllerCompat.m28266f(WindowInsetsCompat.Type.m28255g() | WindowInsetsCompat.Type.m28254f());
            windowInsetsControllerCompat.m28265e(2);
        } else {
            activity.getWindow().clearFlags(1024);
        }
        if (this.abTesting.m108122e() == null) {
            ViewGroup.LayoutParams layoutParams = this.toolbar.getLayoutParams();
            Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
            ((AppBarLayout.LayoutParams) layoutParams).m74830g(5);
        }
        this.toolbar.getLayoutParams().height = -2;
        activity.getWindow().setStatusBarColor(this.colors.m108902g(activity));
    }

    /* JADX INFO: renamed from: T */
    public final RecyclerView.ViewHolder m105334T(int absolutePosition) {
        return this.pager.findViewHolderForAdapterPosition(absolutePosition);
    }

    /* JADX INFO: renamed from: V, reason: from getter */
    public final ChapterModel getChapterModel() {
        return this.chapterModel;
    }

    /* JADX INFO: renamed from: b0, reason: from getter */
    public final RecyclerView getPager() {
        return this.pager;
    }

    /* JADX INFO: renamed from: c0, reason: from getter */
    public final Preferences getPrefs() {
        return this.prefs;
    }

    /* JADX INFO: renamed from: e0 */
    public final ReaderPages m105338e0() {
        return (ReaderPages) this.readerPages.getValue();
    }

    /* JADX INFO: renamed from: f0, reason: from getter */
    public final SpeakingControllerImpl getSpeakingController() {
        return this.speakingController;
    }

    /* JADX INFO: renamed from: g0, reason: from getter */
    public final BottomTranslationLayout getTranslationLayout() {
        return this.translationLayout;
    }

    /* JADX INFO: renamed from: h0, reason: from getter */
    public final ReaderViewModel getViewModel() {
        return this.viewModel;
    }

    /* JADX INFO: renamed from: r0 */
    public final void m105342r0(Menu menu, MenuInflater menuInflater, Context context) {
        Intrinsics.m151744j(menu, "menu");
        Intrinsics.m151744j(menuInflater, "menuInflater");
        Intrinsics.m151744j(context, "context");
        menuInflater.inflate(R.menu.f112870b, menu);
        int iM108899c = this.colors.m108899c(context);
        if (DateTime.f117260a.m108209j(this.prefs)) {
            menu.findItem(R.id.f112821c).setShowAsAction(2);
            Drawable icon = menu.findItem(R.id.f112821c).getIcon();
            if (icon != null) {
                icon.setColorFilter(new PorterDuffColorFilter(iM108899c, PorterDuff.Mode.SRC_IN));
            }
        }
        if (this.prefs.m104943d(new KeyValue(SBKey.EXPAND_MENU_BUTTON_CLICKS.f112595c, 0)) > 10) {
            menu.findItem(R.id.f112829g).setShowAsAction(2);
            Drawable icon2 = menu.findItem(R.id.f112829g).getIcon();
            if (icon2 != null) {
                icon2.setColorFilter(new PorterDuffColorFilter(iM108899c, PorterDuff.Mode.SRC_IN));
            }
            this.rootView.post(new Runnable() { // from class: com.kursx.smartbook.reader.controllers.a
                @Override // java.lang.Runnable
                public final void run() {
                    ReaderViewController.m105311s0(this.f113279b);
                }
            });
        }
        Drawable drawableM875b = AppCompatResources.m875b(context, com.kursx.smartbook.res.R.drawable.f114243c);
        if (drawableM875b != null) {
            Drawable drawableM27199r = DrawableCompat.m27199r(drawableM875b);
            Intrinsics.m151743i(drawableM27199r, "wrap(...)");
            DrawableCompat.m27195n(drawableM27199r, iM108899c);
            this.toolbar.setNavigationIcon(drawableM27199r);
        }
        Drawable overflowIcon = this.toolbar.getOverflowIcon();
        if (overflowIcon != null) {
            Drawable drawableM27199r2 = DrawableCompat.m27199r(overflowIcon);
            Intrinsics.m151743i(drawableM27199r2, "wrap(...)");
            DrawableCompat.m27195n(drawableM27199r2.mutate(), iM108899c);
            this.toolbar.setOverflowIcon(drawableM27199r2);
        }
    }

    /* JADX INFO: renamed from: y0 */
    public final void m105343y0(String word) {
        Collection collectionN;
        Intrinsics.m151744j(word, "word");
        RecyclerView.LayoutManager layoutManager = this.pager.getLayoutManager();
        if (layoutManager instanceof ScrollLayoutManager) {
            ScrollLayoutManager scrollLayoutManager = (ScrollLayoutManager) layoutManager;
            IntRange intRange = new IntRange(scrollLayoutManager.findFirstVisibleItemPosition(), scrollLayoutManager.findLastVisibleItemPosition());
            collectionN = new ArrayList();
            Iterator<Integer> it = intRange.iterator();
            while (it.hasNext()) {
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.pager.findViewHolderForAdapterPosition(((IntIterator) it).mo2657a());
                ParagraphHolder paragraphHolder = viewHolderFindViewHolderForAdapterPosition instanceof ParagraphHolder ? (ParagraphHolder) viewHolderFindViewHolderForAdapterPosition : null;
                if (paragraphHolder != null) {
                    collectionN.add(paragraphHolder);
                }
            }
        } else {
            if (!(layoutManager instanceof PagesLayoutManager)) {
                throw new IllegalStateException("Unknown layout manager " + layoutManager);
            }
            PagesLayoutManager pagesLayoutManager = (PagesLayoutManager) layoutManager;
            Integer numM105610X = pagesLayoutManager.m105610X();
            if (numM105610X != null) {
                IntRange intRange2 = new IntRange(numM105610X.intValue(), pagesLayoutManager.m105614c0());
                collectionN = new ArrayList();
                Iterator<Integer> it2 = intRange2.iterator();
                while (it2.hasNext()) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = this.pager.findViewHolderForAdapterPosition(((IntIterator) it2).mo2657a());
                    ParagraphHolder paragraphHolder2 = viewHolderFindViewHolderForAdapterPosition2 instanceof ParagraphHolder ? (ParagraphHolder) viewHolderFindViewHolderForAdapterPosition2 : null;
                    if (paragraphHolder2 != null) {
                        collectionN.add(paragraphHolder2);
                    }
                }
            } else {
                collectionN = CollectionsKt.m151042n();
            }
        }
        Iterator it3 = collectionN.iterator();
        while (it3.hasNext()) {
            ((ParagraphHolder) it3.next()).m105528s0(word);
        }
    }

    /* JADX INFO: renamed from: z0 */
    public final boolean m105344z0() {
        this.viewModel.m108184l(ReaderVMEvent.HideTranslationLayout.f113857a);
        this.pager.post(new Runnable() { // from class: com.kursx.smartbook.reader.controllers.l
            @Override // java.lang.Runnable
            public final void run() {
                ReaderViewController.m105253A0(this.f113299b);
            }
        });
        return true;
    }
}
