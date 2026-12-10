package com.kursx.smartbook.reader.holder;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C12918ad;
import com.json.C14170v8;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.p211db.repository.WordsRepository;
import com.kursx.smartbook.prefs.InterfacePreferences;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.PronunciationPreferences;
import com.kursx.smartbook.reader.adapter.ReaderAdapter;
import com.kursx.smartbook.reader.controllers.SpeakingController;
import com.kursx.smartbook.reader.controllers.SpeakingPosition;
import com.kursx.smartbook.reader.controllers.TranslateButtonController;
import com.kursx.smartbook.reader.holder.fb2.SubTitleHolder;
import com.kursx.smartbook.reader.holder.fb2.TitleHolder;
import com.kursx.smartbook.reader.provider.reader_model.ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.p218vm.ReaderVMEvent;
import com.kursx.smartbook.reader.provider.source.ChapterTextProvider;
import com.kursx.smartbook.reader.provider.translation.ChapterTranslationProvider;
import com.kursx.smartbook.reader.span.FontSpan;
import com.kursx.smartbook.reader.span.ReaderSpan;
import com.kursx.smartbook.res.R;
import com.kursx.smartbook.server.EmphasisM;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.DisplayManager;
import com.kursx.smartbook.shared.ReaderText;
import com.kursx.smartbook.shared.extensions.KotlinExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0017\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u00032\u00020\u00042\b\u0012\u0004\u0012\u00028\u00000\u0005Bg\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bBi\b\u0016\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001eJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J5\u0010+\u001a\u00020!2\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010&\u001a\u00028\u00002\b\b\u0002\u0010(\u001a\u00020'2\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020!H\u0002¢\u0006\u0004\b-\u0010%J\u000f\u0010.\u001a\u00020!H\u0002¢\u0006\u0004\b.\u0010%J#\u0010\u0001\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u00100\u001a\u0004\u0018\u00010/H\u0002¢\u0006\u0004\b\u0001\u00101J\u0017\u00103\u001a\u00020!2\u0006\u00102\u001a\u00020'H\u0002¢\u0006\u0004\b3\u00104J\u001c\u00107\u001a\u00020!*\u0002052\u0006\u00106\u001a\u00020\u001fH\u0082@¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\u001f2\u0006\u00109\u001a\u00020\u001fH\u0002¢\u0006\u0004\b:\u0010;J'\u0010=\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010&\u001a\u00028\u00002\u0006\u0010<\u001a\u00020)H\u0002¢\u0006\u0004\b=\u0010>J'\u0010?\u001a\u00020!2\u0006\u0010&\u001a\u00028\u00002\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010<\u001a\u00020)H\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020!H\u0002¢\u0006\u0004\bA\u0010%J\u000f\u0010B\u001a\u00020!H\u0002¢\u0006\u0004\bB\u0010%JE\u0010H\u001a\u00020!2\u0006\u00102\u001a\u00020C2\u0006\u0010 \u001a\u00020\u001f2\b\u0010D\u001a\u0004\u0018\u00010'2\u0006\u0010E\u001a\u00020\u001f2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020!0FH\u0002¢\u0006\u0004\bH\u0010IJa\u0010N\u001a\u00020\u001f2\u0006\u0010J\u001a\u00020'2\u0006\u0010K\u001a\u00020'2\u0006\u00102\u001a\u00020C2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0L2\u0006\u0010M\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010E\u001a\u00020\u001f2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020!0FH\u0002¢\u0006\u0004\bN\u0010OJ\u001f\u0010P\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010&\u001a\u00028\u0000H\u0016¢\u0006\u0004\bP\u0010QJ\u0015\u0010R\u001a\u00020!2\u0006\u0010K\u001a\u00020'¢\u0006\u0004\bR\u00104J\u0017\u0010T\u001a\u00020!2\u0006\u0010S\u001a\u00020\u0006H\u0016¢\u0006\u0004\bT\u0010UJ\u0017\u0010V\u001a\u00020)2\u0006\u0010S\u001a\u00020\u0006H\u0016¢\u0006\u0004\bV\u0010WJ\u000f\u0010X\u001a\u00020!H\u0016¢\u0006\u0004\bX\u0010%J\u000f\u0010Y\u001a\u00020!H\u0016¢\u0006\u0004\bY\u0010%J8\u0010^\u001a\u00020!2\u0006\u0010Z\u001a\u00020'2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010&\u001a\u00028\u00002\u0006\u0010[\u001a\u00020)2\u0006\u0010]\u001a\u00020\\H\u0096@¢\u0006\u0004\b^\u0010_Jo\u0010a\u001a\u00020)*\u00020C2\u0006\u0010K\u001a\u00020'2\u0006\u0010J\u001a\u00020'2\u0006\u0010 \u001a\u00020\u001f2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0L2\u0006\u0010M\u001a\u00020\u001f2\u0006\u0010E\u001a\u00020\u001f2\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020!0F2\u0012\u0010`\u001a\u000e\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020!0F¢\u0006\u0004\ba\u0010bJ\r\u0010c\u001a\u00020!¢\u0006\u0004\bc\u0010%R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b8\u0006¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u001b\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n8\u0006¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010oR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00108\u0006¢\u0006\f\n\u0004\bt\u0010u\u001a\u0004\bv\u0010wR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007fR\u001b\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\u0010\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001R\u001b\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0016\u0010\u0089\u0001\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0088\u0001\u0010fR\u0018\u0010\u008d\u0001\u001a\u00030\u008a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001R\u0018\u0010\u0091\u0001\u001a\u00030\u008e\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0018\u0010\u0095\u0001\u001a\u00030\u0092\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u0018\u0010\u0099\u0001\u001a\u00030\u0096\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001c\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001c\u0010\u009f\u0001\u001a\u0005\u0018\u00010\u009a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009c\u0001R\u001b\u0010 \u0001\u001a\u0005\u0018\u00010\u009a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\ba\u0010\u009c\u0001R\u0016\u0010¡\u0001\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bP\u0010\u0084\u0001R\u001b\u0010¢\u0001\u001a\u0005\u0018\u00010\u009a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b?\u0010\u009c\u0001R\u0017\u0010¥\u0001\u001a\u00020)8BX\u0082\u0004¢\u0006\b\u001a\u0006\b£\u0001\u0010¤\u0001R\u0017\u0010¨\u0001\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\b\u001a\u0006\b¦\u0001\u0010§\u0001R\u0017\u0010ª\u0001\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\b\u001a\u0006\b©\u0001\u0010§\u0001R\u0017\u0010¬\u0001\u001a\u00020\u001f8BX\u0082\u0004¢\u0006\b\u001a\u0006\b«\u0001\u0010§\u0001¨\u0006\u00ad\u0001"}, m150671d2 = {"Lcom/kursx/smartbook/reader/holder/ParagraphHolder;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lcom/kursx/smartbook/reader/holder/ParagraphLayout;", "Landroid/view/View$OnClickListener;", "Landroid/view/View$OnLongClickListener;", "Lcom/kursx/smartbook/reader/holder/ReaderHolder;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;", "adapter", "Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;", "readerUIState", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/reader/controllers/SpeakingController;", "speakingController", "Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;", "chapterTextProvider", "Lcom/kursx/smartbook/reader/provider/translation/ChapterTranslationProvider;", "chapterTranslationProvider", "Lcom/kursx/smartbook/db/repository/WordsRepository;", "wordsRepository", "Lcom/kursx/smartbook/reader/holder/ParagraphsCommonData;", "commonData", "Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;", "paragraphConfigurator", "<init>", "(Landroid/view/View;Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/reader/controllers/SpeakingController;Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;Lcom/kursx/smartbook/reader/provider/translation/ChapterTranslationProvider;Lcom/kursx/smartbook/db/repository/WordsRepository;Lcom/kursx/smartbook/reader/holder/ParagraphsCommonData;Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;)V", "Landroid/view/ViewGroup;", "parent", "(Landroid/view/ViewGroup;Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/reader/controllers/SpeakingController;Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;Lcom/kursx/smartbook/reader/provider/translation/ChapterTranslationProvider;Lcom/kursx/smartbook/db/repository/WordsRepository;Lcom/kursx/smartbook/reader/holder/ParagraphsCommonData;Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;)V", "", C14170v8.h.f104147L, "", "q0", "(I)V", "t0", "()V", "item", "", "source", "", "isBinding", "V", "(ILjava/lang/Object;Ljava/lang/String;Z)V", "X", "U", "Lcom/kursx/smartbook/reader/controllers/SpeakingPosition;", "speakingPosition", "(Ljava/lang/Integer;Lcom/kursx/smartbook/reader/controllers/SpeakingPosition;)V", "text", "v0", "(Ljava/lang/String;)V", "Landroid/widget/TextView;", "color", "k0", "(Landroid/widget/TextView;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "length", "Y", "(I)I", "autoTranslation", "w0", "(ILjava/lang/Object;Z)V", "S", "(Ljava/lang/Object;IZ)V", "j0", "u0", "Landroid/text/SpannableStringBuilder;", "tr", "offset", "Lkotlin/Function1;", "incrementOffset", "o0", "(Landroid/text/SpannableStringBuilder;ILjava/lang/String;ILkotlin/jvm/functions/Function1;)V", C12918ad.f95477p, "word", "", "index", "l0", "(Ljava/lang/String;Ljava/lang/String;Landroid/text/SpannableStringBuilder;Ljava/util/List;IIILkotlin/jvm/functions/Function1;)I", "R", "(ILjava/lang/Object;)V", "s0", "v", "onClick", "(Landroid/view/View;)V", "onLongClick", "(Landroid/view/View;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "src", "binding", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "m0", "(Ljava/lang/String;ILjava/lang/Object;ZLkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "incrementIndex", "Q", "(Landroid/text/SpannableStringBuilder;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;IILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z", "r0", "A", "Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;", "Z", "()Lcom/kursx/smartbook/reader/adapter/ReaderAdapter;", "B", "Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;", "g0", "()Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;", "C", "Lcom/kursx/smartbook/prefs/Preferences;", "f0", "()Lcom/kursx/smartbook/prefs/Preferences;", "D", "Lcom/kursx/smartbook/reader/controllers/SpeakingController;", "h0", "()Lcom/kursx/smartbook/reader/controllers/SpeakingController;", "E", "Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;", "b0", "()Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;", "F", "Lcom/kursx/smartbook/reader/provider/translation/ChapterTranslationProvider;", "c0", "()Lcom/kursx/smartbook/reader/provider/translation/ChapterTranslationProvider;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "Lcom/kursx/smartbook/db/repository/WordsRepository;", "getWordsRepository", "()Lcom/kursx/smartbook/db/repository/WordsRepository;", "H", "Lcom/kursx/smartbook/reader/holder/ParagraphsCommonData;", "d0", "()Lcom/kursx/smartbook/reader/holder/ParagraphsCommonData;", "I", "Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;", "getParagraphConfigurator", "()Lcom/kursx/smartbook/reader/holder/ParagraphConfigurator;", "J", "isTranslatable", "Lcom/kursx/smartbook/server/EmphasisM;", "K", "Lcom/kursx/smartbook/server/EmphasisM;", "emphasisM", "Lcom/kursx/smartbook/shared/ABTesting;", "L", "Lcom/kursx/smartbook/shared/ABTesting;", "settings", "Lcom/kursx/smartbook/prefs/PronunciationPreferences;", "M", "Lcom/kursx/smartbook/prefs/PronunciationPreferences;", "pronunciationPreferences", "Lcom/kursx/smartbook/prefs/InterfacePreferences;", "N", "Lcom/kursx/smartbook/prefs/InterfacePreferences;", "interfacePreferences", "Lkotlinx/coroutines/Job;", "O", "Lkotlinx/coroutines/Job;", "sourceTextJob", "P", "translationTextJob", "translationJob", "lineColor", "pronunciationProgressJob", "p0", "()Z", "isTranslationVisible", "i0", "()I", "textColor", "a0", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "e0", "highlightColor", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SuppressLint({"ClickableViewAccessibility"})
@SourceDebugExtension
public class ParagraphHolder<T> extends ParagraphLayout implements View.OnClickListener, View.OnLongClickListener, ReaderHolder<T> {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final ReaderAdapter adapter;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final ReaderUIState readerUIState;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final SpeakingController speakingController;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final ChapterTextProvider chapterTextProvider;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final ChapterTranslationProvider chapterTranslationProvider;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final WordsRepository wordsRepository;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final ParagraphsCommonData commonData;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final ParagraphConfigurator paragraphConfigurator;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private final boolean isTranslatable;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private final EmphasisM emphasisM;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private final ABTesting settings;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    private final PronunciationPreferences pronunciationPreferences;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private final InterfacePreferences interfacePreferences;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    private Job sourceTextJob;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    private Job translationTextJob;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    private Job translationJob;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    private final int lineColor;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    private Job pronunciationProgressJob;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f113425a;

        static {
            int[] iArr = new int[SpeakingController.Type.values().length];
            try {
                iArr[SpeakingController.Type.Source.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SpeakingController.Type.SecondSource.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SpeakingController.Type.Translation.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f113425a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ParagraphHolder(View view, ReaderAdapter adapter, ReaderUIState readerUIState, Preferences prefs, SpeakingController speakingController, ChapterTextProvider chapterTextProvider, ChapterTranslationProvider chapterTranslationProvider, WordsRepository wordsRepository, ParagraphsCommonData commonData, ParagraphConfigurator paragraphConfigurator) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        super(view);
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(adapter, "adapter");
        Intrinsics.m151744j(readerUIState, "readerUIState");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(speakingController, "speakingController");
        Intrinsics.m151744j(chapterTextProvider, "chapterTextProvider");
        Intrinsics.m151744j(chapterTranslationProvider, "chapterTranslationProvider");
        Intrinsics.m151744j(wordsRepository, "wordsRepository");
        Intrinsics.m151744j(commonData, "commonData");
        Intrinsics.m151744j(paragraphConfigurator, "paragraphConfigurator");
        this.adapter = adapter;
        this.readerUIState = readerUIState;
        this.prefs = prefs;
        this.speakingController = speakingController;
        this.chapterTextProvider = chapterTextProvider;
        this.chapterTranslationProvider = chapterTranslationProvider;
        this.wordsRepository = wordsRepository;
        this.commonData = commonData;
        this.paragraphConfigurator = paragraphConfigurator;
        boolean zM101405g = readerUIState.getChapterModel().m101405g();
        this.isTranslatable = zM101405g;
        this.emphasisM = readerUIState.getEmphasisM();
        ABTesting settings = readerUIState.getSettings();
        this.settings = settings;
        this.pronunciationPreferences = new PronunciationPreferences(prefs, readerUIState.getChapterModel().getBookEntity().getFilename());
        this.interfacePreferences = new InterfacePreferences(prefs, readerUIState.getChapterModel().getBookEntity().getFilename());
        this.lineColor = ContextCompat.getColor(ViewExtensionsKt.m108792m(this), R.color.f114210v);
        if (settings.getOnyxApi().mo104685a()) {
            ViewGroup.LayoutParams layoutParams3 = getBookmarkLine().getLayoutParams();
            DisplayManager displayManager = DisplayManager.f117298a;
            layoutParams3.width = displayManager.m108240b(4);
            View bottomLine = getBottomLine();
            if (bottomLine != null && (layoutParams2 = bottomLine.getLayoutParams()) != null) {
                layoutParams2.height = displayManager.m108240b(2);
            }
        } else {
            ViewGroup.LayoutParams layoutParams4 = getBookmarkLine().getLayoutParams();
            DisplayManager displayManager2 = DisplayManager.f117298a;
            layoutParams4.width = displayManager2.m108239a(1.5d);
            View bottomLine2 = getBottomLine();
            if (bottomLine2 != null && (layoutParams = bottomLine2.getLayoutParams()) != null) {
                layoutParams.height = displayManager2.m108239a(0.5d);
            }
        }
        getPlayTranslation().setOnClickListener(this);
        getPlaySource().setOnClickListener(this);
        if (commonData.getIsPlayEnabled()) {
            View itemView = this.itemView;
            Intrinsics.m151743i(itemView, "itemView");
            ViewExtensionsKt.m108791l(itemView, com.kursx.smartbook.reader.R.id.f112799I).setOnClickListener(this);
        }
        adapter.getParagraphConfigurator().m105449e(readerUIState.getChapterModel(), readerUIState.getChapterModel().getSourceLanguage(), this, prefs.m104949j(KeyValue.INSTANCE.m104915o()), ViewExtensionsKt.m108792m(this));
        if (zM101405g) {
            getEn().setOnSelectionChanged(new Function1() { // from class: com.kursx.smartbook.reader.holder.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ParagraphHolder.m105512x(this.f113555b, (String) obj);
                }
            });
            getTranslateLayout().setOnLongClickListener(this);
            getTranslate().setOnLongClickListener(this);
            getTranslate().setOnClickListener(this);
            getTranslateLayout().setOnClickListener(this);
            getEn().setOnEmptyAreaClick(new Function0() { // from class: com.kursx.smartbook.reader.holder.f
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ParagraphHolder.m105513y(this.f113556b);
                }
            });
        } else {
            ViewExtensionsKt.m108796q(getTranslate());
            getEn().setOnTouchListener(new View.OnTouchListener() { // from class: com.kursx.smartbook.reader.holder.ParagraphHolder.3

                /* JADX INFO: renamed from: b, reason: from kotlin metadata */
                private Float downX;

                /* JADX INFO: renamed from: c, reason: from kotlin metadata */
                private Float downY;

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View v2, MotionEvent event) {
                    if (Intrinsics.m151738d(this.downX, event != null ? Float.valueOf(event.getX()) : null)) {
                        if (Intrinsics.m151738d(this.downY, event != null ? Float.valueOf(event.getY()) : null) && event != null && event.getAction() == 1) {
                            ParagraphHolder paragraphHolder = ParagraphHolder.this;
                            Integer numM108801v = ViewExtensionsKt.m108801v(paragraphHolder);
                            if (numM108801v == null) {
                                return false;
                            }
                            paragraphHolder.m105504q0(numM108801v.intValue());
                            this.downX = null;
                            this.downY = null;
                            return true;
                        }
                    }
                    if (event != null && event.getAction() == 0) {
                        this.downX = Float.valueOf(event.getX());
                        this.downY = Float.valueOf(event.getY());
                    }
                    return false;
                }
            });
        }
        getEn().setHighlightColor(m105496e0());
        getRu().setHighlightColor(m105496e0());
        BuildersKt__Builders_commonKt.m158294d(readerUIState.getViewModelScope(), EmptyCoroutineContext.f175698b, null, new ParagraphHolder$special$$inlined$launchAndCollect$default$1(FlowKt.m159119t(speakingController.mo105362a(), new Function1() { // from class: com.kursx.smartbook.reader.holder.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ParagraphHolder.m105514z((SpeakingPosition) obj);
            }
        }), null, this), 2, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ParagraphHolder(ViewGroup parent, ReaderAdapter adapter, ReaderUIState readerUIState, Preferences prefs, SpeakingController speakingController, ChapterTextProvider chapterTextProvider, ChapterTranslationProvider chapterTranslationProvider, WordsRepository wordsRepository, ParagraphsCommonData commonData, ParagraphConfigurator paragraphConfigurator) {
        Intrinsics.m151744j(parent, "parent");
        Intrinsics.m151744j(adapter, "adapter");
        Intrinsics.m151744j(readerUIState, "readerUIState");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(speakingController, "speakingController");
        Intrinsics.m151744j(chapterTextProvider, "chapterTextProvider");
        Intrinsics.m151744j(chapterTranslationProvider, "chapterTranslationProvider");
        Intrinsics.m151744j(wordsRepository, "wordsRepository");
        Intrinsics.m151744j(commonData, "commonData");
        Intrinsics.m151744j(paragraphConfigurator, "paragraphConfigurator");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(readerUIState.getSettings().m108122e() == null ? prefs.m104949j(KeyValue.INSTANCE.m104914n()) ? com.kursx.smartbook.reader.R.layout.f112862h : com.kursx.smartbook.reader.R.layout.f112863i : prefs.m104949j(KeyValue.INSTANCE.m104914n()) ? com.kursx.smartbook.reader.R.layout.f112864j : com.kursx.smartbook.reader.R.layout.f112865k, parent, false);
        Intrinsics.m151743i(viewInflate, "inflate(...)");
        this(viewInflate, adapter, readerUIState, prefs, speakingController, chapterTextProvider, chapterTranslationProvider, wordsRepository, commonData, paragraphConfigurator);
    }

    /* JADX INFO: renamed from: S */
    private final void m105488S(Object item, int position, boolean autoTranslation) {
        Job job = this.translationJob;
        if (job != null) {
            Job.DefaultImpls.m158513a(job, null, 1, null);
        }
        this.translationJob = BuildersKt__Builders_commonKt.m158294d(this.adapter.getLifecycleScope(), null, null, new ParagraphHolder$bindTranslation$1(this, item, position, autoTranslation, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public final void m105489T(final Integer position, SpeakingPosition speakingPosition) {
        ImageView playSource;
        this.itemView.setBackgroundColor(0);
        getPlaySource().setImageResource(R.drawable.f114220A);
        getPlayTranslation().setImageResource(R.drawable.f114220A);
        getPlaySource().setVisibility(this.commonData.getIsPlayEnabled() && (!this.commonData.getTranslationReplaceMode() || !m105503p0()) ? 0 : 8);
        m105490U();
        if (speakingPosition != null) {
            int i3 = WhenMappings.f113425a[speakingPosition.getType().ordinal()];
            if (i3 == 1 || i3 == 2) {
                playSource = getPlaySource();
            } else {
                if (i3 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                playSource = getPlayTranslation();
            }
            int position2 = speakingPosition.getPosition();
            if (position != null && position2 == position.intValue()) {
                playSource.setImageResource(com.kursx.smartbook.reader.R.drawable.f112790l);
                if (this.pronunciationPreferences.m104972c()) {
                    this.itemView.setBackgroundColor(Color.argb(12, Color.red(m105496e0()), Color.green(m105496e0()), Color.blue(m105496e0())));
                }
            }
        }
        if (this.pronunciationPreferences.m104975f()) {
            Job job = this.pronunciationProgressJob;
            if (job != null) {
                Job.DefaultImpls.m158513a(job, null, 1, null);
            }
            CoroutineScope viewModelScope = this.readerUIState.getViewModelScope();
            final StateFlow stateFlowMo105362a = this.speakingController.mo105362a();
            final Flow<SpeakingPosition> flow = new Flow<SpeakingPosition>() { // from class: com.kursx.smartbook.reader.holder.ParagraphHolder$drawPlayButton$$inlined$filter$1

                /* JADX INFO: renamed from: com.kursx.smartbook.reader.holder.ParagraphHolder$drawPlayButton$$inlined$filter$1$2 */
                /* JADX INFO: loaded from: classes12.dex */
                @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
                @SourceDebugExtension
                public static final class C152212<T> implements FlowCollector {

                    /* JADX INFO: renamed from: b */
                    final /* synthetic */ FlowCollector f113441b;

                    /* JADX INFO: renamed from: com.kursx.smartbook.reader.holder.ParagraphHolder$drawPlayButton$$inlined$filter$1$2$1, reason: invalid class name */
                    /* JADX INFO: loaded from: classes6.dex */
                    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
                    @DebugMetadata(m151440c = "com.kursx.smartbook.reader.holder.ParagraphHolder$drawPlayButton$$inlined$filter$1$2", m151441f = "ParagraphHolder.kt", m151442l = {50}, m151443m = "emit")
                    public static final class AnonymousClass1 extends ContinuationImpl {

                        /* JADX INFO: renamed from: l */
                        /* synthetic */ Object f113442l;

                        /* JADX INFO: renamed from: m */
                        int f113443m;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.f113442l = obj;
                            this.f113443m |= Integer.MIN_VALUE;
                            return C152212.this.emit(null, this);
                        }
                    }

                    public C152212(FlowCollector flowCollector) {
                        this.f113441b = flowCollector;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i3 = anonymousClass1.f113443m;
                            if ((i3 & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.f113443m = i3 - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                        Object obj2 = anonymousClass1.f113442l;
                        Object objF = IntrinsicsKt.m151432f();
                        int i4 = anonymousClass1.f113443m;
                        if (i4 == 0) {
                            ResultKt.m150695b(obj2);
                            FlowCollector flowCollector = this.f113441b;
                            SpeakingPosition speakingPosition = (SpeakingPosition) obj;
                            if ((speakingPosition != null ? speakingPosition.getType() : null) == null || speakingPosition.getType() == SpeakingController.Type.Source || speakingPosition.getType() == SpeakingController.Type.SecondSource) {
                                anonymousClass1.f113443m = 1;
                                if (flowCollector.emit(obj, anonymousClass1) == objF) {
                                    return objF;
                                }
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
                    Object objCollect = stateFlowMo105362a.collect(new C152212(flowCollector), continuation);
                    return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
                }
            };
            this.pronunciationProgressJob = BuildersKt__Builders_commonKt.m158294d(viewModelScope, EmptyCoroutineContext.f175698b, null, new C15223xf6fbe9dd(new Flow<SpeakingPosition>() { // from class: com.kursx.smartbook.reader.holder.ParagraphHolder$drawPlayButton$$inlined$filter$2

                /* JADX INFO: renamed from: com.kursx.smartbook.reader.holder.ParagraphHolder$drawPlayButton$$inlined$filter$2$2 */
                /* JADX INFO: loaded from: classes7.dex */
                @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
                @SourceDebugExtension
                public static final class C152222<T> implements FlowCollector {

                    /* JADX INFO: renamed from: b */
                    final /* synthetic */ FlowCollector f113447b;

                    /* JADX INFO: renamed from: c */
                    final /* synthetic */ Integer f113448c;

                    /* JADX INFO: renamed from: com.kursx.smartbook.reader.holder.ParagraphHolder$drawPlayButton$$inlined$filter$2$2$1, reason: invalid class name */
                    /* JADX INFO: loaded from: classes14.dex */
                    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
                    @DebugMetadata(m151440c = "com.kursx.smartbook.reader.holder.ParagraphHolder$drawPlayButton$$inlined$filter$2$2", m151441f = "ParagraphHolder.kt", m151442l = {50}, m151443m = "emit")
                    public static final class AnonymousClass1 extends ContinuationImpl {

                        /* JADX INFO: renamed from: l */
                        /* synthetic */ Object f113449l;

                        /* JADX INFO: renamed from: m */
                        int f113450m;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.f113449l = obj;
                            this.f113450m |= Integer.MIN_VALUE;
                            return C152222.this.emit(null, this);
                        }
                    }

                    public C152222(FlowCollector flowCollector, Integer num) {
                        this.f113447b = flowCollector;
                        this.f113448c = num;
                    }

                    /* JADX WARN: Code duplicated, block: B:25:0x0056  */
                    /* JADX WARN: Code duplicated, block: B:27:0x005e A[RETURN] */
                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i3 = anonymousClass1.f113450m;
                            if ((i3 & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.f113450m = i3 - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                        Object obj2 = anonymousClass1.f113449l;
                        Object objF = IntrinsicsKt.m151432f();
                        int i4 = anonymousClass1.f113450m;
                        if (i4 == 0) {
                            ResultKt.m150695b(obj2);
                            FlowCollector flowCollector = this.f113447b;
                            SpeakingPosition speakingPosition = (SpeakingPosition) obj;
                            if (speakingPosition != null) {
                                int position = speakingPosition.getPosition();
                                Integer num = this.f113448c;
                                if (num != null && position == num.intValue() && (speakingPosition.getStart() > 0 || speakingPosition.getEnd() > 0)) {
                                    anonymousClass1.f113450m = 1;
                                    if (flowCollector.emit(obj, anonymousClass1) == objF) {
                                        return objF;
                                    }
                                }
                            } else {
                                anonymousClass1.f113450m = 1;
                                if (flowCollector.emit(obj, anonymousClass1) == objF) {
                                    return objF;
                                }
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
                    Object objCollect = flow.collect(new C152222(flowCollector, position), continuation);
                    return objCollect == IntrinsicsKt.m151432f() ? objCollect : Unit.f175455a;
                }
            }, null, this), 2, null);
        }
    }

    /* JADX INFO: renamed from: U */
    private final void m105490U() {
        if (this.commonData.getIsPlayTranslationEnabled() && m105503p0()) {
            ViewExtensionsKt.m108797r(getPlayTranslation());
        } else {
            ViewExtensionsKt.m108795p(getPlayTranslation());
        }
    }

    /* JADX INFO: renamed from: V */
    private final void m105491V(int position, Object item, String source, boolean isBinding) {
        this.itemView.setVisibility(source.length() == 0 ? 4 : 0);
        Job job = this.sourceTextJob;
        if (job != null) {
            Job.DefaultImpls.m158513a(job, null, 1, null);
        }
        this.sourceTextJob = BuildersKt__Builders_commonKt.m158294d(this.readerUIState.getViewModelScope(), null, null, new ParagraphHolder$drawSourceText$1(this, source, position, item, isBinding, null), 3, null);
    }

    /* JADX INFO: renamed from: W */
    static /* synthetic */ void m105492W(ParagraphHolder paragraphHolder, int i3, Object obj, String str, boolean z2, int i4, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawSourceText");
        }
        if ((i4 & 1) != 0) {
            i3 = paragraphHolder.getAbsoluteAdapterPosition();
        }
        if ((i4 & 2) != 0) {
            obj = paragraphHolder.adapter.getItem(i3);
        }
        if ((i4 & 4) != 0) {
            str = paragraphHolder.chapterTextProvider.mo105810a().mo105242a(obj);
        }
        paragraphHolder.m105491V(i3, obj, str, z2);
    }

    /* JADX INFO: renamed from: X */
    private final void m105493X() {
        if (!m105503p0()) {
            ViewExtensionsKt.m108773F(getTranslate(), Integer.valueOf(R.drawable.f114231L));
        } else if (this.commonData.getTranslationReplaceMode()) {
            ViewExtensionsKt.m108773F(getTranslate(), Integer.valueOf(com.kursx.smartbook.reader.R.drawable.f112787i));
        } else {
            ViewExtensionsKt.m108773F(getTranslate(), Integer.valueOf(com.kursx.smartbook.reader.R.drawable.f112788j));
        }
        AppCompatImageView translate = getTranslate();
        Colors colors = this.readerUIState.getColors();
        Context context = getTranslate().getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        translate.setColorFilter(colors.m108899c(context), PorterDuff.Mode.SRC_IN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public final int m105494Y(int length) {
        if (length == 3 && this.readerUIState.getBionicFixation() == 5) {
            return 1;
        }
        return (int) Math.ceil((length * this.readerUIState.getBionicFixation()) / 10.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public final int m105495a0() {
        return this.paragraphConfigurator.getBackgroundColor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public final int m105496e0() {
        return this.paragraphConfigurator.getHighlightColor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public final int m105497i0() {
        return this.paragraphConfigurator.getColorFrom();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public final void m105498j0() {
        if (!this.isTranslatable || this.commonData.getIsTranslateButtonHidden()) {
            return;
        }
        ViewExtensionsKt.m108796q(getTranslate());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public final Object m105499k0(TextView textView, int i3, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(Dispatchers.m158456d(), new ParagraphHolder$initBionicText$2(this, textView, i3, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    /* JADX INFO: renamed from: l0 */
    private final int m105500l0(String lang, String word, SpannableStringBuilder text, List source, int index, int position, int offset, Function1 incrementOffset) {
        ArrayList arrayListMo101655d = this.wordsRepository.mo101655d(lang, word);
        if (arrayListMo101655d == null) {
            return 0;
        }
        Iterator it = new ArrayList(arrayListMo101655d).iterator();
        Intrinsics.m151743i(it, "iterator(...)");
        while (it.hasNext()) {
            String str = (String) it.next();
            StringUtil stringUtil = StringUtil.f107087a;
            Intrinsics.m151741g(str);
            ArrayList arrayListM101069l = stringUtil.m101069l(lang, str);
            int length = text.length() - word.length();
            if (source.size() >= arrayListM101069l.size() + index) {
                List listSubList = source.subList(index, arrayListM101069l.size() + index);
                ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listSubList, 10));
                Iterator<T> it2 = listSubList.iterator();
                while (it2.hasNext()) {
                    String lowerCase = ((String) it2.next()).toLowerCase(Locale.ROOT);
                    Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
                    arrayList.add(lowerCase);
                }
                if (Intrinsics.m151739e(arrayList, arrayListM101069l)) {
                    String strSubstring = str.substring(word.length());
                    Intrinsics.m151743i(strSubstring, "substring(...)");
                    text.append((CharSequence) strSubstring);
                    text.setSpan(new ReaderSpan(this.adapter, position, str, getEn(), offset, length, ReaderSpan.Companion.Type.Saved, this.readerUIState.getReWordDao(), lang, (this instanceof TitleHolder) || (this instanceof SubTitleHolder)), length, length + str.length(), 0);
                    this.readerUIState.getKnownWordsRepository();
                    String strMo101652a = KotlinExtensionsKt.m108754i(this.readerUIState.getKnownWordsRepository().mo101299k(this.readerUIState.getChapterModel().m101399a(), word)) ? null : this.wordsRepository.mo101652a(lang, str);
                    if (this.readerUIState.getBionicText()) {
                        int length2 = 0;
                        for (String str2 : StringUtil.f107087a.m101069l(this.prefs.m104959v(), str)) {
                            if (StringUtil.f107087a.m101065h(str2)) {
                                int i3 = length + length2;
                                text.setSpan(new FontSpan(this.adapter.getParagraphConfigurator().m105453i(), null), i3, m105494Y(str2.length()) + i3, 0);
                            }
                            length2 += str2.length();
                        }
                    }
                    m105502o0(text, position, strMo101652a, offset, incrementOffset);
                    return StringUtil.f107087a.m101069l(lang, str).size();
                }
            }
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    /* JADX INFO: renamed from: n0 */
    static /* synthetic */ Object m105501n0(ParagraphHolder paragraphHolder, String str, int i3, Object obj, boolean z2, CoroutineScope coroutineScope, Continuation continuation) {
        ParagraphHolder$initText$1 paragraphHolder$initText$1;
        String string;
        CoroutineScope coroutineScope2;
        ParagraphHolder paragraphHolder2;
        SpannableStringBuilder spannableStringBuilder;
        if (continuation instanceof ParagraphHolder$initText$1) {
            paragraphHolder$initText$1 = (ParagraphHolder$initText$1) continuation;
            int i4 = paragraphHolder$initText$1.f113475q;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                paragraphHolder$initText$1.f113475q = i4 - Integer.MIN_VALUE;
            } else {
                paragraphHolder$initText$1 = new ParagraphHolder$initText$1(paragraphHolder, continuation);
            }
        } else {
            paragraphHolder$initText$1 = new ParagraphHolder$initText$1(paragraphHolder, continuation);
        }
        ParagraphHolder$initText$1 paragraphHolder$initText$2 = paragraphHolder$initText$1;
        Object obj2 = paragraphHolder$initText$2.f113473o;
        Object objF = IntrinsicsKt.m151432f();
        int i5 = paragraphHolder$initText$2.f113475q;
        if (i5 == 0) {
            ResultKt.m150695b(obj2);
            if (paragraphHolder.commonData.getHasParagraphIndent()) {
                string = "\t\t\t\t" + StringsKt.m158044o1(str).toString();
            } else {
                string = StringsKt.m158044o1(str).toString();
            }
            String str2 = string;
            if (z2) {
                paragraphHolder.getEn().setText(str2);
            }
            String strMo101403e = paragraphHolder.readerUIState.getChapterModel().getSourceLanguage();
            if (!paragraphHolder.readerUIState.getChapterModel().m101404f()) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                Ref.IntRef intRef = new Ref.IntRef();
                CoroutineDispatcher coroutineDispatcherM158456d = Dispatchers.m158456d();
                ParagraphHolder$initText$2 paragraphHolder$initText$3 = new ParagraphHolder$initText$2(strMo101403e, str2, spannableStringBuilder2, paragraphHolder, i3, intRef, null);
                paragraphHolder$initText$2.f113470l = paragraphHolder;
                coroutineScope2 = coroutineScope;
                paragraphHolder$initText$2.f113471m = coroutineScope2;
                paragraphHolder$initText$2.f113472n = spannableStringBuilder2;
                paragraphHolder$initText$2.f113475q = 1;
                if (BuildersKt.m158288g(coroutineDispatcherM158456d, paragraphHolder$initText$3, paragraphHolder$initText$2) == objF) {
                    return objF;
                }
                paragraphHolder2 = paragraphHolder;
                spannableStringBuilder = spannableStringBuilder2;
                if (CoroutineScopeKt.m158415i(coroutineScope2)) {
                    paragraphHolder2.getEn().setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
                }
            } else if (paragraphHolder.readerUIState.getBionicText()) {
                ReaderText en = paragraphHolder.getEn();
                int bionicColor = paragraphHolder.adapter.getParagraphConfigurator().getBionicColor();
                paragraphHolder$initText$2.f113475q = 2;
                if (paragraphHolder.m105499k0(en, bionicColor, paragraphHolder$initText$2) == objF) {
                    return objF;
                }
                return Unit.f175455a;
            }
        } else {
            if (i5 != 1) {
                if (i5 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj2);
                return Unit.f175455a;
            }
            spannableStringBuilder = (SpannableStringBuilder) paragraphHolder$initText$2.f113472n;
            CoroutineScope coroutineScope3 = (CoroutineScope) paragraphHolder$initText$2.f113471m;
            paragraphHolder2 = (ParagraphHolder) paragraphHolder$initText$2.f113470l;
            ResultKt.m150695b(obj2);
            coroutineScope2 = coroutineScope3;
            if (CoroutineScopeKt.m158415i(coroutineScope2)) {
                paragraphHolder2.getEn().setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
            }
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: o0 */
    private final void m105502o0(SpannableStringBuilder text, int position, String tr, int offset, Function1 incrementOffset) {
        if (!this.commonData.getHasTranslationInText() || tr == null) {
            return;
        }
        int length = text.length();
        String str = "(" + tr + ")";
        text.append(" ").append((CharSequence) ("(" + tr + ")"));
        text.setSpan(new ReaderSpan(this.adapter, position, str, getEn(), offset, length, ReaderSpan.Companion.Type.Translation, this.readerUIState.getReWordDao(), this.readerUIState.getChapterModel().getSourceLanguage(), (this instanceof TitleHolder) || (this instanceof SubTitleHolder)), length, text.length(), 0);
        incrementOffset.invoke(Integer.valueOf(str.length() + 1));
        if (this.readerUIState.getBionicTranslation()) {
            for (String str2 : StringUtil.f107087a.m101069l(this.prefs.m104959v(), tr)) {
                if (StringUtil.f107087a.m101065h(str2)) {
                    int i3 = length + 1;
                    text.setSpan(new FontSpan(this.adapter.getParagraphConfigurator().m105465u(), Integer.valueOf(this.adapter.getParagraphConfigurator().getBionicTranslation())), i3, m105494Y(str2.length()) + i3, 0);
                }
                length += str2.length();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p0 */
    public final boolean m105503p0() {
        return getRu().getVisibility() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q0 */
    public final void m105504q0(int position) {
        this.adapter.getSendEvent().invoke(new ReaderVMEvent.MoveBookmark(position, position == this.adapter.m105236u() - 1, false));
    }

    /* JADX INFO: renamed from: t0 */
    private final void m105505t0() {
        if (this.commonData.getHasBottomSpace() && this.commonData.getHasBottomPanel()) {
            View bottomLine = getBottomLine();
            if (bottomLine != null) {
                bottomLine.setBackgroundColor(m105495a0());
            }
            View scrollView = getScrollView();
            if (scrollView != null) {
                if (!scrollView.isLaidOut() || scrollView.isLayoutRequested()) {
                    scrollView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.kursx.smartbook.reader.holder.ParagraphHolder$showBottomLine$$inlined$doOnLayout$1
                        @Override // android.view.View.OnLayoutChangeListener
                        public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                            view.removeOnLayoutChangeListener(this);
                            if (this.f113483b.getScrollView().getHeight() < this.f113483b.getBody().getHeight()) {
                                View bottomLine2 = this.f113483b.getBottomLine();
                                if (bottomLine2 != null) {
                                    bottomLine2.setBackgroundColor(this.f113483b.lineColor);
                                    return;
                                }
                                return;
                            }
                            View bottomLine3 = this.f113483b.getBottomLine();
                            if (bottomLine3 != null) {
                                bottomLine3.setBackgroundColor(this.f113483b.m105495a0());
                            }
                        }
                    });
                    return;
                }
                if (getScrollView().getHeight() < getBody().getHeight()) {
                    View bottomLine2 = getBottomLine();
                    if (bottomLine2 != null) {
                        bottomLine2.setBackgroundColor(this.lineColor);
                        return;
                    }
                    return;
                }
                View bottomLine3 = getBottomLine();
                if (bottomLine3 != null) {
                    bottomLine3.setBackgroundColor(m105495a0());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u0 */
    public final void m105507u0() {
        if (this.isTranslatable && !this.commonData.getIsTranslateButtonHidden()) {
            ViewExtensionsKt.m108797r(getTranslate());
        }
        m105493X();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v0 */
    public final void m105509v0(String text) {
        String string;
        TextView ru2 = getRu();
        if (this.commonData.getHasParagraphIndent()) {
            string = "\t\t\t\t" + StringsKt.m158044o1(text).toString();
        } else {
            string = StringsKt.m158044o1(text).toString();
        }
        ru2.setText(string);
        if (this.commonData.getTranslationReplaceMode()) {
            ViewExtensionsKt.m108795p(getEn());
            ViewExtensionsKt.m108795p(getPlaySource());
        }
        if (this.readerUIState.getBionicTranslation()) {
            Job job = this.translationTextJob;
            if (job != null) {
                Job.DefaultImpls.m158513a(job, null, 1, null);
            }
            this.translationTextJob = BuildersKt__Builders_commonKt.m158294d(this.readerUIState.getViewModelScope(), Dispatchers.m158456d(), null, new ParagraphHolder$showTranslationText$1(this, null), 2, null);
        }
        ViewExtensionsKt.m108797r(getRu());
        if (this.prefs.m104949j(KeyValue.INSTANCE.m104915o())) {
            ViewExtensionsKt.m108797r(getDivider());
        }
        m105490U();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w0 */
    public final void m105511w0(int position, Object item, boolean autoTranslation) {
        if (m105503p0()) {
            ViewExtensionsKt.m108797r(getEn());
            ViewExtensionsKt.m108795p(getRu());
            ViewExtensionsKt.m108795p(getDivider());
            getRu().setText("");
            ViewExtensionsKt.m108795p(getPlayTranslation());
        } else {
            m105488S(item, position, autoTranslation);
        }
        m105493X();
        m105489T(Integer.valueOf(position), (SpeakingPosition) this.speakingController.mo105362a().getValue());
        m105505t0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final Unit m105512x(ParagraphHolder paragraphHolder, String text) {
        TranslateButtonController translateButtonController;
        Intrinsics.m151744j(text, "text");
        StringUtil stringUtil = StringUtil.f107087a;
        if ((!stringUtil.m101065h(text) || ArraysKt.m150978h0(stringUtil.m101061d(), paragraphHolder.readerUIState.getChapterModel().getSourceLanguage())) && (translateButtonController = paragraphHolder.adapter.getTranslateButtonController()) != null) {
            translateButtonController.m105414h(paragraphHolder.getEn());
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final Unit m105513y(ParagraphHolder paragraphHolder) {
        paragraphHolder.adapter.getSendEvent().invoke(ReaderVMEvent.HideTranslationLayout.f113857a);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static final Integer m105514z(SpeakingPosition speakingPosition) {
        if (speakingPosition != null) {
            return Integer.valueOf(speakingPosition.getAbsolutePosition());
        }
        return null;
    }

    /* JADX INFO: renamed from: Q */
    public final boolean m105515Q(SpannableStringBuilder spannableStringBuilder, String word, String lang, int i3, List source, int i4, int i5, Function1 incrementOffset, Function1 incrementIndex) {
        ReaderSpan.Companion.Type type;
        Intrinsics.m151744j(spannableStringBuilder, "<this>");
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(lang, "lang");
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(incrementOffset, "incrementOffset");
        Intrinsics.m151744j(incrementIndex, "incrementIndex");
        int iM105500l0 = m105500l0(lang, word, spannableStringBuilder, source, i4, i3, i5, incrementOffset);
        incrementIndex.invoke(Integer.valueOf(iM105500l0));
        if (iM105500l0 > 0) {
            return false;
        }
        boolean zM108754i = KotlinExtensionsKt.m108754i(this.readerUIState.getKnownWordsRepository().mo101299k(this.readerUIState.getChapterModel().m101399a(), word));
        String strMo101652a = zM108754i ? null : this.wordsRepository.mo101652a(this.readerUIState.getChapterModel().getSourceLanguage(), word);
        if (strMo101652a != null) {
            type = ReaderSpan.Companion.Type.Saved;
        } else if (zM108754i) {
            type = ReaderSpan.Companion.Type.Learnt;
        } else {
            type = this.readerUIState.getRecommendationsRepository().mo101624h(word, this.readerUIState.getChapterModel().getSourceLanguage()) ? ReaderSpan.Companion.Type.Recommendation : ReaderSpan.Companion.Type.Text;
        }
        int length = spannableStringBuilder.length() - word.length();
        spannableStringBuilder.setSpan(new ReaderSpan(this.adapter, i3, word, getEn(), i5, length, type, this.readerUIState.getReWordDao(), this.readerUIState.getChapterModel().getSourceLanguage(), (this instanceof TitleHolder) || (this instanceof SubTitleHolder)), length, spannableStringBuilder.length(), 0);
        if (this.readerUIState.getBionicText()) {
            spannableStringBuilder.setSpan(new FontSpan(this.adapter.getParagraphConfigurator().m105453i(), type == ReaderSpan.Companion.Type.Text ? Integer.valueOf(this.adapter.getParagraphConfigurator().getBionicColor()) : null), length, m105494Y(word.length()) + length, 0);
        }
        m105502o0(spannableStringBuilder, i3, strMo101652a, i5, incrementOffset);
        return true;
    }

    /* JADX INFO: renamed from: R */
    public void m105516R(int position, Object item) {
        ViewExtensionsKt.m108797r(getEn());
        ViewExtensionsKt.m108795p(getRu());
        ViewExtensionsKt.m108795p(getDivider());
        m105507u0();
        m105489T(Integer.valueOf(position), (SpeakingPosition) this.speakingController.mo105362a().getValue());
        ViewExtensionsKt.m108795p(getProgress());
        m105492W(this, position, item, null, true, 4, null);
        Job job = this.translationJob;
        if (job != null) {
            Job.DefaultImpls.m158513a(job, null, 1, null);
        }
        if (this.commonData.getIsAutoTranslationEnabled() && this.readerUIState.getChapterModel().m101405g()) {
            m105488S(item, position, true);
        }
        if (position == this.readerUIState.getChapterModel().getBookmark().getCom.ironsource.v8.h.L java.lang.String()) {
            mo105521d();
        } else {
            mo105518b();
        }
        m105505t0();
    }

    /* JADX INFO: renamed from: Z, reason: from getter */
    public final ReaderAdapter getAdapter() {
        return this.adapter;
    }

    @Override // com.kursx.smartbook.reader.holder.ReaderHolder
    /* JADX INFO: renamed from: b */
    public void mo105518b() {
        if (this.prefs.m104949j(this.settings.m108125h(this.readerUIState.getChapterModel().getBookEntity().getFilename(), Boolean.valueOf(this.isTranslatable)))) {
            ViewExtensionsKt.m108795p(getBookmarkLine());
        } else {
            ViewExtensionsKt.m108795p(getBookmark());
        }
    }

    /* JADX INFO: renamed from: b0, reason: from getter */
    public final ChapterTextProvider getChapterTextProvider() {
        return this.chapterTextProvider;
    }

    /* JADX INFO: renamed from: c0, reason: from getter */
    public final ChapterTranslationProvider getChapterTranslationProvider() {
        return this.chapterTranslationProvider;
    }

    @Override // com.kursx.smartbook.reader.holder.ReaderHolder
    /* JADX INFO: renamed from: d */
    public void mo105521d() {
        if (this.prefs.m104949j(this.settings.m108125h(this.readerUIState.getChapterModel().getBookEntity().getFilename(), Boolean.valueOf(this.isTranslatable)))) {
            ViewExtensionsKt.m108797r(getBookmarkLine());
        } else {
            ViewExtensionsKt.m108797r(getBookmark());
        }
    }

    /* JADX INFO: renamed from: d0, reason: from getter */
    public final ParagraphsCommonData getCommonData() {
        return this.commonData;
    }

    /* JADX INFO: renamed from: f0, reason: from getter */
    public final Preferences getPrefs() {
        return this.prefs;
    }

    /* JADX INFO: renamed from: g0, reason: from getter */
    public final ReaderUIState getReaderUIState() {
        return this.readerUIState;
    }

    /* JADX INFO: renamed from: h0, reason: from getter */
    public final SpeakingController getSpeakingController() {
        return this.speakingController;
    }

    /* JADX INFO: renamed from: m0 */
    public Object mo105526m0(String str, int i3, Object obj, boolean z2, CoroutineScope coroutineScope, Continuation continuation) {
        return m105501n0(this, str, i3, obj, z2, coroutineScope, continuation);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v2) {
        Intrinsics.m151744j(v2, "v");
        Integer numM108801v = ViewExtensionsKt.m108801v(this);
        if (numM108801v != null) {
            int iIntValue = numM108801v.intValue();
            m105504q0(iIntValue);
            int id = v2.getId();
            if (id == com.kursx.smartbook.reader.R.id.f112795E || id == com.kursx.smartbook.reader.R.id.f112799I) {
                SpeakingController.DefaultImpls.m105365a(this.speakingController, iIntValue, SpeakingController.Type.Source, this.readerUIState.getViewModelScope(), null, null, 24, null);
                return;
            }
            if (id != com.kursx.smartbook.reader.R.id.f112800J && id != com.kursx.smartbook.reader.R.id.f112801K) {
                if (id == com.kursx.smartbook.reader.R.id.f112803M) {
                    SpeakingController.DefaultImpls.m105365a(this.speakingController, iIntValue, SpeakingController.Type.Translation, this.readerUIState.getViewModelScope(), getRu().getText().toString(), null, 16, null);
                }
            } else {
                if (this.commonData.getIsPlayEnabled() && this.pronunciationPreferences.m104976g()) {
                    if (m105503p0()) {
                        this.speakingController.pause();
                    } else {
                        SpeakingController.DefaultImpls.m105365a(this.speakingController, iIntValue, SpeakingController.Type.Source, this.readerUIState.getViewModelScope(), null, null, 24, null);
                    }
                }
                m105511w0(iIntValue, this.adapter.getItem(iIntValue), false);
            }
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View v2) {
        Intrinsics.m151744j(v2, "v");
        Integer numM108801v = ViewExtensionsKt.m108801v(this);
        if (numM108801v == null) {
            return false;
        }
        int iIntValue = numM108801v.intValue();
        m105504q0(iIntValue);
        this.speakingController.pause();
        this.adapter.getSendEvent().invoke(new ReaderVMEvent.TranslateText(this.chapterTextProvider.mo105810a().mo105242a(this.adapter.getItem(iIntValue)), null));
        return true;
    }

    /* JADX INFO: renamed from: r0 */
    public final void m105527r0() {
        getEn().setText(getEn().getText());
    }

    /* JADX INFO: renamed from: s0 */
    public final void m105528s0(String word) {
        Intrinsics.m151744j(word, "word");
        Integer numM108801v = ViewExtensionsKt.m108801v(this);
        if (numM108801v != null) {
            int iIntValue = numM108801v.intValue();
            Object item = this.adapter.getItem(iIntValue);
            String strMo105242a = this.chapterTextProvider.mo105810a().mo105242a(item);
            if (StringsKt.m158003U(strMo105242a, word, true)) {
                m105491V(iIntValue, item, strMo105242a, false);
            }
        }
    }
}
