package com.kursx.smartbook.translation;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import com.json.C13832nb;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.p211db.book.ChapterModel;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.PronunciationPreferences;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.Animator;
import com.kursx.smartbook.shared.DisplayManager;
import com.kursx.smartbook.shared.IFonts;
import com.kursx.smartbook.shared.TTS;
import com.kursx.smartbook.shared.dto.TranslationResponse;
import com.kursx.smartbook.shared.dto.WordCard;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.strings.StringRes;
import com.kursx.smartbook.strings.StringResKt;
import com.kursx.smartbook.translation.fragment.TextTranslatorFragment;
import com.kursx.smartbook.translation.handler.TranslationResponseHandler;
import com.kursx.smartbook.translation.handler.TranslationResponseHandlerKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b?\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B¥\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0010\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u0006\u0012\u0006\u0010\u0018\u001a\u00020\u0013\u0012\u0006\u0010\u0019\u001a\u00020\u0013\u0012\u0006\u0010\u001a\u001a\u00020\u0006\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020!\u0012\u0006\u0010$\u001a\u00020#\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010(\u001a\u00020'\u0012\u0006\u0010*\u001a\u00020)\u0012\u0006\u0010,\u001a\u00020+\u0012\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020.0-\u0012(\u00103\u001a$\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0006\u0012\u0004\u0018\u000102\u0012\u0004\u0012\u00020.00\u0012\f\u00105\u001a\b\u0012\u0004\u0012\u00020.04¢\u0006\u0004\b6\u00107J0\u0010;\u001a\u00020.2\u0006\u00108\u001a\u00020\u001b2\b\u00109\u001a\u0004\u0018\u00010\u001b2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020.04H\u0086@¢\u0006\u0004\b;\u0010<J2\u0010B\u001a\u00020.2\u0006\u0010=\u001a\u00020\u001b2\u0006\u0010?\u001a\u00020>2\b\u00109\u001a\u0004\u0018\u00010\u001b2\u0006\u0010A\u001a\u00020@H\u0086@¢\u0006\u0004\bB\u0010CJ\u0015\u0010F\u001a\u00020.2\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bF\u0010GJ\r\u0010H\u001a\u00020.¢\u0006\u0004\bH\u0010IJ\u0017\u0010J\u001a\u00020.2\b\u0010=\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\bJ\u0010KJ\r\u0010L\u001a\u00020.¢\u0006\u0004\bL\u0010IR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR\u0017\u0010\u0018\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\bY\u0010R\u001a\u0004\bZ\u0010TR\u0017\u0010\u0019\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b[\u0010R\u001a\u0004\b\\\u0010TR\u0017\u0010\u001a\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR\u0017\u0010\u001e\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR\u0017\u0010 \u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\bi\u0010j\u001a\u0004\bk\u0010lR\u0017\u0010\"\u001a\u00020!8\u0006¢\u0006\f\n\u0004\bm\u0010n\u001a\u0004\bo\u0010pR\u0017\u0010$\u001a\u00020#8\u0006¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010tR\u0017\u0010&\u001a\u00020%8\u0006¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010xR\u0017\u0010(\u001a\u00020'8\u0006¢\u0006\f\n\u0004\bF\u0010y\u001a\u0004\bz\u0010{R\u0017\u0010*\u001a\u00020)8\u0006¢\u0006\f\n\u0004\bH\u0010|\u001a\u0004\b}\u0010~R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010\u007fR\"\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u001b\u0012\u0004\u0012\u00020.0-8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R7\u00103\u001a$\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u001b\u0012\u0006\u0012\u0004\u0018\u00010\u001b\u0012\u0006\u0012\u0004\u0018\u000102\u0012\u0004\u0012\u00020.008\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bZ\u0010\u0082\u0001R\u001b\u00105\u001a\b\u0012\u0004\u0012\u00020.048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bW\u0010\u0083\u0001R\u0018\u0010\u0087\u0001\u001a\u00030\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0016\u0010\u0089\u0001\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\\\u0010\u0088\u0001R\u0017\u0010\u008b\u0001\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u0088\u0001R\u0016\u0010\u008d\u0001\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bB\u0010\u008c\u0001R\u0017\u0010\u008f\u0001\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008c\u0001R\u001b\u0010\u0092\u0001\u001a\u00020\u00108\u0006¢\u0006\u000f\n\u0005\b;\u0010\u0090\u0001\u001a\u0006\b\u0080\u0001\u0010\u0091\u0001R\u001c\u0010\u0095\u0001\u001a\u00020\b8\u0006¢\u0006\u0010\n\u0006\b\u0093\u0001\u0010\u0088\u0001\u001a\u0006\b\u0085\u0001\u0010\u0094\u0001R\u0017\u0010\u0098\u0001\u001a\u00030\u0096\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bJ\u0010\u0097\u0001R\u0017\u0010\u009b\u0001\u001a\u00030\u0099\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bL\u0010\u009a\u0001R\u0018\u0010\u009d\u0001\u001a\u00030\u0099\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009a\u0001R*\u0010¢\u0001\u001a\u00030\u0099\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009e\u0001\u0010\u009a\u0001\u001a\u0006\b\u009f\u0001\u0010 \u0001\"\u0006\b\u008a\u0001\u0010¡\u0001R\u0018\u0010¦\u0001\u001a\u00030£\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010¥\u0001R\u0018\u0010¨\u0001\u001a\u00030\u0084\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b§\u0001\u0010\u0086\u0001¨\u0006©\u0001"}, m150671d2 = {"Lcom/kursx/smartbook/translation/ShortTranslationController;", "", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Lcom/kursx/smartbook/db/book/ChapterModel;", "chapterModel", "Landroid/view/View;", "handle", "Landroidx/appcompat/widget/AppCompatImageView;", "leftButton", "Landroid/widget/FrameLayout;", "leftLayout", "rightButton", "rightLayout", "leftTranslator", "rightTranslator", "Landroid/widget/ProgressBar;", "leftProgress", "rightProgress", "Landroid/widget/TextView;", "transcriptionLabel", "Landroid/view/ViewGroup;", "translationLayout", "border", "translationLabel", "wordLabel", "divider", "", "sourceLanguage", "Lcom/kursx/smartbook/db/dao/WordsDao;", "wordsDao", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/shared/TTS;", "tts", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "Lcom/kursx/smartbook/shared/ABTesting;", "abTesting", "Lcom/kursx/smartbook/shared/IFonts;", "fonts", "Lcom/kursx/smartbook/translation/WordCardManagerButtonController;", "wordCardManagerButtonController", "Lkotlin/Function1;", "", "refreshHoldersWithWord", "Lkotlin/Function4;", "Lcom/kursx/smartbook/entities/Translator;", "Lcom/kursx/smartbook/translation/screen/BottomTranslatorHolder;", "startTranslation", "Lkotlin/Function0;", "pausePronunciation", "<init>", "(Landroidx/appcompat/app/AppCompatActivity;Lcom/kursx/smartbook/db/book/ChapterModel;Landroid/view/View;Landroidx/appcompat/widget/AppCompatImageView;Landroid/widget/FrameLayout;Landroidx/appcompat/widget/AppCompatImageView;Landroid/widget/FrameLayout;Landroidx/appcompat/widget/AppCompatImageView;Landroidx/appcompat/widget/AppCompatImageView;Landroid/widget/ProgressBar;Landroid/widget/ProgressBar;Landroid/widget/TextView;Landroid/view/ViewGroup;Landroid/view/View;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/view/View;Ljava/lang/String;Lcom/kursx/smartbook/db/dao/WordsDao;Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/shared/TTS;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/preferences/Colors;Lcom/kursx/smartbook/shared/ABTesting;Lcom/kursx/smartbook/shared/IFonts;Lcom/kursx/smartbook/translation/WordCardManagerButtonController;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function0;)V", "word", "wordContext", "hideWithoutAnimation", "x", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "text", "Lcom/kursx/smartbook/server/ServerTranslation;", "serverTranslation", "Lcom/kursx/smartbook/translation/BottomTranslationLayout;", "bottomTranslationLayout", "v", "(Ljava/lang/String;Lcom/kursx/smartbook/server/ServerTranslation;Ljava/lang/String;Lcom/kursx/smartbook/translation/BottomTranslationLayout;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "slideOffset", "m", "(F)V", C13832nb.f102296q, "()V", "z", "(Ljava/lang/String;)V", "A", "a", "Lcom/kursx/smartbook/db/book/ChapterModel;", "getChapterModel", "()Lcom/kursx/smartbook/db/book/ChapterModel;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroid/widget/TextView;", "getTranscriptionLabel", "()Landroid/widget/TextView;", "c", "Landroid/view/ViewGroup;", "r", "()Landroid/view/ViewGroup;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, CampaignEx.JSON_KEY_AD_Q, "e", "t", "f", "Landroid/view/View;", "o", "()Landroid/view/View;", "g", "Ljava/lang/String;", "getSourceLanguage", "()Ljava/lang/String;", "h", "Lcom/kursx/smartbook/db/dao/WordsDao;", "getWordsDao", "()Lcom/kursx/smartbook/db/dao/WordsDao;", "i", "Lcom/kursx/smartbook/common/files/FilesManager;", "getFilesManager", "()Lcom/kursx/smartbook/common/files/FilesManager;", "j", "Lcom/kursx/smartbook/shared/TTS;", "getTts", "()Lcom/kursx/smartbook/shared/TTS;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/prefs/Preferences;", "getPrefs", "()Lcom/kursx/smartbook/prefs/Preferences;", "l", "Lcom/kursx/smartbook/shared/preferences/Colors;", "getColors", "()Lcom/kursx/smartbook/shared/preferences/Colors;", "Lcom/kursx/smartbook/shared/ABTesting;", "getAbTesting", "()Lcom/kursx/smartbook/shared/ABTesting;", "Lcom/kursx/smartbook/shared/IFonts;", "getFonts", "()Lcom/kursx/smartbook/shared/IFonts;", "Lcom/kursx/smartbook/translation/WordCardManagerButtonController;", TtmlNode.TAG_P, "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function4;", "Lkotlin/jvm/functions/Function0;", "", "s", "Z", "addAndSpeakerSwap", "Landroidx/appcompat/widget/AppCompatImageView;", "addButton", "u", "speaker", "Landroid/widget/FrameLayout;", "addLayout", "w", "speakerLayout", "Landroid/widget/ProgressBar;", "()Landroid/widget/ProgressBar;", NotificationCompat.CATEGORY_PROGRESS, "y", "()Landroidx/appcompat/widget/AppCompatImageView;", "translator", "Lcom/kursx/smartbook/translation/GenController;", "Lcom/kursx/smartbook/translation/GenController;", "genController", "", "I", "buttonsColor", "B", "transcriptionHeight", "C", "getTranslationHeight", "()I", "(I)V", "translationHeight", "Landroidx/fragment/app/FragmentManager;", "D", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "E", "showTranslationInCollapsedState", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ShortTranslationController {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final int buttonsColor;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final int transcriptionHeight;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private int translationHeight;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final FragmentManager fragmentManager;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final boolean showTranslationInCollapsedState;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ChapterModel chapterModel;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final TextView transcriptionLabel;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ViewGroup translationLayout;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final TextView translationLabel;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final TextView wordLabel;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final View divider;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final String sourceLanguage;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final WordsDao wordsDao;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final FilesManager filesManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final TTS tts;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Colors colors;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final ABTesting abTesting;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final IFonts fonts;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final WordCardManagerButtonController wordCardManagerButtonController;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final Function1 refreshHoldersWithWord;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final Function4 startTranslation;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final Function0 pausePronunciation;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final boolean addAndSpeakerSwap;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final AppCompatImageView addButton;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final AppCompatImageView speaker;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final FrameLayout addLayout;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final FrameLayout speakerLayout;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final ProgressBar progress;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final AppCompatImageView translator;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final GenController genController;

    public ShortTranslationController(AppCompatActivity activity, ChapterModel chapterModel, View view, AppCompatImageView leftButton, FrameLayout leftLayout, AppCompatImageView rightButton, FrameLayout rightLayout, AppCompatImageView leftTranslator, AppCompatImageView rightTranslator, ProgressBar leftProgress, ProgressBar rightProgress, TextView transcriptionLabel, ViewGroup translationLayout, View border, TextView translationLabel, TextView wordLabel, View divider, String sourceLanguage, WordsDao wordsDao, FilesManager filesManager, TTS tts, Preferences prefs, Colors colors, ABTesting abTesting, IFonts fonts, WordCardManagerButtonController wordCardManagerButtonController, Function1 refreshHoldersWithWord, Function4 startTranslation, Function0 pausePronunciation) {
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(chapterModel, "chapterModel");
        Intrinsics.m151744j(leftButton, "leftButton");
        Intrinsics.m151744j(leftLayout, "leftLayout");
        Intrinsics.m151744j(rightButton, "rightButton");
        Intrinsics.m151744j(rightLayout, "rightLayout");
        Intrinsics.m151744j(leftTranslator, "leftTranslator");
        Intrinsics.m151744j(rightTranslator, "rightTranslator");
        Intrinsics.m151744j(leftProgress, "leftProgress");
        Intrinsics.m151744j(rightProgress, "rightProgress");
        Intrinsics.m151744j(transcriptionLabel, "transcriptionLabel");
        Intrinsics.m151744j(translationLayout, "translationLayout");
        Intrinsics.m151744j(border, "border");
        Intrinsics.m151744j(translationLabel, "translationLabel");
        Intrinsics.m151744j(wordLabel, "wordLabel");
        Intrinsics.m151744j(divider, "divider");
        Intrinsics.m151744j(sourceLanguage, "sourceLanguage");
        Intrinsics.m151744j(wordsDao, "wordsDao");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(tts, "tts");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(abTesting, "abTesting");
        Intrinsics.m151744j(fonts, "fonts");
        Intrinsics.m151744j(wordCardManagerButtonController, "wordCardManagerButtonController");
        Intrinsics.m151744j(refreshHoldersWithWord, "refreshHoldersWithWord");
        Intrinsics.m151744j(startTranslation, "startTranslation");
        Intrinsics.m151744j(pausePronunciation, "pausePronunciation");
        this.chapterModel = chapterModel;
        this.transcriptionLabel = transcriptionLabel;
        this.translationLayout = translationLayout;
        this.translationLabel = translationLabel;
        this.wordLabel = wordLabel;
        this.divider = divider;
        this.sourceLanguage = sourceLanguage;
        this.wordsDao = wordsDao;
        this.filesManager = filesManager;
        this.tts = tts;
        this.prefs = prefs;
        this.colors = colors;
        this.abTesting = abTesting;
        this.fonts = fonts;
        this.wordCardManagerButtonController = wordCardManagerButtonController;
        this.refreshHoldersWithWord = refreshHoldersWithWord;
        this.startTranslation = startTranslation;
        this.pausePronunciation = pausePronunciation;
        KeyValue.Companion companion = KeyValue.INSTANCE;
        boolean zM104949j = prefs.m104949j(companion.m104909i());
        this.addAndSpeakerSwap = zM104949j;
        AppCompatImageView appCompatImageView = zM104949j ? rightButton : leftButton;
        this.addButton = appCompatImageView;
        AppCompatImageView appCompatImageView2 = zM104949j ? leftButton : rightButton;
        this.speaker = appCompatImageView2;
        FrameLayout frameLayout = zM104949j ? rightLayout : leftLayout;
        this.addLayout = frameLayout;
        FrameLayout frameLayout2 = zM104949j ? leftLayout : rightLayout;
        this.speakerLayout = frameLayout2;
        ProgressBar progressBar = zM104949j ? rightProgress : leftProgress;
        this.progress = progressBar;
        this.translator = zM104949j ? rightTranslator : leftTranslator;
        this.genController = new GenController(translationLayout);
        this.buttonsColor = colors.m108899c(activity);
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.m151743i(supportFragmentManager, "getSupportFragmentManager(...)");
        this.fragmentManager = supportFragmentManager;
        boolean zM104949j2 = prefs.m104949j(companion.m104913m());
        this.showTranslationInCollapsedState = !zM104949j2;
        if (view != null) {
            view.setVisibility(BottomPanelHandle.f119645a.m109987a(prefs));
        }
        appCompatImageView2.setImageResource(com.kursx.smartbook.res.R.drawable.f114229J);
        int iM108899c = colors.m108899c(activity);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        appCompatImageView2.setColorFilter(iM108899c, mode);
        progressBar.getIndeterminateDrawable().setColorFilter(new PorterDuffColorFilter(iM108899c, mode));
        float fM108127j = abTesting.m108127j(chapterModel.getSourceLanguage());
        transcriptionLabel.setTextSize(fM108127j - activity.getResources().getInteger(R.integer.f119842a));
        translationLabel.setTextSize(fM108127j - activity.getResources().getInteger(R.integer.f119843b));
        wordLabel.setTextSize(fM108127j - 1);
        wordLabel.setTextColor(colors.m108900d(activity));
        translationLabel.setTextColor(colors.m108905j(activity));
        transcriptionLabel.setTextColor(colors.m108905j(activity));
        appCompatImageView.setColorFilter(iM108899c, mode);
        wordLabel.setTypeface(fonts.mo107257b(chapterModel.getSourceLanguage()));
        translationLabel.setTypeface(fonts.mo107258c());
        transcriptionLabel.setTypeface(fonts.mo107258c());
        Drawable background = border.getBackground();
        Intrinsics.m151742h(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        ((GradientDrawable) background).setStroke(DisplayManager.f117298a.m108239a(0.5d), colors.m108905j(activity));
        ActivityExtensionsKt.m108700g(activity, R.id.f119764L0, new Function1() { // from class: com.kursx.smartbook.translation.m
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ShortTranslationController.m110057f(this.f120586b, (View) obj);
            }
        });
        ActivityExtensionsKt.m108700g(activity, R.id.f119756H0, new Function1() { // from class: com.kursx.smartbook.translation.n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ShortTranslationController.m110058g(this.f120587b, (View) obj);
            }
        });
        int dimension = (int) appCompatImageView2.getContext().getResources().getDimension(R.dimen.f119728a);
        frameLayout.getLayoutParams().height = dimension;
        frameLayout.getLayoutParams().width = dimension;
        frameLayout2.getLayoutParams().height = dimension;
        frameLayout2.getLayoutParams().width = dimension;
        this.transcriptionHeight = ViewExtensionsKt.m108786g(transcriptionLabel, null, 1, null);
        String sourceLanguage2 = chapterModel.getSourceLanguage();
        BookEntity bookEntity = chapterModel.getBookEntity();
        String string = appCompatImageView.getContext().getString(com.kursx.smartbook.shared.R.string.f117907x2);
        Intrinsics.m151743i(string, "getString(...)");
        wordCardManagerButtonController.mo100633b(sourceLanguage2, bookEntity.m101709n(string), chapterModel.getBookEntity().m101702e(chapterModel.getBookmark().m101751d()));
        wordLabel.setMovementMethod(LinkMovementMethod.getInstance());
        wordLabel.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.kursx.smartbook.translation.o
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                ShortTranslationController.m110059h(this.f120588b);
            }
        });
        if (zM104949j2) {
            ViewExtensionsKt.m108795p(divider);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Unit m110057f(ShortTranslationController shortTranslationController, View it) {
        Intrinsics.m151744j(it, "it");
        shortTranslationController.speaker.performClick();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Unit m110058g(ShortTranslationController shortTranslationController, View it) {
        Intrinsics.m151744j(it, "it");
        shortTranslationController.addButton.performClick();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final void m110059h(ShortTranslationController shortTranslationController) {
        int lineEnd;
        if (shortTranslationController.wordLabel.getLineCount() <= 2 || (lineEnd = shortTranslationController.wordLabel.getLayout().getLineEnd(1)) <= 10) {
            return;
        }
        TextView textView = shortTranslationController.wordLabel;
        textView.setText(((Object) textView.getText().subSequence(0, lineEnd - 3)) + "...");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final CharSequence m110064w(ArrayList it) {
        Intrinsics.m151744j(it, "it");
        return StringExtensionsKt.m108767f(CollectionsKt.m151091E0(it, ", ", null, null, 0, null, null, 62, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final void m110065y(ShortTranslationController shortTranslationController, String str, View view) {
        shortTranslationController.pausePronunciation.invoke();
        Animator animator = Animator.f117235a;
        Context context = shortTranslationController.speaker.getContext();
        Intrinsics.m151743i(context, "getContext(...)");
        Animator.m108170d(animator, context, com.kursx.smartbook.shared.R.anim.f117411c, shortTranslationController.speaker, null, 8, null);
        TTS.m108533v(shortTranslationController.tts, str, shortTranslationController.sourceLanguage, new PronunciationPreferences(shortTranslationController.prefs, shortTranslationController.chapterModel.getBookEntity().getFilename()).m104983q(), null, null, 24, null);
    }

    /* JADX INFO: renamed from: A */
    public final void m110066A() {
        ViewExtensionsKt.m108797r(this.progress);
        ViewExtensionsKt.m108796q(this.addButton);
    }

    /* JADX INFO: renamed from: m */
    public final void m110067m(float slideOffset) {
        int i3;
        if (this.fragmentManager.m31016m0("TranslationFragment") instanceof TextTranslatorFragment) {
            this.translationLabel.getLayoutParams().height = -2;
            return;
        }
        int height = this.translationLabel.getHeight();
        if (slideOffset <= 0.0f) {
            i3 = this.translationHeight;
        } else {
            i3 = slideOffset >= 1.0f ? 0 : (int) (this.translationHeight * (1.0f - slideOffset));
        }
        if (height != i3) {
            this.translationLabel.getLayoutParams().height = i3;
            this.translationLabel.requestLayout();
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m110068n() {
        this.wordLabel.setText("");
        this.transcriptionLabel.setText("");
        this.translationLabel.setText("");
        this.translationLabel.getLayoutParams().height = -2;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final View getDivider() {
        return this.divider;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final ProgressBar getProgress() {
        return this.progress;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final TextView getTranslationLabel() {
        return this.translationLabel;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final ViewGroup getTranslationLayout() {
        return this.translationLayout;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final AppCompatImageView getTranslator() {
        return this.translator;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final TextView getWordLabel() {
        return this.wordLabel;
    }

    /* JADX INFO: renamed from: u */
    public final void m110075u(int i3) {
        this.translationHeight = i3;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX INFO: renamed from: v */
    public final Object m110076v(String str, ServerTranslation serverTranslation, String str2, BottomTranslationLayout bottomTranslationLayout, Continuation continuation) {
        ShortTranslationController$showData$1 shortTranslationController$showData$1;
        Translator translatorM102627a;
        TranslationResponse translationResponseM106111b;
        ShortTranslationController shortTranslationController;
        Object obj;
        String str3;
        String strM110471a;
        ServerTranslation serverTranslation2 = serverTranslation;
        BottomTranslationLayout bottomTranslationLayout2 = bottomTranslationLayout;
        if (continuation instanceof ShortTranslationController$showData$1) {
            shortTranslationController$showData$1 = (ShortTranslationController$showData$1) continuation;
            int i3 = shortTranslationController$showData$1.f119908t;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                shortTranslationController$showData$1.f119908t = i3 - Integer.MIN_VALUE;
            } else {
                shortTranslationController$showData$1 = new ShortTranslationController$showData$1(this, continuation);
            }
        } else {
            shortTranslationController$showData$1 = new ShortTranslationController$showData$1(this, continuation);
        }
        Object obj2 = shortTranslationController$showData$1.f119906r;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = shortTranslationController$showData$1.f119908t;
        if (i4 == 0) {
            ResultKt.m150695b(obj2);
            translatorM102627a = Translator.INSTANCE.m102627a(serverTranslation.getTranslator());
            GenController genController = this.genController;
            TranslationResponseHandler translationResponseHandlerM110472a = TranslationResponseHandlerKt.m110472a(translatorM102627a);
            Context context = this.wordLabel.getContext();
            Intrinsics.m151743i(context, "getContext(...)");
            genController.m110040b(translationResponseHandlerM110472a.mo110460e(serverTranslation2, context));
            String strMo110456a = TranslationResponseHandlerKt.m110472a(translatorM102627a).mo110456a(serverTranslation2);
            if (strMo110456a == null || strMo110456a.length() >= 100) {
                strMo110456a = null;
            }
            if (strMo110456a != null) {
                TextView textView = this.wordLabel;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) serverTranslation.getText());
                spannableStringBuilder.append((CharSequence) " (");
                SpannableString spannableString = new SpannableString(strMo110456a);
                spannableString.setSpan(new ShortTranslationController$showData$2$1(this, translatorM102627a, strMo110456a, str2), 0, strMo110456a.length(), 0);
                spannableStringBuilder.append((CharSequence) spannableString);
                spannableStringBuilder.append((CharSequence) ")");
                textView.setText(new SpannedString(spannableStringBuilder), TextView.BufferType.SPANNABLE);
            }
            String strMo110457b = TranslationResponseHandlerKt.m110472a(translatorM102627a).mo110457b(serverTranslation2);
            if (strMo110457b == null) {
                strMo110457b = "";
            } else {
                if (strMo110457b.length() >= 100) {
                    strMo110457b = null;
                }
                if (strMo110457b == null) {
                    strMo110457b = "";
                }
            }
            this.transcriptionLabel.setVisibility(strMo110457b.length() > 0 ? 0 : 8);
            this.transcriptionLabel.setText(strMo110457b);
            ViewExtensionsKt.m108797r(this.addButton);
            ViewExtensionsKt.m108796q(this.progress);
            translationResponseM106111b = serverTranslation.m106111b();
            Intrinsics.m151742h(translationResponseM106111b, "null cannot be cast to non-null type com.kursx.smartbook.shared.dto.TranslationResponse");
            this.wordCardManagerButtonController.mo100634c(str2, translationResponseM106111b);
            ShortTranslationController$showData$translationsFromDB$1 shortTranslationController$showData$translationsFromDB$1 = new ShortTranslationController$showData$translationsFromDB$1(this, bottomTranslationLayout2, str, null);
            shortTranslationController$showData$1.f119900l = this;
            shortTranslationController$showData$1.f119901m = serverTranslation2;
            shortTranslationController$showData$1.f119902n = bottomTranslationLayout2;
            shortTranslationController$showData$1.f119903o = translatorM102627a;
            shortTranslationController$showData$1.f119904p = "";
            shortTranslationController$showData$1.f119905q = translationResponseM106111b;
            shortTranslationController$showData$1.f119908t = 1;
            Object objM158413g = CoroutineScopeKt.m158413g(shortTranslationController$showData$translationsFromDB$1, shortTranslationController$showData$1);
            if (objM158413g == objF) {
                return objF;
            }
            shortTranslationController = this;
            obj = objM158413g;
            str3 = "";
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TranslationResponse translationResponse = (TranslationResponse) shortTranslationController$showData$1.f119905q;
            str3 = (String) shortTranslationController$showData$1.f119904p;
            Translator translator = (Translator) shortTranslationController$showData$1.f119903o;
            BottomTranslationLayout bottomTranslationLayout3 = (BottomTranslationLayout) shortTranslationController$showData$1.f119902n;
            ServerTranslation serverTranslation3 = (ServerTranslation) shortTranslationController$showData$1.f119901m;
            ShortTranslationController shortTranslationController2 = (ShortTranslationController) shortTranslationController$showData$1.f119900l;
            ResultKt.m150695b(obj2);
            translationResponseM106111b = translationResponse;
            serverTranslation2 = serverTranslation3;
            translatorM102627a = translator;
            bottomTranslationLayout2 = bottomTranslationLayout3;
            shortTranslationController = shortTranslationController2;
            obj = obj2;
        }
        List<WordCard> list = (List) obj;
        if (list.isEmpty()) {
            strM110471a = TranslationResponseHandler.DefaultImpls.m110471a(TranslationResponseHandlerKt.m110472a(translatorM102627a), serverTranslation2, null, 2, null);
        } else {
            ArrayList arrayList = new ArrayList();
            for (WordCard wordCard : list) {
                arrayList.addAll(wordCard.m108680a());
                str3 = str3 + StringExtensionsKt.m108767f(CollectionsKt.m151091E0(wordCard.m108680a(), ", ", null, null, 0, null, null, 62, null)) + "\n";
            }
            List<ArrayList> listMo106150a = translationResponseM106111b.mo106150a();
            for (ArrayList arrayList2 : listMo106150a) {
                Iterator it = arrayList.iterator();
                Intrinsics.m151743i(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.m151743i(next, "next(...)");
                    arrayList2.remove((String) next);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj3 : listMo106150a) {
                if (!((ArrayList) obj3).isEmpty()) {
                    arrayList3.add(obj3);
                }
            }
            strM110471a = str3 + CollectionsKt.m151091E0(arrayList3, ". ", null, null, 0, null, new Function1() { // from class: com.kursx.smartbook.translation.l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj4) {
                    return ShortTranslationController.m110064w((ArrayList) obj4);
                }
            }, 30, null);
        }
        boolean z2 = bottomTranslationLayout2.getBottomSheetBehavior().getState() == 3;
        if ((!shortTranslationController.showTranslationInCollapsedState || z2) && CollectionsKt.m151126j0(Translator.INSTANCE.m102633g(), translatorM102627a)) {
            shortTranslationController.translationLabel.getLayoutParams().height = 0;
        } else {
            shortTranslationController.m110078z(strM110471a);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: x */
    public final Object m110077x(final String str, String str2, Function0 function0, Continuation continuation) {
        ViewExtensionsKt.m108773F(this.addButton, Boxing.m151437e(com.kursx.smartbook.res.R.drawable.f114240U));
        this.wordLabel.setText(str);
        this.addButton.setColorFilter(this.buttonsColor, PorterDuff.Mode.SRC_IN);
        this.genController.m110039a();
        this.speaker.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.translation.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortTranslationController.m110065y(this.f120584b, str, view);
            }
        });
        this.wordCardManagerButtonController.mo100634c(str2, null);
        Object objMo100632a = this.wordCardManagerButtonController.mo100632a(true, str, null, this.progress, this.addButton, this.translationLayout, this.refreshHoldersWithWord, function0, true, continuation);
        return objMo100632a == IntrinsicsKt.m151432f() ? objMo100632a : Unit.f175455a;
    }

    /* JADX INFO: renamed from: z */
    public final void m110078z(String text) {
        this.translationLabel.getLayoutParams().height = -2;
        if (text == null || text.length() == 0) {
            this.translationLabel.setText(StringResKt.m109984b(StringRes.translation_not_found, new Object[0]));
            TextView textView = this.translationLabel;
            textView.setTextColor(ContextCompat.getColor(textView.getContext(), com.kursx.smartbook.res.R.color.f114200l));
        } else {
            this.translationLabel.setText(text);
            TextView textView2 = this.translationLabel;
            Colors colors = this.colors;
            Context context = textView2.getContext();
            Intrinsics.m151743i(context, "getContext(...)");
            textView2.setTextColor(colors.m108905j(context));
        }
        ViewExtensionsKt.m108797r(this.translationLabel);
    }
}
